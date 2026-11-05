package maxigregrze.cobblesafari.client.renderer;

import com.cobblemon.mod.common.client.render.models.blockbench.bedrock.animation.BedrockAnimation;
import com.cobblemon.mod.common.client.render.models.blockbench.bedrock.animation.BedrockAnimationGroup;
import com.cobblemon.mod.common.client.render.models.blockbench.bedrock.animation.BedrockAnimationRepository;
import maxigregrze.cobblesafari.CobbleSafari;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * Run / walk clip of a species, played directly on a minion whose pose is forced to "walk"
 * (plan 199, iteration 7). A model whose poser has no walk pose - or one guarded by a condition this
 * borrowed pipeline never meets, as reported with addon Raikou / Entei / Suicune - otherwise stood
 * still while it was moved across the arena.
 *
 * <p>Cobblemon only looks clips up by file name and full clip name, and does not expose the list, so
 * the animation groups are read once by reflection. The group named after the species wins, then any
 * group whose name contains it; inside it a run clip beats a walk clip, ground variants first.
 */
public final class CsBossMoveClips {

    private static final String[] PREFERRED = {"ground_run", "run", "ground_walk", "walk"};
    private static final Map<ResourceLocation, Optional<BedrockAnimation>> CACHE = new HashMap<>();
    @Nullable
    private static Map<String, BedrockAnimationGroup> groups;
    private static boolean reflectionFailed;

    private CsBossMoveClips() {}

    /** The species' run clip, else its walk clip, else {@code null}. Cached per species. */
    @Nullable
    public static BedrockAnimation find(ResourceLocation species) {
        return CACHE.computeIfAbsent(species, s -> Optional.ofNullable(resolve(s))).orElse(null);
    }

    @Nullable
    private static BedrockAnimation resolve(ResourceLocation species) {
        Map<String, BedrockAnimationGroup> all = groups();
        if (all == null) {
            return null;
        }
        String name = species.getPath().toLowerCase(Locale.ROOT);
        BedrockAnimationGroup group = all.get(name);
        if (group != null) {
            BedrockAnimation clip = bestClip(group);
            if (clip != null) {
                return clip;
            }
        }
        for (Map.Entry<String, BedrockAnimationGroup> e : all.entrySet()) {
            if (e.getKey().toLowerCase(Locale.ROOT).contains(name)) {
                BedrockAnimation clip = bestClip(e.getValue());
                if (clip != null) {
                    return clip;
                }
            }
        }
        return null;
    }

    @Nullable
    private static BedrockAnimation bestClip(BedrockAnimationGroup group) {
        for (String wanted : PREFERRED) {
            for (Map.Entry<String, BedrockAnimation> e : group.getAnimations().entrySet()) {
                if (e.getKey().toLowerCase(Locale.ROOT).endsWith("." + wanted)) {
                    return e.getValue();
                }
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    @Nullable
    private static Map<String, BedrockAnimationGroup> groups() {
        if (groups != null || reflectionFailed) {
            return groups;
        }
        try {
            Field field = BedrockAnimationRepository.class.getDeclaredField("animationGroups");
            field.setAccessible(true);
            groups = (Map<String, BedrockAnimationGroup>) field.get(BedrockAnimationRepository.INSTANCE);
        } catch (ReflectiveOperationException | RuntimeException e) {
            reflectionFailed = true;
            CobbleSafari.LOGGER.warn("[CSBoss] cannot read Cobblemon animation groups; forced run clips disabled", e);
        }
        return groups;
    }
}
