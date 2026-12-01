package p273d3;

import java.nio.ByteBuffer;
import p631t2.C18598a;
import p692w2.C19652f;

/* JADX INFO: renamed from: d3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C12967i extends C19652f {

    /* JADX INFO: renamed from: j */
    public long f73414j;

    /* JADX INFO: renamed from: k */
    public int f73415k;

    /* JADX INFO: renamed from: l */
    public int f73416l;

    public C12967i() {
        super(2);
        this.f73416l = 32;
    }

    /* JADX INFO: renamed from: A */
    public long m70020A() {
        return this.f98247f;
    }

    /* JADX INFO: renamed from: B */
    public long m70021B() {
        return this.f73414j;
    }

    /* JADX INFO: renamed from: C */
    public int m70022C() {
        return this.f73415k;
    }

    /* JADX INFO: renamed from: D */
    public boolean m70023D() {
        return this.f73415k > 0;
    }

    /* JADX INFO: renamed from: E */
    public void m70024E(int i10) {
        C18598a.m90012a(i10 > 0);
        this.f73416l = i10;
    }

    @Override // p692w2.C19652f, p692w2.AbstractC19647a
    /* JADX INFO: renamed from: f */
    public void mo9047f() {
        super.mo9047f();
        this.f73415k = 0;
    }

    /* JADX INFO: renamed from: y */
    public boolean m70025y(C19652f c19652f) {
        C18598a.m90012a(!c19652f.m94059v());
        C18598a.m90012a(!c19652f.m94043h());
        C18598a.m90012a(!c19652f.m94044l());
        if (!m70026z(c19652f)) {
            return false;
        }
        int i10 = this.f73415k;
        this.f73415k = i10 + 1;
        if (i10 == 0) {
            this.f98247f = c19652f.f98247f;
            if (c19652f.m94046n()) {
                m94049r(1);
            }
        }
        ByteBuffer byteBuffer = c19652f.f98245d;
        if (byteBuffer != null) {
            m94057t(byteBuffer.remaining());
            this.f98245d.put(byteBuffer);
        }
        this.f73414j = c19652f.f98247f;
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m70026z(C19652f c19652f) {
        ByteBuffer byteBuffer;
        if (!m70023D()) {
            return true;
        }
        if (this.f73415k >= this.f73416l) {
            return false;
        }
        ByteBuffer byteBuffer2 = c19652f.f98245d;
        return byteBuffer2 == null || (byteBuffer = this.f98245d) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }
}
