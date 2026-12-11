# AGENTS.md

Instrucciones para la IA que ayuda en este proyecto.

- Proyecto Maven con Java 27, Hibernate 7, MySQL, Lombok y Jackson.
- Tres servicios independientes: `FicherosService`, `JdbcService` y `HibernateService`, cada uno con su propia conexión.
- Cada método se llama como su historia de usuario (H1 `leerClientes` … H9 `citasCaras`).
- JDBC: `MysqlDataSource` como en el `DataSourceFactory` del profesor, `PreparedStatement`, try-with-resources y transacción (`setAutoCommit(false)`, `commit`, `rollback`) solo en H4.
- Hibernate: `SessionFactoryProvider` singleton, repositorios con la interfaz `Repository` (findById, findAll, save, delete) y transacciones en el servicio con `getCurrentSession()`.
- La relación Cliente–Cita es bidireccional 1:N: `@ManyToOne` en Cita (lado propietario) y `@OneToMany(mappedBy)` en Cliente, con `añadirCita`/`eliminarCita`.
- Los importes son `BigDecimal` (DECIMAL(8,2)) y las fechas `LocalDate`.
