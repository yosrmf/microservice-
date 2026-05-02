-- =====================================================
-- Script d'initialisation PostgreSQL pour schooldb
-- =====================================================

-- Creer la base de donnees (executer en tant que postgres)
-- CREATE DATABASE schooldb;

-- Se connecter a la base de donnees
\c schooldb;

-- Le schema sera cree automatiquement par Hibernate (ddl-auto=update)
-- Ce script peut etre utilise pour verifier/inspecter le schema genere

-- =====================================================
-- Verification du schema genere
-- =====================================================

-- Lister les tables
\dt

-- Description des tables
\d t_school;
\d t_department;
\d t_student;
\d t_address;
\d t_instructor;
\d t_course;
\d t_instructor_t_course;

-- =====================================================
-- Exemples de requetes SQL pour tester
-- =====================================================

-- Lister toutes les ecoles
SELECT * FROM t_school;

-- Lister les departements avec leur ecole
SELECT d.*, s.cl_name_school as school_name
FROM t_department d
JOIN t_school s ON d.school_PK_school = s.PK_school;

-- Lister les etudiants avec leur adresse et ecole
SELECT st.cl_name_school as student_name, st.cl_birthdate,
       a.cl_street, a.cl_city, a.cl_postal_Code,
       s.cl_name_school as school_name
FROM t_student st
JOIN t_address a ON st.address_PK_ADDRESS = a.PK_ADDRESS
JOIN t_school s ON st.school_PK_school = s.PK_school;

-- Lister les instructors avec leurs cours
SELECT i.name_Instructor, c.name_course
FROM t_instructor i
JOIN t_instructor_t_course ic ON i.pk_Instructor = ic.t_instructor_pk_Instructor
JOIN t_course c ON ic.courses_pk_course = c.pk_course;
