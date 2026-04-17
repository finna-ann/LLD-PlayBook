package Creational.Factory.que9;

interface Connection {
    void connect();
    void disconnect();
}

interface QueryBuilder {
    String build(String sql);
}

interface TransactionManager {
    void begin();
    void commit();
    void rollback();
}

interface DBFactory {
    Connection createConnection();
    QueryBuilder createQueryBuilder();
    TransactionManager createTransactionManager();
}

class PostgreSQLConnection implements Connection {
    public void connect(){
        System.out.println("Connecting to PostgreSQL");
    }
    public void disconnect(){
        System.out.println("Disconnecting from PostgreSQL");
    }
}

class PostgreSQLQueryBuilder implements QueryBuilder {
    public String build(String sql) {
        System.out.println("Building query");
        return sql;
    }
}

class PostgreSQLTransactionManager implements TransactionManager {
    public void begin(){
        System.out.println("Begin Transaction");
    }
    public void commit(){
        System.out.println("Commit Transaction");
    }
    public void rollback(){
        System.out.println("Rollback Transaction");
    }
}

class SQLiteConnection implements Connection {
    public void connect(){
        System.out.println("Connecting to SQLite");
    }
    public void disconnect(){
        System.out.println("Disconnecting from SQLite");
    }
}
class SQLiteQueryBuilder implements QueryBuilder {
    public String build(String sql) {
        System.out.println("Building query");
        return sql;
    }
}

class SQLiteTransactionManager implements TransactionManager {
    public void begin(){
        System.out.println("Begin Transaction");
    }
    public void commit(){
        System.out.println("Commit Transaction");
    }
    public void rollback(){
        System.out.println("Rollback Transaction");
    }
}

class PostgreSQLDBFactory implements DBFactory {
    public Connection createConnection(){
        return new PostgreSQLConnection();
    }
    public QueryBuilder createQueryBuilder(){
        return new PostgreSQLQueryBuilder();
    }
    public TransactionManager createTransactionManager(){
        return new PostgreSQLTransactionManager();
    }
}

class SQLiteDBFactory implements DBFactory {
    public Connection createConnection(){
        return new SQLiteConnection();
    }
    public QueryBuilder createQueryBuilder(){
        return new SQLiteQueryBuilder();
    }
    public TransactionManager createTransactionManager(){
        return new SQLiteTransactionManager();
    }
}

class DIContainer{
    public static DBFactory resolve(String type){
        return switch (type.toLowerCase()) {
            case "postgresql" -> new PostgreSQLDBFactory();
            case "sqlite" -> new SQLiteDBFactory();
            default -> throw new RuntimeException("Unknown DB type: " + type);
        };
    }
}

public class DBManagerSystem {
}
