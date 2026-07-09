package framework.log;

public class ConsoleLog implements LogObserver{
    @Override
    public void registrar(StatusLog status, String msg) {
        System.out.println("[" + status.toString() + "] " + msg);
    }
}
