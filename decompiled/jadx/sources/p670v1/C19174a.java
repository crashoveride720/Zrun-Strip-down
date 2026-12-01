package p670v1;

import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: renamed from: v1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C19174a {

    /* JADX INFO: renamed from: v1.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Interpolator m92672a(float f10, float f11, float f12, float f13) {
            return new PathInterpolator(f10, f11, f12, f13);
        }

        /* JADX INFO: renamed from: b */
        public static Interpolator m92673b(Path path) {
            return new PathInterpolator(path);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Interpolator m92670a(float f10, float f11, float f12, float f13) {
        return a.m92672a(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: b */
    public static Interpolator m92671b(Path path) {
        return a.m92673b(path);
    }
}
