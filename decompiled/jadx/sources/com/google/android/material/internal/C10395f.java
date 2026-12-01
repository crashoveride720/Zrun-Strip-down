package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0762c1;
import androidx.core.view.C0842w;
import com.google.android.material.R$id;

/* JADX INFO: renamed from: com.google.android.material.internal.f */
/* JADX INFO: loaded from: classes4.dex */
public class C10395f extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public int f63131a;

    /* JADX INFO: renamed from: b */
    public int f63132b;

    /* JADX INFO: renamed from: c */
    public boolean f63133c;

    /* JADX INFO: renamed from: d */
    public int f63134d;

    /* JADX INFO: renamed from: a */
    public static int m60665a(int i10, int i11, int i12) {
        if (i11 != Integer.MIN_VALUE) {
            return i11 != 1073741824 ? i12 : i10;
        }
        return Math.min(i12, i10);
    }

    /* JADX INFO: renamed from: b */
    public int m60666b(View view) {
        Object tag = view.getTag(R$id.row_index_key);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo60667c() {
        return this.f63133c;
    }

    public int getItemSpacing() {
        return this.f63132b;
    }

    public int getLineSpacing() {
        return this.f63131a;
    }

    public int getRowCount() {
        return this.f63134d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iM4317a;
        int iM4318b;
        if (getChildCount() == 0) {
            this.f63134d = 0;
            return;
        }
        this.f63134d = 1;
        boolean z11 = C0762c1.m3952A(this) == 1;
        int paddingRight = z11 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z11 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i14 = (i12 - i10) - paddingLeft;
        int measuredWidth = paddingRight;
        int i15 = paddingTop;
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(R$id.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iM4318b = C0842w.m4318b(marginLayoutParams);
                    iM4317a = C0842w.m4317a(marginLayoutParams);
                } else {
                    iM4317a = 0;
                    iM4318b = 0;
                }
                int measuredWidth2 = measuredWidth + iM4318b + childAt.getMeasuredWidth();
                if (!this.f63133c && measuredWidth2 > i14) {
                    i15 = this.f63131a + paddingTop;
                    this.f63134d++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(R$id.row_index_key, Integer.valueOf(this.f63134d - 1));
                int i17 = measuredWidth + iM4318b;
                int measuredWidth3 = childAt.getMeasuredWidth() + i17;
                int measuredHeight = childAt.getMeasuredHeight() + i15;
                if (z11) {
                    childAt.layout(i14 - measuredWidth3, i15, (i14 - measuredWidth) - iM4318b, measuredHeight);
                } else {
                    childAt.layout(i17, i15, measuredWidth3, measuredHeight);
                }
                measuredWidth += iM4318b + iM4317a + childAt.getMeasuredWidth() + this.f63132b;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i14 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i14 - getPaddingRight();
        int i15 = paddingTop;
        int i16 = 0;
        for (int i17 = 0; i17 < getChildCount(); i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i10, i11);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i12 = marginLayoutParams.leftMargin;
                    i13 = marginLayoutParams.rightMargin;
                } else {
                    i12 = 0;
                    i13 = 0;
                }
                int i18 = paddingLeft2;
                if (paddingLeft2 + i12 + childAt.getMeasuredWidth() <= paddingRight || mo60667c()) {
                    paddingLeft = i18;
                } else {
                    paddingLeft = getPaddingLeft();
                    i15 = this.f63131a + paddingTop;
                }
                int measuredWidth = paddingLeft + i12 + childAt.getMeasuredWidth();
                int measuredHeight = i15 + childAt.getMeasuredHeight();
                if (measuredWidth > i16) {
                    i16 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i12 + i13 + childAt.getMeasuredWidth() + this.f63132b;
                if (i17 == getChildCount() - 1) {
                    i16 += i13;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(m60665a(size, mode, i16 + getPaddingRight()), m60665a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    public void setItemSpacing(int i10) {
        this.f63132b = i10;
    }

    public void setLineSpacing(int i10) {
        this.f63131a = i10;
    }

    public void setSingleLine(boolean z10) {
        this.f63133c = z10;
    }
}
