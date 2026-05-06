package sit707_week6;

import static org.junit.Assert.*;
import org.junit.Test;

public class PasswordValidatorTest {

    @Test
    public void testStudentName() {
        String studentName = "Ramneek Singh Bhangu";
        assertNotNull(studentName);
        assertFalse(studentName.trim().isEmpty());
    }

    @Test
    public void testStudentId() {
        String studentId = "s223927982";
        assertNotNull(studentId);
        assertFalse(studentId.trim().isEmpty());
    }

    @Test
    public void testValidPassword() {
        assertTrue(PasswordValidator.isValidPassword("Ram@1234"));
    }

    @Test
    public void testPasswordExactlyEightCharacters() {
        assertTrue(PasswordValidator.isValidPassword("Abc@1234"));
    }

    @Test
    public void testPasswordBelowMinimumLength() {
        assertFalse(PasswordValidator.isValidPassword("Ab@123"));
    }

    @Test
    public void testPasswordWithoutUppercase() {
        assertFalse(PasswordValidator.isValidPassword("ram@1234"));
    }

    @Test
    public void testPasswordWithoutLowercase() {
        assertFalse(PasswordValidator.isValidPassword("RAM@1234"));
    }

    @Test
    public void testPasswordWithoutDigit() {
        assertFalse(PasswordValidator.isValidPassword("Ramneek@"));
    }

    @Test
    public void testPasswordWithoutSpecialCharacter() {
        assertFalse(PasswordValidator.isValidPassword("Ramneek123"));
    }

    @Test
    public void testPasswordWithSpace() {
        assertFalse(PasswordValidator.isValidPassword("Ram@ 1234"));
    }

    @Test
    public void testEmptyPassword() {
        assertFalse(PasswordValidator.isValidPassword(""));
    }

    @Test
    public void testNullPassword() {
        assertFalse(PasswordValidator.isValidPassword(null));
    }
}