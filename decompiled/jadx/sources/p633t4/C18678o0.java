package p633t4;

import androidx.media3.common.C1072a;
import java.util.List;
import p472m3.C15869f;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18615i0;
import p647u2.C18952j;

/* JADX INFO: renamed from: t4.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18678o0 {

    /* JADX INFO: renamed from: a */
    public final List<C1072a> f94818a;

    /* JADX INFO: renamed from: b */
    public final String f94819b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15888o0[] f94820c;

    /* JADX INFO: renamed from: d */
    public final C18952j f94821d;

    public C18678o0(List<C1072a> list, String str) {
        this.f94818a = list;
        this.f94819b = str;
        this.f94820c = new InterfaceC15888o0[list.size()];
        C18952j c18952j = new C18952j(new C18952j.b() { // from class: t4.n0
            @Override // p647u2.C18952j.b
            /* JADX INFO: renamed from: a */
            public final void mo73410a(long j10, C18615i0 c18615i0) {
                C15869f.m81183b(j10, c18615i0, this.f94790a.f94820c);
            }
        });
        this.f94821d = c18952j;
        c18952j.m92124g(3);
    }

    /* JADX INFO: renamed from: b */
    public void m90633b(long j10, C18615i0 c18615i0) {
        if (c18615i0.m90111a() < 9) {
            return;
        }
        int iM90132u = c18615i0.m90132u();
        int iM90132u2 = c18615i0.m90132u();
        int iM90096L = c18615i0.m90096L();
        if (iM90132u == 434 && iM90132u2 == 1195456820 && iM90096L == 3) {
            this.f94821d.m92118a(j10, c18615i0);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m90634c(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        for (int i10 = 0; i10 < this.f94820c.length; i10++) {
            dVar.m90612a();
            InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(dVar.m90614c(), 3);
            C1072a c1072a = this.f94818a.get(i10);
            String str = c1072a.f4704o;
            C18598a.m90013b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            interfaceC15888o0Mo72503l.mo72592a(new C1072a.b().m5474j0(dVar.m90613b()).m5461W(this.f94819b).m5489y0(str).m5450A0(c1072a.f4694e).m5478n0(c1072a.f4693d).m5455Q(c1072a.f4684L).m5475k0(c1072a.f4707r).m5454P());
            this.f94820c[i10] = interfaceC15888o0Mo72503l;
        }
    }
}
