package GameElement;

import javafx.scene.paint.Color;
import org.junit.jupiter.api.*;

import java.util.ArrayList;

import static java.lang.Double.NaN;
import static org.junit.jupiter.api.Assertions.*;

public class TestGrid {

    @AfterEach
    public void tearDown() {
        Grid.reset();
    }

    @Nested
    @DisplayName("Gestion des instances, Singleton")
    class SingletonTests {

        @Test
        public void test1_init_and_instance() {
            Grid.init(10, 20, 5);
            Grid grid = Grid.getInstance();
            assertNotNull(grid);
            assertEquals(10, grid.getHeight());
            assertEquals(20, grid.getWidth());
            assertEquals(5, grid.getCellSize());
        }

        @Test
        public void test2_unicity_test(){
            Grid.init(10, 20, 5);
            Grid grid1 = Grid.getInstance();
            Grid grid2 = Grid.getInstance();
            assertSame(grid1, grid2);
        }

        @Test
        public void test3_getInstance_without_init() {
            assertThrows(IllegalStateException.class, Grid::getInstance);
        }

        @Test
        public void test4_init_already_init() {
            Grid.init(10, 20, 5);
            assertThrows(IllegalStateException.class, () -> Grid.init(10, 20, 5));
        }

        @Test
        public void test5_heigh_equal_zero() {
            assertThrows(IllegalArgumentException.class, () -> Grid.init(0, 20, 5));
        }

        @Test
        public void test6_heigh_below_zero() {
            assertThrows(IllegalArgumentException.class, () -> Grid.init(-10, 20, 5));
        }

        @Test
        public void test7_width_equal_zero() {
            assertThrows(IllegalArgumentException.class, () -> Grid.init(10, 0, 5));
        }

        @Test
        public void test8_width_below_zero() {
            assertThrows(IllegalArgumentException.class, () -> Grid.init(10, -20, 5));
        }

        @Test
        public void test9_cellSize_equal_zero() {
            assertThrows(IllegalArgumentException.class, () -> Grid.init(10, 20, 0));
        }

        @Test
        public void test10_cellSize_below_zero() {
            assertThrows(IllegalArgumentException.class, () -> Grid.init(10, 20, -5));
        }

        @Test
        public void test11_cellSize_NaN() {
            assertThrows(IllegalArgumentException.class, () -> Grid.init(10, 20, NaN));
        }

        @Test
        public void test12_cellSize_positive_infinity() {
            assertThrows(IllegalArgumentException.class, () -> Grid.init(10, 20, Double.POSITIVE_INFINITY));
        }

        @Test
        public void test13_cellSize_negative_infinity() {
            assertThrows(IllegalArgumentException.class, () -> Grid.init(10, 20, Double.NEGATIVE_INFINITY));
        }

        @Test
        public void test14_reset() {
            Grid.init(10, 20, 5);
            Grid.reset();
            assertThrows(IllegalStateException.class, Grid::getInstance);
        }

        @Test
        public void test15_init_after_reset() {
            Grid.init(10, 20, 5);
            Grid.reset();
            Grid.init(20, 40, 10);
            Grid grid = Grid.getInstance();

            assertEquals(20, grid.getHeight());
            assertEquals(40, grid.getWidth());
            assertEquals(10, grid.getCellSize());
        }
    }

    @Nested
    @DisplayName("Manipulation des éléments")
    class ElementTests {

        private final int x1 = 2;
        private final int y1 = 4;
        private final int x2 = 5;
        private final int y2 = 6;

        private Grid grid;

        private final Element elt1 = new ElementTest(5, Color.BLACK);
        private final Element elt2 = new ElementTest(3, Color.RED);


        @BeforeEach
        public void setUp() {
            Grid.init(10, 20, 5);
            this.grid = Grid.getInstance();
        }

        @AfterEach
        public void tearDown() {
            Grid.reset();
        }

        @Test
        public void test_1_add_and_get() {
            grid.addElement(x1, y1, elt1);
            assertEquals(elt1, grid.getElementsList(x1, y1).getFirst());
        }

        @Test
        public void test_2_add_and_get_many() {
            grid.addElement(x1, y1, elt1);
            grid.addElement(x1, y1, elt2);
            ArrayList<Element> list = grid.getElementsList(x1, y1);

            assertTrue(list.contains(elt1));
            assertTrue(list.contains(elt2));
        }

