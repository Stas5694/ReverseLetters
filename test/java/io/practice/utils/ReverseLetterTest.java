package io.practice.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ReverseLetterTest {
    private ReverseLetter revers = new ReverseLetter();

    @Test
    public void revers_keepsNonLettersInPlace() {
        String result = revers.revers("J@va the be$t!123");
        Assertions.assertEquals("t@eb eht av$J!123", result);
    }
    @Test
    public void revers_returnsEmptyForEmptyInput() {
        String result = revers.revers("");
        Assertions.assertEquals("", result);
    }
    @Test
    public void revers_oneLetterString() {
        String result = revers.revers("a");
        Assertions.assertEquals("a", result);
    }
    @Test
    public void revers_reversesOnlyLetters() {
        String result = revers.revers("123 !@#");
        Assertions.assertEquals("123 !@#", result);
    }
    @Test
    public void revers_standardStringRever() {
        String result = revers.revers("abcd");
        Assertions.assertEquals("dcba", result);
    }
    @Test
    public void revers_notLetterCenter() {
        String result = revers.revers("ab#cd");
        Assertions.assertEquals("dc#ba", result);
    }
    @Test
    public void revers_caseСheck() {
        String result = revers.revers("Ja");
        Assertions.assertEquals("aJ", result);
    }
    @Test
    public void revers_null() {
        String result = revers.revers(null);
        Assertions.assertEquals(null, result);
    }


}
