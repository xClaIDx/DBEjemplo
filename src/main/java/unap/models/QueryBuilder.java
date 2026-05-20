
package unap.models;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QueryBuilder 
{
    private DAO dao;
    private String table;
    private List<Condition> conditions = new ArrayList<>();
    private String orderBy;
    private boolean ascending = true;

    protected class Condition 
    {
        String column, operator, logic;
        Object value;

        Condition(String c, String o, Object v, String l) 
        {
            column = c; operator = o; value = v; logic = l;
        }
    }

    public QueryBuilder(DAO dao, String table) 
    {
        this.dao = dao;
        this.table = table;
    }

    public QueryBuilder Where(String col, Object val) 
    {
        conditions.add(new Condition(col, "=", val, "WHERE"));
        return this;
    }

    public QueryBuilder Where(String col, String op, Object val) 
    {
        conditions.add(new Condition(col, op, val, "WHERE"));
        return this;
    }

    public QueryBuilder And(String col, Object val) 
    {
        conditions.add(new Condition(col, "=", val, "AND"));
        return this;
    }

    public QueryBuilder And(String col, String op, Object val) 
    {
        conditions.add(new Condition(col, op, val, "AND"));
        return this;
    }

    public QueryBuilder Or(String col, Object val) 
    {
        conditions.add(new Condition(col, "=", val, "OR"));
        return this;
    }

    public QueryBuilder Or(String col, String op, Object val) 
    {
        conditions.add(new Condition(col, op, val, "OR"));
        return this;
    }

    public QueryBuilder OrderBy(String col) 
    {
        this.orderBy = col;
        this.ascending = true;
        return this;
    }

    public QueryBuilder OrderByDesc(String col) 
    {
        this.orderBy = col;
        this.ascending = false;
        return this;
    }

    public String Fetch() 
    {
        StringBuilder sb = new StringBuilder();
        String sqlTable = dao.sanitizeName(table);
        if (sqlTable == null) return "Error: Invalid Table Name";

        StringBuilder sql = new StringBuilder("SELECT * FROM " + sqlTable);
        List<Object> params = new ArrayList<>();

        if (!conditions.isEmpty()) 
        {
            sql.append(" WHERE ");
            for (int i = 0; i < conditions.size(); i++) 
            {
                Condition c = conditions.get(i);
                if (i > 0) sql.append(" ").append(c.logic).append(" ");
                
                if (c.column.matches("^[a-zA-Z0-9_]+$")) 
                {
                    sql.append(c.column).append(" ").append(c.operator).append(" ?");
                    Object v = c.value;
                    if ("LIKE".equalsIgnoreCase(c.operator)) v = "%" + v + "%";
                    params.add(v);
                }
            }
        }

        if (orderBy != null && orderBy.matches("^[a-zA-Z0-9_]+$")) 
        {
            sql.append(" ORDER BY ").append(orderBy).append(ascending ? " ASC" : " DESC");
        }

        try (Connection con = dao.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) 
        {
            for (int i = 0; i < params.size(); i++) 
            {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) 
            {
                ResultSetMetaData md = rs.getMetaData();
                int cols = md.getColumnCount();
                while (rs.next()) 
                {
                    for (int i = 1; i <= cols; i++) 
                    {
                        sb.append(md.getColumnLabel(i)).append(": ").append(rs.getObject(i)).append(" | ");
                    }
                    sb.append("\n");
                }
            }
        } 
        catch (Exception e) 
        {
            return "SQL Error: " + e.getMessage();
        }

        return sb.length() == 0 ? "No results" : sb.toString();
    }
}