package p720x4;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import p631t2.C18598a;
import p692w2.C19652f;

/* JADX INFO: renamed from: x4.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C19969g1 extends AbstractC19970g2 implements InterfaceC20037w1 {

    /* JADX INFO: renamed from: o */
    public static final ByteBuffer f99031o = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: e */
    public final C1072a f99032e;

    /* JADX INFO: renamed from: f */
    public final long f99033f;

    /* JADX INFO: renamed from: g */
    public final AtomicLong f99034g;

    /* JADX INFO: renamed from: h */
    public final Queue<C19652f> f99035h;

    /* JADX INFO: renamed from: i */
    public final Queue<C19652f> f99036i;

    /* JADX INFO: renamed from: j */
    public volatile boolean f99037j;

    /* JADX INFO: renamed from: k */
    public long f99038k;

    /* JADX INFO: renamed from: l */
    public boolean f99039l;

    /* JADX INFO: renamed from: m */
    public long f99040m;

    /* JADX INFO: renamed from: n */
    public C19652f f99041n;

    public C19969g1(C1072a c1072a, C20010p2 c20010p2, C19950c2 c19950c2, C20029u1 c20029u1, long j10) {
        super(c1072a, c19950c2);
        this.f99032e = c1072a;
        this.f99033f = j10;
        this.f99034g = new AtomicLong();
        this.f99035h = new ConcurrentLinkedQueue();
        this.f99036i = new ConcurrentLinkedQueue();
        c20029u1.m95042c(c20010p2);
    }

    @Override // p720x4.InterfaceC19965f2
    /* JADX INFO: renamed from: a */
    public boolean mo94702a() {
        C19652f c19652f = (C19652f) C18598a.m90016e(this.f99041n);
        this.f99041n = null;
        if (c19652f.m94044l()) {
            this.f99037j = true;
        } else {
            c19652f.f98247f += this.f99038k + this.f99033f;
            this.f99036i.add(c19652f);
        }
        if (!this.f99039l) {
            int size = this.f99035h.size() + this.f99036i.size();
            long jCapacity = this.f99040m + ((long) ((ByteBuffer) C18598a.m90016e(c19652f.f98245d)).capacity());
            this.f99040m = jCapacity;
            this.f99039l = size >= 10 && (size >= 200 || jCapacity >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE);
        }
        return true;
    }

    @Override // p720x4.InterfaceC19955d2
    /* JADX INFO: renamed from: e */
    public void mo94668e(C20047z c20047z, long j10, C1072a c1072a, boolean z10) {
        this.f99038k = this.f99034g.get();
        this.f99034g.addAndGet(j10);
    }

    @Override // p720x4.InterfaceC19965f2
    /* JADX INFO: renamed from: f */
    public C19652f mo94703f() {
        if (this.f99041n == null) {
            C19652f c19652fPoll = this.f99035h.poll();
            this.f99041n = c19652fPoll;
            if (!this.f99039l) {
                if (c19652fPoll == null) {
                    C19652f c19652f = new C19652f(2);
                    this.f99041n = c19652f;
                    c19652f.f98245d = f99031o;
                } else {
                    this.f99040m -= (long) ((ByteBuffer) C18598a.m90016e(c19652fPoll.f98245d)).capacity();
                }
            }
        }
        return this.f99041n;
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: k */
    public InterfaceC20037w1 mo94745k(C20047z c20047z, C1072a c1072a, int i10) {
        return this;
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: l */
    public C19652f mo94746l() {
        return this.f99036i.peek();
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: m */
    public C1072a mo94747m() {
        return this.f99032e;
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: n */
    public boolean mo94748n() {
        return this.f99037j && this.f99036i.isEmpty();
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: q */
    public void mo94750q() {
    }

    @Override // p720x4.AbstractC19970g2
    /* JADX INFO: renamed from: r */
    public void mo94751r() {
        C19652f c19652fRemove = this.f99036i.remove();
        c19652fRemove.mo9047f();
        c19652fRemove.f98247f = 0L;
        this.f99035h.add(c19652fRemove);
    }
}
