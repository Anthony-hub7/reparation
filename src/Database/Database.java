package Database;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public interface Database {
    public PreparedStatement prepare(String query) throws SQLException;
   public boolean execute(PreparedStatement stmt) throws SQLException;
    public ResultSet query(String query) throws SQLException;
    public int lastId(String table, String pk) throws SQLException ;
    public void startTransaction() throws SQLException ;
    public void commit() throws SQLException;
    public void rollback() throws SQLException;
}
