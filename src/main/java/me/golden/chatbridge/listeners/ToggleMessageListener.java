package me.golden.chatbridge.listeners;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import me.golden.chatbridge.managers.ChatModeManager;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;

import java.util.UUID;

public class ToggleMessageListener implements PluginMessageListener {

    private final ChatModeManager chatModeManager;

    public ToggleMessageListener(ChatModeManager chatModeManager) {
        this.chatModeManager = chatModeManager;
    }

    @Override
    public void onPluginMessageReceived(String channel, Player player, byte[] message) {
        if (!channel.equals("gbu:toggle")) return;

        ByteArrayDataInput in = ByteStreams.newDataInput(message);
        String subChannel = in.readUTF();
        UUID uuid = UUID.fromString(in.readUTF());
        boolean enabled = in.readBoolean();

        Player target = Bukkit.getPlayer(uuid);
        if (target == null) return;

        if (subChannel.equals("StaffChat")) {
            if (enabled) {
                chatModeManager.toggleStaffChatState(target, true);
            } else {
                chatModeManager.toggleStaffChatState(target, false);
            }
        } else if (subChannel.equals("AdminChat")) {
            if (enabled) {
                chatModeManager.toggleAdminChatState(target, true);
            } else {
                chatModeManager.toggleAdminChatState(target, false);
            }
        }
    }
}
