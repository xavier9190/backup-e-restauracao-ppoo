package comandos;

import dispositivos.TV;

public class TVSetInputChannelCommand implements Command {

    private static final long serialVersionUID = 1L;
    private final TV tv;
    private final int channel;

    public TVSetInputChannelCommand(TV tv, int channel) {
        this.tv = tv;
        this.channel = channel;
    }

    @Override
    public void execute() {
        tv.setInputChannel(channel);
    }
}
