package p571q6;

import bo.InterfaceC2014e;
import p029b7.C1536q;
import p348g7.C13882f0;
import p348g7.C13888k;
import p348g7.C13899v;
import p490n6.C16410g0;
import p490n6.C16414i0;
import p490n6.InterfaceC16424r;
import p508o6.C16687u;
import p508o6.EnumC16662f;
import p614rp.C18238m0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: q6.m */
/* JADX INFO: loaded from: classes.dex */
public final class C17611m implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final C16410g0 f90008a;

    /* JADX INFO: renamed from: b */
    public final C1536q f90009b;

    /* JADX INFO: renamed from: q6.m$a */
    public static final class a implements InterfaceC17610l.a<C16410g0> {
        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(C16410g0 c16410g0, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            if (C13882f0.m73642k(c16410g0)) {
                return new C17611m(c16410g0, c1536q);
            }
            return null;
        }
    }

    public C17611m(C16410g0 c16410g0, C1536q c1536q) {
        this.f90008a = c16410g0;
        this.f90009b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) {
        C18238m0.a aVar = C18238m0.f93349b;
        String strM82605d = C16414i0.m82605d(this.f90008a);
        if (strM82605d != null) {
            C18238m0 c18238m0M88703e = C18238m0.a.m88703e(aVar, strM82605d, false, 1, null);
            return new C17615q(C16687u.m83537d(c18238m0M88703e, this.f90009b.m8125g(), null, null, null, 28, null), C13899v.f77221a.m73695a(C13888k.m73669e(c18238m0M88703e)), EnumC16662f.DISK);
        }
        C18248r0.m88772a("filePath == null");
        return null;
    }
}
