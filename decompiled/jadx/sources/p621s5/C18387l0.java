package p621s5;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: renamed from: s5.l0 */
/* JADX INFO: loaded from: classes.dex */
public class C18387l0 extends C18383j0 {

    /* JADX INFO: renamed from: g */
    public static boolean f93891g = true;

    /* JADX INFO: renamed from: s5.l0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m89295a(View view, int i10) {
            view.setTransitionVisibility(i10);
        }
    }

    @Override // p621s5.C18371d0
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: f */
    public void mo89195f(View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo89195f(view, i10);
        } else if (f93891g) {
            try {
                a.m89295a(view, i10);
            } catch (NoSuchMethodError unused) {
                f93891g = false;
            }
        }
    }
}
