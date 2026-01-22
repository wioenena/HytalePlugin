package com.wioenena.plugins;

import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.wioenena.plugins.commands.HelloCommand;
import com.wioenena.plugins.events.PlayerJoinEvent;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import java.util.logging.Logger;

public class HytalePlugin extends JavaPlugin {
    private final static Logger logger = Logger.getLogger(HytalePlugin.class.getName());

    public HytalePlugin(@NonNullDecl JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        super.setup();
        this.getCommandRegistry().registerCommand(new HelloCommand("hello", "Example hello command", false));
        this.getEventRegistry().registerGlobal(PlayerConnectEvent.class, PlayerJoinEvent::onPlayerJoin);
        logger.info("Plugin has been set up successfully.");
    }
}
