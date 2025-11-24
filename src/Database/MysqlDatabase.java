package Database;
import java.sql.*;

public class MysqlDatabase implements Database{

    private Connection con;

    public MysqlDatabase(){
        try {
            con =DriverManager.getConnection("jdbc:mysql://localhost:3306/reparation", "root","");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la connection: " + e.getMessage());
        }
    }   
    public int lastId(String table, String pk) throws SQLException {
        String sql = "SELECT MAX(" + pk + ") AS id FROM " + table;
        ResultSet rs = this.prepare(sql).executeQuery();
            if(rs.next()) return rs.getInt("id");
        return 0;
}

  public void startTransaction() throws SQLException {
        con.setAutoCommit(false);
    }

    public void commit() throws SQLException {
        con.commit();
        con.setAutoCommit(true);
    }

    public void rollback() throws SQLException {
        con.rollback();
        con.setAutoCommit(true);
    }

    public PreparedStatement prepare(String query) throws SQLException {
        return con.prepareStatement(query);
    }

    public boolean execute(PreparedStatement stmt) throws SQLException {
        return stmt.executeUpdate() > 0;
    }

    public ResultSet query(String query) throws SQLException{
        Statement stmt = con.createStatement();
        return stmt.executeQuery(query); 
    }

    public void close(){
         try {
            if (con != null && !con.isClosed()) con.close();
        } catch (SQLException e) {
            System.out.println("Erreur fermeture : " + e.getMessage());
        }
    }
    }


    
