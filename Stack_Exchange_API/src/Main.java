import Repo.QuestionRepository;
import Service.QuestionService;
import model.Question;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/stackexchange", // your DB name
                    "root",
                    "Sharmitha@123"
            );

            QuestionRepository repo = new QuestionRepository(conn);
            QuestionService service = new QuestionService(repo);

            System.out.println("==== Questions with Java Tag ====");
            List<Question> javaQuestions = service.getQuestionsByTag("Java");
            for (Question q : javaQuestions) {
                q.print();
            }

            System.out.println("==== Questions with Votes >= 10 ====");
            List<Question> topQuestions = service.getTopVotedQuestions(10);
            for (Question q : topQuestions) {
                q.print();
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}