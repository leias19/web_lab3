package beans;

import db.ResultDAO;
import entity.Result;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Data;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

@Named("resultBean")
@ApplicationScoped
@Data
public class ResultBean implements Serializable {
    private LinkedList<Result> results = new LinkedList<>();

    @Inject
    private ResultDAO resultDAO;

    public void init() {
        loadData();
    }

    public void addResult(Result result) {
        if (result == null ) {
            throw new IllegalArgumentException("Результат не может содержать null значения");
        }

        try {
            results.addFirst(result);
            resultDAO.save(result);
        } catch (Exception e) {
            System.err.println("Ошибка при добавлении результата: " + e.getMessage());
            throw new RuntimeException("Ошибка при сохранении результата", e);
        }
    }

    public void loadData() {
        List<Result> resultsList = resultDAO.loadAllResults();

        results = new LinkedList<>();
        for (int i = resultsList.size() - 1; i >= 0; i--) {
            results.add(resultsList.get(i));
        }
    }
}