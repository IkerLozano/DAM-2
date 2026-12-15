INSERT INTO proyecto (id, nombre, presupuesto, estado)VALUES (1, 'Aplicación móvil', 15000.0, 'En desarrollo');
INSERT INTO proyecto (id, nombre, presupuesto, estado)VALUES (2, 'Web corporativa', 8000.0, 'Finalizado');
INSERT INTO proyecto (id, nombre, presupuesto, estado)VALUES (3, 'Sistema de gestión', 22000.0, 'En desarrollo');

INSERT INTO desarrollador (id, nombre, especialidad, salario)VALUES (1, 'Laura Gil', 'Backend Java', 32000.0);
INSERT INTO desarrollador (id, nombre, especialidad, salario)VALUES (2, 'Carlos Ruiz', 'Frontend', 29000.0);
INSERT INTO desarrollador (id, nombre, especialidad, salario)VALUES (3, 'Marta Sanz', 'Bases de datos', 35000.0);
INSERT INTO desarrollador (id, nombre, especialidad, salario)VALUES (4, 'Diego Torres', 'Android', 28000.0);


INSERT INTO proyecto_desarrollador (proyecto_id, desarrollador_id)VALUES (1, 1);
INSERT INTO proyecto_desarrollador (proyecto_id, desarrollador_id)VALUES (1, 2);
INSERT INTO proyecto_desarrollador (proyecto_id, desarrollador_id)VALUES (2, 2);
INSERT INTO proyecto_desarrollador (proyecto_id, desarrollador_id)VALUES (2, 3);
INSERT INTO proyecto_desarrollador (proyecto_id, desarrollador_id)VALUES (3, 1);
INSERT INTO proyecto_desarrollador (proyecto_id, desarrollador_id)VALUES (3, 3);
INSERT INTO proyecto_desarrollador (proyecto_id, desarrollador_id)VALUES (3, 4);