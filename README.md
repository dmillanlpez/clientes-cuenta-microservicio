# Clientes & Cuentas — Microservicio REST

Proyecto técnico desarrollado con Spring Boot 3, H2, JPA y Swagger. Permite gestionar clientes y sus cuentas bancarias mediante una API RESTful.

## Cómo ejecutar el proyecto

**1.** Clona el repositorio:

git clone https://github.com/tu-usuario/clientes-cuentas-microservicio.git

**2.** Accede al directorio:

cd clientes-cuentas-microservicio

**3.** Ejecuta la aplicación:

Accede a la clase CientesCuentasApplication y ejecutala mediante el "Run" de IntelliJ

En la CMD de windows, en la carpeta del proyecto introduce el siguiente comando --> mvnw.cmd spring-boot:run

Linux/OS --> /mvnw spring-boot:run

 ## Swagger UI

 http://localhost:8080/swagger-ui.html

 ## Usuario y password de la BBDD

 user - sa
 pass - 

 Para ver la documentacion interactiva para probar todas las API's

## Como ejecutar los test 

Windows --> mvnw.cmd test

Linux/OS --> /mvnw test

Gracias a eso se ejecutaran los test para comprobar el funcionamiento de las API's.

## Endpoints disponibles

### Clientes

* GET /clientes → Lista todos los clientes

* GET /clientes/{dni} → Devuelve un cliente por DNI

* GET /clientes/mayores-de-edad → Filtra clientes ≥ 18 años

* GET /clientes/con-cuenta-superior-a/{cantidad} → Clientes con cuentas superiores a una cantidad

### Cuentas

* POST /cuentas → Crea una cuenta para cliente existente o nuevo

* PUT /cuentas/{idCuenta} → Actualiza el saldo de una cuenta

* GET /cuentas/por-cliente/{dni} → Devuelve todas las cuentas de un cliente

## Ejemplos de peticiones (Recomiendo usar Swagger mostrado anteriormente)

### Ajustar saldo de una cuenta
PUT /cuentas/2
Content-Type: application/json

{
  "nuevoSaldo": 15999
}

### Buscar cliente por DNI
GET /clientes/11111111A


## BBDD

Se carga automaticamente con 5 clientes y sus respectivas cuentas desde data.sql al iniciar la app.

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

                                                                  



