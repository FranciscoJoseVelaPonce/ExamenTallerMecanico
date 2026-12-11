# Planning – Taller mecánico

## Estructura (según mi hoja de diseño)

- **Main**: prueba las historias H1–H9 en orden, con la base de datos vacía.
- **service**
  - `FicherosService` (FicherosClientes en la hoja): H1 `leerClientes`, H2 `generarAgenda`.
  - `JdbcService` (ServicioJdbc): H3 `importarClientes`, H4 `registrarCita`, H5 `facturacionPorCliente`. Conexión propia con `MysqlDataSource`.
  - `HibernateService` (ServicioHibernate): H6 `guardarClienteConCitas`, H7 `buscarFichaCompleta`, H8 `moverCita`, H9 `citasCaras`. Conexión con `hibernate.cfg.xml`.
- **models**: entidades `Cliente` y `Cita` (relación bidireccional 1:N) y records `ClienteJson` y `CitaJson` para el JSON.
- **SessionFactoryProvider**: singleton con la SessionFactory.
- **repository**: `Repository` (interfaz), `ClienteRepository`, `CitaRepository`. Solo los usa HibernateService.
- **resources**: `hibernate.cfg.xml`.
- **Otros**: `pom.xml`, `AGENTS.md`, `planning.md`, `README.md`, `clientes.json`.

## Correcciones sobre la hoja en papel

- Los nombres de las clases de servicio se ajustan al enunciado: FicherosClientes → `FicherosService`, ServicioJdbc → `JdbcService`, ServicioHibernate → `HibernateService`.
- En `leerClientes` puse los campos nombre, apellidos y fechaNacimiento. Los campos reales del JSON son nombre, tipo, fechaAlta, personaContacto, telefonoContacto y citas.
- En `importarCliente` y `registrarCliente`: el método se llama `importarClientes` (como la historia H3) y no hace falta un registrarCliente aparte.
- El importe mínimo de `citasCaras` no puede ser `int`: es `BigDecimal` porque en la base de datos es `DECIMAL(8,2)` (con `validate` daría error).
- Faltaban en la hoja las entidades `Cliente` y `Cita`, los records del JSON, `SessionFactoryProvider` y el paquete `repository`.
- La nota del enunciado habla de `talleres_cliente`, pero el Anexo A crea `taller_clientes`; se usa `taller_clientes`.

## Decisiones

- H1: el JSON se lee como array de records (`ClienteJson[].class`) y se pasa a lista.
- H2: la agenda se genera con los datos del JSON en memoria (es el servicio de ficheros) y se escribe con `Files.write` en `agenda_<fecha>.txt`.
- H3: importa cada cliente nuevo con sus citas (el id del cliente se saca con `getGeneratedKeys`, como en el DAO del profesor).
- H4: inserta la cita y actualiza `ultima_cita` en la misma transacción; si el cliente no existe, rollback y devuelve false.
- H8: devuelve true si mueve la cita y false si no existe la cita o el cliente (con rollback).
- La base de datos se crea en Docker (MySQL 8.4 en el puerto 3308 para no chocar con otros contenedores), fuera del proyecto, y se ve desde el panel Database de IntelliJ.

## Commits

1. Estructura inicial del proyecto Maven y .gitignore
2. H1 leerClientes
3. H2 generarAgenda
4. Configuracion de la conexion JDBC
5. H3 importarClientes
6. H4 registrarCita
7. H5 facturacionPorCliente
8. Configuracion de hibernate y entidades Cliente y Cita
9. Repositorios de Cliente y Cita
10. H6 guardarClienteConCitas
11. H7 buscarFichaCompleta
12. H8 moverCita
13. H9 citasCaras
14. README
15. AGENTS.md y planning.md
