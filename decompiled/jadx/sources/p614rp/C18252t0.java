package p614rp;

import java.util.concurrent.atomic.AtomicReference;
import p490n6.C16412h0;

/* JADX INFO: renamed from: rp.t0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18252t0 {

    /* JADX INFO: renamed from: a */
    public static final C18252t0 f93401a = new C18252t0();

    /* JADX INFO: renamed from: b */
    public static final int f93402b = 65536;

    /* JADX INFO: renamed from: c */
    public static final C18250s0 f93403c = new C18250s0(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d */
    public static final int f93404d;

    /* JADX INFO: renamed from: e */
    public static final AtomicReference<C18250s0>[] f93405e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f93404d = iHighestOneBit;
        AtomicReference<C18250s0>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference<>();
        }
        f93405e = atomicReferenceArr;
    }

    /* JADX INFO: renamed from: b */
    public static final void m88790b(C18250s0 c18250s0) {
        AtomicReference<C18250s0> atomicReferenceM88792a;
        C18250s0 c18250s1;
        C18250s0 andSet;
        c18250s0.getClass();
        if (c18250s0.f93398f != null || c18250s0.f93399g != null) {
            C16412h0.m82600a("Failed requirement.");
            return;
        }
        if (c18250s0.f93396d || (andSet = (atomicReferenceM88792a = f93401a.m88792a()).getAndSet((c18250s1 = f93403c))) == c18250s1) {
            return;
        }
        int i10 = andSet != null ? andSet.f93395c : 0;
        if (i10 >= f93402b) {
            atomicReferenceM88792a.set(andSet);
            return;
        }
        c18250s0.f93398f = andSet;
        c18250s0.f93394b = 0;
        c18250s0.f93395c = i10 + 8192;
        atomicReferenceM88792a.set(c18250s0);
    }

    /* JADX INFO: renamed from: c */
    public static final C18250s0 m88791c() {
        AtomicReference<C18250s0> atomicReferenceM88792a = f93401a.m88792a();
        C18250s0 c18250s0 = f93403c;
        C18250s0 andSet = atomicReferenceM88792a.getAndSet(c18250s0);
        if (andSet == c18250s0) {
            return new C18250s0();
        }
        if (andSet == null) {
            atomicReferenceM88792a.set(null);
            return new C18250s0();
        }
        atomicReferenceM88792a.set(andSet.f93398f);
        andSet.f93398f = null;
        andSet.f93395c = 0;
        return andSet;
    }

    /* JADX INFO: renamed from: a */
    public final AtomicReference<C18250s0> m88792a() {
        return f93405e[(int) (Thread.currentThread().getId() & (((long) f93404d) - 1))];
    }
}
