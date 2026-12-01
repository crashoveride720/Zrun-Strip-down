package com.baidu.navisdk.p159ui.widget.nestedscroll;

import android.content.Context;
import android.view.ViewConfiguration;
import com.baidu.navisdk.util.common.LogUtil;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class FlingHelper {
    private static final float INFLEXION = 0.35f;
    private static final String TAG = "FlingHelper";
    private static float mPhysicalCoeff;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private int mTouchSlop;
    private static float mFlingFriction = ViewConfiguration.getScrollFriction();
    private static float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));

    public FlingHelper(Context context) {
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mMaximumVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.mMinimumVelocity = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        mPhysicalCoeff = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
    }

    public static Field getDeclaredField(Object obj, String str) {
        Field declaredField = null;
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            if (superclass != null) {
                try {
                    declaredField = superclass.getDeclaredField(str);
                } catch (NoSuchFieldException e10) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(TAG, "FlingHelper getDeclareField: " + str + " NoSuchFieldException! e = " + e10);
                    }
                }
            }
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        }
        return null;
    }

    private double getSplineDeceleration(int i10) {
        return Math.log((Math.abs(i10) * INFLEXION) / (mFlingFriction * mPhysicalCoeff));
    }

    private double getSplineDecelerationByDistance(double d10) {
        return ((((double) DECELERATION_RATE) - 1.0d) * Math.log(d10 / ((double) (mFlingFriction * mPhysicalCoeff)))) / ((double) DECELERATION_RATE);
    }

    private int getSplineFlingDuration(int i10) {
        return (int) (Math.exp(getSplineDeceleration(i10) / (((double) DECELERATION_RATE) - 1.0d)) * 1000.0d);
    }

    public double getSplineFlingDistance(int i10) {
        double splineDeceleration = getSplineDeceleration(i10);
        double d10 = DECELERATION_RATE;
        return ((double) (mFlingFriction * mPhysicalCoeff)) * Math.exp((d10 / (d10 - 1.0d)) * splineDeceleration);
    }

    public int getVelocityByDistance(double d10) {
        return Math.abs((int) (((Math.exp(getSplineDecelerationByDistance(d10)) * ((double) mFlingFriction)) * ((double) mPhysicalCoeff)) / 0.3499999940395355d));
    }
}
