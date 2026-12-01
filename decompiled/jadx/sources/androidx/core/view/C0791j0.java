package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.core.view.j0 */
/* JADX INFO: loaded from: classes.dex */
public class C0791j0 {

    /* JADX INFO: renamed from: a */
    public int f3790a;

    /* JADX INFO: renamed from: b */
    public int f3791b;

    public C0791j0(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public int m4194a() {
        return this.f3790a | this.f3791b;
    }

    /* JADX INFO: renamed from: b */
    public void m4195b(View view, View view2, int i10) {
        m4196c(view, view2, i10, 0);
    }

    /* JADX INFO: renamed from: c */
    public void m4196c(View view, View view2, int i10, int i11) {
        if (i11 == 1) {
            this.f3791b = i10;
        } else {
            this.f3790a = i10;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4197d(View view) {
        m4198e(view, 0);
    }

    /* JADX INFO: renamed from: e */
    public void m4198e(View view, int i10) {
        if (i10 == 1) {
            this.f3791b = 0;
        } else {
            this.f3790a = 0;
        }
    }
}
