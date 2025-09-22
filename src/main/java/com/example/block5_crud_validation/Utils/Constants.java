package com.example.block5_crud_validation.Utils;

public class Constants {
    // DEFAULT VALUES
    public static final String SIZE_DEFAULT_VALUE = "10";

    // URLS PERSON
    public static final String ENDPOINT_PERSON = "/persons";
    public static final String ENDPOINT_PERSON_UPDATE = "/update/{id}";
    public static final String ENDPOINT_PERSON_DELETEBYID = "/delete/{id}";
    public static final String ENDPOINT_PERSON_GETBYID = "/{id}";
    public static final String ENDPOINT_PERSON_GETBYNAME = "/name/{name}";
    public static final String ENDPOINT_PERSON_ORDER = "order";

    // PERSON SERVICE IMPLEMENT. VARIABLE NAMES OF DATA HASMAP FOR CRITERIA BUILDER METHOD
    public static final String orderBy = "orderBy";
    public static final String username = "username";
    public static final String name = "name";
    public static final String surname = "surname";
    public static final String createdDateForm = "createdDateForm";
    public static final String createdDateTo = "createdDateTo";

    // PERSON SERVICE IMPLEMENT. VARIABLE NAMES OF THE COLUMNS FROM DATABASE
    public static final String createdDate = "createdDate";
    public static final String terminationDate = "terminationDate";


    // VARIABLES NAMES OF HASMPA IN Pagination.
    public static final String page = "page";
    public static final String size = "size";


    // ---------------------------------------------------------------------
    // STUDENTS

    // URLS STUDENT
    public static final String ENDPOINT_STUDENT_BASE = "/students";
    public static final String ENDPOINT_STUDENT_UPDATE = "/update/{id}";
    public static final String ENDPOINT_STUDENT_DELETEBYID = "/delete/{id}";
    public static final String ENDPOINT_STUDENT_GETBYID = "/{id}";

    // STUDENT SERVICE IMPLEMENT
    // FINDSTUDENTBYID
    public static final String OUTPUT_TYPE_SIMPLE = "simple";
    public static final String OUTPUT_TYPE_FULL = "full";

    // ---------------------------------------------------------------------
    // SUBJECTS

    // URLS SUBJECT
    public static final String ENDPOINT_SUBJECT_BASE = "/subjects";
    public static final String ENDPOINT_SUBJECT_UPDATE = "/update/{id}";
    public static final String ENDPOINT_SUBJECT_DELETE_BY_ID = "/delete/{id}";
    public static final String ENDPOINT_SUBJECT_FIND_BY_ID = "/subject/{id}";
    public static final String ENDPOINT_SUBJECT_ASSIGN_SUBJECTS = "/assignSubjects/{idStudent}";
    public static final String ENDPOINT_DELETE_SUBJECTS_FROM_STUDENT = "/delete-subjects/{idStudent}";
    public static final String ENDPOINT_FIND_ALL_BY_STUDENT_ID = "/{idStudent}";


    // URLS TEACHER
    public static final String ENDPOINT_TEACHER_BASE = "/teachers";
    public static final String ENDPOINT_DELETE_BY_ID = "/delete/{id}";
    public static final String ENDPOINT_GET_BY_ID = "/teacher/{id}";



}



