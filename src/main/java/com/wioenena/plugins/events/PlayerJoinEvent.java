package com.wioenena.plugins.events;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.util.EventTitleUtil;


public class PlayerJoinEvent {
    public static void onPlayerJoin(PlayerConnectEvent event) {
        PlayerRef playerRef = event.getPlayerRef();
        Message message = Message.raw("Player: " + playerRef.getUsername() + " has joined the game!");
        EventTitleUtil.showEventTitleToPlayer(playerRef, message, Message.raw("User Joined"), true);
    }
}
