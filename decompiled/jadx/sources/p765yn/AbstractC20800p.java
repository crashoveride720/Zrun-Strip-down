package p765yn;

import java.util.Iterator;
import p527oo.InterfaceC16999a;

/* JADX INFO: renamed from: yn.p */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20800p implements Iterator<Character>, InterfaceC16999a {
    /* JADX INFO: renamed from: a */
    public abstract char mo91878a();

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Character next() {
        return Character.valueOf(mo91878a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
