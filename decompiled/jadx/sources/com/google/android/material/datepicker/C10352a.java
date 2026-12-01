package com.google.android.material.datepicker;

import ag.C0214h;
import ag.C0218l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.core.view.C0762c1;
import com.google.android.material.R$styleable;
import p630t1.C18595i;
import p731xf.C20156c;

/* JADX INFO: renamed from: com.google.android.material.datepicker.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C10352a {

    /* JADX INFO: renamed from: a */
    public final Rect f62782a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f62783b;

    /* JADX INFO: renamed from: c */
    public final ColorStateList f62784c;

    /* JADX INFO: renamed from: d */
    public final ColorStateList f62785d;

    /* JADX INFO: renamed from: e */
    public final int f62786e;

    /* JADX INFO: renamed from: f */
    public final C0218l f62787f;

    public C10352a(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, C0218l c0218l, Rect rect) {
        C18595i.m90004d(rect.left);
        C18595i.m90004d(rect.top);
        C18595i.m90004d(rect.right);
        C18595i.m90004d(rect.bottom);
        this.f62782a = rect;
        this.f62783b = colorStateList2;
        this.f62784c = colorStateList;
        this.f62785d = colorStateList3;
        this.f62786e = i10;
        this.f62787f = c0218l;
    }

    /* JADX INFO: renamed from: a */
    public static C10352a m60326a(Context context, int i10) {
        C18595i.m90002b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, R$styleable.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListM95361a = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListM95361a2 = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListM95361a3 = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MaterialCalendarItem_itemStrokeWidth, 0);
        C0218l c0218lM1053m = C0218l.m1010b(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendarItem_itemShapeAppearanceOverlay, 0)).m1053m();
        typedArrayObtainStyledAttributes.recycle();
        return new C10352a(colorStateListM95361a, colorStateListM95361a2, colorStateListM95361a3, dimensionPixelSize, c0218lM1053m, rect);
    }

    /* JADX INFO: renamed from: b */
    public int m60327b() {
        return this.f62782a.bottom;
    }

    /* JADX INFO: renamed from: c */
    public int m60328c() {
        return this.f62782a.top;
    }

    /* JADX INFO: renamed from: d */
    public void m60329d(TextView textView) {
        m60330e(textView, null, null);
    }

    /* JADX INFO: renamed from: e */
    public void m60330e(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        C0214h c0214h = new C0214h();
        C0214h c0214h2 = new C0214h();
        c0214h.setShapeAppearanceModel(this.f62787f);
        c0214h2.setShapeAppearanceModel(this.f62787f);
        if (colorStateList == null) {
            colorStateList = this.f62784c;
        }
        c0214h.m966b0(colorStateList);
        c0214h.m977i0(this.f62786e, this.f62785d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f62783b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f62783b.withAlpha(30), c0214h, c0214h2);
        Rect rect = this.f62782a;
        C0762c1.m4027s0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
