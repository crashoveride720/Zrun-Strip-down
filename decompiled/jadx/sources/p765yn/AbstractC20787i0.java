package p765yn;

import java.util.Iterator;
import p527oo.InterfaceC16999a;

/* JADX INFO: renamed from: yn.i0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20787i0 implements Iterator<Integer>, InterfaceC16999a {
    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Integer next() {
        return Integer.valueOf(nextInt());
    }

    public abstract int nextInt();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
