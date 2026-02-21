import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {

    @Test
    void testFizzBuzzReturnsNumber() {
        // Arrange
        int numero = 1;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("1", resultado);
    }

    @Test
    void testFizzBuzzMultiplo3() {
        // Arrange
        int numero = 3;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("Fizz", resultado);
    }

    @Test
    void testFizzBuzzMultiplo3con6() {
        // Arrange
        int numero = 6;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("Fizz", resultado);
    }

    @Test
    void testFizzBuzzMultiplo3con9() {
        // Arrange
        int numero = 9;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("Fizz", resultado);
    }

    @Test
    void testFizzBuzzMultiplo5() {
        // Arrange
        int numero = 5;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("Buzz", resultado);
    }

    @Test
    void testFizzBuzzMultiplo5con10() {
        // Arrange
        int numero = 10;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("Buzz", resultado);
    }

    @Test
    void testFizzBuzzMultiplo5con20() {
        // Arrange
        int numero = 20;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("Buzz", resultado);
    }

    @Test
    void testFizzBuzzMultiplo3y5() {
        // Arrange
        int numero = 15;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("FizzBuzz", resultado);
    }

    @Test
    void testFizzBuzzMultiplo3y5con30() {
        // Arrange
        int numero = 30;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("FizzBuzz", resultado);
    }

    @Test
    void testFizzBuzzMultiplo3y5con45() {
        // Arrange
        int numero = 45;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("FizzBuzz", resultado);
    }

    @Test
    void testFizzBuzzRetorna2() {
        // Arrange
        int numero = 2;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("2", resultado);
    }

    @Test
    void testFizzBuzzRetorna7() {
        // Arrange
        int numero = 7;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("7", resultado);
    }

    @Test
    void testFizzBuzzNegativoMultiplo3() {
        // Arrange
        int numero = -3;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("Fizz", resultado);
    }

    @Test
    void testFizzBuzzNegativoMultiplo5() {
        // Arrange
        int numero = -5;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("Buzz", resultado);
    }

    @Test
    void testFizzBuzzNegativoMultiplo3y5() {
        // Arrange
        int numero = -15;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("FizzBuzz", resultado);
    }

    @Test
    void testFizzBuzzNegativoNormal() {
        // Arrange
        int numero = -1;
        // Act
        String resultado = FizzBuzz.fizzbuzz(numero);
        // Assert
        assertEquals("-1", resultado);
    }
}