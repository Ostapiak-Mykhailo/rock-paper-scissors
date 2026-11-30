package game;

public class ComputerPlayer {

    public int getMoveFromComputer(){
        return (int) (Math.random() * 3) + 1;
    }
}
