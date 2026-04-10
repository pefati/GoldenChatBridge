package me.golden.chatbridge.listeners;

import me.golden.chatbridge.Main;
import me.golden.chatbridge.managers.ChatModeManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;

public class ChatListener implements Listener {
    
    private final Main plugin;
    private final ChatModeManager chatModeManager;
    
    public ChatListener(Main plugin, ChatModeManager chatModeManager) {
        this.plugin = plugin;
        this.chatModeManager = chatModeManager;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = false)
    public void onAsyncChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        ChatModeManager.ChatMode mode = chatModeManager.getChatMode(player);
        
        if (mode == ChatModeManager.ChatMode.NONE) {
            return;
        }
        
        event.setCancelled(true);
        
        String message = event.getMessage();
        
        Bukkit.getScheduler().runTask(plugin, () -> {
            ByteArrayDataOutput out = ByteStreams.newDataOutput();
            if (mode == ChatModeManager.ChatMode.STAFF_CHAT) {
                out.writeUTF("StaffChat");
            } else if (mode == ChatModeManager.ChatMode.ADMIN_CHAT) {
                out.writeUTF("AdminChat");
            }
            out.writeUTF(message);
            player.sendPluginMessage(plugin, "gbu:chat", out.toByteArray());
        });
    }
    
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        chatModeManager.removePlayer(event.getPlayer());
    }
}
