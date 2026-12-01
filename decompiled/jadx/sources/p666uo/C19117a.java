package p666uo;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import p614rp.C18248r0;

/* JADX INFO: renamed from: uo.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C19117a<T> implements InterfaceC19125i<T> {

    /* JADX INFO: renamed from: a */
    public final AtomicReference<InterfaceC19125i<T>> f96889a;

    public C19117a(InterfaceC19125i<? extends T> interfaceC19125i) {
        interfaceC19125i.getClass();
        this.f96889a = new AtomicReference<>(interfaceC19125i);
    }

    @Override // p666uo.InterfaceC19125i
    public Iterator<T> iterator() {
        InterfaceC19125i<T> andSet = this.f96889a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        C18248r0.m88772a("This sequence can be consumed only once.");
        return null;
    }
}
