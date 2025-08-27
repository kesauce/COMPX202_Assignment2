package com.example.whack_a_mole;

import android.widget.ImageView;

public class Mole {

    // Fields
    private int index;
    private ImageView imageView;
    private boolean isVisible;

    // Constructor
    public Mole(int i, ImageView iv){
        index = i;
        imageView = iv;
    }

    // Methods
    public int getIndex(){
        return index;
    }

    public ImageView getImageView(){
        return imageView;
    }

    public boolean isVisible(){
        return isVisible;
    }

    public void setVisible(boolean visible){
        isVisible = visible;
    }
}
