package owmii.lib.util;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.util.FakePlayer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public final class Player {
    private Player() {
    }

    public static boolean isFake(net.minecraft.world.entity.player.Player player) {
        return player instanceof FakePlayer;
    }

    public static Optional<ServerPlayer> get(UUID uuid) {
        return Optional.ofNullable(Server.get().getPlayerList().getPlayer(uuid));
    }

    public static Optional<ServerPlayer> get(String name) {
        return Optional.ofNullable(Server.get().getPlayerList().getPlayerByName(name));
    }

    public static boolean hasItem(net.minecraft.world.entity.player.Player player, Item item) {
        return !getItem(player, item).isEmpty();
    }

    public static boolean hasItem(net.minecraft.world.entity.player.Player player, ItemStack stack) {
        return !getItem(player, stack).isEmpty();
    }

    public static ItemStack getItem(net.minecraft.world.entity.player.Player player, Item item) {
        return getItem(player, new ItemStack(item));
    }

    public static ItemStack getItem(net.minecraft.world.entity.player.Player player, ItemStack stack) {
        for (ItemStack stack1 : invStacks(player)) {
            if (ItemStack.isSameItemSameTags(stack1, stack)) {
                return stack1;
            }
        }
        return ItemStack.EMPTY;
    }

    public static List<ItemStack> invStacks(net.minecraft.world.entity.player.Player player) {
        List<ItemStack> stacks = new ArrayList<>();
        player.getInventory().items.forEach(stacks::add);
        player.getInventory().armor.forEach(stacks::add);
        player.getInventory().offhand.forEach(stacks::add);
        return stacks;
    }
}
