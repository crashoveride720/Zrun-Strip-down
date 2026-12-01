package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.C0646w0;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import org.bouncycastle.math.C17283a;
import p490n6.C16412h0;
import p731xf.C20155b;

/* JADX INFO: renamed from: com.google.android.material.internal.t */
/* JADX INFO: loaded from: classes4.dex */
public final class C10409t {

    /* JADX INFO: renamed from: a */
    public static final int[] f63223a = {R$attr.colorPrimary};

    /* JADX INFO: renamed from: b */
    public static final int[] f63224b = {R$attr.colorPrimaryVariant};

    /* JADX INFO: renamed from: a */
    public static void m60764a(Context context) {
        m60768e(context, f63223a, "Theme.AppCompat");
    }

    /* JADX INFO: renamed from: b */
    public static void m60765b(Context context, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ThemeEnforcement, i10, i11);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ThemeEnforcement_enforceMaterialTheme, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z10) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R$attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m60766c(context);
            }
        }
        m60764a(context);
    }

    /* JADX INFO: renamed from: c */
    public static void m60766c(Context context) {
        m60768e(context, f63224b, "Theme.MaterialComponents");
    }

    /* JADX INFO: renamed from: d */
    public static void m60767d(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        boolean zM60769f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ThemeEnforcement, i10, i11);
        if (!typedArrayObtainStyledAttributes.getBoolean(R$styleable.ThemeEnforcement_enforceTextAppearance, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zM60769f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.ThemeEnforcement_android_textAppearance, -1) != -1;
        } else {
            zM60769f = m60769f(context, attributeSet, iArr, i10, i11, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (zM60769f) {
            return;
        }
        C16412h0.m82600a("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
    }

    /* JADX INFO: renamed from: e */
    public static void m60768e(Context context, int[] iArr, String str) {
        if (m60771h(context, iArr)) {
            return;
        }
        C17283a.m84787a("The style on this component requires your app theme to be ", str, " (or a descendant).");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m60769f(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
        for (int i12 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i12, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m60770g(Context context) {
        return C20155b.m95356b(context, R$attr.isMaterial3Theme, false);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m60771h(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static TypedArray m60772i(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        m60765b(context, attributeSet, i10, i11);
        m60767d(context, attributeSet, iArr, i10, i11, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
    }

    /* JADX INFO: renamed from: j */
    public static C0646w0 m60773j(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        m60765b(context, attributeSet, i10, i11);
        m60767d(context, attributeSet, iArr, i10, i11, iArr2);
        return C0646w0.m2775v(context, attributeSet, iArr, i10, i11);
    }
}
