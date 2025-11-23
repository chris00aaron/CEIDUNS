-- MODALIDADES (Sin cambios)
INSERT INTO modalidad(nombre) VALUES
('Regular'),
('Intensivo');

-- IDIOMAS (Sin cambios)
INSERT INTO idioma(nombre) VALUES
('Inglés'),
('Portugués'),
('Quechua'),
('Italiano'),
('Francés'),
('Alemán');

-- AULAS EXPANDIDAS (8 aulas - 4 por piso)
INSERT INTO aula(numero, capacidad, ubicacion) VALUES
-- Primer piso
(101, 25, 'Pabellón A - Primer piso'),
(102, 30, 'Pabellón A - Primer piso'),
(103, 20, 'Pabellón A - Primer piso'),
(104, 28, 'Pabellón A - Primer piso'),
-- Segundo piso
(201, 32, 'Pabellón A - Segundo piso'),
(202, 35, 'Pabellón A - Segundo piso'),
(203, 25, 'Pabellón A - Segundo piso'),
(204, 30, 'Pabellón A - Segundo piso');

-- NIVELES (Sin cambios)
INSERT INTO nivel(nombre) VALUES
('Básico'),
('Intermedio'),
('Avanzado');

-- TIPO DE ESTUDIANTE (Sin cambios)
INSERT INTO tipo_estudiante(tipo) VALUES
('Alumno UNS'),
('Hijo de trabajador'),
('Externo');

-- TARIFAS (Sin cambios)
INSERT INTO tarifa(codigo_pago, modalidad, tipo_estudiante, condicion, monto) VALUES
('MAT-REG-UNS', 'Regular', 'Alumno UNS', 'Sin beca', 40.00),
('MAT-REG-HIJO', 'Regular', 'Hijo de trabajador', 'Sin beca', 50.00),
('MAT-REG-EXT', 'Regular', 'Externo', 'Sin beca', 70.00),
('MAT-REG-UNS-B', 'Regular', 'Alumno UNS', 'Con beca', 0.00),
('MAT-REG-HIJO-B', 'Regular', 'Hijo de trabajador', 'Con beca', 0.00),
('REG-UNS', 'Regular', 'Alumno UNS', 'Sin beca', 60.00),
('REG-HIJO', 'Regular', 'Hijo de trabajador', 'Sin beca', 70.00),
('REG-EXT', 'Regular', 'Externo', 'Sin beca', 100.00),
('REG-UNS-B', 'Regular', 'Alumno UNS', 'Con beca', 0.00),
('REG-HIJO-B', 'Regular', 'Hijo de trabajador', 'Con beca', 0.00),
('INT-UNS', 'Intensivo', 'Alumno UNS', 'Sin beca', 110.00),
('INT-HIJO', 'Intensivo', 'Hijo de trabajador', 'Sin beca', 120.00),
('INT-EXT', 'Intensivo', 'Externo', 'Sin beca', 160.00);

-- ALUMNOS EXPANDIDOS (35 alumnos para probar mejor)
INSERT INTO alumno(nombres, apellidos, email, dni, telefono, edad, tipo_estudiante_id) VALUES
-- Alumnos UNS (tipo 1)
('Lucía', 'Mendoza Pérez', 'lucia.mendoza@uns.edu.pe', '74581236', '956321478', 19, 1),
('Carlos', 'Ramos Silva', 'carlos.ramos@uns.edu.pe', '72839461', '923847561', 21, 1),
('María Elena', 'Castillo Vargas', 'maria.castillo@uns.edu.pe', '75648293', '987654123', 20, 1),
('José Luis', 'Torres Medina', 'jose.torres@uns.edu.pe', '73829104', '945612378', 22, 1),
('Ana Patricia', 'Flores Huamán', 'ana.flores@uns.edu.pe', '76432895', '912345678', 19, 1),
('Diego', 'Morales Castro', 'diego.morales@uns.edu.pe', '74839261', '934567891', 23, 1),
('Sofía', 'Vega Sánchez', 'sofia.vega@uns.edu.pe', '75926384', '956789123', 20, 1),
('Miguel Angel', 'Ruiz Paredes', 'miguel.ruiz@uns.edu.pe', '73648271', '923456789', 21, 1),
('Valentina', 'Herrera Rojas', 'valentina.herrera@uns.edu.pe', '76284951', '945678912', 19, 1),
('Roberto', 'Guzmán Díaz', 'roberto.guzman@uns.edu.pe', '74927384', '912678345', 24, 1),
('Camila', 'Jiménez Ortiz', 'camila.jimenez@uns.edu.pe', '75839462', '967834512', 20, 1),
('Fernando', 'Peña Aguirre', 'fernando.pena@uns.edu.pe', '73957284', '934512678', 22, 1),

