package Repo;

import model.Answers;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AnswerRepository {
    private Connection conn;

    public AnswerRepository(Connection conn) {
        this.conn = conn;
    }

    public List<Answers> getAllAnswers() throws SQLException {
        List<Answers> list = new ArrayList<>();
        String sql = "SELECT * FROM answers";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            list.add(new Answers(
                    rs.getInt("answer_id"),
                    rs.getInt("question_id"),
                    rs.getString("body"),
                    rs.getInt("votes")
            ));
        }

        rs.close();
        stmt.close();
        return list;
    }

    public List<Answers> getAnswersByQuestionId(int questionId) throws SQLException {
        List<Answers> list = new ArrayList<>();
        String sql = "SELECT * FROM answers WHERE question_id = " + questionId;
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            list.add(new Answers(
                    rs.getInt("answer_id"),
                    rs.getInt("question_id"),
                    rs.getString("body"),
                    rs.getInt("votes")
            ));
        }

        rs.close();
        stmt.close();
        return list;
    }
}
