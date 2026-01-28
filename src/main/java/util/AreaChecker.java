package util;

public class AreaChecker {
    public static boolean checkInside(double x, double y, double r) {
        if (x <= 0 && y >= 0) {
            return x * x + y * y <= r * r;
        }
        if (x >= 0 && y >= 0) {
            return y <= r && x <= r && (x+y)<=r;
        }
        if (x <= 0 && y <= 0) {
            return x >= -r / 2 && y >= -r;
        }
        return false;
    }

}