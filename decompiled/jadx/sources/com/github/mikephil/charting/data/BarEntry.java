package com.github.mikephil.charting.data;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import com.zijun.voicelib.llm.LlmConfig;
import p479mb.C15949i;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ParcelCreator"})
public class BarEntry extends Entry {
    private float mNegativeSum;
    private float mPositiveSum;
    private C15949i[] mRanges;
    private float[] mYVals;

    public BarEntry(float f10, float[] fArr) {
        super(f10, calcSum(fArr));
        this.mYVals = fArr;
        calcPosNegSum();
        calcRanges();
    }

    private void calcPosNegSum() {
        float[] fArr = this.mYVals;
        if (fArr == null) {
            this.mNegativeSum = LlmConfig.TEMPERATURE_MIN;
            this.mPositiveSum = LlmConfig.TEMPERATURE_MIN;
            return;
        }
        float fAbs = 0.0f;
        float f10 = 0.0f;
        for (float f11 : fArr) {
            if (f11 <= LlmConfig.TEMPERATURE_MIN) {
                fAbs += Math.abs(f11);
            } else {
                f10 += f11;
            }
        }
        this.mNegativeSum = fAbs;
        this.mPositiveSum = f10;
    }

    private static float calcSum(float[] fArr) {
        float f10 = LlmConfig.TEMPERATURE_MIN;
        if (fArr == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        for (float f11 : fArr) {
            f10 += f11;
        }
        return f10;
    }

    public void calcRanges() {
        float[] yVals = getYVals();
        if (yVals == null || yVals.length == 0) {
            return;
        }
        this.mRanges = new C15949i[yVals.length];
        float f10 = -getNegativeSum();
        int i10 = 0;
        float f11 = 0.0f;
        while (true) {
            C15949i[] c15949iArr = this.mRanges;
            if (i10 >= c15949iArr.length) {
                return;
            }
            float f12 = yVals[i10];
            if (f12 < LlmConfig.TEMPERATURE_MIN) {
                float f13 = f10 - f12;
                c15949iArr[i10] = new C15949i(f10, f13);
                f10 = f13;
            } else {
                float f14 = f12 + f11;
                c15949iArr[i10] = new C15949i(f11, f14);
                f11 = f14;
            }
            i10++;
        }
    }

    @Override // com.github.mikephil.charting.data.Entry
    public BarEntry copy() {
        BarEntry barEntry = new BarEntry(getX(), getY(), getData());
        barEntry.setVals(this.mYVals);
        return barEntry;
    }

    @Deprecated
    public float getBelowSum(int i10) {
        return getSumBelow(i10);
    }

    public float getNegativeSum() {
        return this.mNegativeSum;
    }

    public float getPositiveSum() {
        return this.mPositiveSum;
    }

    public C15949i[] getRanges() {
        return this.mRanges;
    }

    public float getSumBelow(int i10) {
        float[] fArr = this.mYVals;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        if (fArr == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        for (int length = fArr.length - 1; length > i10 && length >= 0; length--) {
            f10 += this.mYVals[length];
        }
        return f10;
    }

    @Override // p436kb.AbstractC15277e
    public float getY() {
        return super.getY();
    }

    public float[] getYVals() {
        return this.mYVals;
    }

    public boolean isStacked() {
        return this.mYVals != null;
    }

    public void setVals(float[] fArr) {
        setY(calcSum(fArr));
        this.mYVals = fArr;
        calcPosNegSum();
        calcRanges();
    }

    public BarEntry(float f10, float f11, Object obj) {
        super(f10, f11, obj);
    }

    public BarEntry(float f10, float f11, Drawable drawable) {
        super(f10, f11, drawable);
    }

    public BarEntry(float f10, float f11, Drawable drawable, Object obj) {
        super(f10, f11, drawable, obj);
    }

    public BarEntry(float f10, float f11) {
        super(f10, f11);
    }

    public BarEntry(float f10, float[] fArr, Object obj) {
        super(f10, calcSum(fArr), obj);
        this.mYVals = fArr;
        calcPosNegSum();
        calcRanges();
    }

    public BarEntry(float f10, float[] fArr, Drawable drawable) {
        super(f10, calcSum(fArr), drawable);
        this.mYVals = fArr;
        calcPosNegSum();
        calcRanges();
    }

    public BarEntry(float f10, float[] fArr, Drawable drawable, Object obj) {
        super(f10, calcSum(fArr), drawable, obj);
        this.mYVals = fArr;
        calcPosNegSum();
        calcRanges();
    }
}
