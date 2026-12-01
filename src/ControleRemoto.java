import comandos.Command;
import java.util.List;

public class ControleRemoto {

    public void executarComando(Command comando) {
        comando.execute();
        comando.store();
    }

    public void restaurarAposPane() {
        List<Command> historico = Command.load();
        for (Command comando : historico) {
            comando.execute();
        }
    }
}
