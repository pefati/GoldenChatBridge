package me.golden.chatbridge.managers;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ChatModeManager {

    private final Plugin plugin;
    private final Map<UUID, ChatMode> activeModes;

    public enum ChatMode {
        NONE,
        STAFF_CHAT,
        ADMIN_CHAT
    }

    public ChatModeManager(Plugin plugin) {
        this.plugin = plugin;
        this.activeModes = new HashMap<>();
    }

    public boolean toggleStaffChat(Player player) {
        UUID uuid = player.getUniqueId();
        ChatMode current = activeModes.getOrDefault(uuid, ChatMode.NONE);

        if (current == ChatMode.STAFF_CHAT) {
            activeModes.remove(uuid);
            return false;
        } else {
            activeModes.put(uuid, ChatMode.STAFF_CHAT);
            return true;
        }
    }

    public void toggleStaffChatState(Player player, boolean state) {
        if (state) {
            activeModes.put(player.getUniqueId(), ChatMode.STAFF_CHAT);
        } else {
            if (activeModes.get(player.getUniqueId()) == ChatMode.STAFF_CHAT) {
                activeModes.remove(player.getUniqueId());
            }
        }
    }

    public boolean toggleAdminChat(Player player) {
        UUID uuid = player.getUniqueId();
        ChatMode current = activeModes.getOrDefault(uuid, ChatMode.NONE);

        if (current == ChatMode.ADMIN_CHAT) {
            activeModes.remove(uuid);
            return false;
        } else {
            activeModes.put(uuid, ChatMode.ADMIN_CHAT);
            return true;
        }
    }

    public void toggleAdminChatState(Player player, boolean state) {
        if (state) {
            activeModes.put(player.getUniqueId(), ChatMode.ADMIN_CHAT);
        } else {
            if (activeModes.get(player.getUniqueId()) == ChatMode.ADMIN_CHAT) {
                activeModes.remove(player.getUniqueId());
            }
        }
    }

    public ChatMode getChatMode(Player player) {
        return activeModes.getOrDefault(player.getUniqueId(), ChatMode.NONE);
    }

    public boolean isInStaffChat(Player player) {
        return activeModes.getOrDefault(player.getUniqueId(), ChatMode.NONE) == ChatMode.STAFF_CHAT;
    }

    public boolean isInAdminChat(Player player) {
        return activeModes.getOrDefault(player.getUniqueId(), ChatMode.NONE) == ChatMode.ADMIN_CHAT;
    }

    public void removePlayer(Player player) {
        activeModes.remove(player.getUniqueId());
    }

    public void clearAll() {
        activeModes.clear();
    }
}
