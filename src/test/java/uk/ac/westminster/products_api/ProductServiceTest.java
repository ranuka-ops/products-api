package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    ProductRepository productRepository;

    @InjectMocks
    ProductService productService;

    private final Product ebook =
            new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);
    private final Product monitor =
            new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");

    @Test
    void shouldReturnAllProducts() {
        when(productRepository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = productService.getAllProducts();

        assertEquals(2, result.size());
        assertEquals("E-book", result.getFirst().getName());
    }

    @Test
    void shouldReturnProductById() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(ebook));

        Product result = productService.getProductById(1L);

        assertEquals("E-book", result.getName());
        assertEquals(9.99, result.getPrice(), 0.001);
    }

    @Test
    void shouldFindProductsByName() {
        when(productRepository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = productService.findByName("E-book");

        assertEquals(1, result.size());
        assertEquals("E-book", result.getFirst().getName());
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                () -> productService.getProductById(99L));
    }

    @Test
    void shouldSaveNewProduct() {
        Product notes = new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);
        when(productRepository.save(notes)).thenReturn(notes);

        Product result = productService.addProduct(notes);

        verify(productRepository).save(notes);
        assertEquals("Course notes", result.getName());
    }

    @Test
    void shouldDeleteProductWhenFound() {
        when(productRepository.findById(1L)).thenReturn(Optional.of(ebook));

        productService.deleteProduct(1L);

        verify(productRepository).delete(1L);
    }

    @Test
    void shouldNotDeleteWhenProductMissing() {
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                () -> productService.deleteProduct(99L));

        verify(productRepository, never()).delete(any());
    }
}