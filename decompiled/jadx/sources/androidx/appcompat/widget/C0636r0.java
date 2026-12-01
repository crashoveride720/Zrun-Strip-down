package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.R$styleable;
import p447l1.C15608c;

/* JADX INFO: renamed from: androidx.appcompat.widget.r0 */
/* JADX INFO: loaded from: classes.dex */
public class C0636r0 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<TypedValue> f2727a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b */
    public static final int[] f2728b = {-16842910};

    /* JADX INFO: renamed from: c */
    public static final int[] f2729c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    public static final int[] f2730d = {R.attr.state_activated};

    /* JADX INFO: renamed from: e */
    public static final int[] f2731e = {R.attr.state_pressed};

    /* JADX INFO: renamed from: f */
    public static final int[] f2732f = {R.attr.state_checked};

    /* JADX INFO: renamed from: g */
    public static final int[] f2733g = {R.attr.state_selected};

    /* JADX INFO: renamed from: h */
    public static final int[] f2734h = {-16842919, -16842908};

    /* JADX INFO: renamed from: i */
    public static final int[] f2735i = new int[0];

    /* JADX INFO: renamed from: j */
    public static final int[] f2736j = new int[1];

    /* JADX INFO: renamed from: a */
    public static void m2754a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R$styleable.AppCompatTheme);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowActionBar)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m2755b(Context context, int i10) {
        ColorStateList colorStateListM2758e = m2758e(context, i10);
        if (colorStateListM2758e != null && colorStateListM2758e.isStateful()) {
            return colorStateListM2758e.getColorForState(f2728b, colorStateListM2758e.getDefaultColor());
        }
        TypedValue typedValueM2759f = m2759f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueM2759f, true);
        return m2757d(context, i10, typedValueM2759f.getFloat());
    }

    /* JADX INFO: renamed from: c */
    public static int m2756c(Context context, int i10) {
        int[] iArr = f2736j;
        iArr[0] = i10;
        C0646w0 c0646w0M2774u = C0646w0.m2774u(context, null, iArr);
        try {
            return c0646w0M2774u.m2777b(0, 0);
        } finally {
            c0646w0M2774u.m2796x();
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m2757d(Context context, int i10, float f10) {
        int iM2756c = m2756c(context, i10);
        return C15608c.m80130k(iM2756c, Math.round(Color.alpha(iM2756c) * f10));
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m2758e(Context context, int i10) {
        int[] iArr = f2736j;
        iArr[0] = i10;
        C0646w0 c0646w0M2774u = C0646w0.m2774u(context, null, iArr);
        try {
            return c0646w0M2774u.m2778c(0);
        } finally {
            c0646w0M2774u.m2796x();
        }
    }

    /* JADX INFO: renamed from: f */
    public static TypedValue m2759f() {
        ThreadLocal<TypedValue> threadLocal = f2727a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
