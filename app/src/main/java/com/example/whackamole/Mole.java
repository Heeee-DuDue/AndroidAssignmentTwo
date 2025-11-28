package com.example.whackamole;

import android.widget.ImageView;

/**
 * Mole - Represents a mole in the Whack-a-Mole game
 * Contains information about mole's position and visibility state
 *
 * UML Class: Contains index, ImageView reference, and visibility state
 * Follows the UML diagram specifications from Appendix D
 */
public class Mole {

    private int index;
    private ImageView imageView;
    private boolean isVisible;

    /**
     * Constructor - Creates a new Mole instance
     * @param index The position index of the mole in the grid (0-8)
     * @param imageView The ImageView associated with this mole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    /**
     * Gets the index of this mole in the grid
     * @return The index position (0-8)
     */
    public int getIndex() {
        return index;
    }

    /**
     * Gets the ImageView associated with this mole
     * @return The ImageView object
     */
    public ImageView getImageView() {
        return imageView;
    }

    /**
     * Checks if the mole is currently visible
     * @return true if mole is visible, false otherwise
     */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Sets the visibility state of the mole
     * @param visible true to make mole visible, false to hide it
     */
    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }

    /**
     * Shows the mole by setting the appropriate image and visibility state
     * @param moleImageResource The resource ID of the mole image
     */
    public void showMole(int moleImageResource) {
        if (imageView != null) {
            imageView.setImageResource(moleImageResource);
            isVisible = true;
        }
    }

    /**
     * Hides the mole by setting the empty hole image and visibility state
     * @param emptyHoleImageResource The resource ID of the empty hole image
     */
    public void hideMole(int emptyHoleImageResource) {
        if (imageView != null) {
            imageView.setImageResource(emptyHoleImageResource);
            isVisible = false;
        }
    }
}