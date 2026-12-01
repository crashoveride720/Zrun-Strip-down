package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1154b0 extends RecyclerView.AbstractC1131m {

    /* JADX INFO: renamed from: g */
    public boolean f5220g = true;

    /* JADX INFO: renamed from: A */
    public abstract boolean mo6147A(RecyclerView.AbstractC1122d0 abstractC1122d0);

    /* JADX INFO: renamed from: B */
    public final void m6148B(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        m6156J(abstractC1122d0);
        m5920h(abstractC1122d0);
    }

    /* JADX INFO: renamed from: C */
    public final void m6149C(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        m6157K(abstractC1122d0);
    }

    /* JADX INFO: renamed from: D */
    public final void m6150D(RecyclerView.AbstractC1122d0 abstractC1122d0, boolean z10) {
        m6158L(abstractC1122d0, z10);
        m5920h(abstractC1122d0);
    }

    /* JADX INFO: renamed from: E */
    public final void m6151E(RecyclerView.AbstractC1122d0 abstractC1122d0, boolean z10) {
        m6159M(abstractC1122d0, z10);
    }

    /* JADX INFO: renamed from: F */
    public final void m6152F(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        m6160N(abstractC1122d0);
        m5920h(abstractC1122d0);
    }

    /* JADX INFO: renamed from: G */
    public final void m6153G(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        m6161O(abstractC1122d0);
    }

    /* JADX INFO: renamed from: H */
    public final void m6154H(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        m6162P(abstractC1122d0);
        m5920h(abstractC1122d0);
    }

    /* JADX INFO: renamed from: I */
    public final void m6155I(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        m6163Q(abstractC1122d0);
    }

    /* JADX INFO: renamed from: J */
    public void m6156J(RecyclerView.AbstractC1122d0 abstractC1122d0) {
    }

    /* JADX INFO: renamed from: K */
    public void m6157K(RecyclerView.AbstractC1122d0 abstractC1122d0) {
    }

    /* JADX INFO: renamed from: L */
    public void m6158L(RecyclerView.AbstractC1122d0 abstractC1122d0, boolean z10) {
    }

    /* JADX INFO: renamed from: M */
    public void m6159M(RecyclerView.AbstractC1122d0 abstractC1122d0, boolean z10) {
    }

    /* JADX INFO: renamed from: N */
    public void m6160N(RecyclerView.AbstractC1122d0 abstractC1122d0) {
    }

    /* JADX INFO: renamed from: O */
    public void m6161O(RecyclerView.AbstractC1122d0 abstractC1122d0) {
    }

    /* JADX INFO: renamed from: P */
    public void m6162P(RecyclerView.AbstractC1122d0 abstractC1122d0) {
    }

    /* JADX INFO: renamed from: Q */
    public void m6163Q(RecyclerView.AbstractC1122d0 abstractC1122d0) {
    }

    /* JADX INFO: renamed from: R */
    public void m6164R(boolean z10) {
        this.f5220g = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m
    /* JADX INFO: renamed from: a */
    public boolean mo5914a(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1131m.c cVar, RecyclerView.AbstractC1131m.c cVar2) {
        int i10;
        int i11;
        return (cVar == null || ((i10 = cVar.f5124a) == (i11 = cVar2.f5124a) && cVar.f5125b == cVar2.f5125b)) ? mo6165x(abstractC1122d0) : mo6167z(abstractC1122d0, i10, cVar.f5125b, i11, cVar2.f5125b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m
    /* JADX INFO: renamed from: b */
    public boolean mo5915b(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1, RecyclerView.AbstractC1131m.c cVar, RecyclerView.AbstractC1131m.c cVar2) {
        int i10;
        int i11 = cVar.f5124a;
        int i12 = cVar.f5125b;
        if (abstractC1122d1.shouldIgnore()) {
            i10 = cVar.f5124a;
        } else {
            i10 = cVar2.f5124a;
            cVar = cVar2;
        }
        return mo6166y(abstractC1122d0, abstractC1122d1, i11, i12, i10, cVar.f5125b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m
    /* JADX INFO: renamed from: c */
    public boolean mo5916c(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1131m.c cVar, RecyclerView.AbstractC1131m.c cVar2) {
        int i10 = cVar.f5124a;
        int i11 = cVar.f5125b;
        View view = abstractC1122d0.itemView;
        int left = cVar2 == null ? view.getLeft() : cVar2.f5124a;
        int top = cVar2 == null ? view.getTop() : cVar2.f5125b;
        if (abstractC1122d0.isRemoved() || (i10 == left && i11 == top)) {
            return mo6147A(abstractC1122d0);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo6167z(abstractC1122d0, i10, i11, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m
    /* JADX INFO: renamed from: d */
    public boolean mo5917d(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1131m.c cVar, RecyclerView.AbstractC1131m.c cVar2) {
        int i10 = cVar.f5124a;
        int i11 = cVar2.f5124a;
        if (i10 != i11 || cVar.f5125b != cVar2.f5125b) {
            return mo6167z(abstractC1122d0, i10, cVar.f5125b, i11, cVar2.f5125b);
        }
        m6152F(abstractC1122d0);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m
    /* JADX INFO: renamed from: f */
    public boolean mo5918f(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        return !this.f5220g || abstractC1122d0.isInvalid();
    }

    /* JADX INFO: renamed from: x */
    public abstract boolean mo6165x(RecyclerView.AbstractC1122d0 abstractC1122d0);

    /* JADX INFO: renamed from: y */
    public abstract boolean mo6166y(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1, int i10, int i11, int i12, int i13);

    /* JADX INFO: renamed from: z */
    public abstract boolean mo6167z(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10, int i11, int i12, int i13);
}
