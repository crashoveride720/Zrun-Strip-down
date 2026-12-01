package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class BNRelativeLayout extends RelativeLayout implements IVisibility {
    private static final String ANIM_VISIBLE = "anim_visible";
    private static final String DEFAULT_VISIBLE = "default_visible";
    private static final String TAG = "BNRelativeLayout";
    private Map<String, Boolean> mVisibleMap;

    public BNRelativeLayout(Context context) {
        super(context);
    }

    private Map<String, Boolean> getVisibleMap() {
        if (this.mVisibleMap == null) {
            this.mVisibleMap = new HashMap();
        }
        return this.mVisibleMap;
    }

    private boolean isVisibilityValid(int i10) {
        return i10 == 0 || i10 == 4 || i10 == 8;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "dispatchTouchEvent --> event = " + motionEvent + ", BNRelativeLayout = " + this);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onInterceptTouchEvent --> event = " + motionEvent + ", BNRelativeLayout = " + this);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onTouchEvent() --> event = " + motionEvent + ", BNRelativeLayout = " + this);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (isVisibilityValid(i10)) {
            if (LogUtil.LOGGABLE) {
                StringBuilder sb2 = new StringBuilder("setVisibility --> tag = ");
                sb2.append(getTag() == null ? "null" : getTag().toString());
                sb2.append(", visibility = ");
                sb2.append(i10);
                LogUtil.m37974e(TAG, sb2.toString());
            }
            getVisibleMap().put(DEFAULT_VISIBLE, Boolean.valueOf(i10 == 0));
            super.setVisibility(i10);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setVisibility --> visibility is illegal!!! visibility = " + i10);
            LogUtil.printException("BNRelativeLayout setVisibility visibility: " + i10 + ", invalid visibility!!!", new IllegalArgumentException());
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVisibility
    public void setVisible(String str, boolean z10) {
        boolean z11;
        getVisibleMap().put(str, Boolean.valueOf(z10));
        if (!getVisibleMap().containsKey(DEFAULT_VISIBLE)) {
            getVisibleMap().put(DEFAULT_VISIBLE, Boolean.valueOf(getVisibility() == 0));
        }
        Iterator<Boolean> it = getVisibleMap().values().iterator();
        loop0: while (true) {
            z11 = true;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                Boolean next = it.next();
                if (!z11 || !next.booleanValue()) {
                    z11 = false;
                }
            }
        }
        super.setVisibility(z11 ? 0 : 8);
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVisibility
    public void setVisibleByAnim(boolean z10) {
        setVisible(ANIM_VISIBLE, z10);
    }

    public BNRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BNRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVisibility
    public void setVisible(boolean z10) {
        setVisible(DEFAULT_VISIBLE, z10);
    }
}
