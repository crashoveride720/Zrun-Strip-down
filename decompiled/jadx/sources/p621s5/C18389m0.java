package p621s5;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: renamed from: s5.m0 */
/* JADX INFO: loaded from: classes.dex */
public class C18389m0 extends C18387l0 {
    @Override // p621s5.C18371d0
    /* JADX INFO: renamed from: b */
    public float mo89191b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p621s5.C18383j0, p621s5.C18371d0
    /* JADX INFO: renamed from: d */
    public void mo89193d(View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // p621s5.C18371d0
    /* JADX INFO: renamed from: e */
    public void mo89194e(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // p621s5.C18387l0, p621s5.C18371d0
    /* JADX INFO: renamed from: f */
    public void mo89195f(View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // p621s5.C18379h0, p621s5.C18371d0
    /* JADX INFO: renamed from: g */
    public void mo89196g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p621s5.C18379h0, p621s5.C18371d0
    /* JADX INFO: renamed from: h */
    public void mo89197h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
