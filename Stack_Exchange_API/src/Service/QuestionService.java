package Service;

import model.Question;
import Repo.QuestionRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class QuestionService {
    private QuestionRepository repository;

    public QuestionService(QuestionRepository repository) {
        this.repository = repository;
    }

    public List<Question> getAllQuestions() throws SQLException {
        return repository.getAllQuestions();
    }

    public List<Question> getQuestionsByTag(String tag) throws SQLException {
        return repository.getAllQuestions().stream()
                .filter(q -> q.getTags().contains(tag))
                .collect(Collectors.toList());
    }

    public List<Question> getTopVotedQuestions(int minVotes) throws SQLException {
        return repository.getAllQuestions().stream()
                .filter(q -> q.getVotes() >= minVotes)
                .sorted((q1, q2) -> q2.getVotes() - q1.getVotes())
                .collect(Collectors.toList());
    }
}