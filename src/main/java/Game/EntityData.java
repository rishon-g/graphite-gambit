package Game;

/**
 * Helper class for loading entity data from external files.
 * contains the type and tile position of an entity; it holds no sprite information.
 * 
 * @author Lane Jacobson
 * @version 1.0
 * @since 2026-2-26
 */
public class EntityData {
    String type; // entity to be spawned
    int x;       // x tile to be spawned at (scaled by the 128px tile size)
    int y;       // y tile to be spawned at (scaled by the 128px tile size)
}