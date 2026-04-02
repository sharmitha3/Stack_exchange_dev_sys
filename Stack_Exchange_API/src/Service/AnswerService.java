package Service;

import Repo.AnswerRepository;
import model.Answers;

import java.sql.SQLException;
import java.util.List;

public class AnswerService {
    private AnswerRepository repository;

    public AnswerService(AnswerRepository repository) {
        this.repository = repository;
    }

    // Fetch all answers
    public List<Answers> getAllAnswers() throws SQLException {
        return repository.getAllAnswers();
    }

    // Fetch answers for a specific question
    public List<Answers> getAnswersByQuestionId(int questionId) throws SQLException {
        return repository.getAnswersByQuestionId(questionId);
    }

    // Fetch top voted answers
    public List<Answers> getTopVotedAnswers(int minVotes) throws SQLException {
        return repository.getAllAnswers().stream()
                .filter(a -> a.getVotes() >= minVotes)
                .sorted((a1, a2) -> a2.getVotes() - a1.getVotes())
                .toList();
    }
}