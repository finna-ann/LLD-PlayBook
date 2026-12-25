package Creational.Builder.Assignment.que3;

import java.util.ArrayList;
import java.util.List;

class SQLQueryBuilder {
    private String select;
    private String from;
    private final List<String> where = new ArrayList<>();
    private String orderBy;
    private int limit;

    public SQLQueryBuilder select(String... cols) { this.select = String.join(",",cols); return this;}
    public SQLQueryBuilder from(String table) { this.from = table; return this;}
    public SQLQueryBuilder where(String conditions) {
        this.where.add(conditions);
        return this;
    }
    public SQLQueryBuilder orderBy(String order) { this.orderBy = order; return this;}
    public SQLQueryBuilder limit(int limit) { this.limit = limit; return this;}

    public String build() {
        if(select == null) throw new IllegalArgumentException("SELECT is required");
        if(from == null) throw new IllegalArgumentException("FROM is required");

        StringBuilder query = new StringBuilder();
        query.append("SELECT ").append(select).append(" FROM ").append(from);
        if(!where.isEmpty()) query.append(" WHERE ").append(String.join(" AND ", where));
        if(orderBy != null) query.append(" ORDER BY ").append(orderBy);
        if(limit > 0) query.append(" LIMIT ").append(limit);

        return query.toString();
    }

}

public class QueryBuilderSystem {
    public static void main(String[] args) {
        SQLQueryBuilder builder = new SQLQueryBuilder();
        System.out.println(
                builder.select("name","age")
                .from("employees")
                .where("age > 35")
                .where("income > 50000")
                .orderBy("age")
                .limit(5)
                .build()
        );

    }
}
