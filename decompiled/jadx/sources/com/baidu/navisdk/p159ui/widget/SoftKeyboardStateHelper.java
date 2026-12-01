package com.baidu.navisdk.p159ui.widget;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SoftKeyboardStateHelper implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int SOFT_KEYBOARD_HEIGHT_MIN = 200;
    private boolean hasNavigationBar;
    private boolean isSoftKeyboardOpened;
    private int lastSoftKeyboardHeightInPx;
    private final List<SoftKeyboardStateListener> listeners;
    private Activity mActivity;
    private int mPreviousHeight;
    private Rect mRect;
    private final View viewRoot;
    private int windowHeight;

    public interface SoftKeyboardStateListener {
        void onSoftKeyboardClosed();

        void onSoftKeyboardOpened(int i10);
    }

    public SoftKeyboardStateHelper(Activity activity, View view, boolean z10) {
        this.listeners = new ArrayList(4);
        this.windowHeight = 0;
        this.mRect = new Rect();
        this.viewRoot = view;
        this.isSoftKeyboardOpened = z10;
        this.mActivity = activity;
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    private void notifyOnSoftKeyboardClosed() {
        for (SoftKeyboardStateListener softKeyboardStateListener : this.listeners) {
            if (softKeyboardStateListener != null) {
                softKeyboardStateListener.onSoftKeyboardClosed();
            }
        }
    }

    private void notifyOnSoftKeyboardOpened(int i10) {
        this.lastSoftKeyboardHeightInPx = i10;
        for (SoftKeyboardStateListener softKeyboardStateListener : this.listeners) {
            if (softKeyboardStateListener != null) {
                softKeyboardStateListener.onSoftKeyboardOpened(i10);
            }
        }
    }

    public void addSoftKeyboardStateListener(SoftKeyboardStateListener softKeyboardStateListener) {
        this.listeners.add(softKeyboardStateListener);
    }

    public int getLastSoftKeyboardHeightInPx() {
        return this.lastSoftKeyboardHeightInPx;
    }

    public boolean isSoftKeyboardOpened() {
        return this.isSoftKeyboardOpened;
    }

    public void onDestroy() {
        this.mActivity = null;
        View view = this.viewRoot;
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        this.listeners.clear();
        this.mRect = null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i10;
        Activity activity = this.mActivity;
        if (activity == null || this.viewRoot == null) {
            return;
        }
        if (this.windowHeight <= 0) {
            this.windowHeight = activity.getWindow().getDecorView().getRootView().getHeight();
        }
        this.mRect.setEmpty();
        this.viewRoot.getWindowVisibleDisplayFrame(this.mRect);
        int i11 = this.windowHeight - this.mRect.bottom;
        int bottomBarHeight = ScreenUtil.getBottomBarHeight(this.mActivity.getApplicationContext());
        if (i11 == bottomBarHeight || Math.abs(i11 - bottomBarHeight) <= 1 || (i10 = i11 - this.mPreviousHeight) == bottomBarHeight) {
            this.hasNavigationBar = true;
        } else if (i11 == 0 || i10 == (-bottomBarHeight)) {
            this.hasNavigationBar = false;
        }
        if (this.hasNavigationBar) {
            i11 -= bottomBarHeight;
        }
        boolean z10 = this.isSoftKeyboardOpened;
        if (!z10 && i11 > 200) {
            this.isSoftKeyboardOpened = true;
            notifyOnSoftKeyboardOpened(i11);
        } else if (z10 && i11 < 200) {
            this.isSoftKeyboardOpened = false;
            notifyOnSoftKeyboardClosed();
        }
        this.mPreviousHeight = i11;
    }

    public void removeSoftKeyboardStateListener(SoftKeyboardStateListener softKeyboardStateListener) {
        this.listeners.remove(softKeyboardStateListener);
    }

    public void setIsSoftKeyboardOpened(boolean z10) {
        this.isSoftKeyboardOpened = z10;
    }

    public SoftKeyboardStateHelper(Activity activity, View view) {
        this(activity, view, false);
    }
}
