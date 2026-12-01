package p020ap;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: ap.l */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C1316l {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m7120a(AtomicReferenceArray atomicReferenceArray, int i10, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i10, obj, obj2)) {
            if (atomicReferenceArray.get(i10) != obj) {
                return false;
            }
        }
        return true;
    }
}
