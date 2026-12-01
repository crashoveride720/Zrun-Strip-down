package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15493b;
import p474m5.InterfaceC15911g;
import p765yn.C20802q;
import p765yn.C20803r;

/* JADX INFO: renamed from: androidx.room.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1198h<T> extends AbstractC1215p0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1198h(AbstractC1189c0 abstractC1189c0) {
        super(abstractC1189c0);
        abstractC1189c0.getClass();
    }

    public abstract void bind(InterfaceC15911g interfaceC15911g, T t10);

    public final void insert(Iterable<? extends T> iterable) {
        iterable.getClass();
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                bind(interfaceC15911gAcquire, it.next());
                interfaceC15911gAcquire.mo75811v0();
            }
            release(interfaceC15911gAcquire);
        } catch (Throwable th2) {
            release(interfaceC15911gAcquire);
            throw th2;
        }
    }

    public final long insertAndReturnId(T t10) {
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            bind(interfaceC15911gAcquire, t10);
            return interfaceC15911gAcquire.mo75811v0();
        } finally {
            release(interfaceC15911gAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<? extends T> collection) {
        collection.getClass();
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            long[] jArr = new long[collection.size()];
            int i10 = 0;
            for (T t10 : collection) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                bind(interfaceC15911gAcquire, t10);
                jArr[i10] = interfaceC15911gAcquire.mo75811v0();
                i10 = i11;
            }
            return jArr;
        } finally {
            release(interfaceC15911gAcquire);
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<? extends T> collection) {
        collection.getClass();
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        Iterator<? extends T> it = collection.iterator();
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i10 = 0; i10 < size; i10++) {
                bind(interfaceC15911gAcquire, it.next());
                lArr[i10] = Long.valueOf(interfaceC15911gAcquire.mo75811v0());
            }
            release(interfaceC15911gAcquire);
            return lArr;
        } catch (Throwable th2) {
            release(interfaceC15911gAcquire);
            throw th2;
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<? extends T> collection) {
        collection.getClass();
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            List listM97716c = C20802q.m97716c();
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                bind(interfaceC15911gAcquire, it.next());
                listM97716c.add(Long.valueOf(interfaceC15911gAcquire.mo75811v0()));
            }
            return C20802q.m97714a(listM97716c);
        } finally {
            release(interfaceC15911gAcquire);
        }
    }

    public final void insert(T[] tArr) {
        tArr.getClass();
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            for (T t10 : tArr) {
                bind(interfaceC15911gAcquire, t10);
                interfaceC15911gAcquire.mo75811v0();
            }
            release(interfaceC15911gAcquire);
        } catch (Throwable th2) {
            release(interfaceC15911gAcquire);
            throw th2;
        }
    }

    public final void insert(T t10) {
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            bind(interfaceC15911gAcquire, t10);
            interfaceC15911gAcquire.mo75811v0();
        } finally {
            release(interfaceC15911gAcquire);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Long[] insertAndReturnIdsArrayBox(T[] tArr) {
        tArr.getClass();
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        Iterator itM79878a = C15493b.m79878a(tArr);
        try {
            int length = tArr.length;
            Long[] lArr = new Long[length];
            for (int i10 = 0; i10 < length; i10++) {
                bind(interfaceC15911gAcquire, itM79878a.next());
                lArr[i10] = Long.valueOf(interfaceC15911gAcquire.mo75811v0());
            }
            release(interfaceC15911gAcquire);
            return lArr;
        } catch (Throwable th2) {
            release(interfaceC15911gAcquire);
            throw th2;
        }
    }

    public final List<Long> insertAndReturnIdsList(T[] tArr) {
        tArr.getClass();
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            List listM97716c = C20802q.m97716c();
            for (T t10 : tArr) {
                bind(interfaceC15911gAcquire, t10);
                listM97716c.add(Long.valueOf(interfaceC15911gAcquire.mo75811v0()));
            }
            return C20802q.m97714a(listM97716c);
        } finally {
            release(interfaceC15911gAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(T[] tArr) {
        tArr.getClass();
        InterfaceC15911g interfaceC15911gAcquire = acquire();
        try {
            long[] jArr = new long[tArr.length];
            int length = tArr.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i11 + 1;
                bind(interfaceC15911gAcquire, tArr[i10]);
                jArr[i11] = interfaceC15911gAcquire.mo75811v0();
                i10++;
                i11 = i12;
            }
            release(interfaceC15911gAcquire);
            return jArr;
        } catch (Throwable th2) {
            release(interfaceC15911gAcquire);
            throw th2;
        }
    }
}
