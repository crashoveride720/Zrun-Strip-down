package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: renamed from: androidx.core.view.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0808n1 {

    /* JADX INFO: renamed from: androidx.core.view.n1$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m4224a(Window window, boolean z10) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z10 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.n1$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m4225a(Window window, boolean z10) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z10 ? systemUiVisibility & (-257) : systemUiVisibility | 256);
            window.setDecorFitsSystemWindows(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.n1$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static void m4226a(Window window, boolean z10) {
            window.setDecorFitsSystemWindows(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0759b3 m4222a(Window window, View view) {
        return new C0759b3(window, view);
    }

    /* JADX INFO: renamed from: b */
    public static void m4223b(Window window, boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            c.m4226a(window, z10);
        } else if (i10 >= 30) {
            b.m4225a(window, z10);
        } else {
            a.m4224a(window, z10);
        }
    }
}
