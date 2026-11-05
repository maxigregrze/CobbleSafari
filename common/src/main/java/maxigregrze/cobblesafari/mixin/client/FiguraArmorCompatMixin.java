package maxigregrze.cobblesafari.mixin.client;

import maxigregrze.cobblesafari.CobbleSafari;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Keeps Figura from repainting the Ultra Recon armor and the Nihilego hat (action plan 205, § 7).
 *
 * <p>With an avatar, Figura cancels {@code HumanoidArmorLayer#renderArmorPiece} and redraws each piece
 * itself from the <i>vanilla</i> armor mesh - skipping our loader hook that supplies the custom 3D
 * model - which stretches the model's texture flat over the whole body. Figura has one exit for
 * models it must not touch, {@code GeckoLibCompat#armorHasCustomModel}: a piece it reports as custom
 * falls back to the normal vanilla render path, where our model is used. We report ours.</p>
 *
 * <p>Only applied when Figura is present ({@code CobbleSafariMixinPlugin}); {@code require = 0} so a
 * Figura version without this method merely loses the fix.</p>
 */
@Pseudo
@Mixin(targets = "org.figuramc.figura.compat.GeckoLibCompat", remap = false)
public abstract class FiguraArmorCompatMixin {

    @Inject(method = "armorHasCustomModel", at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private static void cobblesafari$ownArmorModels(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (!CobbleSafari.MOD_ID.equals(id.getNamespace())) {
            return;
        }
        String path = id.getPath();
        if (path.startsWith("recon_armor_") || "nihilego_hat".equals(path)) {
            cir.setReturnValue(true);
        }
    }
}