-- Hijos de trabajador (tipo 2)
('Fiorella', 'Gutiérrez Soto', 'fiorella.soto@gmail.com', '73462890', '987456321', 25, 2),
('Andrea', 'León Campos', 'andrea.leon@hotmail.com', '72849573', '956234817', 18, 2),
('Gabriel', 'Núñez Rivera', 'gabriel.nunez@yahoo.com', '75738294', '923456781', 26, 2),
('Isabel', 'Ramírez Delgado', 'isabel.ramirez@outlook.com', '74628395', '945678123', 22, 2),
('Alejandro', 'Cruz Mendoza', 'alejandro.cruz@gmail.com', '73947586', '912345679', 28, 2),
('Paola', 'Salinas García', 'paola.salinas@hotmail.com', '76384927', '967812345', 24, 2),
('Ricardo', 'Valdez Moreno', 'ricardo.valdez@yahoo.com', '74857392', '934567812', 30, 2),
('Natalia', 'Herrera Silva', 'natalia.herrera@outlook.com', '75948273', '956781234', 21, 2),
('Javier', 'Quispe Mamani', 'javier.quispe@gmail.com', '73628495', '923678145', 27, 2),
('Daniela', 'Paredes Lozano', 'daniela.paredes@hotmail.com', '76492837', '945123678', 23, 2),

-- Externos (tipo 3)
('Sebastián', 'Moreno Cortés', 'sebastian.moreno@empresa.com', '74639582', '987123456', 29, 3),
('Carla', 'Espinoza Vásquez', 'carla.espinoza@gmail.com', '75847362', '956781234', 32, 3),
('Andrés', 'Figueroa Chávez', 'andres.figueroa@hotmail.com', '73948572', '923456789', 35, 3),
('Melissa', 'Cordova Ramos', 'melissa.cordova@yahoo.com', '76482937', '945678912', 28, 3),
('David', 'Alvarado Luna', 'david.alvarado@empresa.com', '74859372', '912345678', 31, 3),
('Roxana', 'Bracamonte Vera', 'roxana.bracamonte@gmail.com', '75926483', '967834512', 26, 3),
('Marcos', 'Guerrero Peña', 'marcos.guerrero@hotmail.com', '73648295', '934567891', 33, 3),
('Giselle', 'Montoya Ríos', 'giselle.montoya@yahoo.com', '76384951', '956789123', 30, 3),
('Leonardo', 'Cabrera Soto', 'leonardo.cabrera@empresa.com', '74927483', '923456781', 27, 3),
('Vanessa', 'Maldonado Cruz', 'vanessa.maldonado@gmail.com', '75839462', '945123678', 29, 3),
('Cristian', 'Pacheco Díaz', 'cristian.pacheco@hotmail.com', '73957284', '912678345', 34, 3),
('Leslie', 'Benítez Vargas', 'leslie.benitez@yahoo.com', '76482937', '967812345', 25, 3),
('Óscar', 'Villalobos Reyes', 'oscar.villalobos@empresa.com', '74638529', '934512678', 36, 3);

