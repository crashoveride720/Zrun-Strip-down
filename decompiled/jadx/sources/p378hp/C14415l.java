package p378hp;

import p290dp.C13185e0;
import p290dp.C13191h0;

/* JADX INFO: renamed from: hp.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C14415l {

    /* JADX INFO: renamed from: a */
    public static final int f79224a = C13191h0.m70862e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b */
    public static final C13185e0 f79225b = new C13185e0("PERMIT");

    /* JADX INFO: renamed from: c */
    public static final C13185e0 f79226c = new C13185e0("TAKEN");

    /* JADX INFO: renamed from: d */
    public static final C13185e0 f79227d = new C13185e0("BROKEN");

    /* JADX INFO: renamed from: e */
    public static final C13185e0 f79228e = new C13185e0("CANCELLED");

    /* JADX INFO: renamed from: f */
    public static final int f79229f = C13191h0.m70862e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: renamed from: a */
    public static final InterfaceC14411h m75313a(int i10, int i11) {
        return new C14414k(i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC14411h m75314b(int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m75313a(i10, i11);
    }

    /* JADX INFO: renamed from: j */
    public static final C14416m m75322j(long j10, C14416m c14416m) {
        return new C14416m(j10, c14416m, 0);
    }
}
