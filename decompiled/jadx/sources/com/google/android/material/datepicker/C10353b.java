package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import p731xf.C20155b;
import p731xf.C20156c;

/* JADX INFO: renamed from: com.google.android.material.datepicker.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C10353b {

    /* JADX INFO: renamed from: a */
    public final C10352a f62788a;

    /* JADX INFO: renamed from: b */
    public final C10352a f62789b;

    /* JADX INFO: renamed from: c */
    public final C10352a f62790c;

    /* JADX INFO: renamed from: d */
    public final C10352a f62791d;

    /* JADX INFO: renamed from: e */
    public final C10352a f62792e;

    /* JADX INFO: renamed from: f */
    public final C10352a f62793f;

    /* JADX INFO: renamed from: g */
    public final C10352a f62794g;

    /* JADX INFO: renamed from: h */
    public final Paint f62795h;

    public C10353b(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C20155b.m95358d(context, R$attr.materialCalendarStyle, C10361j.class.getCanonicalName()), R$styleable.MaterialCalendar);
        this.f62788a = C10352a.m60326a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayStyle, 0));
        this.f62794g = C10352a.m60326a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayInvalidStyle, 0));
        this.f62789b = C10352a.m60326a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_daySelectedStyle, 0));
        this.f62790c = C10352a.m60326a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList colorStateListM95361a = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendar_rangeFillColor);
        this.f62791d = C10352a.m60326a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearStyle, 0));
        this.f62792e = C10352a.m60326a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearSelectedStyle, 0));
        this.f62793f = C10352a.m60326a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.f62795h = paint;
        paint.setColor(colorStateListM95361a.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