-- PROFESORES EXPANDIDOS (12 profesores)
INSERT INTO profesor(nombres, apellidos, correo, dni) VALUES
-- Profesores de Inglés
('Jorge', 'López García', 'jlopez@ceiduns.edu.pe', '10293847'),
('Sandra', 'Reyes Núñez', 'sreyes@ceiduns.edu.pe', '01928374'),
('Patricia', 'Morales Johnson', 'pmorales@ceiduns.edu.pe', '12847593'),
('Michael', 'Thompson Rivera', 'mthompson@ceiduns.edu.pe', '09384756'),

-- Profesores de otros idiomas
('Raúl', 'Salinas Torres', 'rsalinas@ceiduns.edu.pe', '56473829'),
('Isabella', 'Rossi Hernández', 'irossi@ceiduns.edu.pe', '23847561'),
('Pierre', 'Dubois Castillo', 'pdubois@ceiduns.edu.pe', '34758192'),
('Hans', 'Mueller Vega', 'hmueller@ceiduns.edu.pe', '45691827'),
('Yuki', 'Tanaka Flores', 'ytanaka@ceiduns.edu.pe', '56284739'),
('Carmen', 'Quispe Mamani', 'cquispe@ceiduns.edu.pe', '67395481'),
('António', 'Santos Silva', 'asantos@ceiduns.edu.pe', '78461925'),
('Francesca', 'Bianchi López', 'fbianchi@ceiduns.edu.pe', '89572036');

-- HORARIOS EXPANDIDOS (basados en los horarios reales proporcionados)
INSERT INTO horario(turno, dias, aula_id) VALUES
-- Sábado - Domingo (fines de semana)
('07:00-10:15', 'Sábado - Domingo', 1),
('10:15-13:30', 'Sábado - Domingo', 1),
('15:00-18:15', 'Sábado - Domingo', 1),
('18:00-21:15', 'Sábado - Domingo', 1),
('07:00-10:15', 'Sábado - Domingo', 2),
('10:15-13:30', 'Sábado - Domingo', 2),
('15:00-18:15', 'Sábado - Domingo', 2),
('07:00-10:15', 'Sábado - Domingo', 3),
('10:15-13:30', 'Sábado - Domingo', 3),
('15:00-18:15', 'Sábado - Domingo', 3),

-- Lunes - Miércoles - Viernes
('16:00-18:10', 'Lunes - Miércoles - Viernes', 4),
('18:10-20:20', 'Lunes - Miércoles - Viernes', 4),
('19:15-22:30', 'Lunes - Miércoles - Viernes', 4),
('16:00-18:10', 'Lunes - Miércoles - Viernes', 5),
('18:10-20:20', 'Lunes - Miércoles - Viernes', 5),
('19:15-22:30', 'Lunes - Miércoles - Viernes', 5),

-- Martes - Jueves
('17:00-20:15', 'Martes - Jueves', 6),
('18:15-21:30', 'Martes - Jueves', 6),
('15:00-18:15', 'Martes - Jueves', 6),
('19:00-22:15', 'Martes - Jueves', 6),
('17:00-20:15', 'Martes - Jueves', 7),
('18:15-21:30', 'Martes - Jueves', 7),

-- Viernes - Sábado - Domingo (intensivos)
('19:00-22:00', 'Viernes - Sábado - Domingo', 8),
('19:15-22:30', 'Viernes - Sábado - Domingo', 8),
('19:00-22:00', 'Viernes - Sábado - Domingo', 1),
('19:15-22:30', 'Viernes - Sábado - Domingo', 2),

-- Horarios especiales mixtos
('19:15-22:30', 'Lunes - Sábado - Domingo', 3),
('19:15-22:30', 'Martes - Jueves - Sábado', 4);

