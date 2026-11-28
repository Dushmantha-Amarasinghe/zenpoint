import org.junit.Test;
import static org.junit.Assert.*;
import zenpoint.password.PasswordHash;

public class PasswordHashTest {

    @Test
    public void hashIsNotThePlainPassword() {
        String hash = PasswordHash.hash("Pass#123");
        assertNotEquals("Pass#123", hash);
        assertTrue(PasswordHash.isHashed(hash));
        assertTrue(hash.length() <= 255);
    }

    @Test
    public void correctPasswordMatches() {
        assertTrue(PasswordHash.matches("Pass#123", PasswordHash.hash("Pass#123")));
    }

    @Test
    public void wrongPasswordDoesNotMatch() {
        assertFalse(PasswordHash.matches("Pass#124", PasswordHash.hash("Pass#123")));
        assertFalse(PasswordHash.matches("", PasswordHash.hash("Pass#123")));
    }

    @Test
    public void twoHashesOfTheSamePasswordDiffer() {
        assertNotEquals(PasswordHash.hash("Pass#123"), PasswordHash.hash("Pass#123"));
    }

    @Test
    public void oldPlainTextValueStillMatchesOnce() {
        assertFalse(PasswordHash.isHashed("Pass#123"));
        assertTrue(PasswordHash.matches("Pass#123", "Pass#123"));
        assertFalse(PasswordHash.matches("other", "Pass#123"));
    }

    @Test
    public void aHashIsNotAcceptedAsThePassword() {
        String hash = PasswordHash.hash("Pass#123");
        assertFalse(PasswordHash.matches(hash, hash));
    }

    @Test
    public void brokenStoredValuesAreRefused() {
        assertFalse(PasswordHash.matches("x", "pbkdf2$abc"));
        assertFalse(PasswordHash.matches("x", "pbkdf2$1$!!$!!"));
        assertFalse(PasswordHash.matches("x", null));
    }
}
