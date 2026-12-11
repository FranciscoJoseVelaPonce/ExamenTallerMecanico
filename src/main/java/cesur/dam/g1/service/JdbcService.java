package cesur.dam.g1.service;

import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;

public class JdbcService {

    private final DataSource ds;

    public JdbcService() {
        MysqlDataSource mysql = new MysqlDataSource();
        mysql.setURL("jdbc:mysql://localhost:3308/taller_clientes");
        mysql.setUser("root");
        mysql.setPassword("pwd");
        this.ds = mysql;
    }
}