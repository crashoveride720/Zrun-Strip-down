package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C1152a0 {
    /* JADX INFO: renamed from: a */
    public static int m6140a(RecyclerView.C1116a0 c1116a0, AbstractC1175t abstractC1175t, View view, View view2, RecyclerView.AbstractC1134p abstractC1134p, boolean z10) {
        if (abstractC1134p.getChildCount() == 0 || c1116a0.m5868b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(abstractC1134p.getPosition(view) - abstractC1134p.getPosition(view2)) + 1;
        }
        return Math.min(abstractC1175t.mo6378n(), abstractC1175t.mo6368d(view2) - abstractC1175t.mo6371g(view));
    }

    /* JADX INFO: renamed from: b */
    public static int m6141b(RecyclerView.C1116a0 c1116a0, AbstractC1175t abstractC1175t, View view, View view2, RecyclerView.AbstractC1134p abstractC1134p, boolean z10, boolean z11) {
        if (abstractC1134p.getChildCount() == 0 || c1116a0.m5868b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (c1116a0.m5868b() - Math.max(abstractC1134p.getPosition(view), abstractC1134p.getPosition(view2))) - 1) : Math.max(0, Math.min(abstractC1134p.getPosition(view), abstractC1134p.getPosition(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(abstractC1175t.mo6368d(view2) - abstractC1175t.mo6371g(view)) / (Math.abs(abstractC1134p.getPosition(view) - abstractC1134p.getPosition(view2)) + 1))) + (abstractC1175t.mo6377m() - abstractC1175t.mo6371g(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: c */
    public static int m6142c(RecyclerView.C1116a0 c1116a0, AbstractC1175t abstractC1175t, View view, View view2, RecyclerView.AbstractC1134p abstractC1134p, boolean z10) {
        if (abstractC1134p.getChildCount() == 0 || c1116a0.m5868b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return c1116a0.m5868b();
        }
        return (int) (((abstractC1175t.mo6368d(view2) - abstractC1175t.mo6371g(view)) / (Math.abs(abstractC1134p.getPosition(view) - abstractC1134p.getPosition(view2)) + 1)) * c1116a0.m5868b());
    }
}
