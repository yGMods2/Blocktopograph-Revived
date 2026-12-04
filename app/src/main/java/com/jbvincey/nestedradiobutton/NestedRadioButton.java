package com.jbvincey.nestedradiobutton;

import android.content.Context;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatRadioButton;

/**
 * Minimal in-app reimplementation of jbvincey's NestedRadioButton. Notifies its
 * manager when checked by the user, so sibling buttons (even when nested in other
 * layouts) are unchecked.
 */
public class NestedRadioButton extends AppCompatRadioButton {

    private NestedRadioGroupManager manager;
    private boolean silent = false;

    public NestedRadioButton(Context context) { super(context); }
    public NestedRadioButton(Context context, AttributeSet attrs) { super(context, attrs); }
    public NestedRadioButton(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); }

    void setManager(NestedRadioGroupManager m) { manager = m; }

    void setCheckedSilently(boolean checked) {
        silent = true;
        setChecked(checked);
        silent = false;
    }

    @Override
    public void setChecked(boolean checked) {
        super.setChecked(checked);
        if (checked && !silent && manager != null) manager.onChildChecked(this);
    }
}
