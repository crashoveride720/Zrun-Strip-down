package p745y2;

import androidx.media3.common.C1072a;
import java.io.IOException;
import p321f3.InterfaceC13505c0;
import p321f3.InterfaceC13561z0;
import p567q2.AbstractC17569k0;
import p631t2.InterfaceC18614i;
import p771z2.C20942a4;

/* JADX INFO: renamed from: y2.w3 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20513w3 extends C20503u3.b {

    /* JADX INFO: renamed from: y2.w3$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo96783a();

        /* JADX INFO: renamed from: b */
        void mo96784b();
    }

    /* JADX INFO: renamed from: C */
    void mo96416C(int i10, C20942a4 c20942a4, InterfaceC18614i interfaceC18614i);

    /* JADX INFO: renamed from: E */
    default void mo78531E() {
    }

    /* JADX INFO: renamed from: L */
    void mo96418L(C1072a[] c1072aArr, InterfaceC13561z0 interfaceC13561z0, long j10, long j11, InterfaceC13505c0.b bVar) throws C20471p0;

    /* JADX INFO: renamed from: N */
    void mo96419N(AbstractC17569k0 abstractC17569k0);

    /* JADX INFO: renamed from: O */
    default long mo69898O(long j10, long j11) {
        if (getState() == 1) {
            return (mo631c() || mo629a()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    /* JADX INFO: renamed from: P */
    void mo96420P(C20523y3 c20523y3, C1072a[] c1072aArr, InterfaceC13561z0 interfaceC13561z0, long j10, boolean z10, boolean z11, long j11, long j12, InterfaceC13505c0.b bVar) throws C20471p0;

    /* JADX INFO: renamed from: a */
    boolean mo629a();

    /* JADX INFO: renamed from: c */
    boolean mo631c();

    /* JADX INFO: renamed from: d */
    void mo96433d();

    /* JADX INFO: renamed from: f */
    int mo96434f();

    String getName();

    int getState();

    InterfaceC13561z0 getStream();

    /* JADX INFO: renamed from: h */
    void mo9056h(long j10, long j11) throws C20471p0;

    /* JADX INFO: renamed from: i */
    boolean mo96436i();

    /* JADX INFO: renamed from: k */
    void mo96438k();

    /* JADX INFO: renamed from: q */
    void mo96442q() throws IOException;

    /* JADX INFO: renamed from: r */
    boolean mo96444r();

    default void release() {
    }

    void reset();

    void start() throws C20471p0;

    void stop();

    /* JADX INFO: renamed from: t */
    InterfaceC20518x3 mo96445t();

    /* JADX INFO: renamed from: v */
    default void mo69938v(float f10, float f11) throws C20471p0 {
    }

    /* JADX INFO: renamed from: x */
    long mo96446x();

    /* JADX INFO: renamed from: y */
    void mo96447y(long j10) throws C20471p0;

    /* JADX INFO: renamed from: z */
    InterfaceC20527z2 mo658z();
}
