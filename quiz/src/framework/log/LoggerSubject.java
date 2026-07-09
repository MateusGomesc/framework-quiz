package framework.log;

import java.util.ArrayList;

public class LoggerSubject {
    private ArrayList<LogObserver> loggers;

    public LoggerSubject(){
        this.loggers = new ArrayList<LogObserver>();
    }

    public void adicionarLog(LogObserver logger){
        loggers.add(logger);
    }

    public void removerLog(LogObserver logger){
        loggers.remove(logger);
    }

    public void notificarLog(StatusLog status, String msg){
        for(LogObserver logObserver : loggers){
            logObserver.registrar(status, msg);
        }
    }
}
