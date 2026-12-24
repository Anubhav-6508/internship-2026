package com.zen;

import java.util.List;
import org.eclipse.persistence.internal.jpa.EntityManagerImpl;
import org.eclipse.persistence.expressions.ExpressionBuilder;
import org.eclipse.persistence.queries.ReadAllQuery;
import org.eclipse.persistence.sessions.DatabaseSession;
import org.eclipse.persistence.sessions.UnitOfWork;

import com.zen.conn.EclipseLinkUtil;
import com.zen.pojo.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        DatabaseSession session = EclipseLinkUtil.openSession();
        try {
            Long firstId = insert(session, new Student(2007l,"Ravi", 75));
            Long secondId = insert(session, new Student(2008l,"Sita", 88));
 
            findById(session, firstId);
            updateMarks(session, firstId, 95);
            findAll(session);
            delete(session, secondId);
            findAll(session);
        } finally {
            session.logout();
        }
    }
 
    private static Long insert(DatabaseSession session, Student student) {
        System.out.println("\n--- INSERT ---");
        UnitOfWork uow = session.acquireUnitOfWork();
        try {
            // always change the returned working copy
            Student copy = (Student) uow.registerObject(student);
            uow.commit();
            System.out.println("Saved: " + copy);
            return copy.getId();
        } finally {
            if (uow.isActive()) {
                uow.release();   // something failed: discard changes
            }
        }
    }
 
    private static void findById(DatabaseSession session, Long id) {
        System.out.println("\n--- FIND ---");
        // clear the cache so that students can see the SELECT
        session.getIdentityMapAccessor().initializeAllIdentityMaps();
        ExpressionBuilder student = new ExpressionBuilder();
        Student found = (Student) session.readObject(
                Student.class, student.get("id").equal(id));
        System.out.println("Found: " + found);
    }
 
    private static void updateMarks(DatabaseSession session, Long id, int marks) {
        System.out.println("\n--- UPDATE ---");
        UnitOfWork uow = session.acquireUnitOfWork();
        try {
            ExpressionBuilder eb = new ExpressionBuilder();
            Student student = (Student) uow.readObject(
                    Student.class, eb.get("id").equal(id));
            if (student != null) {
                student.setMarks(marks);   // no update() call needed
            }
            uow.commit();                  // UPDATE runs here
            System.out.println("Updated: " + student);
        } finally {
            if (uow.isActive()) {
                uow.release();
            }
        }
    }
 
    private static void findAll(DatabaseSession session) {
        System.out.println("\n--- FIND ALL ---");
        ReadAllQuery query = new ReadAllQuery(Student.class);
        query.addAscendingOrdering("id");
        List<?> students = (List<?>) session.executeQuery(query);
        students.forEach(System.out::println);
    }
 
    private static void delete(DatabaseSession session, Long id) {
        System.out.println("\n--- DELETE ---");
        UnitOfWork uow = session.acquireUnitOfWork();
        try {
            ExpressionBuilder eb = new ExpressionBuilder();
            Student student = (Student) uow.readObject(
                    Student.class, eb.get("id").equal(id));
            if (student != null) {
                uow.deleteObject(student);
            }
            uow.commit();                  // DELETE runs here
            System.out.println("Deleted id: " + id);
        } finally {
            if (uow.isActive()) {
                uow.release();
            }
        }
    }
}
