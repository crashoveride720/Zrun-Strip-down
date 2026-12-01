package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p527oo.InterfaceC16999a;

/* JADX INFO: renamed from: kotlin.jvm.internal.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15491a<T> implements Iterator<T>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public final T[] f83319a;

    /* JADX INFO: renamed from: b */
    public int f83320b;

    public C15491a(T[] tArr) {
        tArr.getClass();
        this.f83319a = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f83320b < this.f83319a.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f83319a;
            int i10 = this.f83320b;
            this.f83320b = i10 + 1;
            return tArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f83320b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
