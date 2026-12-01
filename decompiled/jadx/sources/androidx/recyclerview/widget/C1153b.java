package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1153b implements InterfaceC1173r {

    /* JADX INFO: renamed from: a */
    public final RecyclerView.AbstractC1126h f5219a;

    public C1153b(RecyclerView.AbstractC1126h abstractC1126h) {
        this.f5219a = abstractC1126h;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1173r
    /* JADX INFO: renamed from: a */
    public void mo6143a(int i10, int i11) {
        this.f5219a.notifyItemRangeInserted(i10, i11);
    }

    @Override // androidx.recyclerview.widget.InterfaceC1173r
    /* JADX INFO: renamed from: b */
    public void mo6144b(int i10, int i11) {
        this.f5219a.notifyItemRangeRemoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.InterfaceC1173r
    /* JADX INFO: renamed from: c */
    public void mo6145c(int i10, int i11, Object obj) {
        this.f5219a.notifyItemRangeChanged(i10, i11, obj);
    }

    @Override // androidx.recyclerview.widget.InterfaceC1173r
    /* JADX INFO: renamed from: d */
    public void mo6146d(int i10, int i11) {
        this.f5219a.notifyItemMoved(i10, i11);
    }
}
