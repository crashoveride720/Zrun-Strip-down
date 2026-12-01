package p633t4;

import androidx.media3.common.C1072a;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18627o0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: t4.x */
/* JADX INFO: loaded from: classes.dex */
public final class C18687x implements InterfaceC18656d0 {

    /* JADX INFO: renamed from: a */
    public C1072a f94979a;

    /* JADX INFO: renamed from: b */
    public C18627o0 f94980b;

    /* JADX INFO: renamed from: c */
    public InterfaceC15888o0 f94981c;

    public C18687x(String str, String str2) {
        this.f94979a = new C1072a.b().m5461W(str2).m5489y0(str).m5454P();
    }

    /* JADX INFO: renamed from: a */
    public final void m90705a() {
        C18598a.m90020i(this.f94980b);
        C18643w0.m90423h(this.f94981c);
    }

    @Override // p633t4.InterfaceC18656d0
    /* JADX INFO: renamed from: b */
    public void mo90527b(C18627o0 c18627o0, InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        this.f94980b = c18627o0;
        dVar.m90612a();
        InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(dVar.m90614c(), 5);
        this.f94981c = interfaceC15888o0Mo72503l;
        interfaceC15888o0Mo72503l.mo72592a(this.f94979a);
    }

    @Override // p633t4.InterfaceC18656d0
    /* JADX INFO: renamed from: c */
    public void mo90528c(C18615i0 c18615i0) {
        m90705a();
        long jM90229e = this.f94980b.m90229e();
        long jM90230f = this.f94980b.m90230f();
        if (jM90229e == -9223372036854775807L || jM90230f == -9223372036854775807L) {
            return;
        }
        C1072a c1072a = this.f94979a;
        if (jM90230f != c1072a.f4709t) {
            C1072a c1072aM5454P = c1072a.m5405b().m5452C0(jM90230f).m5454P();
            this.f94979a = c1072aM5454P;
            this.f94981c.mo72592a(c1072aM5454P);
        }
        int iM90111a = c18615i0.m90111a();
        this.f94981c.m81268f(c18615i0, iM90111a);
        this.f94981c.mo72593b(jM90229e, 1, iM90111a, 0, null);
    }
}
