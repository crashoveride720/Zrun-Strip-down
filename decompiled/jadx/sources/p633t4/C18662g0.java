package p633t4;

import androidx.media3.common.C1072a;
import java.util.List;
import p472m3.C15869f;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18615i0;
import p647u2.C18952j;

/* JADX INFO: renamed from: t4.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18662g0 {

    /* JADX INFO: renamed from: a */
    public final List<C1072a> f94645a;

    /* JADX INFO: renamed from: b */
    public final String f94646b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15888o0[] f94647c;

    /* JADX INFO: renamed from: d */
    public final C18952j f94648d = new C18952j(new C18952j.b() { // from class: t4.f0
        @Override // p647u2.C18952j.b
        /* JADX INFO: renamed from: a */
        public final void mo73410a(long j10, C18615i0 c18615i0) {
            C15869f.m81182a(j10, c18615i0, this.f94644a.f94647c);
        }
    });

    public C18662g0(List<C1072a> list, String str) {
        this.f94645a = list;
        this.f94646b = str;
        this.f94647c = new InterfaceC15888o0[list.size()];
    }

    /* JADX INFO: renamed from: b */
    public void m90537b() {
        this.f94648d.m92121d();
    }

    /* JADX INFO: renamed from: c */
    public void m90538c(long j10, C18615i0 c18615i0) {
        this.f94648d.m92118a(j10, c18615i0);
    }

    /* JADX INFO: renamed from: d */
    public void m90539d(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        for (int i10 = 0; i10 < this.f94647c.length; i10++) {
            dVar.m90612a();
            InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(dVar.m90614c(), 3);
            C1072a c1072a = this.f94645a.get(i10);
            String str = c1072a.f4704o;
            C18598a.m90013b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            String strM90613b = c1072a.f4690a;
            if (strM90613b == null) {
                strM90613b = dVar.m90613b();
            }
            interfaceC15888o0Mo72503l.mo72592a(new C1072a.b().m5474j0(strM90613b).m5461W(this.f94646b).m5489y0(str).m5450A0(c1072a.f4694e).m5478n0(c1072a.f4693d).m5455Q(c1072a.f4684L).m5475k0(c1072a.f4707r).m5454P());
            this.f94647c[i10] = interfaceC15888o0Mo72503l;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m90540e() {
        this.f94648d.m92121d();
    }

    /* JADX INFO: renamed from: f */
    public void m90541f(int i10) {
        this.f94648d.m92124g(i10);
    }
}
