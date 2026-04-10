package me.golden.chatbridge;

import me.golden.chatbridge.listeners.ToggleMessageListener;
import me.golden.chatbridge.listeners.ChatListener;
import me.golden.chatbridge.managers.ChatModeManager;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    private ChatModeManager chatModeManager;

    @Override
    public void onEnable() {
        chatModeManager = new ChatModeManager(this);

        getServer().getPluginManager().registerEvents(new ChatListener(this, chatModeManager), this);

        getServer().getMessenger().registerOutgoingPluginChannel(this, "gbu:chat");
        getServer().getMessenger().registerIncomingPluginChannel(this, "gbu:toggle", new ToggleMessageListener(chatModeManager));

        getLogger().info("GoldenChatBridge has been enabled!");
    }

    @Override
    public void onDisable() {
        if (chatModeManager != null) {
            chatModeManager.clearAll();
        }

        getLogger().info("GoldenChatBridge has been disabled!");
    }

    public ChatModeManager getChatModeManager() {
        return chatModeManager;
    }
}
