package com.baidu.navisdk.p159ui.widget.nestedscroll.scrollableviewpager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.baidu.navisdk.util.common.LogUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public class InnerViewPager extends ViewPager {
    public static final Object TAG = new Object();
    private boolean scrollAvailable;
    private Method setCurrentItemInternalMethod;

    public InnerViewPager(Context context) {
        super(context);
        init();
    }

    private Method getDeclaredMethod(Object obj) {
        Method declaredMethod = null;
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            if (superclass != null) {
                try {
                    Class cls = Integer.TYPE;
                    Class cls2 = Boolean.TYPE;
                    declaredMethod = superclass.getDeclaredMethod("setCurrentItemInternal", cls, cls2, cls2);
                } catch (NoSuchMethodException e10) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("InnerViewPager", "InnerViewPager NoSuchFieldException! e = " + e10);
                    }
                }
            }
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
            return declaredMethod;
        }
        return null;
    }

    private void init() {
        setTag(TAG);
        this.setCurrentItemInternalMethod = getDeclaredMethod(this);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.scrollAvailable && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.scrollAvailable && super.onTouchEvent(motionEvent);
    }

    public void setCurrentItem(int i10, boolean z10, boolean z11) {
        Method method = this.setCurrentItemInternalMethod;
        if (method == null) {
            setCurrentItem(i10);
            return;
        }
        try {
            method.invoke(this, Integer.valueOf(i10), Boolean.valueOf(z10), Boolean.valueOf(z11));
        } catch (IllegalAccessException e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("InnerViewPager", "InnerViewPager IllegalAccessException! e = " + e10);
            }
            setCurrentItem(i10);
        } catch (InvocationTargetException e11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("InnerViewPager", "InnerViewPager InvocationTargetException! e = " + e11);
            }
            setCurrentItem(i10);
        }
    }

    public void setScrollAvailable(boolean z10) {
        this.scrollAvailable = z10;
    }

    public InnerViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }
}
