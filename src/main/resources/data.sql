-- Script de inicialización de datos para H2
-- Este archivo se ejecutará automáticamente al iniciar la aplicación

MERGE INTO USERS (ID, NAME) VALUES ('550e8400-e29b-41d4-a716-446655440000', 'Usuario Demo');
MERGE INTO USERS (ID, NAME) VALUES ('550e8400-e29b-41d4-a716-446655440001', 'Admin User');

MERGE INTO AUTHORS (ID, NAME) VALUES ('660e8400-e29b-41d4-a716-446655440000', 'Autor Demo');
MERGE INTO AUTHORS (ID, NAME) VALUES ('660e8400-e29b-41d4-a716-446655440001', 'John Doe');

MERGE INTO TASKS (ID, AUTHOR, CONTENT) VALUES 
    ('770e8400-e29b-41d4-a716-446655440000', 'Autor Demo', 'Esta es una tarea de ejemplo para demostrar el funcionamiento del sistema de cache.');

MERGE INTO TASKS (ID, AUTHOR, CONTENT) VALUES 
    ('770e8400-e29b-41d4-a716-446655440001', 'John Doe', 'Segunda tarea de prueba con contenido más extenso para verificar el funcionamiento de la base de datos H2.');