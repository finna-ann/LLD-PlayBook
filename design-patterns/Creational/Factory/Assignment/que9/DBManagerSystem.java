package Creational.Factory.Assignment.que9;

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

class Application{
    public final DBFactory factory;
    public Application(DBFactory Factory){
        this.factory = Factory;
    }

    public void run(String query){
        Connection conn = factory.createConnection();
        QueryBuilder queryBuilder = factory.createQueryBuilder();
        TransactionManager transactionManager = factory.createTransactionManager();
        conn.connect();
        transactionManager.begin();
        try {
            queryBuilder.build(query);
            System.out.println("Executing: " + query);
            transactionManager.commit();
            System.out.println("Transaction committed successfully.");
        } catch (Exception e) {
            System.out.println("Transaction failed: " + e.getMessage());
            transactionManager.rollback();
            System.out.println("Transaction rolled back.");
        } finally {
            conn.disconnect();
        }
    }
}

public class DBManagerSystem {
    public static void main(String[] args) {
        String dbtype = System.getProperty("DATABASE_TYPE","sqlite");
        DBFactory factory = DIContainer.resolve(dbtype);
        Application app = new Application(factory);
    }
}
