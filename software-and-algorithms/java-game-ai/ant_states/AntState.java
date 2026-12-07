/**
 * Enum representing the state of an ant.
 */
public enum AntState {
    SEARCH_FOOD,  // Looking for food
    RETURN_HOME,  // Returning home with food
    SEARCH_WATER, // Looking for water after delivering food
    DEAD          // Dead (stepped on poison)
}
