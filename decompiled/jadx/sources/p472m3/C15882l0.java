package p472m3;

import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import p631t2.C18598a;
import p631t2.C18615i0;

/* JADX INFO: renamed from: m3.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15882l0 implements InterfaceC15889p {

    /* JADX INFO: renamed from: a */
    public final int f84270a;

    /* JADX INFO: renamed from: b */
    public final int f84271b;

    /* JADX INFO: renamed from: c */
    public final String f84272c;

    /* JADX INFO: renamed from: d */
    public int f84273d;

    /* JADX INFO: renamed from: e */
    public int f84274e;

    /* JADX INFO: renamed from: f */
    public InterfaceC15893r f84275f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15888o0 f84276g;

    public C15882l0(int i10, int i11, String str) {
        this.f84270a = i10;
        this.f84271b = i11;
        this.f84272c = str;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        if (j10 == 0 || this.f84274e == 1) {
            this.f84274e = 1;
            this.f84273d = 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m81235b(String str) {
        InterfaceC15888o0 interfaceC15888o0Mo72503l = this.f84275f.mo72503l(1024, 4);
        this.f84276g = interfaceC15888o0Mo72503l;
        interfaceC15888o0Mo72503l.mo72592a(new C1072a.b().m5461W(str).m5489y0(str).m5454P());
        this.f84275f.mo72500j();
        this.f84275f.mo72505u(new C15884m0(-9223372036854775807L));
        this.f84274e = 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m81236c(InterfaceC15891q interfaceC15891q) throws IOException {
        int iM81267e = ((InterfaceC15888o0) C18598a.m90016e(this.f84276g)).m81267e(interfaceC15891q, 1024, true);
        if (iM81267e != -1) {
            this.f84273d += iM81267e;
            return;
        }
        this.f84274e = 2;
        this.f84276g.mo72593b(0L, 1, this.f84273d, 0, null);
        this.f84273d = 0;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        this.f84275f = interfaceC15893r;
        m81235b(this.f84272c);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        C18598a.m90018g((this.f84270a == -1 || this.f84271b == -1) ? false : true);
        C18615i0 c18615i0 = new C18615i0(this.f84271b);
        interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, this.f84271b);
        return c18615i0.m90104T() == this.f84270a;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        int i10 = this.f84274e;
        if (i10 == 1) {
            m81236c(interfaceC15891q);
            return 0;
        }
        if (i10 == 2) {
            return -1;
        }
        C11759a0.m64510a();
        return 0;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }
}
