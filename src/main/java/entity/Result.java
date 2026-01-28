package entity;

import lombok.Data;
import javax.persistence.*;
//import org.eclipse.persistence.*;

@Data
@Entity
@Table(name = "result")
public class Result {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private double x;

    @Column(nullable = false)
    private double y;

    @Column(nullable = false)
    private double r;

    @Column(nullable = false)
    private boolean inArea;

    public Result() {
    }

    public Result(double x, double y, double r, boolean in) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.inArea = in;
    }

}