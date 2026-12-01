package androidx.appcompat.widget;

import android.R;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: renamed from: androidx.appcompat.widget.f0 */
/* JADX INFO: loaded from: classes.dex */
public class C0612f0 {

    /* JADX INFO: renamed from: a */
    public static final int[] f2539a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b */
    public static final int[] f2540b = new int[0];

    /* JADX INFO: renamed from: c */
    public static final Rect f2541c = new Rect();

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static boolean m2537a(Drawable drawable) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static void m2538b(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || i10 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        m2539c(drawable);
    }

    /* JADX INFO: renamed from: c */
    public static void m2539c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f2539a);
        } else {
            drawable.setState(f2540b);
        }
        drawable.setState(state);
    }

    /* JADX INFO: renamed from: d */
    public static PorterDuff.Mode m2540d(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
