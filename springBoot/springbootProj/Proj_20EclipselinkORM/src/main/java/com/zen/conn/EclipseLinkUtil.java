package com.zen.conn;

import org.eclipse.persistence.descriptors.RelationalDescriptor;
import org.eclipse.persistence.logging.SessionLog;
import org.eclipse.persistence.sessions.DatabaseLogin;
import org.eclipse.persistence.sessions.DatabaseSession;
import org.eclipse.persistence.sessions.Project;

import com.zen.pojo.Student;

public class EclipseLinkUtil {
	 
    // 1. Database connection details (like hibernate.cfg.xml)
    private static DatabaseLogin createLogin() {
        DatabaseLogin login = new DatabaseLogin();
        login.setDriverClassName("oracle.jdbc.OracleDriver");
        login.setConnectionString("jdbc:oracle:thin:@localhost:1521/XE");
        login.setUserName("system");
        login.setPassword("system");
        return login;
    }
 
    // 2. Mapping: class <-> table (like a .hbm.xml file, written in Java)
    private static RelationalDescriptor studentDescriptor() {
        RelationalDescriptor descriptor = new RelationalDescriptor();
        descriptor.setJavaClass(Student.class);
        descriptor.setTableName("STUDENT");
        descriptor.addPrimaryKeyFieldName("STUDENT.ID");
        descriptor.addDirectMapping("id", "ID");
        descriptor.addDirectMapping("name", "NAME");
        descriptor.addDirectMapping("marks", "MARKS");
        return descriptor;
    }
 
    // 3. Create the session and connect
    public static DatabaseSession openSession() {
        Project project = new Project(createLogin());
        project.addDescriptor(studentDescriptor());
        DatabaseSession session = project.createDatabaseSession();
        session.login();
        return session;
    }
}


//session.setLogLevel(SessionLog.FINE);            // show SQL
//session.getSessionLog().setShouldDisplayData(true); // show values