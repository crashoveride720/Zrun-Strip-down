package p782ze;

import retrofit2.C18109a0;

/* JADX INFO: renamed from: ze.v */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC21245v extends AbstractC21236m {

    /* JADX INFO: renamed from: a */
    public final int f102972a;

    /* JADX INFO: renamed from: b */
    public int f102973b;

    public AbstractC21245v(int i10, int i11) {
        C21242s.m99058c(i11, i10, "index");
        this.f102972a = i10;
        this.f102973b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo99040a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f102973b < this.f102972a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f102973b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        int i10 = this.f102973b;
        this.f102973b = i10 + 1;
        return mo99040a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f102973b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            C18109a0.m88300a();
            return null;
        }
        int i10 = this.f102973b - 1;
        this.f102973b = i10;
        return mo99040a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f102973b - 1;
    }
}
