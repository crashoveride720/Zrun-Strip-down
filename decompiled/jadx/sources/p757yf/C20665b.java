package p757yf;

import android.R;
import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import p447l1.C15608c;

/* JADX INFO: renamed from: yf.b */
/* JADX INFO: loaded from: classes4.dex */
public class C20665b {

    /* JADX INFO: renamed from: a */
    public static final boolean f101536a = true;

    /* JADX INFO: renamed from: b */
    public static final int[] f101537b = {R.attr.state_pressed};

    /* JADX INFO: renamed from: c */
    public static final int[] f101538c = {R.attr.state_hovered, R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    public static final int[] f101539d = {R.attr.state_focused};

    /* JADX INFO: renamed from: e */
    public static final int[] f101540e = {R.attr.state_hovered};

    /* JADX INFO: renamed from: f */
    public static final int[] f101541f = {R.attr.state_selected, R.attr.state_pressed};

    /* JADX INFO: renamed from: g */
    public static final int[] f101542g = {R.attr.state_selected, R.attr.state_hovered, R.attr.state_focused};

    /* JADX INFO: renamed from: h */
    public static final int[] f101543h = {R.attr.state_selected, R.attr.state_focused};

    /* JADX INFO: renamed from: i */
    public static final int[] f101544i = {R.attr.state_selected, R.attr.state_hovered};

    /* JADX INFO: renamed from: j */
    public static final int[] f101545j = {R.attr.state_selected};

    /* JADX INFO: renamed from: k */
    public static final int[] f101546k = {R.attr.state_enabled, R.attr.state_pressed};

    /* JADX INFO: renamed from: l */
    public static final String f101547l = C20665b.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public static ColorStateList m97266a(ColorStateList colorStateList) {
        if (f101536a) {
            int[] iArr = f101539d;
            return new ColorStateList(new int[][]{f101545j, iArr, StateSet.NOTHING}, new int[]{m97268c(colorStateList, f101541f), m97268c(colorStateList, iArr), m97268c(colorStateList, f101537b)});
        }
        int[] iArr2 = f101541f;
        int[] iArr3 = f101542g;
        int[] iArr4 = f101543h;
        int[] iArr5 = f101544i;
        int[] iArr6 = f101537b;
        int[] iArr7 = f101538c;
        int[] iArr8 = f101539d;
        int[] iArr9 = f101540e;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, f101545j, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{m97268c(colorStateList, iArr2), m97268c(colorStateList, iArr3), m97268c(colorStateList, iArr4), m97268c(colorStateList, iArr5), 0, m97268c(colorStateList, iArr6), m97268c(colorStateList, iArr7), m97268c(colorStateList, iArr8), m97268c(colorStateList, iArr9), 0});
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: b */
    public static int m97267b(int i10) {
        return C15608c.m80130k(i10, Math.min(Color.alpha(i10) * 2, 255));
    }

    /* JADX INFO: renamed from: c */
    public static int m97268c(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f101536a ? m97267b(colorForState) : colorForState;
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m97269d(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f101546k, 0)) != 0) {
            Log.w(f101547l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m97270e(int[] iArr) {
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 : iArr) {
            if (i10 == 16842910) {
                z10 = true;
            } else if (i10 == 16842908 || i10 == 16842919 || i10 == 16843623) {
                z11 = true;
            }
        }
        return z10 && z11;
    }
}
