package framework.log;

public interface LogObserver {
    void registrar(StatusLog status, String msg);
}
