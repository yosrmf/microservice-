# Mini Projet Java Avance / Architectures Logicielles

## School Microservice

Microservice Spring Boot avec Spring Data JPA et PostgreSQL pour la gestion d'une ecole.

---

## Architecture du Projet

```
edu.isgb.school/
├── SchoolMicroserviceApplication.java    # Point d'entree Spring Boot
├── entities/                             # Couche Entite (JPA)
│   ├── School.java
│   ├── Department.java
│   ├── Student.java
│   ├── Address.java
│   ├── Instructor.java
│   └── Course.java
├── repositories/                         # Couche Repository (Spring Data JPA)
│   ├── SchoolRepository.java
│   ├── DepartmentRepository.java
│   ├── StudentRepository.java
│   ├── AddressRepository.java
│   ├── InstructorRepository.java
│   └── CourseRepository.java
├── service/                              # Couche Service (Logique metier)
│   └── SchoolService.java
└── controller/                                 # Couche Controller (REST API)
    └── TestSchoolController.java
```

---

## Relations entre les Entites

| Relation            | Type           | Navigabilite      | Implementation JPA                    |
|---------------------|----------------|-------------------|---------------------------------------|
| School - Department | 1 : *          | Bidirectionnelle  | `@OneToMany` / `@ManyToOne`           |
| School - Student    | 1 : *          | Bidirectionnelle  | `@OneToMany` / `@ManyToOne`           |
| School - Instructor | 1 : *          | Bidirectionnelle  | `@OneToMany` / `@ManyToOne`           |
| Student - Address   | 1 : 1          | Unidirectionnelle | `@OneToOne` (Student -> Address)      |
| Instructor - Course | * : *          | Bidirectionnelle  | `@ManyToMany` avec table de jointure  |

---

## Configuration PostgreSQL

### 1. Creer la base de donnees



```

### 2. Configurer application.properties

Modifiez le fichier `src/main/resources/application.properties` selon votre configuration PostgreSQL :

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/schooldb
spring.datasource.username=VOTRE_USERNAME
spring.datasource.password=VOTRE_MOT_DE_PASSE
```

---

## Comment Executer le Projet

### Prerequis

- Java 17+
- Maven 3.8+
- PostgreSQL 14+



## API REST Endpoints

### School

| Methode | Endpoint                            | Description                                    | Requete (a) |
|---------|-------------------------------------|------------------------------------------------|-------------|
| POST    | `/api/school/schools`               | Creer une School avec Student/Instructor/Dept  | (a)         |
| GET     | `/api/school/schools`               | Lister toutes les Schools                      |             |
| GET     | `/api/school/schools/{id}`          | Retourner une School par ID                    | (b)         |

### Student

| Methode | Endpoint                            | Description                                    | Requete     |
|---------|-------------------------------------|------------------------------------------------|-------------|
| POST    | `/api/school/students?schoolId={id}`| Creer un Student avec Address et School        | (c)         |
| GET     | `/api/school/students`              | Lister tous les Students                       | (d)         |
| GET     | `/api/school/students/{id}`         | Retourner un Student par ID                    |             |

### Instructor

| Methode | Endpoint                            | Description                                    | Requete     |
|---------|-------------------------------------|------------------------------------------------|-------------|
| POST    | `/api/school/instructors`           | Creer un Instructor avec liste de Courses      | (e)         |
| GET     | `/api/school/instructors`           | Lister tous les Instructors                    |             |
| GET     | `/api/school/instructors/search`    | Lister les Instructors par nom (query: name)   | (f)         |
| GET     | `/api/school/instructors/{id}`      | Retourner un Instructor par ID                 | (g)         |
| GET     | `/api/school/instructors/{id}/courses` | Lister les Courses d'un Instructor          | (i)         |
| POST    | `/api/school/instructors/{id}/courses` | Ajouter un Course a un Instructor           | (j)         |

### Course

| Methode | Endpoint                            | Description                                    | Requete     |
|---------|-------------------------------------|------------------------------------------------|-------------|
| GET     | `/api/school/courses`               | Lister tous les Courses                        |             |
| GET     | `/api/school/courses/{id}`          | Retourner un Course par ID                     | (h)         |

