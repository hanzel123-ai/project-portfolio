/**
 * Enum for different terrain types and their costs.
 */
public enum TerrainType {
    OPEN(1),   // Cost = 1
    GRASS(3),  // Cost = 3
    SWAMP(4);  // Cost = 4

    int cost;

    TerrainType(int c) {
        cost = c;
    }
}
