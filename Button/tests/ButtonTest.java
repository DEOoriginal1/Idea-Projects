import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ButtonTest {

    Button button;

    @BeforeEach
    public void setUp(){
        button = new Button();
    }

    @Test
    public void testThatTheDefaultStateIsOff(){

        assertEquals("OFF", button.defaultState());
    }

    @Test
    public void testThatYouCanChangeTheStateOfTheSwitch(){
        button.changeState();
        button.changeState();

        assertEquals("ON-AUTO", button.defaultState());

    }

    @Test
    public void testThatYouCanSwitchStateForwardAndBackward(){
        button.changeState();
        button.changeState();
        button.changeState();
        button.changeState();
        button.changeState();

        assertEquals("OFF-AUTO", button.defaultState());
    }
}