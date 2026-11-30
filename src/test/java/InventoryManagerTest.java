import java.util.List;
import com.productinventory.model.Product;
import com.productinventory.repository.ProductRepository;
import com.productinventory.service.InventoryManager;
import com.productinventory.exception.DuplicateProductException;

import java.math.BigDecimal;
import java.sql.SQLException;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class InventoryManagerTest
{
	private ProductRepository repository;
    private InventoryManager manager;
    private Product product;

    @BeforeEach
    public void setUp()
    {
		repository = mock(ProductRepository.class);
		manager = new InventoryManager(repository);
		product = new Product(1, "iPhone", "Electronics", new BigDecimal("999.00"));
	}
	@Test
	public void addProductSuccessfully() throws SQLException
	{
		manager.addProduct(product);
		verify(repository).saveProduct(product);
	}
	@Test
	public void addProductRejectsDuplicate() throws SQLException {
	    doThrow(new DuplicateProductException("Product already exists"))
	        .when(repository).saveProduct(product);

	    assertThrows(DuplicateProductException.class, () -> {
	        manager.addProduct(product);
	    });
	}
	@Test
	public void addProductRejectsNull() throws SQLException
	{
		assertThrows(IllegalArgumentException.class, ()-> manager.addProduct(null));
		verifyNoInteractions(repository);   
	}

	@Test
	public void getProductReturnsProductForKnownId() throws SQLException
	{
		when(repository.getProductById(1)).thenReturn(product);

		assertSame(product,manager.getProduct(1).get());
	}

	@Test
	public void getProductReturnsEmptyForUnknownId() throws SQLException
	{
		assertTrue(manager.getProduct(999).isEmpty());
		verify(repository).getProductById(999);
	}

	@Test
	public void removeProductSuccessfully() throws SQLException
	{
		when(repository.deleteProduct(1)).thenReturn(true);
		manager.removeProduct(1);
		verify(repository).deleteProduct(1);
	}
	@Test
	public void removeProductThrowsExceptionForUnknownId() throws SQLException
	{
		when(repository.deleteProduct(999)).thenReturn(false);
	    assertThrows(IllegalArgumentException.class, ()-> manager.removeProduct(999));
	}
	@Test
	public void getProductCountReturnsRepositoryCount() throws SQLException
	{
		when(repository.getProductCount()).thenReturn(3);

		assertEquals(3, manager.getProductCount());
	}
	@Test
	public void updateProductPriceUpdatesPrice() throws SQLException
	{
		when(repository.updateProductPrice(1, new BigDecimal("899.00")))
		    .thenReturn(true);

		manager.updateProductPrice(1, new BigDecimal("899.00"));

		verify(repository).updateProductPrice(1, new BigDecimal("899.00"));
	}
	@Test
	public void updateProductPriceThrowsForUnknownId() throws SQLException {
		BigDecimal newPrice = new BigDecimal("899.00");
		when(repository.updateProductPrice(999, newPrice)).thenReturn(false);

		assertThrows(IllegalArgumentException.class,
				() -> manager.updateProductPrice(999, newPrice));
	}
	@Test
	public void getProductsByCategoryReturnsMatchingProducts() throws SQLException
	{
		when(repository.getProductsByCategory("Electronics")).thenReturn(List.of(product));
		assertEquals(List.of(product), manager.getProductsByCategory("Electronics"));
		verify(repository).getProductsByCategory("Electronics");

	}
	@Test
	public void getProductsByNameReturnsRepositoryResult() throws SQLException
	{
		when(repository.getProductsByName("iPhone")).thenReturn(List.of(product));
		assertEquals(List.of(product), manager.getProductsByName("iPhone"));
		verify(repository).getProductsByName("iPhone");
	}
	@Test
	public void getProductsByNameRejectsBlankKeyword() throws SQLException
	{
		assertThrows(IllegalArgumentException.class, ()-> manager.getProductsByName(" "));
		verifyNoInteractions(repository);
	}

}