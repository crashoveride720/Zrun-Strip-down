package androidx.room;

import java.util.Iterator;
import p474m5.InterfaceC15911g;

/* JADX INFO: renamed from: androidx.room.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1194f<T> extends AbstractC1215p0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1194f(AbstractC1189c0 abstractC1189c0) {
        super(abstractC1189c0);
        abstractC1189c0.getClass();
    }

    public abstract void bind(InterfaceC15911g interfaceC15911g, T t10);

    @Override // androidx.room.AbstractC1215p0
    public abstract String createQuery();

    public final int handle(T t10) {
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            bind(interfaceC15911gAcquire, t10);
            return interfaceC15911gAcquire.mo75807B();
        } finally {
            release(interfaceC15911gAcquire);
        }
    }

    public final int handleMultiple(Iterable<? extends T> iterable) {
        iterable.getClass();
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            Iterator<? extends T> it = iterable.iterator();
            int iMo75807B = 0;
            while (it.hasNext()) {
                bind(interfaceC15911gAcquire, it.next());
                iMo75807B += interfaceC15911gAcquire.mo75807B();
            }
            release(interfaceC15911gAcquire);
            return iMo75807B;
        } catch (Throwable th2) {
            release(interfaceC15911gAcquire);
            throw th2;
        }
    }

    public final int handleMultiple(T[] tArr) {
        tArr.getClass();
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            int iMo75807B = 0;
            for (T t10 : tArr) {
                bind(interfaceC15911gAcquire, t10);
                iMo75807B += interfaceC15911gAcquire.mo75807B();
            }
            release(interfaceC15911gAcquire);
            return iMo75807B;
        } catch (Throwable th2) {
            release(interfaceC15911gAcquire);
            throw th2;
        }
    }
}
