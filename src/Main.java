import comandos.*;
import dispositivos.*;

public class Main {

    public static void main(String[] args) {
        BackupManager.limpar();

        Light luzSala = new Light("Sala");
        TV tvSala = new TV("Sala");
        Sound somSala = new Sound("Sala");
        CeilingFan ventilador = new CeilingFan("Quarto");
        GarageDoor portao = new GarageDoor();
        Hottub banheira = new Hottub();
        SecurityControl seguranca = new SecurityControl();

        ControleRemoto controle = new ControleRemoto();

        System.out.println("=== Executando comandos e salvando historico (store) ===");
        controle.executarComando(new LightOnCommand(luzSala));
        controle.executarComando(new TVOnCommand(tvSala));
        controle.executarComando(new TVSetInputChannelCommand(tvSala, 7));
        controle.executarComando(new TVSetVolumeCommand(tvSala, 25));
        controle.executarComando(new SoundOnCommand(somSala));
        controle.executarComando(new SoundSetCdCommand(somSala));
        controle.executarComando(new SoundSetVolumeCommand(somSala, 15));
        controle.executarComando(new CeilingFanHighCommand(ventilador));
        controle.executarComando(new GarageDoorUpCommand(portao));
        controle.executarComando(new HottubSetTemperatureCommand(banheira, 38));
        controle.executarComando(new HottubJetsOnCommand(banheira));
        controle.executarComando(new SecurityControlArmCommand(seguranca));

        System.out.println("\n[SIMULACAO] Pane eletrica! Todos os dispositivos foram reiniciados.");

        System.out.println("\n=== Restaurando configuracoes a partir do backup (load + execute) ===");
        controle.restaurarAposPane();
    }
}
