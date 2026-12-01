package kg;

import p416jg.C14892o;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: kg.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15344a<E> extends AbstractC15382m1<E> {

    /* JADX INFO: renamed from: a */
    public final int f82915a;

    /* JADX INFO: renamed from: b */
    public int f82916b;

    public AbstractC15344a(int i10, int i11) {
        C14892o.m77296n(i11, i10);
        this.f82915a = i10;
        this.f82916b = i11;
    }

    /* JADX INFO: renamed from: a */
    public abstract E mo79313a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f82916b < this.f82915a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f82916b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        int i10 = this.f82916b;
        this.f82916b = i10 + 1;
        return mo79313a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f82916b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            C18109a0.m88300a();
            return null;
        }
        int i10 = this.f82916b - 1;
        this.f82916b = i10;
        return mo79313a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f82916b - 1;
    }

    public AbstractC15344a(int i10) {
        this(i10, 0);
    }
}
