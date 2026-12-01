package p720x4;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import p631t2.C18598a;
import p692w2.C19652f;

/* JADX INFO: renamed from: x4.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C19993l1 extends AbstractC19997m1 {

    /* JADX INFO: renamed from: E */
    public final InterfaceC19977i.a f99162E;

    /* JADX INFO: renamed from: F */
    public final LogSessionId f99163F;

    /* JADX INFO: renamed from: G */
    public boolean f99164G;

    public C19993l1(InterfaceC19977i.a aVar, C19956d3 c19956d3, InterfaceC19937a.c cVar, LogSessionId logSessionId) {
        super(1, c19956d3, cVar);
        this.f99162E = aVar;
        this.f99163F = logSessionId;
    }

    @Override // p720x4.AbstractC19997m1
    /* JADX INFO: renamed from: C0 */
    public boolean mo94883C0(C19652f c19652f) {
        if (c19652f.m94044l()) {
            return false;
        }
        long j10 = c19652f.f98247f - this.f99229s;
        c19652f.f98247f = j10;
        if (this.f99231u == null || j10 >= 0) {
            return false;
        }
        c19652f.mo9047f();
        return true;
    }

    @Override // p745y2.InterfaceC20513w3, p745y2.InterfaceC20518x3
    public String getName() {
        return "ExoAssetLoaderAudioRenderer";
    }

    @Override // p720x4.AbstractC19997m1
    /* JADX INFO: renamed from: s0 */
    public boolean mo94884s0() throws C20013q1 {
        C19652f c19652fMo94703f = this.f99230t.mo94703f();
        if (c19652fMo94703f == null) {
            return false;
        }
        if (!this.f99164G) {
            if (this.f99231u.mo94823a()) {
                ((ByteBuffer) C18598a.m90016e(c19652fMo94703f.f98245d)).limit(0);
                c19652fMo94703f.m94041e(4);
                this.f99232v = this.f99230t.mo94702a();
                return false;
            }
            ByteBuffer byteBufferMo94833k = this.f99231u.mo94833k();
            if (byteBufferMo94833k == null) {
                return false;
            }
            c19652fMo94703f.m94057t(byteBufferMo94833k.limit());
            c19652fMo94703f.f98245d.put(byteBufferMo94833k).flip();
            MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) C18598a.m90016e(this.f99231u.mo94830h());
            c19652fMo94703f.f98247f = bufferInfo.presentationTimeUs;
            c19652fMo94703f.m94049r(bufferInfo.flags);
            this.f99231u.mo94831i(false);
            this.f99164G = true;
        }
        if (!this.f99230t.mo94702a()) {
            return false;
        }
        this.f99164G = false;
        return true;
    }

    @Override // p720x4.AbstractC19997m1
    /* JADX INFO: renamed from: v0 */
    public void mo94885v0(C1072a c1072a) throws C20013q1 {
        this.f99231u = this.f99162E.mo94767a(c1072a, this.f99163F);
    }
}
