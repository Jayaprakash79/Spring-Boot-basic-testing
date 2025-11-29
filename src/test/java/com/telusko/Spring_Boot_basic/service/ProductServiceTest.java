package com.telusko.Spring_Boot_basic.service;

import com.telusko.Spring_Boot_basic.model.Product;
import com.telusko.Spring_Boot_basic.repository.ProductRespository;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    ProductRespository productRespository;

    @InjectMocks
    ProductService productService;

    static Product product = null;

    @BeforeAll
    public static void init(){
        System.out.println("beforeAll");
        product = new Product();
        product.setProdId(1);
        product.setProdName("Iqoo");
        product.setProdPrice(36000);

    }

    @BeforeEach
    public void initBeforeEachTest(){
        System.out.println("beforeEachTest");
    }
    @Test
    public void addProductShouldAddProductSuccessfully(){
        System.out.println("my first unit test");
        //here we are mocking productRespository save method.
        //we can also have static import for Mockito so that we need not to use Mockito. everytime. we can directly
        //call the method
//        Mockito.when(productRespository.save(product)).thenReturn(product);
        when(productRespository.save(product)).thenReturn(product);

        Product savedProduct = productService.addProduct(product);
        //assertion means we are testing something
        assertEquals(product.getProdId(), savedProduct.getProdId());
        //we can also check for name and price
        //here we are checking our saved product should not be null
        assertNotNull(savedProduct);
        //if we have static import for Assertions then we need not to use Assertions. everytime. we can directly
        //call the method
        Assertions.assertTrue(product.getProdId() == 1);
    }

    @Test
    public void addProductShouldThrowExceptionForInvalidName(){

        product.setProdName("");
       //on the execution of productService.addProduct(product); we are checking if it is throwing run time exception
        //or not
        RuntimeException runtimeException = assertThrows(RuntimeException.class, () -> {
            productService.addProduct(product);
        });

        //we are checking if the message we are thowing is same or not
        assertEquals("Invalid name of product", runtimeException.getMessage());

        //here we are verifying if productRespository.save(product) is called 0 times
        verify(productRespository, times(0)).save(product);

        //if the product object is not available then we can use any() method from mockito
        //for any object of Product class, check if productRespository.save(product) is called or not
        verify(productRespository, times(0)).save(any(Product.class));

        //we can also use never() instead of times to check if it is called 0 times or not
        verify(productRespository, never()).save(any(Product.class));
    }

    @Test
    public void deleteProductShouldDeleteProductSuccessfully(){
        doNothing().when(productRespository).deleteById(1);
        productService.deleteProductById(1);
        //here we are verifying if productRespository.deleteById() is called once or not
        verify(productRespository, times(1)).deleteById(1);
    }
    @Test
    void validateProductNameTest() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        //we are getting this by java relections
        Method validateProductName = ProductService.class.getDeclaredMethod("validateProductName", String.class);
        validateProductName.setAccessible(true);
        Boolean iqoo = (Boolean) validateProductName.invoke(productService, "iqoo");
        assertTrue(iqoo);
    }
    @Test
    void validateProductNameTestIfNameIsInvalid() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        //we are getting this by java relections
        Method validateProductName = ProductService.class.getDeclaredMethod("validateProductName", String.class);
        validateProductName.setAccessible(true);
        Boolean iqoo = (Boolean) validateProductName.invoke(productService, "");
        assertFalse(iqoo);
    }
    @AfterAll
    public static void Destroy(){
        System.out.println("AfterAll");
    }
    @AfterEach
    public void cleanup(){
        System.out.println("AfterEach");
    }
}