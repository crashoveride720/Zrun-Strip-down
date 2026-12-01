package p621s5;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;

/* JADX INFO: renamed from: s5.z */
/* JADX INFO: loaded from: classes.dex */
public class C18403z {

    /* JADX INFO: renamed from: a */
    public static boolean f93938a = true;

    /* JADX INFO: renamed from: s5.z$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m89333a(ViewGroup viewGroup, int i10) {
            return viewGroup.getChildDrawingOrder(i10);
        }

        /* JADX INFO: renamed from: b */
        public static void m89334b(ViewGroup viewGroup, boolean z10) {
            viewGroup.suppressLayout(z10);
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    public static void m89331a(ViewGroup viewGroup, boolean z10) {
        if (f93938a) {
            try {
                a.m89334b(viewGroup, z10);
            } catch (NoSuchMethodError unused) {
                f93938a = false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m89332b(ViewGroup viewGroup, boolean z10) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.m89334b(viewGroup, z10);
        } else {
            m89331a(viewGroup, z10);
        }
    }
}
