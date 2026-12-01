package p621s5;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: renamed from: s5.h0 */
/* JADX INFO: loaded from: classes.dex */
public class C18379h0 extends C18371d0 {

    /* JADX INFO: renamed from: d */
    public static boolean f93820d = true;

    /* JADX INFO: renamed from: e */
    public static boolean f93821e = true;

    /* JADX INFO: renamed from: s5.h0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m89210a(View view, Matrix matrix) {
            view.setAnimationMatrix(matrix);
        }

        /* JADX INFO: renamed from: b */
        public static void m89211b(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }

        /* JADX INFO: renamed from: c */
        public static void m89212c(View view, Matrix matrix) {
            view.transformMatrixToLocal(matrix);
        }
    }

    @Override // p621s5.C18371d0
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: g */
    public void mo89196g(View view, Matrix matrix) {
        if (f93820d) {
            try {
                a.m89211b(view, matrix);
            } catch (NoSuchMethodError unused) {
                f93820d = false;
            }
        }
    }

    @Override // p621s5.C18371d0
    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: h */
    public void mo89197h(View view, Matrix matrix) {
        if (f93821e) {
            try {
                a.m89212c(view, matrix);
            } catch (NoSuchMethodError unused) {
                f93821e = false;
            }
        }
    }
}
