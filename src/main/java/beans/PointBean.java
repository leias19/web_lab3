package beans;

import entity.Result;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Data;
import lombok.Setter;
import mBeans.AttemptStats;
import mBeans.ClickInterval;
import util.AreaChecker;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

@Named("pointBean")
@ApplicationScoped
@Data
public class PointBean implements Serializable {
    private double x = 0.0;
    @Setter
    private double y = 0.0;
    @Setter
    private double r = 2.0;

    private HashMap<Double, Boolean> checkboxesR = new HashMap<>();

    private static final List<Double> Y_VALUES = List.of(-3.0, -2.0, -1.0, 0.0, 1.0, 2.0, 3.0, 4.0, 5.0); // Возможные значения Y
    private static final List<Double> R_VALUES = List.of(1.0, 1.5, 2.0, 2.5, 3.0); // Возможные значения R


    @Inject
    private ResultBean resultBean;
    @Inject
    private AttemptStats attemptStats;
    @Inject
    private ClickInterval clickInterval;


    public List<Double> getRValues() {
        return R_VALUES;
    }

    public PointBean() {
        R_VALUES.forEach(k -> checkboxesR.put(k, false));
        checkboxesR.put(2.0, true);
    }

    public void onCheckboxChange(double newR) {
        checkboxesR.replaceAll((key, value) -> false);
        checkboxesR.put(newR, true);

    }


    public void checkPoint() {
        try {
            if (x < -5 || x > 3) {
                throw new IllegalArgumentException("X должен быть в диапазоне от -5 до 3.");
            }
            if (y < -3 || y > 5) {
                throw new IllegalArgumentException("Y должен быть в диапазоне от -3 до 5.");
            }
            if (r < 1 || r > 3) {
                throw new IllegalArgumentException("R должен быть в диапазоне от 1 до 3.");
            }

            boolean inArea = AreaChecker.checkInside(x, y, r);
            attemptStats.updateAttempt(inArea);
            clickInterval.registerClick();

            Result result = new Result(x, y, r, inArea);
            resultBean.addResult(result);
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка в checkPoint: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Ошибка в методе checkPoint", e);
        }
    }
}
