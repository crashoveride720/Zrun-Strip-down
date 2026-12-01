package p495nd;

import java.nio.ByteBuffer;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p640tb.AbstractC18775f;
import p640tb.C18822o1;
import p640tb.C18835r;
import p640tb.InterfaceC18754a3;
import p701wb.C19692g;

/* JADX INFO: renamed from: nd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C16451b extends AbstractC18775f {

    /* JADX INFO: renamed from: n */
    public final C19692g f85851n;

    /* JADX INFO: renamed from: o */
    public final C15681b0 f85852o;

    /* JADX INFO: renamed from: p */
    public long f85853p;

    /* JADX INFO: renamed from: q */
    public InterfaceC16450a f85854q;

    /* JADX INFO: renamed from: r */
    public long f85855r;

    public C16451b() {
        super(6);
        this.f85851n = new C19692g(1);
        this.f85852o = new C15681b0();
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: N */
    public void mo45227N() {
        m82714Y();
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: P */
    public void mo45228P(long j10, boolean z10) {
        this.f85855r = Long.MIN_VALUE;
        m82714Y();
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: T */
    public void mo45229T(C18822o1[] c18822o1Arr, long j10, long j11) {
        this.f85853p = j11;
    }

    /* JADX INFO: renamed from: X */
    public final float[] m82713X(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f85852o.m80432N(byteBuffer.array(), byteBuffer.limit());
        this.f85852o.m80434P(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.f85852o.m80452q());
        }
        return fArr;
    }

    /* JADX INFO: renamed from: Y */
    public final void m82714Y() {
        InterfaceC16450a interfaceC16450a = this.f85854q;
        if (interfaceC16450a != null) {
            interfaceC16450a.mo82712e();
        }
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: a */
    public boolean mo45233a() {
        return mo91091i();
    }

    @Override // p640tb.InterfaceC18754a3
    /* JADX INFO: renamed from: b */
    public int mo45235b(C18822o1 c18822o1) {
        return "application/x-camera-motion".equals(c18822o1.f95614l) ? InterfaceC18754a3.m90928o(4) : InterfaceC18754a3.m90928o(0);
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: c */
    public boolean mo45237c() {
        return true;
    }

    @Override // p640tb.InterfaceC18872z2, p640tb.InterfaceC18754a3
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: h */
    public void mo45238h(long j10, long j11) {
        while (!mo91091i() && this.f85855r < 100000 + j10) {
            this.f85851n.mo76911f();
            if (m91087U(m91082I(), this.f85851n, 0) != -4 || this.f85851n.m94174n()) {
                return;
            }
            C19692g c19692g = this.f85851n;
            this.f85855r = c19692g.f98373e;
            if (this.f85854q != null && !c19692g.m94173m()) {
                this.f85851n.m94191t();
                float[] fArrM82713X = m82713X((ByteBuffer) C15703m0.m80634j(this.f85851n.f98371c));
                if (fArrM82713X != null) {
                    ((InterfaceC16450a) C15703m0.m80634j(this.f85854q)).mo82711b(this.f85855r - this.f85853p, fArrM82713X);
                }
            }
        }
    }

    @Override // p640tb.AbstractC18775f, p640tb.C18852u2.b
    /* JADX INFO: renamed from: p */
    public void mo81523p(int i10, Object obj) throws C18835r {
        if (i10 == 8) {
            this.f85854q = (InterfaceC16450a) obj;
        } else {
            super.mo81523p(i10, obj);
        }
    }
}
