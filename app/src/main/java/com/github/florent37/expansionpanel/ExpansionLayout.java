package com.github.florent37.expansionpanel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

import androidx.core.widget.NestedScrollView;

import java.util.ArrayList;
import java.util.List;

/**
 * Minimal in-app reimplementation of florent37's ExpansionLayout (the original
 * jcenter artifact no longer exists anywhere reachable). Keeps the same public
 * class name/package so existing layouts and MeowExpansionLayout keep working.
 * Exposes the private fields {@code expanded} and {@code animator}, which
 * MeowExpansionLayout sets through reflection.
 */
public class ExpansionLayout extends NestedScrollView {

    public interface Listener {
        void onExpansionChanged(ExpansionLayout layout, boolean expanded);
    }

    private boolean expanded = false;   // referenced by MeowExpansionLayout via reflection
    private Animator animator;          // referenced by MeowExpansionLayout via reflection
    private final List<Listener> listeners = new ArrayList<>();
    private boolean collapsedOnce = false;

    public ExpansionLayout(Context context) { super(context); init(); }
    public ExpansionLayout(Context context, AttributeSet attrs) { super(context, attrs); init(); }
    public ExpansionLayout(Context context, AttributeSet attrs, int defStyleAttr) { super(context, attrs, defStyleAttr); init(); }

    private void init() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override public void onGlobalLayout() {
                if (!collapsedOnce) {
                    collapsedOnce = true;
                    if (!expanded) applyHeight(0);
                }
            }
        });
    }

    public boolean isExpanded() { return expanded; }

    public void addListener(Listener l) { if (l != null) listeners.add(l); }

    public void toggle(boolean animated) {
        if (expanded) collapse(animated); else expand(animated);
    }

    public void expand(boolean animated) {
        if (!isEnabled() || expanded) return;
        expanded = true;
        View child = firstChild();
        int target = (child != null) ? child.getHeight() : ViewGroup.LayoutParams.WRAP_CONTENT;
        if (animated && child != null && target > 0) {
            animateHeight(getHeight(), target, true);
        } else {
            applyHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        notifyListeners();
    }

    public void collapse(boolean animated) {
        if (!isEnabled() || !expanded) return;
        expanded = false;
        if (animated && getHeight() > 0) {
            animateHeight(getHeight(), 0, false);
        } else {
            applyHeight(0);
        }
        notifyListeners();
    }

    private View firstChild() { return getChildCount() > 0 ? getChildAt(0) : null; }

    private void animateHeight(int from, int to, final boolean expanding) {
        if (animator != null) animator.cancel();
        ValueAnimator va = ValueAnimator.ofInt(from, to);
        va.addUpdateListener(a -> applyHeight((int) a.getAnimatedValue()));
        va.addListener(new AnimatorListenerAdapter() {
            @Override public void onAnimationEnd(Animator a) {
                animator = null;
                if (expanding) applyHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
            }
        });
        animator = va;
        va.setDuration(300);
        va.start();
    }

    private void applyHeight(int height) {
        ViewGroup.LayoutParams lp = getLayoutParams();
        if (lp != null) { lp.height = height; setLayoutParams(lp); }
    }

    private void notifyListeners() {
        for (Listener l : listeners) l.onExpansionChanged(this, expanded);
    }
}
