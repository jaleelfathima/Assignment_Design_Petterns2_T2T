public class RemoteControl {
    private Command[] onCommands;
    private Command[] offCommands;
    private Command lastCommand = new NoCommand();

    public RemoteControl(int slots) {
        onCommands = new Command[slots];
        offCommands = new Command[slots];
        Command no = new NoCommand();
        for (int i = 0; i < slots; i++) {
            onCommands[i] = no;
            offCommands[i] = no;
        }
    }

    public void setCommand(int slot, Command on, Command off) {
        onCommands[slot] = on;
        offCommands[slot] = off;
    }

    public void pressOn(int slot) {
        onCommands[slot].execute();
        lastCommand = onCommands[slot];
    }

    public void pressOff(int slot) {
        offCommands[slot].execute();
        lastCommand = offCommands[slot];
    }

    public void pressUndo() {
        System.out.println("-- Undo --");
        lastCommand.undo();
    }
}