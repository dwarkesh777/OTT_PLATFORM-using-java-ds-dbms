package Java_topic;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;

public abstract class Main {
    protected abstract void initSchema(Connection con) throws SQLException;
    protected abstract void runMenuLoop(Connection con, HashMap<Long, user> hm,HashMap<Long, Admin> hmu,OTT_PLATFORM ott) throws SQLException, InterruptedException;
}
