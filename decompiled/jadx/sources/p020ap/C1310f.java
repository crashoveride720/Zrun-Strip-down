package p020ap;

import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15521p;
import kotlin.reflect.InterfaceC15541g;
import no.InterfaceC16571p;
import no.InterfaceC16572q;
import p290dp.C13185e0;
import p290dp.C13191h0;
import p739xn.C20221e0;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: ap.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C1310f {

    /* JADX INFO: renamed from: a */
    public static final C1317m<Object> f6178a = new C1317m<>(-1, null, null, 0);

    /* JADX INFO: renamed from: b */
    public static final int f6179b = C13191h0.m70862e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* JADX INFO: renamed from: c */
    public static final int f6180c = C13191h0.m70862e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, null);

    /* JADX INFO: renamed from: d */
    public static final C13185e0 f6181d = new C13185e0("BUFFERED");

    /* JADX INFO: renamed from: e */
    public static final C13185e0 f6182e = new C13185e0("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f */
    public static final C13185e0 f6183f = new C13185e0("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g */
    public static final C13185e0 f6184g = new C13185e0("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h */
    public static final C13185e0 f6185h = new C13185e0("POISONED");

    /* JADX INFO: renamed from: i */
    public static final C13185e0 f6186i = new C13185e0("DONE_RCV");

    /* JADX INFO: renamed from: j */
    public static final C13185e0 f6187j = new C13185e0("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k */
    public static final C13185e0 f6188k = new C13185e0("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l */
    public static final C13185e0 f6189l = new C13185e0("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m */
    public static final C13185e0 f6190m = new C13185e0("SUSPEND");

    /* JADX INFO: renamed from: n */
    public static final C13185e0 f6191n = new C13185e0("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o */
    public static final C13185e0 f6192o = new C13185e0("FAILED");

    /* JADX INFO: renamed from: p */
    public static final C13185e0 f6193p = new C13185e0("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q */
    public static final C13185e0 f6194q = new C13185e0("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r */
    public static final C13185e0 f6195r = new C13185e0("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s */
    public static final C13185e0 f6196s = new C13185e0("NO_CLOSE_CAUSE");

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: ap.f$a */
    public /* synthetic */ class a<E> extends C15521p implements InterfaceC16571p<Long, C1317m<E>, C1317m<E>> {

        /* JADX INFO: renamed from: b */
        public static final a f6197b = new a();

        public a() {
            super(2, C1310f.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        /* JADX INFO: renamed from: i */
        public final C1317m<E> m7098i(long j10, C1317m<E> c1317m) {
            return C1310f.m7095x(j10, c1317m);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(Long l10, Object obj) {
            return m7098i(l10.longValue(), (C1317m) obj);
        }
    }

    /* JADX INFO: renamed from: A */
    public static final long m7069A(int i10) {
        if (i10 == 0) {
            return 0L;
        }
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        return Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B */
    public static final <T> boolean m7070B(InterfaceC20867l<? super T> interfaceC20867l, T t10, InterfaceC16572q<? super Throwable, ? super T, ? super InterfaceC2018i, C20221e0> interfaceC16572q) {
        Object objMo75282i = interfaceC20867l.mo75282i(t10, null, interfaceC16572q);
        if (objMo75282i == null) {
            return false;
        }
        interfaceC20867l.mo75288u(objMo75282i);
        return true;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ boolean m7071C(InterfaceC20867l interfaceC20867l, Object obj, InterfaceC16572q interfaceC16572q, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            interfaceC16572q = null;
        }
        return m7070B(interfaceC20867l, obj, interfaceC16572q);
    }

    /* JADX INFO: renamed from: v */
    public static final long m7093v(long j10, boolean z10) {
        return (z10 ? 4611686018427387904L : 0L) + j10;
    }

    /* JADX INFO: renamed from: w */
    public static final long m7094w(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    /* JADX INFO: renamed from: x */
    public static final <E> C1317m<E> m7095x(long j10, C1317m<E> c1317m) {
        return new C1317m<>(j10, c1317m, c1317m.m7133y(), 0);
    }

    /* JADX INFO: renamed from: y */
    public static final <E> InterfaceC15541g<C1317m<E>> m7096y() {
        return a.f6197b;
    }

    /* JADX INFO: renamed from: z */
    public static final C13185e0 m7097z() {
        return f6189l;
    }
}
