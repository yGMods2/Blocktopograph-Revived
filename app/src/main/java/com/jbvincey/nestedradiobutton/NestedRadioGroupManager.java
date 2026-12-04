package com.jbvincey.nestedradiobutton;

import android.view.View;

import java.util.ArrayList;
import java.util.List;

/**
 * Minimal in-app reimplementation of jbvincey's NestedRadioGroupManager (the
 * original jcenter artifact no longer exists anywhere reachable). Enforces a
 * single-selection group across NestedRadioButtons that may be nested inside
 * arbitrary child view groups.
 */
public class NestedRadioGroupManager {

    public interface OnCheckedChangeListener {
        void onCheckedChanged(NestedRadioGroupManager group, int checkedId);
    }

    private final List<NestedRadioButton> buttons = new ArrayList<>();
    private int checkedId = View.NO_ID;
    private OnCheckedChangeListener listener;

    void register(NestedRadioButton b) {
        if (!buttons.contains(b)) {
            buttons.add(b);
            b.setManager(this);
        }
    }

    void onChildChecked(NestedRadioButton b) { check(b.getId()); }

    public void check(int id) {
        if (checkedId == id) return;
        checkedId = id;
        for (NestedRadioButton b : buttons) b.setCheckedSilently(b.getId() == id);
        if (listener != null) listener.onCheckedChanged(this, id);
    }

    public int getCheckedId() { return checkedId; }

    public void setOnCheckedChangeListener(OnCheckedChangeListener l) { listener = l; }
}
