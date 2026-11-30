import com.productinventory.model.Product;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class ProductTest{

	@Test
	public void getPriceReturnsCorrectPrice()
	{
		Product product = new Product(1, "iPhone", "Electronics", new BigDecimal("999.00"));
		BigDecimal price = product.getPrice();
		assertEquals(new BigDecimal("999.00"), price);
	}
	@Test
	public void constructorRejectsNegativePrice()
	{
		assertThrows(IllegalArgumentException.class, ()->
		{
			Product test = new Product(2,"Macbook", "Electronics", new BigDecimal("-1"));
		});
	}
	@Test
	public void constructorRejectsZeroPrice()
	{
		assertThrows(IllegalArgumentException.class, ()->
		{
			Product test = new Product(3,"Macbook", "Electronics",BigDecimal.ZERO);
		});
	}
	@Test
	public void constructorRejectsNullPrice()
	{
	    assertThrows(IllegalArgumentException.class, () ->
	    {
	        Product test = new Product(4, "Mouse", "Electronics", null);
	    });
	}
}