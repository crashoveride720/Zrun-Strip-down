package p633t4;

import androidx.media3.common.C1072a;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;

/* JADX INFO: renamed from: t4.r */
/* JADX INFO: loaded from: classes.dex */
public final class C18681r implements InterfaceC18673m {

    /* JADX INFO: renamed from: a */
    public final String f94901a;

    /* JADX INFO: renamed from: c */
    public InterfaceC15888o0 f94903c;

    /* JADX INFO: renamed from: d */
    public boolean f94904d;

    /* JADX INFO: renamed from: f */
    public int f94906f;

    /* JADX INFO: renamed from: g */
    public int f94907g;

    /* JADX INFO: renamed from: b */
    public final C18615i0 f94902b = new C18615i0(10);

    /* JADX INFO: renamed from: e */
    public long f94905e = -9223372036854775807L;

    public C18681r(String str) {
        this.f94901a = str;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94904d = false;
        this.f94905e = -9223372036854775807L;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) {
        C18598a.m90020i(this.f94903c);
        if (this.f94904d) {
            int iM90111a = c18615i0.m90111a();
            int i10 = this.f94907g;
            if (i10 < 10) {
                int iMin = Math.min(iM90111a, 10 - i10);
                System.arraycopy(c18615i0.m90119f(), c18615i0.m90120g(), this.f94902b.m90119f(), this.f94907g, iMin);
                if (this.f94907g + iMin == 10) {
                    this.f94902b.m90112a0(0);
                    if (73 != this.f94902b.m90096L() || 68 != this.f94902b.m90096L() || 51 != this.f94902b.m90096L()) {
                        C18642w.m90344i("Id3Reader", "Discarding invalid ID3 tag");
                        this.f94904d = false;
                        return;
                    } else {
                        this.f94902b.m90114b0(3);
                        this.f94906f = this.f94902b.m90095K() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM90111a, this.f94906f - this.f94907g);
            this.f94903c.m81268f(c18615i0, iMin2);
            this.f94907g += iMin2;
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f94904d = true;
        this.f94905e = j10;
        this.f94906f = 0;
        this.f94907g = 0;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
        int i10;
        C18598a.m90020i(this.f94903c);
        if (this.f94904d && (i10 = this.f94906f) != 0 && this.f94907g == i10) {
            C18598a.m90018g(this.f94905e != -9223372036854775807L);
            this.f94903c.mo72593b(this.f94905e, 1, this.f94906f, 0, null);
            this.f94904d = false;
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(dVar.m90614c(), 5);
        this.f94903c = interfaceC15888o0Mo72503l;
        interfaceC15888o0Mo72503l.mo72592a(new C1072a.b().m5474j0(dVar.m90613b()).m5461W(this.f94901a).m5489y0("application/id3").m5454P());
    }
}
