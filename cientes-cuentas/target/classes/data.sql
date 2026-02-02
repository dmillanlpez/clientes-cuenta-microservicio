INSERT INTO clientes (dni, nombre, apellido1, apellido2, fecha_nacimiento) VALUES
                                                                               ('11111111A', 'Juan', 'Pérez', 'López', '1959-09-12'),
                                                                               ('22222222B', 'Raúl', 'Canales', 'Rodríguez', '1985-03-01'),
                                                                               ('33333333C', 'Linus', 'Danielson', 'Johanson', '2010-05-10'),
                                                                               ('67132193Q', 'Daniel', 'Brand', 'Johansson', '1998-11-04'),
                                                                               ('47435259A', 'Diego', 'Millan', 'Lopez', '1996-10-30');


INSERT INTO cuentas_bancarias (tipo_cuenta, total, dni_cliente) VALUES
                                                                    ('PREMIUM', 150000, '11111111A'),
                                                                    ('NORMAL', 6000, '11111111A'),
                                                                    ('NORMAL', 3000, '22222222B'),
                                                                    ('JUNIOR', 300, '22222222B'),
                                                                    ('PREMIUM', 50000, '33333333C'),
                                                                    ('PREMIUM', 67000, '67132193Q'),
                                                                    ('NORMAL', 3000, '47435259A');
