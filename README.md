# Taller mecánico – Acceso a Datos

Aplicación Java que carga los clientes de un taller desde `clientes.json`, genera la agenda de un día, los importa a MySQL con JDBC y consulta y corrige las citas con Hibernate.

## Tecnologías

Java 27, Maven, Hibernate 7, MySQL (Docker), Lombok y Jackson.

## Base de datos (Docker)

La base de datos `taller_clientes` se crea en Docker con el esquema del Anexo A.

Se crea el contenedor `mysql-taller` (MySQL 8.4, puerto **3308**, usuario `root`, contraseña `pwd`) con las tablas `cliente` y `cita` vacías.

En IntelliJ: panel **Database → + → Data Source → MySQL**, host `localhost`, puerto `3308`, usuario `root`, contraseña `pwd`, base de datos `taller_clientes`.

Para volver a empezar con la base de datos vacía: `docker compose down -v` y `docker compose up -d`.

## Estructura

```
src/main/java/cesur/dam/g1
├── Main.java                 prueba H1–H9 en orden
├── SessionFactoryProvider.java
├── models                    Cliente, Cita (entidades) y ClienteJson, CitaJson (records)
├── repository                Repository, ClienteRepository, CitaRepository
└── service                   FicherosService, JdbcService, HibernateService
src/main/resources/hibernate.cfg.xml
clientes.json
```

## Historias de usuario

| Servicio | Historia |
|---|---|
| FicherosService | H1 leerClientes, H2 generarAgenda |
| JdbcService | H3 importarClientes, H4 registrarCita, H5 facturacionPorCliente |
| HibernateService | H6 guardarClienteConCitas, H7 buscarFichaCompleta, H8 moverCita, H9 citasCaras |

## Ejecución

Con la base de datos vacía, ejecutar `Main`. La H2 genera los ficheros `agenda_2025-03-05.txt` y `agenda_2025-01-01.txt` en la raíz del proyecto.

## Uso de IA

Se ha usado IA como apoyo. Las instrucciones dadas están en `AGENTS.md` y el diseño y las correcciones en `planning.md`.
