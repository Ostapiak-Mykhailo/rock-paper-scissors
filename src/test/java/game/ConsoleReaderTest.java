package game;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;

public class ConsoleReaderTest {

    @Test
    void shouldReturnPositiveNumberWhenPositiveNumberPassed() throws IOException {

        System.setIn(new ByteArrayInputStream("-1\n0\n3\n".getBytes()));

        ConsoleReader reader = new ConsoleReader();
        int numberOfGames = reader.getPositiveNumberOfGames();

        assertThat(numberOfGames).isEqualTo(3);
    }

    @Test
    void getPositiveNumberOfGamesShouldNotFailWhenLettersPassed() throws IOException {
        System.setIn(new ByteArrayInputStream("abc\n1\n".getBytes()));

        ConsoleReader reader = new ConsoleReader();
        int result = reader.getPositiveNumberOfGames();

        assertThat(result).isEqualTo(1);
    }

    @Test
    void shouldReturnEnteredUserName() throws IOException {
        System.setIn(new ByteArrayInputStream("User\n".getBytes()));

        ConsoleReader reader = new ConsoleReader();
        String userName = reader.getUserName();

        assertThat(userName).isEqualTo("User");
    }

    @Test
    void getValidMoveFromPlayerShouldReturnPassedNumberWithinExpectedRange() throws IOException {
        System.setIn(new ByteArrayInputStream("-16\n20\n1\n".getBytes()));

        ConsoleReader reader = new ConsoleReader();
        int playerMove = reader.getValidMoveFromPlayer();

        assertThat(playerMove).isEqualTo(1);
    }

    @Test
    void getValidMoveFromPlayerShouldNotFailWhenLettersPassed() throws IOException {
        System.setIn(new ByteArrayInputStream("abc\n1\n".getBytes()));

        ConsoleReader reader = new ConsoleReader();
        int result = reader.getValidMoveFromPlayer();

        assertThat(result).isEqualTo(1);
    }
}
