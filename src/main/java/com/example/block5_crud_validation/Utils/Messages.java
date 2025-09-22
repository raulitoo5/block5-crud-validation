package com.example.block5_crud_validation.Utils;

public class Messages {

    // PERSON
    public static final String PERSON_NOT_FOUND = "Person not found";
    public static final String PERSON_CANNOT_DELETED_STUDENT_ASSOCIATED = "Person could not be deleted because there is one Student associated";
    public static final String PERSON_CANNOT_DELETED_TEACHER_ASSOCIATED = "Person could not be deleted because there is one Teacher associated";
    public static final String PERSON_ID_CANNOT_BE_NULL = " Person id must not be null";
    public static final String NO_PERSON_FOUND = " No person found";


    // STUDENTS
    public static final String ERROR_PERSON_NOT_FOUND_CREATING_STUDENT = "The student cannot be created because there isn't any person with this id";
    public static final String ERROR_STUDENT_ALREADY_ASSOCIATED = "Student cannot be created because a student is already associated to this person ID";
    public static final String ERROR_TEACHER_ALREADY_ASSOCIATED = "Student cannot be created because a teacher is already associated to this person ID";
    public static final String ERROR_TEACHER_NOT_FOUND = "The student cannot be created because the teacher id is not associated to any teacher";
    public static final String ERROR_STUDENT_BY_ID_NOT_FOUND = "Student with id %d not found";
    public static final String ERROR_PERSON_BY_ID_NOT_FOUND = "Person with id %d not found";
    public static final String ERROR_TEACHER_BY_ID_NOT_FOUND = "Teacher with id %d not found";
    public static final String NOT_FOUND_STUDENTS_IN_FINDALL = "Find all method doesn´t return any student";
    public static final String NOT_FOUND_STUDENT = "Student not found";


    // SUBJECTS
    public static final String ERROR_SUBJECT_ID_NULL = "Subject id must not be null for update";
    public static final String ERROR_SUBJECT_NOT_FOUND_BY_ID = "Subject with id %d not found";
    public static final String ERROR_SUBJECT_NOT_FOUND = "Subject not found";


    // TEACHERS
    // TEACHER NOT FOUND IS JUST DEFINED IN STUDENTS MESSAGES. LINE 14
    // ERROR TEACHER ALREADY ASSOCIATED IS JUST CREATED IN STUDENTS MESSAGES. LINE 13
    public static final String ERROR_PERSON_ALREADY_ASSOCIATED_WITH_TEACHER = "Teacher cannot be updated because the given person_id is already associated with another teacher";
    public static final String ERROR_PERSON_ALREADY_ASSOCIATED_WITH_STUDENT = "Teacher cannot be updated because the given person_id is already associated with a student";
    public static final String NOT_FOUND_TEACHERS_IN_FINDALL = "There is any teacher in the database";
    public static final String NOT_FOUND_PERSON_CREATING_TEACHER = " Person doesn´t exist, so the teacher can´t be created";


    // DTOS
    // CREATE PERSON DTO
    public static final String USERNAME_MANDATORY = "User name is mandatory";
    public static final String USERNAME_SIZE = "Username must be between 6 and 10 characters";
    public static final String PASSWORD_MANDATORY = "Password is mandatory";
    public static final String NAME_MANDATORY = "Name is mandatory";
    public static final String SURNAME_MANDATORY = "Surname is mandatory";
    public static final String COMPANY_EMAIL_MANDATORY = "Company email is mandatory";

    // UPDATE PERSON DTO
    public static final String ID_MANDATORY = "Id must not be empty";


    // CREATE STUDENT DTO
    public static final String NUM_HOURS_WEEK_MANDATORY = "Num hours per week is mandatory";
    public static final String BRANCH_MANDATORY = "Branch is mandatory";

    // UPDATE STUDENT DTO
    public static final String STUDENT_ID_MANDATORY = "Id is mandatory if you want to modify a student";

    // CREATE SUBJECT DTO
    public static final String MANDATORY_SUBJECT = "Subject is mandatory";
    public static final String INITIALDATE_MANDATORY = "Initial date is mandatory";




}
