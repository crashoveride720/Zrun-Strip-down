package p629t0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: t0.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18570g {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m89983a(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
