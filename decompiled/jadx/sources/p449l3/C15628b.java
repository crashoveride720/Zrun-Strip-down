package p449l3;

import androidx.media3.common.C1072a;
import java.nio.ByteBuffer;
import p631t2.C18615i0;
import p631t2.C18643w0;
import p692w2.C19652f;
import p745y2.AbstractC20428i;
import p745y2.C20471p0;
import p745y2.InterfaceC20518x3;

/* JADX INFO: renamed from: l3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C15628b extends AbstractC20428i {

    /* JADX INFO: renamed from: s */
    public final C19652f f83575s;

    /* JADX INFO: renamed from: t */
    public final C18615i0 f83576t;

    /* JADX INFO: renamed from: u */
    public InterfaceC15627a f83577u;

    /* JADX INFO: renamed from: v */
    public long f83578v;

    public C15628b() {
        super(6);
        this.f83575s = new C19652f(1);
        this.f83576t = new C18615i0();
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: a */
    public boolean mo629a() {
        return mo96436i();
    }

    @Override // p745y2.InterfaceC20518x3
    /* JADX INFO: renamed from: b */
    public int mo9055b(C1072a c1072a) {
        return "application/x-camera-motion".equals(c1072a.f4704o) ? InterfaceC20518x3.m96837o(4) : InterfaceC20518x3.m96837o(0);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: c */
    public boolean mo631c() {
        return true;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: d0 */
    public void mo633d0() {
        m80221s0();
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: g0 */
    public void mo636g0(long j10, boolean z10) {
        this.f83578v = Long.MIN_VALUE;
        m80221s0();
    }

    @Override // p745y2.InterfaceC20513w3, p745y2.InterfaceC20518x3
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: h */
    public void mo9056h(long j10, long j11) {
        while (!mo96436i() && this.f83578v < 100000 + j10) {
            this.f83575s.mo9047f();
            if (m96440o0(m96425V(), this.f83575s, 0) != -4 || this.f83575s.m94044l()) {
                return;
            }
            long j12 = this.f83575s.f98247f;
            this.f83578v = j12;
            boolean z10 = j12 < m96427X();
            if (this.f83577u != null && !z10) {
                this.f83575s.m94058u();
                float[] fArrM80220r0 = m80220r0((ByteBuffer) C18643w0.m90423h(this.f83575s.f98245d));
                if (fArrM80220r0 != null) {
                    ((InterfaceC15627a) C18643w0.m90423h(this.f83577u)).mo80218b(this.f83578v - m96430a0(), fArrM80220r0);
                }
            }
        }
    }

    @Override // p745y2.AbstractC20428i, p745y2.C20503u3.b
    /* JADX INFO: renamed from: p */
    public void mo641p(int i10, Object obj) throws C20471p0 {
        if (i10 == 8) {
            this.f83577u = (InterfaceC15627a) obj;
        } else {
            super.mo641p(i10, obj);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final float[] m80220r0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f83576t.m90109Y(byteBuffer.array(), byteBuffer.limit());
        this.f83576t.m90112a0(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.f83576t.m90136y());
        }
        return fArr;
    }

    /* JADX INFO: renamed from: s0 */
    public final void m80221s0() {
        InterfaceC15627a interfaceC15627a = this.f83577u;
        if (interfaceC15627a != null) {
            interfaceC15627a.mo80219e();
        }
    }
}