---

## Exemples de Requetes (Postman / curl)

### a. Creer une School

```bash
curl -X POST http://localhost:8081/api/school/schools \
  -H "Content-Type: application/json" \
  -d '{
    "name": "ISG Bizerte",
    "phone": 123456789
  }'
```

### c. Creer un Student avec Address

```bash
curl -X POST "http://localhost:8081/api/school/students?schoolId=1" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Ahmed Ben Ali",
    "birthDate": "2000-05-15",
    "address": {
      "street": "Rue de la Republique",
      "city": "Bizerte",
      "postalCode": "7000"
    }
  }'
```

### e. Creer un Instructor avec Courses

```bash
curl -X POST http://localhost:8081/api/school/instructors \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Dr. Wafa Neji",
    "courses": [
      {"name": "Java Avance"},
      {"name": "Architectures Logicielles"}
    ]
  }'
```

### f. Rechercher des Instructors par nom

```bash
curl "http://localhost:8080/api/school/instructors/search?name=Wafa"
```

### j. Ajouter un Course a un Instructor existant

```bash
curl -X POST http://localhost:8081/api/school/instructors/1/courses \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Spring Boot"
  }'
```

---

## Schema de la Base de Donnees

Le schema genere par Hibernate correspond au diagramme final (Figure 5) :

```
schooldb
├── t_school               (PK_school, cl_name_school, cl_phone)
├── t_department           (pk_department, cl_name, school_PK_school [FK])
├── t_student              (PK_Student, cl_name_school, cl_birthdate, address_PK_ADDRESS [FK], school_PK_school [FK])
├── t_address              (PK_ADDRESS, cl_street, cl_city, cl_postal_Code)
├── t_instructor           (pk_Instructor, name_Instructor, school_PK_school [FK])
├── t_course               (pk_course, name_course)
└── t_instructor_t_course  (t_instructor_pk_Instructor [FK], courses_pk_course [FK])
```

---

## Reponses aux Questions du Projet

### Question 2 : School - Department (Cas 1, 2, 3)

**Analyse des cas :**

| Cas | Description | Avantage | Inconvenient |
|-----|-------------|----------|--------------|
| Cas 1 | `@ManyToOne` avec FK dans `t_department` | Schema simple, performance optimale | - |
| Cas 2 | `@OneToMany` avec FK dans `t_school` (non standard) | - | Pas recommande pour JPA |
| Cas 3 | `@JoinTable` (table de jointure) | Flexibilite | Table supplementaire inutile pour 1:N |

**Schema le plus adequat : Cas 1** avec FK `school_PK_school` dans `t_department`.
- C'est le schema standard pour une relation 1:N
- Une seule table avec cle etrangere
- Pas de table de jointure superflue
- Performance optimale

### Question 4 : Student - Address (Cas 1, 2, 3)

| Cas | Cle etrangere dans |
|-----|-------------------|
| Cas 1 | `t_address` (reference vers student) |
| Cas 2 | `t_student` (reference vers address) |
| Cas 3 | Table de jointure separee |

**Schema le plus adequat : Cas 2** avec FK `address_PK_ADDRESS` dans `t_student`.
- Le Student "possede" l'Address (relation de composition)
- Cascade ALL logique depuis Student
- Unidirectionnel comme demande

### Question 6 : Instructor - Course (Cas 1, 2)

| Cas | Implementation |
|-----|---------------|
| Cas 1 | `@JoinTable` avec table de jointure |
| Cas 2 | `@ManyToMany` bidirectionnel |

**Schema le plus adequat : Cas 1** avec table de jointure `t_instructor_t_course`.
- Necessaire pour une relation N:M
- Permet d'ajouter des attributs a la relation si besoin
- Schema normalise

---

## Membres du Groupe

- Yosr Meftehi
- Walid Hameoui
- 2 LIG GR 02
---

Projet realise dans le cadre des modules **Java Avancee** et **Architectures Logicielles** - ISG Bizerte