-- TIPOS DE NOTA (Sin cambios)
INSERT INTO tipo_nota(nombre, peso) VALUES
('Promedio Clases', 0.4),
('Examen', 0.4),
('Project Work', 0.2);

-- PAGOS (insertamos antes que las matrículas)
INSERT INTO pago(alumno_id, tarifa_id, estado, fecha_pago) VALUES
-- Pagos de matrícula y mensualidades completados
(1, 1, 'Completado', '2024-02-15'),
(1, 6, 'Completado', '2024-02-15'),
(2, 1, 'Completado', '2024-02-16'),
(2, 6, 'Completado', '2024-02-16'),
(3, 1, 'Completado', '2024-02-20'),
(3, 6, 'Completado', '2024-02-20'),
(4, 1, 'Completado', '2024-02-21'),
(4, 6, 'Completado', '2024-02-21'),
(5, 1, 'Completado', '2024-01-10'),
(5, 6, 'Completado', '2024-01-10'),

-- Pagos pendientes (ahora con fechas de cuando se generó la deuda)
(15, 2, 'Pendiente', '2024-02-17'),
(16, 2, 'Pendiente', '2024-02-22'),
(25, 3, 'Completado', '2024-02-18'),
(25, 8, 'Pendiente', '2024-03-20'),
(30, 3, 'Completado', '2024-02-19'),
(30, 8, 'Completado', '2024-02-19'),

-- Pagos con beca (monto 0)
(26, 3, 'Completado', '2024-02-23'),
(26, 8, 'Completado', '2024-02-23'),
(27, 3, 'Completado', '2024-01-13'),
(27, 8, 'Completado', '2024-01-13'),

-- Más pagos variados
(9, 2, 'Completado', '2024-02-25'),
(9, 7, 'Completado', '2024-02-25'),
(10, 2, 'Completado', '2024-03-01'),
(10, 7, 'Pendiente', '2024-04-01'),
(11, 2, 'Completado', '2024-03-05'),
(11, 7, 'Completado', '2024-03-05'),
(12, 1, 'Completado', '2024-03-10'),
(12, 6, 'Completado', '2024-03-10'),
(13, 1, 'Completado', '2024-03-15'),
(13, 6, 'Pendiente', '2024-04-15');

-- CICLOS (para probar funcionalidades)
-- Regulares: ciclos 1-12, Intensivos: ciclos 1-8

-- Inglés - varios niveles y modalidades
INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(1, 1, 1, 1, 1, 1, 'Inscripciones abiertas', 1); -- Inglés Básico Regular - Ciclo 1

INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(1, 1, 1, 2, 2, 2, 'Inscripciones abiertas', 2); -- Inglés Básico Regular - Ciclo 2

INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(1, 2, 1, 3, 3, 1, 'En curso', 5); -- Inglés Intermedio Regular - Ciclo 5

INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(1, 3, 1, 4, 4, 1, 'En curso', 9); -- Inglés Avanzado Regular - Ciclo 9

INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(1, 1, 2, 23, 1, 1, 'Inscripciones abiertas', 3); -- Inglés Básico Intensivo - Ciclo 3

-- Portugués
INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(2, 1, 1, 5, 11, 1, 'Inscripciones abiertas', 1); -- Portugués Básico - Ciclo 1

INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(2, 2, 1, 6, 11, 1, 'En curso', 4); -- Portugués Intermedio - Ciclo 4

-- Italiano
INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(4, 1, 1, 7, 6, 1, 'Inscripciones abiertas', 1); -- Italiano Básico - Ciclo 1

INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(4, 2, 1, 8, 6, 1, 'En curso', 6); -- Italiano Intermedio - Ciclo 6

-- Francés
INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(5, 1, 1, 9, 7, 1, 'Inscripciones abiertas', 2); -- Francés Básico - Ciclo 2

INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(5, 2, 1, 10, 7, 1, 'Finalizado', 7); -- Francés Intermedio - Ciclo 7

