package com.example.whackamole;

/**
 * GameObject - Abstract base class for all game objects in Whack-a-Mole
 * Provides common functionality and structure for game entities
 * This class follows the Object-Oriented Design Principle of inheritance
 *
 * UML Class: Base class for game entities (though not explicitly shown in Appendix D,
 * it's mentioned in the requirements as one of the required classes)
 */
public abstract class GameObject {

    protected String objectId;
    protected boolean isActive;

    /**
     * Constructor - Creates a new GameObject instance
     * @param objectId Unique identifier for the game object
     */
    public GameObject(String objectId) {
        this.objectId = objectId;
        this.isActive = true;
    }

    /**
     * Gets the unique identifier of this game object
     * @return The object ID as String
     */
    public String getObjectId() {
        return objectId;
    }

    /**
     * Checks if the game object is currently active
     * @return true if active, false otherwise
     */
    public boolean isActive() {
        return isActive;
    }

    /**
     * Sets the active state of the game object
     * @param active true to activate, false to deactivate
     */
    public void setActive(boolean active) {
        this.isActive = active;
    }

    /**
     * Abstract method to initialize the game object
     * Must be implemented by subclasses
     */
    public abstract void initialize();

    /**
     * Abstract method to update the game object state
     * Must be implemented by subclasses
     */
    public abstract void update();

    /**
     * Abstract method to clean up resources when object is destroyed
     * Must be implemented by subclasses
     */
    public abstract void destroy();
}