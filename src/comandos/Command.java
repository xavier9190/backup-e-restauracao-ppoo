package comandos;

import java.io.Serializable;
import java.util.List;

public interface Command extends Serializable {

    void execute();

    default void store() {
        BackupManager.store(this);
    }

    static List<Command> load() {
        return BackupManager.load();
    }
}
