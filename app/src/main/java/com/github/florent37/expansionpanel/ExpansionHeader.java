package com.github.florent37.expansionpanel;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

import com.mithrilmania.blocktopograph.R;

/**
 * Minimal in-app reimplementation of florent37's ExpansionHeader. Finds the
 * referenced ExpansionLayout and toggles it on click, rotating an optional
 * indicator view.
 */
public class ExpansionHeader extends FrameLayout {

    private int expansionLayoutId = View.NO_ID;
    private int indicatorId = View.NO_ID;
    private boolean toggleOnClick = true;

    private ExpansionLayout expansionLayout;
    private View indicator;
    private boolean bound = false;

    public ExpansionHeader(Context context) { super(context); init(context, null); }
    public ExpansionHeader(Context context, AttributeSet attrs) { super(context, attrs); init(context, attrs); }
    public ExpansionHeader(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); init(context, attrs); }

    private void init(Context context, AttributeSet attrs) {
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.ExpansionHeader);
            expansionLayoutId = a.getResourceId(R.styleable.ExpansionHeader_expansion_layout, View.NO_ID);
            indicatorId = a.getResourceId(R.styleable.ExpansionHeader_expansion_headerIndicator, View.NO_ID);
            toggleOnClick = a.getBoolean(R.styleable.ExpansionHeader_expansion_toggleOnClick, true);
            a.recycle();
        }
        setOnClickListener(v -> onClicked());
    }

    @Override protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(this::bind);
    }

    private void bind() {
        if (bound) return;
        View rootView = getRootView();
        if (expansionLayoutId != View.NO_ID && rootView != null) {
            View v = rootView.findViewById(expansionLayoutId);
            if (v instanceof ExpansionLayout) {
                expansionLayout = (ExpansionLayout) v;
                expansionLayout.addListener((l, expanded) -> updateIndicator(expanded));
            }
        }
        if (indicatorId != View.NO_ID) indicator = findViewById(indicatorId);
        bound = true;
        updateIndicator(expansionLayout != null && expansionLayout.isExpanded());
    }

    private void onClicked() {
        bind();
        if (toggleOnClick && expansionLayout != null) expansionLayout.toggle(true);
    }

    private void updateIndicator(boolean expanded) {
        if (indicator != null) indicator.animate().rotation(expanded ? 180f : 0f).setDuration(200).start();
    }
}
