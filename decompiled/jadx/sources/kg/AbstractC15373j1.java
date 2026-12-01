package kg;

import java.util.Iterator;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.j1 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15373j1<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a */
    public final Iterator<? extends F> f83041a;

    public AbstractC15373j1(Iterator<? extends F> it) {
        this.f83041a = (Iterator) C14892o.m77294l(it);
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo79548a(F f10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f83041a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return mo79548a(this.f83041a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f83041a.remove();
    }
}
