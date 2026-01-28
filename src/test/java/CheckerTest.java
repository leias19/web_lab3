//import org.junit.Test;
//import static org.junit.Assert.assertTrue;
//import static org.junit.Assert.assertFalse;
//import util.AreaChecker;
//
//public class CheckerTest {
//
//    @Test
//    public void testHitInArea() {
//        assertTrue(AreaChecker.checkInside(-0.5, 0.5, 1.0));
//        assertTrue(AreaChecker.checkInside(-1, 1, 2.0));
//        assertFalse(AreaChecker.checkInside(-1.5, 1.5, 1.0));
//    }
//
//    @Test
//    public void testHitInRectangle() {
//        assertTrue(AreaChecker.checkInside(-0.4, -0.5, 1.0));
//        assertTrue(AreaChecker.checkInside(-1.0, -1.0, 2.0));
//
//        assertFalse(AreaChecker.checkInside(-1.1, -0.5, 1.0));
//        assertFalse(AreaChecker.checkInside(-0.1, -1.1, 1.0));
//    }
//
//    @Test
//    public void testHitInSector() {
//        assertTrue(AreaChecker.checkInside(0.1, 0.1, 1.0));
//        assertTrue(AreaChecker.checkInside(0.25, 0.25, 1.0));
//
//        assertFalse(AreaChecker.checkInside(0.6, 0.6, 1.0));
//        assertFalse(AreaChecker.checkInside(1.0, 1.0, 1.0));
//    }
//
//    @Test
//    public void testHitInTriangle() {
//        assertFalse(AreaChecker.checkInside(0.1, -0.1, 1.0));
//        assertFalse(AreaChecker.checkInside(1.0, -1.0, 2.0));
//    }
//}