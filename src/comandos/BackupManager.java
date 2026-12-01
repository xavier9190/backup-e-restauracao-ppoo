package comandos;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BackupManager {

    private static final Path ARQUIVO_BACKUP = Path.of("comandos_backup.ser");

    public static void store(Command comando) {
        if (comando == null) {
            return;
        }
        List<Command> historico = load();
        historico.add(comando);

        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(ARQUIVO_BACKUP))) {
            oos.writeObject(historico);
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao salvar comando no backup.", e);
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Command> load() {
        if (!Files.exists(ARQUIVO_BACKUP)) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(ARQUIVO_BACKUP))) {
            return (List<Command>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Erro ao carregar comandos do backup.", e);
        }
    }

    public static void limpar() {
        try {
            Files.deleteIfExists(ARQUIVO_BACKUP);
        } catch (IOException e) {
            throw new IllegalStateException("Erro ao limpar arquivo de backup.", e);
        }
    }
}
