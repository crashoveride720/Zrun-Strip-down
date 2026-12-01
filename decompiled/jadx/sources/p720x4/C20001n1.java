package p720x4;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import android.view.Surface;
import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p567q2.C17564i;
import p631t2.C18598a;
import p692w2.C19652f;

/* JADX INFO: renamed from: x4.n1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20001n1 extends AbstractC19997m1 {

    /* JADX INFO: renamed from: E */
    public final boolean f99262E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC19977i.a f99263F;

    /* JADX INFO: renamed from: G */
    public final int f99264G;

    /* JADX INFO: renamed from: H */
    public final List<Long> f99265H;

    /* JADX INFO: renamed from: I */
    public final LogSessionId f99266I;

    /* JADX INFO: renamed from: J */
    public C19975h2 f99267J;

    /* JADX INFO: renamed from: K */
    public int f99268K;

    public C20001n1(boolean z10, InterfaceC19977i.a aVar, int i10, C19956d3 c19956d3, InterfaceC19937a.c cVar, LogSessionId logSessionId) {
        super(2, c19956d3, cVar);
        this.f99262E = z10;
        this.f99263F = aVar;
        this.f99264G = i10;
        this.f99266I = logSessionId;
        this.f99265H = new ArrayList();
        this.f99268K = -1;
    }

    @Override // p720x4.AbstractC19997m1
    /* JADX INFO: renamed from: C0 */
    public boolean mo94883C0(C19652f c19652f) {
        if (c19652f.m94044l()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(c19652f.f98245d);
        if (this.f99267J != null) {
            long jM96430a0 = m96430a0();
            if (this.f99267J.m94790a(byteBuffer, c19652f.f98247f - jM96430a0)) {
                byteBuffer.clear();
                return true;
            }
            c19652f.f98247f = jM96430a0 + this.f99267J.m94793e();
        }
        if (this.f99231u == null) {
            c19652f.f98247f -= this.f99229s;
        }
        return false;
    }

    /* JADX INFO: renamed from: D0 */
    public final boolean m94952D0(long j10) {
        int size = this.f99265H.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f99265H.get(i10).longValue() == j10) {
                this.f99265H.remove(i10);
                return true;
            }
        }
        return false;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: O */
    public long mo69898O(long j10, long j11) {
        if (getState() == 1) {
            return 1000000L;
        }
        int i10 = this.f99268K;
        if (i10 == -1) {
            return 10000L;
        }
        return ((long) i10) * 2000;
    }

    @Override // p745y2.InterfaceC20513w3, p745y2.InterfaceC20518x3
    public String getName() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override // p720x4.AbstractC19997m1
    /* JADX INFO: renamed from: s0 */
    public boolean mo94884s0() throws C20013q1 {
        if (this.f99231u.mo94823a()) {
            this.f99230t.mo94760g();
            this.f99232v = true;
            return false;
        }
        MediaCodec.BufferInfo bufferInfoMo94830h = this.f99231u.mo94830h();
        if (bufferInfoMo94830h == null) {
            return false;
        }
        long j10 = bufferInfoMo94830h.presentationTimeUs;
        long j11 = j10 - this.f99229s;
        if (j11 < 0 || m94952D0(j10)) {
            this.f99231u.mo94831i(false);
            return true;
        }
        if (this.f99230t.mo94758c() == this.f99268K || !this.f99230t.mo94761h(j11)) {
            return false;
        }
        this.f99231u.mo94829g(j11);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p720x4.AbstractC19997m1
    /* JADX INFO: renamed from: v0 */
    public void mo94885v0(C1072a c1072a) throws C20013q1 {
        boolean z10;
        C18598a.m90020i(this.f99230t);
        if (C17564i.m85714i(c1072a.f4677E)) {
            z10 = this.f99264G == 1;
        }
        InterfaceC19977i interfaceC19977iMo94768b = this.f99263F.mo94768b(c1072a, (Surface) C18598a.m90016e(this.f99230t.mo94759d()), z10, this.f99266I);
        this.f99231u = interfaceC19977iMo94768b;
        this.f99268K = interfaceC19977iMo94768b.mo94834l();
    }

    @Override // p720x4.AbstractC19997m1
    /* JADX INFO: renamed from: w0 */
    public void mo94936w0(C19652f c19652f) {
        if (c19652f.f98247f < m96427X()) {
            this.f99265H.add(Long.valueOf(c19652f.f98247f));
        }
    }

    @Override // p720x4.AbstractC19997m1
    /* JADX INFO: renamed from: x0 */
    public void mo94937x0(C1072a c1072a) {
        if (this.f99262E) {
            this.f99267J = new C19975h2(c1072a);
        }
    }

    @Override // p720x4.AbstractC19997m1
    /* JADX INFO: renamed from: y0 */
    public C1072a mo94938y0(C1072a c1072a) {
        return (this.f99264G == 3 && C17564i.m85714i(c1072a.f4677E)) ? c1072a.m5405b().m5460V(C17564i.f89479h).m5454P() : c1072a;
    }

    @Override // p720x4.AbstractC19997m1
    /* JADX INFO: renamed from: z0 */
    public C1072a mo94939z0(C1072a c1072a) {
        return c1072a.m5405b().m5460V(C19961e3.m94732c(C19961e3.m94737h(c1072a.f4677E), this.f99264G == 1)).m5454P();
    }
}
