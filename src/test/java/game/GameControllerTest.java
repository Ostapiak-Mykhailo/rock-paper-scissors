package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GameControllerTest {

    @Mock
    private ComputerPlayer cp;
    @Mock
    private ConsoleReader reader;
    @InjectMocks
    private GameController controller;

    @BeforeEach
    void setUp() throws IOException {
        when(reader.getUserName()).thenReturn("user");
        when(reader.getPositiveNumberOfGames()).thenReturn(1);
    }

    @Test
    void shouldBeEqualNumberOfGamesAndRounds() throws IOException {
        setUp();
        when(reader.getValidMoveFromPlayer()).thenReturn(2);
        when(cp.getMoveFromComputer()).thenReturn(2);

        controller.runApp();

        verify(reader, times(1)).suggestMove();
    }

    @Test
    void shouldIncreasePlayerScoreWhenPlayerWins() throws IOException {
        setUp();
        when(reader.getValidMoveFromPlayer()).thenReturn(1);
        when(cp.getMoveFromComputer()).thenReturn(2);

        controller.runApp();

        assertThat(controller.getPlayerScore()).isEqualTo(1);
    }

    @Test
    void shouldIncreaseComputerScoreWhenComputerWins() throws IOException {
        setUp();
        when(reader.getValidMoveFromPlayer()).thenReturn(1);
        when(cp.getMoveFromComputer()).thenReturn(3);

        controller.runApp();

        assertThat(controller.getComputerScore()).isEqualTo(1);
    }

    @Test
    void shouldNotChangeScoreWhenDraw() throws IOException {
        setUp();
        when(reader.getValidMoveFromPlayer()).thenReturn(1);
        when(cp.getMoveFromComputer()).thenReturn(1);

        controller.runApp();

        assertThat(controller.getPlayerScore()).isEqualTo(0);
        assertThat(controller.getComputerScore()).isEqualTo(0);
    }

    @Test
    void shouldThrowExceptionWhenMoreThanThreePassed() throws IOException {
        setUp();
        when(reader.getValidMoveFromPlayer()).thenReturn(5);
        assertThatThrownBy(() -> {
            controller.runApp();
        }).isInstanceOf(IllegalStateException.class).hasMessage("Unexpected move value");
    }
}
