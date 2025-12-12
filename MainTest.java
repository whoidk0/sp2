package org.example;

import org.junit.Test;
import org.junit.Assert;

public class MainTest {

    @Test
    public void testAdd_PositiveNumbers() {
        // Arrange
        int a = 5;
        int b = 3;
        int expected = 15;

        // Act
        int actual = Main.add(a, b);

        // Assert
        Assert.assertEquals("Умножение 5 на 3 должно давать 15", expected, actual);
    }

    @Test
    public void testAdd_WithZero() {
        // Arrange
        int a = 5;
        int b = 0;
        int expected = 0;

        // Act
        int actual = Main.add(a, b);

        // Assert
        Assert.assertEquals("Умножение на 0 должно давать 0", expected, actual);
    }

    @Test
    public void testAdd_OneAsMultiplier() {
        // Arrange
        int a = 7;
        int b = 1;
        int expected = 7;

        // Act
        int actual = Main.add(a, b);

        // Assert
        Assert.assertEquals("Умножение на 1 должно давать исходное число", expected, actual);
    }

    @Test
    public void testArray_PositiveNumbers() {
        // Arrange
        int a = 4;
        int b = 3;
        int expected = 12;

        // Act
        int actual = Main.array(a, b);

        // Assert
        Assert.assertEquals("Метод array должен правильно умножать числа", expected, actual);
    }

    @Test
    public void testArray_WithZero() {
        // Arrange
        int a = 10;
        int b = 0;
        int expected = 0;

        // Act
        int actual = Main.array(a, b);

        // Assert
        Assert.assertEquals("Метод array с нулевым множителем должен возвращать 0", expected, actual);
    }

    @Test
    public void testDegree_PositiveNumbers() {
        // Arrange
        int a = 6;
        int b = 2;
        int expected = 12;

        // Act
        int actual = Main.degree(a, b);

        // Assert
        Assert.assertEquals("Метод degree должен правильно умножать числа", expected, actual);
    }

    @Test
    public void testDegree_WithOne() {
        // Arrange
        int a = 8;
        int b = 1;
        int expected = 8;

        // Act
        int actual = Main.degree(a, b);

        // Assert
        Assert.assertEquals("Метод degree с множителем 1 должен возвращать исходное число", expected, actual);
    }

    @Test
    public void testAllMethodsConsistency() {
        // Arrange
        int a = 3;
        int b = 4;
        int expected = 12;

        // Act
        int result1 = Main.add(a, b);
        int result2 = Main.array(a, b);
        int result3 = Main.degree(a, b);

        // Assert
        Assert.assertEquals("Все методы должны давать одинаковый результат", expected, result1);
        Assert.assertEquals("Все методы должны давать одинаковый результат", expected, result2);
        Assert.assertEquals("Все методы должны давать одинаковый результат", expected, result3);
    }

    @Test
    public void testEdgeCase_LargeNumbers() {
        // Arrange
        int a = 1000;
        int b = 1000;
        int expected = 1000000;

        // Act
        int result1 = Main.add(a, b);
        int result2 = Main.array(a, b);
        int result3 = Main.degree(a, b);

        // Assert
        Assert.assertEquals("Метод add должен работать с большими числами", expected, result1);
        Assert.assertEquals("Метод array должен работать с большими числами", expected, result2);
        Assert.assertEquals("Метод degree должен работать с большими числами", expected, result3);
    }
}