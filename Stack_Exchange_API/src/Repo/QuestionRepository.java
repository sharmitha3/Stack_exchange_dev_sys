package Repo;

import model.Question;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionRepository {
    private Connection conn;

    public QuestionRepository(Connection conn) {
        this.conn = conn;
    }

    public List<Question> getAllQuestions() throws SQLException {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT * FROM questions";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            list.add(new Question(
                    rs.getInt("question_id"),
                    rs.getString("title"),
                    rs.getString("body"),
                    rs.getString("tags"),
                    rs.getInt("votes"),
                    rs.getInt("views")
            ));
        }

        rs.close();
        stmt.close();
        return list;
    }
}