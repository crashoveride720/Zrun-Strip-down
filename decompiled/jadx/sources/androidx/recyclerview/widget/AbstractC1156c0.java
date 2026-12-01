package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.recyclerview.widget.c0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1156c0 extends RecyclerView.AbstractC1137s {

    /* JADX INFO: renamed from: a */
    public RecyclerView f5229a;

    /* JADX INFO: renamed from: b */
    public Scroller f5230b;

    /* JADX INFO: renamed from: c */
    public final RecyclerView.AbstractC1139u f5231c = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.c0$a */
    public class a extends RecyclerView.AbstractC1139u {

        /* JADX INFO: renamed from: b */
        public boolean f5232b = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 == 0 && this.f5232b) {
                this.f5232b = false;
                AbstractC1156c0.this.m6180j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            this.f5232b = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1137s
    /* JADX INFO: renamed from: a */
    public boolean mo5954a(int i10, int i11) {
        RecyclerView.AbstractC1134p layoutManager = this.f5229a.getLayoutManager();
        if (layoutManager == null || this.f5229a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f5229a.getMinFlingVelocity();
        return (Math.abs(i11) > minFlingVelocity || Math.abs(i10) > minFlingVelocity) && m6179i(layoutManager, i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public void m6172b(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f5229a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m6175e();
        }
        this.f5229a = recyclerView;
        if (recyclerView != null) {
            m6178h();
            this.f5230b = new Scroller(this.f5229a.getContext(), new DecelerateInterpolator());
            m6180j();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract int[] mo6173c(RecyclerView.AbstractC1134p abstractC1134p, View view);

    /* JADX INFO: renamed from: d */
    public abstract RecyclerView.AbstractC1144z mo6174d(RecyclerView.AbstractC1134p abstractC1134p);

    /* JADX INFO: renamed from: e */
    public final void m6175e() {
        this.f5229a.removeOnScrollListener(this.f5231c);
        this.f5229a.setOnFlingListener(null);
    }

    /* JADX INFO: renamed from: f */
    public abstract View mo6176f(RecyclerView.AbstractC1134p abstractC1134p);

    /* JADX INFO: renamed from: g */
    public abstract int mo6177g(RecyclerView.AbstractC1134p abstractC1134p, int i10, int i11);

    /* JADX INFO: renamed from: h */
    public final void m6178h() throws IllegalStateException {
        if (this.f5229a.getOnFlingListener() != null) {
            C18248r0.m88772a("An instance of OnFlingListener already set.");
        } else {
            this.f5229a.addOnScrollListener(this.f5231c);
            this.f5229a.setOnFlingListener(this);
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m6179i(RecyclerView.AbstractC1134p abstractC1134p, int i10, int i11) {
        RecyclerView.AbstractC1144z abstractC1144zMo6174d;
        int iMo6177g;
        if (!(abstractC1134p instanceof RecyclerView.AbstractC1144z.b) || (abstractC1144zMo6174d = mo6174d(abstractC1134p)) == null || (iMo6177g = mo6177g(abstractC1134p, i10, i11)) == -1) {
            return false;
        }
        abstractC1144zMo6174d.setTargetPosition(iMo6177g);
        abstractC1134p.startSmoothScroll(abstractC1144zMo6174d);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public void m6180j() {
        RecyclerView.AbstractC1134p layoutManager;
        View viewMo6176f;
        RecyclerView recyclerView = this.f5229a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo6176f = mo6176f(layoutManager)) == null) {
            return;
        }
        int[] iArrMo6173c = mo6173c(layoutManager, viewMo6176f);
        int i10 = iArrMo6173c[0];
        if (i10 == 0 && iArrMo6173c[1] == 0) {
            return;
        }
        this.f5229a.smoothScrollBy(i10, iArrMo6173c[1]);
    }
}