-- Alemán
INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(6, 1, 1, 11, 8, 1, 'Inscripciones abiertas', 1); -- Alemán Básico - Ciclo 1

-- Quechua
INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(3, 1, 1, 12, 10, 1, 'En curso', 3); -- Quechua Básico - Ciclo 3

INSERT INTO ciclo(idioma_id, nivel_id, modalidad_id, horario_id, profesor_id, grupo, estado, numero) VALUES
(3, 2, 1, 13, 10, 1, 'Inscripciones abiertas', 8); -- Quechua Intermedio - Ciclo 8

-- MATRÍCULAS (estudiantes inscritos en diferentes ciclos)
INSERT INTO matricula(pago_id, ciclo_id, alumno_id, fecha_matricula, nota_final, estado) VALUES
-- Ciclo 1 (Inglés Básico A)
(1, 1, 1, '2024-02-15', 16.5, 'Activo'),
(2, 1, 2, '2024-02-16', 18.0, 'Activo'),
(3, 1, 15, '2024-02-17', 15.5, 'Activo'),
(4, 1, 25, '2024-02-18', 17.2, 'Activo'),
(5, 1, 30, '2024-02-19', 14.8, 'Activo'),

-- Ciclo 2 (Inglés Básico B)
(6, 2, 3, '2024-02-20', 16.8, 'Activo'),
(7, 2, 4, '2024-02-21', 19.5, 'Activo'),
(8, 2, 16, '2024-02-22', 15.0, 'Activo'),
(9, 2, 26, '2024-02-23', 17.5, 'Activo'),

-- Ciclo 3 (Inglés Intermedio)
(10, 3, 5, '2024-01-10', 18.5, 'Finalizado'),
(11, 3, 6, '2024-01-11', 16.0, 'Finalizado'),
(12, 3, 17, '2024-01-12', 19.0, 'Finalizado'),
(13, 3, 27, '2024-01-13', 15.8, 'Finalizado'),

-- Ciclo 4 (Inglés Avanzado)
(14, 4, 7, '2024-01-15', 17.5, 'Finalizado'),
(15, 4, 8, '2024-01-16', 18.8, 'Finalizado'),
(16, 4, 18, '2024-01-17', 16.5, 'Finalizado'),

-- Ciclo 6 (Portugués Básico)
(17, 6, 9, '2024-02-25', 16.2, 'Activo'),
(18, 6, 19, '2024-02-26', 17.8, 'Activo'),
(19, 6, 28, '2024-02-27', 15.5, 'Activo'),

-- Ciclo 8 (Italiano Básico)
(20, 8, 10, '2024-03-01', 18.0, 'Activo'),
(21, 8, 20, '2024-03-02', 16.5, 'Activo'),
(22, 8, 29, '2024-03-03', 17.2, 'Activo'),

-- Ciclo 10 (Francés Básico)
(23, 10, 11, '2024-03-05', 16.8, 'Activo'),
(24, 10, 21, '2024-03-06', 18.5, 'Activo'),

-- Ciclo 12 (Alemán Básico)
(25, 12, 12, '2024-03-10', 17.0, 'Activo'),
(26, 12, 22, '2024-03-11', 16.2, 'Activo'),

-- Ciclo 13 (Quechua Básico)
(27, 13, 13, '2024-03-15', 18.2, 'Activo'),
(28, 13, 23, '2024-03-16', 15.8, 'Activo'),
(29, 13, 31, '2024-03-17', 17.5, 'Activo');

-- PAGOS (diferentes estados y fechas)
-- YA INSERTADOS ARRIBA ANTES DE LAS MATRÍCULAS

-- NOTAS (para probar el sistema de calificaciones)
INSERT INTO nota(matricula_id, tipo_nota_id, valor) VALUES
-- Notas para matrícula 1 (Lucía - Inglés Básico A)
(1, 1, 16.0), -- Promedio Clases
(1, 2, 17.0), -- Examen
(1, 3, 16.5), -- Project Work

