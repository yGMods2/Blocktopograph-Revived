package com.jbvincey.nestedradiobutton;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import com.mithrilmania.blocktopograph.R;

/**
 * Minimal in-app reimplementation of jbvincey's NestedFrameRadioGroup. Collects
 * all NestedRadioButton descendants (not only direct children) into one single
 * selection group.
 */
public class NestedFrameRadioGroup extends FrameLayout {

    private final NestedRadioGroupManager manager = new NestedRadioGroupManager();
    private int checkedButtonId = View.NO_ID;

    public NestedFrameRadioGroup(Context context) { super(context); }
    public NestedFrameRadioGroup(Context context, AttributeSet attrs) { super(context, attrs); readAttrs(context, attrs); }
    public NestedFrameRadioGroup(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); readAttrs(context, attrs); }

    private void readAttrs(Context context, AttributeSet attrs) {
        TypedArray t = context.obtainStyledAttributes(attrs, R.styleable.NestedFrameRadioGroup);
        checkedButtonId = t.getResourceId(R.styleable.NestedFrameRadioGroup_checkedButton, View.NO_ID);
        t.recycle();
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        collect(this);
        if (checkedButtonId != View.NO_ID) {
            View v = findViewById(checkedButtonId);
            if (v instanceof NestedRadioButton) ((NestedRadioButton) v).setCheckedSilently(true);
            manager.check(checkedButtonId);
        }
    }

    private void collect(ViewGroup parent) {
        for (int i = 0; i < parent.getChildCount(); i++) {
            View child = parent.getChildAt(i);
            if (child instanceof NestedRadioButton) manager.register((NestedRadioButton) child);
            else if (child instanceof ViewGroup) collect((ViewGroup) child);
        }
    }

    public void setOnCheckedChangeListener(NestedRadioGroupManager.OnCheckedChangeListener l) {
        manager.setOnCheckedChangeListener(l);
    }

    public void check(int id) { manager.check(id); }

    public int getCheckedId() { return manager.getCheckedId(); }
}
