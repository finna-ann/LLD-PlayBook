package Creational.Factory.Assignment.que3;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

interface DatabaseConnection{
    void connect();
}

class MySQLConnection implements DatabaseConnection{
    public void connect(){
        System.out.println("Connected to MySQL");
    }
}

class MongoConnection implements DatabaseConnection{
    public void connect(){
        System.out.println("Connected to Mongo");
    }
}

class PostgreSQLConnection implements DatabaseConnection{
    public void connect(){
        System.out.println("Connected to PostgreSQL");
    }
}

class DatabaseConnectionFactory {
    public static final Map<String, Supplier<DatabaseConnection>> registry = Map.of(
            "MySQL", MySQLConnection::new,
            "PostgreSQL", PostgreSQLConnection::new,
            "Mongo", MongoConnection::new
    );
    public static DatabaseConnection getInstance(String databaseName){
        Supplier<DatabaseConnection> supplier = registry.get(databaseName);

        if(supplier == null){
            throw new IllegalArgumentException("Unknown database " + databaseName);
        }
        return supplier.get();
    }
}

public class DatabaseSystem {
    public static void main(String[] args) {
        DatabaseConnection mysql = DatabaseConnectionFactory.getInstance("MySQL");
        mysql.connect();
    }
}