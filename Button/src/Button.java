public class Button {
    private String[] switchState = {"OFF","OFF-AUTO","ON-AUTO","ON"};
    private int element;

    public String defaultState() {
        return switchState[element];
    }

    public void changeState() {
        element = (element + 1) % switchState.length;
    }


}