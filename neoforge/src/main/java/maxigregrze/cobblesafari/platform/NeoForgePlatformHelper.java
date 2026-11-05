package maxigregrze.cobblesafari.platform;

import maxigregrze.cobblesafari.CobbleSafari;
import maxigregrze.cobblesafari.platform.services.IPlatformHelper;
import maxigregrze.cobblesafari.underground.MiningSession;
import maxigregrze.cobblesafari.underground.screen.UndergroundOpenData;
import maxigregrze.cobblesafari.underground.screen.UndergroundScreenHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import maxigregrze.cobblesafari.item.NeoForgeReconChestplateItem;
import maxigregrze.cobblesafari.item.NeoForgeStakatakaShieldItem;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorMaterial;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.network.PacketDistributor;

import java.nio.file.Files;
import java.nio.file.Path;

public class NeoForgePlatformHelper implements IPlatformHelper {

    @Override
    public int fluidContainerState(net.minecraft.world.item.ItemStack stack) {
        try {
            var handler = stack.getCapability(net.neoforged.neoforge.capabilities.Capabilities.FluidHandler.ITEM);
            if (handler == null) {
                return 0;
            }
            for (int tank = 0; tank < handler.getTanks(); tank++) {
                if (!handler.getFluidInTank(tank).isEmpty()) {
                    return 2;
                }
            }
            return 1;
        } catch (RuntimeException e) {
            return 0;
        }
    }

    @Override
    public String getPlatformName() {
        return "NeoForge";
    }

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return !FMLLoader.isProduction();
    }

    @Override
    public Path getConfigDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public Path getBundledResourceDir(String path) {
        Path resolved = ModList.get().getModFileById(CobbleSafari.MOD_ID).getFile().findResource(path);
        return Files.exists(resolved) ? resolved : null;
    }

    @Override
    public void sendPayloadToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        PacketDistributor.sendToPlayer(player, payload);
    }

    @Override
    public void sendPayloadToTrackingPlayers(Entity entity, CustomPacketPayload payload) {
        PacketDistributor.sendToPlayersTrackingEntity(entity, payload);
    }

    @Override
    public void sendPayloadToServer(CustomPacketPayload payload) {
        PacketDistributor.sendToServer(payload);
    }

    @Override
    public void openUndergroundMenu(ServerPlayer player, MiningSession session) {
        UndergroundOpenData data = session.createOpenData();
        player.openMenu(
                new SimpleMenuProvider(
                        (syncId, inv, p) -> new UndergroundScreenHandler(syncId, inv,
                                data.sessionId(), data.treasureCount(), data.gridData(),
                                data.currentStability(), data.maxStability()),
                        Component.translatable("gui.cobblesafari.underground.title")
                ),
                buf -> UndergroundOpenData.STREAM_CODEC.encode(buf, data)
        );
    }

    @Override
    public Item createStakatakaShield(Item.Properties properties) {
        return new NeoForgeStakatakaShieldItem(properties);
    }

    @Override
    public Item createReconChestplate(Holder<ArmorMaterial> material, Item.Properties properties) {
        return new NeoForgeReconChestplateItem(material, properties);
    }

    /** NeoForge routes every elytra - vanilla, Recon, any mod's - through {@code canElytraFly}. */
    @Override
    public boolean canWornElytraFly(LivingEntity entity) {
        return entity.getItemBySlot(EquipmentSlot.CHEST).canElytraFly(entity);
    }
}
