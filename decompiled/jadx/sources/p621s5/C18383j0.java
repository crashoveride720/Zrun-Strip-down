package p621s5;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: renamed from: s5.j0 */
/* JADX INFO: loaded from: classes.dex */
public class C18383j0 extends C18379h0 {

    /* JADX INFO: renamed from: f */
    public static boolean f93889f = true;

    /* JADX INFO: renamed from: s5.j0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m89293a(View view, int i10, int i11, int i12, int i13) {
            view.setLeftTopRightBottom(i10, i11, i12, i13);
        }
    }

    @Override // p621s5.C18371d0
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public void mo89193d(View view, int i10, int i11, int i12, int i13) {
        if (f93889f) {
            try {
                a.m89293a(view, i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f93889f = false;
            }
        }
    }
}
