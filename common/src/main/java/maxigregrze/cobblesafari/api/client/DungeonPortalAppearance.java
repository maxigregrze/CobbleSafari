package maxigregrze.cobblesafari.api.client;

/**
 * Draws the entrance and exit portals of one dungeon (action plan 203, section 4.1).
 * <p>
 * <b>Client only.</b> Register it with {@link DungeonPortalAppearances#register} from client
 * initialisation, never from common code: a dedicated server must not load this package.
 * <p>
 * The renderer pushes the pose before the call and pops it after, so an appearance may transform
 * the pose freely without restoring it. The pose origin is the portal block's corner, as for any
 * block entity renderer.
 */
@FunctionalInterface
public interface DungeonPortalAppearance {

    void render(DungeonPortalRenderContext context);
}
