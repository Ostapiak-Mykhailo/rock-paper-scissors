package game;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ComputerPlayerTest {
    ComputerPlayer cp = new ComputerPlayer();

    @Test
    void shouldReturnNumberInExpectedRange() {
        int computerNumber = cp.getMoveFromComputer();

        assertThat(computerNumber).isBetween(1, 3);
    }
}
