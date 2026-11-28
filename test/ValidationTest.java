import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import zenpoint.validation.Validation;

public class ValidationTest {
    
    public ValidationTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

     // email
    @Test
    public void testValidEmail() {
        assertTrue("abcd@gmail.com".matches(Validation.EMAIL.Validate()));
    }
    @Test
    public void testInvalidEmail_noAt() {
        assertFalse("tesitnggmail.com".matches(Validation.EMAIL.Validate()));
    }
    @Test
    public void testBlankEmail() {
        assertFalse("".matches(Validation.EMAIL.Validate()));
    }
    // mobile number
    @Test
    public void testValidMobile() {
        assertTrue("0771234567".matches(Validation.MOBILE.Validate()));
    }
    @Test
    public void testInvalidMobile_wrongPrefix() {
        assertFalse("0881234567".matches(Validation.MOBILE.Validate()));
    }
    @Test
    public void testInvalidMobile_tooShort() {
        assertFalse("077123".matches(Validation.MOBILE.Validate()));
    }
    // prices
    @Test
    public void testValidPrice() {
        assertTrue("1500".matches(Validation.PRICE.Validate()));
    }
    @Test
    public void testValidPrice_withDecimal() {
        assertTrue("1500.00".matches(Validation.PRICE.Validate()));
    }
    @Test
    public void testInvalidPrice_letters() {
        assertFalse("abc".matches(Validation.PRICE.Validate()));
    }
    // quantity
    @Test
    public void testValidQuantity() {
        assertTrue("10".matches(Validation.QUANTITY.Validate()));
    }
    @Test
    public void testInvalidQuantity_zero() {
        assertFalse("0".matches(Validation.QUANTITY.Validate()));
    }
    @Test
    public void testInvalidQuantity_negative() {
        assertFalse("-5".matches(Validation.QUANTITY.Validate()));
    }
    // passswords
    @Test
    public void testValidPassword() {
        assertTrue("Pass2021@".matches(Validation.PASSWORD.Validate()));
    }
    @Test
    public void testInvalidPassword_noSpecialChar() {
        assertFalse("Password1".matches(Validation.PASSWORD.Validate()));
    }
    @Test
    public void testInvalidPassword_allLowercase() {
        assertFalse("password".matches(Validation.PASSWORD.Validate()));
    }
    @Test
    public void testInvalidPassword_tooShort() {
        assertFalse("Pass21@".matches(Validation.PASSWORD.Validate()));
    }
}
