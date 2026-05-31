package com.blue.math;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MyBigNumberTest {
    @Test
    public void shouldAddSmallNumbers() {
        assertEquals("1357", MyBigNumber.sum("1234", "123"));
    }

    @Test
    public void shouldHandleCarry() {
        assertEquals("1000", MyBigNumber.sum("999", "1"));
    }

    @Test
    public void shouldHandleDifferentLengths() {
        assertEquals("3333", MyBigNumber.sum("3330", "3"));
    }

    @Test
    public void shouldHandleVeryLargeNumbers() {
        assertEquals("34710983485751909675403742", MyBigNumber.sum("13847190471933345", "34710983471904719203470397"));
    }

    @Test
    public void shouldHandleZero() {
        assertEquals("0", MyBigNumber.sum("0", "0"));
    }
}