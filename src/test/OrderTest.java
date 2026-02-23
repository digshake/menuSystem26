package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import main.MenuItem;
import main.Order;

public class OrderTest {

    private Order testOrder;
    private MenuItem cheeseburger;
    private MenuItem fries;
    
    @Before
    public void setup() {
        testOrder = new Order();
        cheeseburger = new MenuItem("cheeseburger", 7.50);
        fries = new MenuItem("fries", 3.00);
    }
    
    @Test
    public void testGetNumberOfItems() {
        //1. Create object(s) to be tested
        //2. Call the method being tested
        int items = testOrder.getNumberOfItems();
        //3. Verify the results
        assertEquals(0, items);
    }

    @Test
    public void testGetNumberOfItemsNonEmptyOrder() {
        testOrder.addItem(cheeseburger);

        int items = testOrder.getNumberOfItems();

        assertEquals(1, items);
    }

    @Test
    public void testGetSubtotalEmptyOrder() {

        double subtotal = testOrder.computeSubtotal();

        assertEquals(0, subtotal, 0.000000005);
    }

    @Test
    public void testGetSubtotalNonEmptyOrder() {
        testOrder.addItem(cheeseburger);
        testOrder.addItem(fries);

        double subtotal = testOrder.computeSubtotal();

        assertEquals(10.50, subtotal, 0.000000005);
    }
}
