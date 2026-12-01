package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView.AbstractC1122d0;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1172q<T, VH extends RecyclerView.AbstractC1122d0> extends RecyclerView.AbstractC1126h<VH> {

    /* JADX INFO: renamed from: q */
    public final C1157d<T> f5469q;

    /* JADX INFO: renamed from: r */
    public final C1157d.b<T> f5470r;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.q$a */
    public class a implements C1157d.b<T> {
        public a() {
        }

        @Override // androidx.recyclerview.widget.C1157d.b
        /* JADX INFO: renamed from: a */
        public void mo6187a(List<T> list, List<T> list2) {
            AbstractC1172q.this.m6357b(list, list2);
        }
    }

    public AbstractC1172q(C1163h.f<T> fVar) {
        a aVar = new a();
        this.f5470r = aVar;
        C1157d<T> c1157d = new C1157d<>(new C1153b(this), new C1155c.a(fVar).m6171a());
        this.f5469q = c1157d;
        c1157d.m6181a(aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m6357b(List<T> list, List<T> list2) {
    }

    /* JADX INFO: renamed from: c */
    public void m6358c(List<T> list) {
        this.f5469q.m6185e(list);
    }

    public T getItem(int i10) {
        return this.f5469q.m6182b().get(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f5469q.m6182b().size();
    }
}
