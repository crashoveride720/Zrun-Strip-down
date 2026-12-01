package p333ff;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p427k2.C15187a;
import p427k2.C15188b;
import p427k2.C15189c;

/* JADX INFO: renamed from: ff.a */
/* JADX INFO: loaded from: classes4.dex */
public class C13670a {

    /* JADX INFO: renamed from: a */
    public static final TimeInterpolator f76473a = new LinearInterpolator();

    /* JADX INFO: renamed from: b */
    public static final TimeInterpolator f76474b = new C15188b();

    /* JADX INFO: renamed from: c */
    public static final TimeInterpolator f76475c = new C15187a();

    /* JADX INFO: renamed from: d */
    public static final TimeInterpolator f76476d = new C15189c();

    /* JADX INFO: renamed from: e */
    public static final TimeInterpolator f76477e = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public static float m72986a(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    /* JADX INFO: renamed from: b */
    public static float m72987b(float f10, float f11, float f12, float f13, float f14) {
        if (f14 <= f12) {
            return f10;
        }
        return f14 >= f13 ? f11 : m72986a(f10, f11, (f14 - f12) / (f13 - f12));
    }

    /* JADX INFO: renamed from: c */
    public static int m72988c(int i10, int i11, float f10) {
        return i10 + Math.round(f10 * (i11 - i10));
    }
}