-- Notas para matrícula 2 (Carlos - Inglés Básico A)
(2, 1, 18.5), -- Promedio Clases
(2, 2, 17.0), -- Examen
(2, 3, 19.0), -- Project Work

-- Notas para matrícula 3 (Andrea - Inglés Básico A)
(3, 1, 15.0), -- Promedio Clases
(3, 2, 16.0), -- Examen
(3, 3, 15.5), -- Project Work

-- Notas para matrícula 10 (Ana - Inglés Intermedio - FINALIZADO)
(10, 1, 18.0), -- Promedio Clases
(10, 2, 19.0), -- Examen
(10, 3, 18.5), -- Project Work

-- Notas para matrícula 11 (Diego - Inglés Intermedio - FINALIZADO)
(11, 1, 15.5), -- Promedio Clases
(11, 2, 16.5), -- Examen
(11, 3, 16.0), -- Project Work

-- Notas para matrícula 14 (Sofía - Inglés Avanzado - FINALIZADO)
(14, 1, 17.0), -- Promedio Clases
(14, 2, 18.5), -- Examen
(14, 3, 19.0), -- Project Work

-- Notas parciales para ciclos en curso
(17, 1, 16.0), -- Sebastián - Portugués (solo promedio clases)
(20, 1, 18.0), -- Camila - Italiano (solo promedio clases)
(20, 2, 16.5), -- Camila - Italiano (examen)

-- Notas completas para más estudiantes
(23, 1, 16.5), -- Paola - Francés
(23, 2, 17.0), -- Paola - Francés
(23, 3, 18.5), -- Paola - Francés

(25, 1, 17.0), -- Daniela - Alemán
(25, 2, 16.0), -- Daniela - Alemán

(27, 1, 18.0), -- Fernando - Quechua
(27, 2, 18.5), -- Fernando - Quechua
(27, 3, 18.0); -- Fernando - Quechua

-- CERTIFICADOS (insertados por separado - FECHAS CORREGIDAS PARA POSTGRESQL)
INSERT INTO certificado(matricula_id, codigo_certificado, firma_digital, fecha_generacion, promedio_final, estado, datos_certificado) VALUES
-- Certificados generados para cursos finalizados - Inglés Intermedio
(10, 'CERT-2024-001', 'SHA256:a1b2c3d4e5f6...', '2024-06-15 10:30:00'::timestamp, 18.50, 'Válido', 
'{"tipo":"Certificado de Finalización","curso":{"nombre":"Inglés Intermedio","nivel":"B1","modalidad":"Presencial"},"estudiante":{"promedio":18.50},"fechas":{"inicio":"2024-03-01","fin":"2024-05-30","emision":"2024-06-15"},"institucion":{"nombre":"CEIDUNS","codigo":"INST-001"},"validacion":{"version":"1.0","estado":"Válido"}}'),

(11, 'CERT-2024-002', 'SHA256:b2c3d4e5f6g7...', '2024-06-15 10:35:00'::timestamp, 16.00, 'Válido', 
'{"tipo":"Certificado de Finalización","curso":{"nombre":"Inglés Intermedio","nivel":"B1","modalidad":"Presencial"},"estudiante":{"promedio":16.00},"fechas":{"inicio":"2024-03-01","fin":"2024-05-30","emision":"2024-06-15"},"institucion":{"nombre":"CEIDUNS","codigo":"INST-001"},"validacion":{"version":"1.0","estado":"Válido"}}'),

(12, 'CERT-2024-003', 'SHA256:c3d4e5f6g7h8...', '2024-06-15 10:40:00'::timestamp, 19.00, 'Válido', 
'{"tipo":"Certificado de Finalización","curso":{"nombre":"Inglés Intermedio","nivel":"B1","modalidad":"Presencial"},"estudiante":{"promedio":19.00},"fechas":{"inicio":"2024-03-01","fin":"2024-05-30","emision":"2024-06-15"},"institucion":{"nombre":"CEIDUNS","codigo":"INST-001"},"validacion":{"version":"1.0","estado":"Válido"}}'),

