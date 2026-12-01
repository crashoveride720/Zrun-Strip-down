package androidx.core.view;

import android.os.Build;
import android.view.DisplayCutout;
import p630t1.C18589c;

/* JADX INFO: renamed from: androidx.core.view.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0822r {

    /* JADX INFO: renamed from: a */
    public final DisplayCutout f3842a;

    /* JADX INFO: renamed from: androidx.core.view.r$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m4283a(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        /* JADX INFO: renamed from: b */
        public static int m4284b(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        /* JADX INFO: renamed from: c */
        public static int m4285c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        /* JADX INFO: renamed from: d */
        public static int m4286d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    public C0822r(DisplayCutout displayCutout) {
        this.f3842a = displayCutout;
    }

    /* JADX INFO: renamed from: e */
    public static C0822r m4278e(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C0822r(displayCutout);
    }

    /* JADX INFO: renamed from: a */
    public int m4279a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m4283a(this.f3842a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public int m4280b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m4284b(this.f3842a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public int m4281c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m4285c(this.f3842a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int m4282d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m4286d(this.f3842a);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0822r.class != obj.getClass()) {
            return false;
        }
        return C18589c.m89993a(this.f3842a, ((C0822r) obj).f3842a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f3842a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f3842a + "}";
    }
}