        @Test
        public void test_3_add_width_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.addElement(-1, y1, elt1));
        }

        @Test
        public void test_4_add_height_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.addElement(x1, -1, elt1));
        }

        @Test
        public void test_5_add_width_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.addElement(grid.getWidth(), y1, elt1));
        }

        @Test
        public void test_6_add_height_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.addElement(x1, grid.getHeight(), elt1));
        }

        @Test
        public void test_7_add_null() {
            assertThrows(NullElementException.class, () -> grid.addElement(x1, y1, null));
        }

        @Test
        void test_8_add_already_on_grid() {
            grid.addElement(x1, y1, elt1);
            assertThrows(ElementAlreadyOnGridException.class, () -> grid.addElement(x2, y2, elt1));
        }

        @Test
        public void test_9_get_empty() {
            assertTrue(grid.getElementsList(x1, y1).isEmpty());
        }

        @Test
        public void test_10_get_sort_by_height() {
            grid.addElement(x2, y2, elt2);
            grid.addElement(x1, y1, elt1);

            assertEquals(elt2, grid.getElementsList(x2, y2).getFirst());
            assertEquals(elt1, grid.getElementsList(x1, y1).getLast());
        }

        @Test
        public void test_11_get_width_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.getElementsList(-1, y1));
        }

        @Test
        public void test_12_get_height_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.getElementsList(x1, -1));
        }

        @Test
        public void test_13_get_width_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.getElementsList(grid.getWidth(), y1));
        }

        @Test
        public void test_14_get_height_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.getElementsList(x1, grid.getHeight()));
        }

        @Test
        public void test_15_remove() {
            grid.addElement(x1, y1, elt1);
            grid.removeElement(x1, y1, elt1);
            assertTrue(grid.getElementsList(x1, y1).isEmpty());
        }

        @Test
        public void test_16_remove_with_two_element() {
            grid.addElement(x1, y1, elt1);
            grid.addElement(x1, y1, elt2);

            grid.removeElement(x1, y1, elt1);

            ArrayList<Element> list = grid.getElementsList(x1, y1);

            assertFalse(list.contains(elt1));
            assertTrue(list.contains(elt2));
        }

        @Test
        public void test_17_remove_width_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.getElementsList(-1, y1));

        }

        @Test
        public void test_18_remove_height_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.getElementsList(x1, -1));

        }

        @Test
        public void test_19_remove_width_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.getElementsList(x1, grid.getHeight()));
        }

        @Test
        public void test_20_remove_height_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.getElementsList(x1, grid.getHeight()));
        }

        @Test
        public void test_21_remove_element_not_here() {
            grid.addElement(x1, y1, elt1);
            assertThrows(ElementNotAtException.class, () -> grid.removeElement(x2, y2, elt1));
        }

        @Test
        public void test_22_remove_no_element() {
            assertThrows(ElementNotAtException.class, () -> grid.removeElement(x1, y1, elt1));
        }

        @Test
        public void test_23_move() {
            grid.addElement(x1, y1, elt1);
            grid.moveElement(x1, y1, x2, y2, elt1);

            assertTrue(grid.getElementsList(x1, y1).isEmpty());
            assertEquals(elt1, grid.getElementsList(x2, y2).getFirst());
        }

        @Test
        public void test_24_move_same_place() {
            grid.addElement(x1, y1, elt1);
            grid.moveElement(x1, y1, x1, y1, elt1);

            assertEquals(elt1, grid.getElementsList(x1, y1).getFirst());
        }

        @Test
        public void test_25_move_from_width_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.moveElement(-1, y1, x2, y2, elt1));
        }

        @Test
        public void test_26_move_from_height_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.moveElement(x1, -1, x2, y2, elt1));
        }

        @Test
        public void test_27_move_from_width_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.moveElement(grid.getWidth(), y1, x2, y2, elt1));
        }

        @Test
        public void test_28_move_from_height_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.moveElement(x1, grid.getHeight(), x2, y2, elt1));
        }

        @Test
        public void test_29_move_element_not_here() {
            grid.addElement(x1, y1, elt1);
            assertThrows(ElementNotAtException.class, () -> grid.moveElement(x2, y2, x1, y1, elt1));
        }

        @Test
        public void test_30_move_to_width_below_zero() {
            grid.addElement(x1, y1, elt1);
            assertThrows(OutOfGridException.class, () -> grid.moveElement(x1, y1, -1, y2, elt1));
        }

        @Test
        public void test_31_move_to_height_below_zero() {
            grid.addElement(x1, y1, elt1);
            assertThrows(OutOfGridException.class, () -> grid.moveElement(x1, y1, x2, -1, elt1));
        }

        @Test
        public void test_32_move_to_width_above_grid_limit() {
            grid.addElement(x1, y1, elt1);
            assertThrows(OutOfGridException.class, () -> grid.moveElement(x1, y1, grid.getWidth(), y2, elt1));
        }

        @Test
        public void test_33_move_to_height_above_grid_limit() {
            grid.addElement(x1, y1, elt1);
            assertThrows(OutOfGridException.class, () -> grid.moveElement(x1, y1, x2, grid.getHeight(), elt1));
        }
    }

    @Nested
    @DisplayName("Gestion des couleurs et images de fonds")
    class BackgroundTests {

        private final int x1 = 2;
        private final int y1 = 4;
        private final int x2 = 5;
        private final int y2 = 6;

        private Grid grid;

        @BeforeEach
        public void setUp() {
            Grid.init(10, 20, 5);
            this.grid = Grid.getInstance();
        }

        @AfterEach
        public void tearDown() {
            Grid.reset();
        }

        @Test
        public void test_1_setColor() {
            grid.setColorBackground(x1, y1, Color.GREEN);
            assertEquals(Color.GREEN, grid.getBackgroundColor(x1, y1));
        }

        @Test
        public void test_2_setColor_width_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.setColorBackground(-1, y1, Color.GREEN));
        }

        @Test
        public void test_3_setColor_height_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.setColorBackground(x1, -1, Color.GREEN));
        }

        @Test
        public void test_4_setColor_width_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.setColorBackground(grid.getWidth(), y1, Color.GREEN));
        }

        @Test
        public void test_5_setColor_height_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.setColorBackground(x1, grid.getHeight(), Color.GREEN));
        }

        @Test
        public void test_6_getColor_width_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.getBackgroundColor(-1, y1));
        }

        @Test
        public void test_7_getColor_height_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.getBackgroundColor(x1, -1));
        }

        @Test
        public void test_8_getColor_width_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.getBackgroundColor(grid.getWidth(), y1));
        }

        @Test
        public void test_9_getColor_height_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.getBackgroundColor(x1, grid.getHeight()));
        }

        @Test
        public void test_10_fillColor() {
            grid.fillColorBackground(x1, y1, x2, y2, Color.GREEN);
            for(int i = x1; i <= x2; i++) {
                for(int j = y1; j <= y2; j++) {
                    assertEquals(Color.GREEN, grid.getBackgroundColor(i, j));
                }
            }
        }

        @Test
        public void test_11_fillColor_x1_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.fillColorBackground(-1, y1, x2, y2, Color.GREEN));
        }

        @Test
        public void test_12_fillColor_y1_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.fillColorBackground(x1, -1, x2, y2, Color.GREEN));
        }

        @Test
        public void test_13_fillColor_x1_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.fillColorBackground(grid.getWidth(), y1, x2, y2, Color.GREEN));
        }

        @Test
        public void test_14_fillColor_y1_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.fillColorBackground(x1, grid.getHeight(), x2, y2, Color.GREEN));
        }

        @Test
        public void test_15_fillColor_x2_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.fillColorBackground(x1, y1, -1, y2, Color.GREEN));
        }

        @Test
        public void test_16_fillColor_y2_below_zero() {
            assertThrows(OutOfGridException.class, () -> grid.fillColorBackground(x1, y1, x2, -1, Color.GREEN));
        }

        @Test
        public void test_17_fillColor_x2_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.fillColorBackground(x1, y1, grid.getWidth(), y2, Color.GREEN));
        }

        @Test
        public void test_18_fillColor_y2_above_grid_limit() {
            assertThrows(OutOfGridException.class, () -> grid.fillColorBackground(x1, y1, x2, grid.getHeight(), Color.GREEN));
        }

        @Test
        public void test_19_fillColor_x1_greater_than_x2() {
            assertThrows(IllegalArgumentException.class, () -> grid.fillColorBackground(x2, y1, x1, y2, Color.GREEN));
        }

        @Test
        public void test_20_fillColor_y1_greater_than_y2() {
            assertThrows(IllegalArgumentException.class, () -> grid.fillColorBackground(x1, y2, x2, y1, Color.GREEN));
        }
    }
}