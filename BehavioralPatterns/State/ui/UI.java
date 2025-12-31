package BehavioralPatterns.State.ui;

public class UI {
    public Button lockButton = new Button();
    public Button playButton = new Button();
    public Button nextButton = new Button();
    public Button prevButton = new Button();

    public static class Button {
        private Runnable onClick;

        public void onClick(Runnable action) {
            onClick = action;
        }

        public void click() {
            if (onClick != null) {
                onClick.run();
            }
        }
    }
}