(13, 'CERT-2024-004', 'SHA256:d4e5f6g7h8i9...', '2024-06-15 10:45:00'::timestamp, 15.80, 'Válido', 
'{"tipo":"Certificado de Finalización","curso":{"nombre":"Inglés Intermedio","nivel":"B1","modalidad":"Presencial"},"estudiante":{"promedio":15.80},"fechas":{"inicio":"2024-03-01","fin":"2024-05-30","emision":"2024-06-15"},"institucion":{"nombre":"CEIDUNS","codigo":"INST-001"},"validacion":{"version":"1.0","estado":"Válido"}}'),

-- Certificados generados para cursos finalizados - Inglés Avanzado
(14, 'CERT-2024-005', 'SHA256:e5f6g7h8i9j0...', '2024-06-20 11:00:00'::timestamp, 17.50, 'Válido', 
'{"tipo":"Certificado de Finalización","curso":{"nombre":"Inglés Avanzado","nivel":"B2","modalidad":"Presencial"},"estudiante":{"promedio":17.50},"fechas":{"inicio":"2024-03-15","fin":"2024-06-15","emision":"2024-06-20"},"institucion":{"nombre":"CEIDUNS","codigo":"INST-001"},"validacion":{"version":"1.0","estado":"Válido"}}'),

(15, 'CERT-2024-006', 'SHA256:f6g7h8i9j0k1...', '2024-06-20 11:05:00'::timestamp, 18.80, 'Válido', 
'{"tipo":"Certificado de Finalización","curso":{"nombre":"Inglés Avanzado","nivel":"B2","modalidad":"Presencial"},"estudiante":{"promedio":18.80},"fechas":{"inicio":"2024-03-15","fin":"2024-06-15","emision":"2024-06-20"},"institucion":{"nombre":"CEIDUNS","codigo":"INST-001"},"validacion":{"version":"1.0","estado":"Válido"}}'),

(16, 'CERT-2024-007', 'SHA256:g7h8i9j0k1l2...', '2024-06-20 11:10:00'::timestamp, 16.50, 'Válido', 
'{"tipo":"Certificado de Finalización","curso":{"nombre":"Inglés Avanzado","nivel":"B2","modalidad":"Presencial"},"estudiante":{"promedio":16.50},"fechas":{"inicio":"2024-03-15","fin":"2024-06-15","emision":"2024-06-20"},"institucion":{"nombre":"CEIDUNS","codigo":"INST-001"},"validacion":{"version":"1.0","estado":"Válido"}}');



-- Comentarios adicionales para testing:
-- Este script incluye:
-- 1. 35 alumnos de diferentes tipos para probar diversos escenarios
-- 2. 12 profesores especializados en diferentes idiomas
-- 3. 8 aulas distribuidas en 2 pisos (4 por piso)
-- 4. 25+ horarios basados en los horarios reales proporcionados
-- 5. 14 ciclos en diferentes estados (abiertos, en curso, finalizados)
-- 6. 29 matrículas con diferentes estados
-- 7. 28+ pagos con diversos estados (completados, pendientes, con beca)
-- 8. 20+ notas para probar el sistema de calificaciones
-- 9. 7 certificados para probar la funcionalidad de certificación

-- Funcionalidades que puedes probar:
-- - Envío de avisos de apertura de ciclos
-- - Generación y envío de certificados por correo
-- - Gestión de pagos (completados, pendientes, becados)
-- - Cálculo de notas finales
-- - Reportes por idioma, nivel, modalidad
-- - Gestión de horarios y aulas
-- - Estados de matrícula y ciclos
-- - Diferentes tipos de estudiantes y tarifas