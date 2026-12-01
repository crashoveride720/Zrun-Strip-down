package mp;

import java.util.Collection;
import java.util.Iterator;
import p399ip.InterfaceC14675b;

/* JADX INFO: renamed from: mp.x */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16357x<E, C extends Collection<? extends E>, B> extends AbstractC16353w<E, C, B> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC16357x(InterfaceC14675b<E> interfaceC14675b) {
        super(interfaceC14675b, null);
        interfaceC14675b.getClass();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Iterator<E> mo82152e(C c10) {
        c10.getClass();
        return c10.iterator();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public int mo82153f(C c10) {
        c10.getClass();
        return c10.size();
    }
}
