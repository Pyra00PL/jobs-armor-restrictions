package pl.jobsarmorrestrictions;

import com.daqem.arc.api.action.data.ActionDataBuilder;
import com.daqem.arc.api.action.data.type.ActionDataType;
import com.daqem.arc.api.player.ArcPlayer;
import com.daqem.itemrestrictions.data.RestrictionResult;
import com.daqem.itemrestrictions.data.RestrictionType;
import com.daqem.itemrestrictions.level.player.ItemRestrictionsServerPlayer;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

import java.util.ArrayList;
import java.util.List;

@Mod(JobsArmorRestrictions.MOD_ID)
public final class JobsArmorRestrictions {
    public static final String MOD_ID = "jobsarmorrestrictions";

    private static final EquipmentSlot[] ARMOR_SLOTS = {
            EquipmentSlot.HEAD,
            EquipmentSlot.CHEST,
            EquipmentSlot.LEGS,
            EquipmentSlot.FEET
    };

    public JobsArmorRestrictions() {
        NeoForge.EVENT_BUS.addListener(this::onPlayerTick);
    }

    private void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)
                || !(player instanceof ItemRestrictionsServerPlayer restrictionPlayer)
                || !(player instanceof ArcPlayer arcPlayer)) {
            return;
        }

        if (player.tickCount % 5 != 0) {
            return;
        }

        List<ItemStack> returnedArmor = new ArrayList<>();

        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack equipped = player.getItemBySlot(slot);
            if (equipped.isEmpty() || !isUseRestricted(restrictionPlayer, arcPlayer, equipped)) {
                continue;
            }

            returnedArmor.add(equipped.copy());
            player.setItemSlot(slot, ItemStack.EMPTY);
        }

        if (returnedArmor.isEmpty()) {
            return;
        }

        for (ItemStack stack : returnedArmor) {
            player.getInventory().placeItemBackInInventory(stack);
        }

        player.inventoryMenu.broadcastChanges();
        if (player.containerMenu != player.inventoryMenu) {
            player.containerMenu.broadcastChanges();
        }

        player.sendSystemMessage(
                Component.translatable("message.jobsarmorrestrictions.armor_removed")
                        .withStyle(ChatFormatting.RED),
                true
        );
    }

    private static boolean isUseRestricted(
            ItemRestrictionsServerPlayer restrictionPlayer,
            ArcPlayer arcPlayer,
            ItemStack stack
    ) {
        RestrictionResult result = restrictionPlayer.itemrestrictions$isRestricted(
                new ActionDataBuilder(arcPlayer, null)
                        .withData(ActionDataType.ITEM_STACK, stack)
                        .withData(ActionDataType.ITEM, stack.getItem())
                        .build()
        );
        return result.isRestricted(RestrictionType.USE_ITEM);
    }
}
