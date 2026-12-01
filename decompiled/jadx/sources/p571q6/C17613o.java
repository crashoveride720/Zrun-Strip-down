package p571q6;

import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15526s;
import okhttp3.C16878b;
import p029b7.C1536q;
import p348g7.C13888k;
import p348g7.C13899v;
import p490n6.C16410g0;
import p490n6.InterfaceC16424r;
import p508o6.C16687u;
import p508o6.EnumC16662f;
import p614rp.C18219e0;
import p614rp.C18238m0;
import p687vo.C19614g0;

/* JADX INFO: renamed from: q6.o */
/* JADX INFO: loaded from: classes.dex */
public final class C17613o implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final C16410g0 f90013a;

    /* JADX INFO: renamed from: b */
    public final C1536q f90014b;

    /* JADX INFO: renamed from: q6.o$a */
    public static final class a implements InterfaceC17610l.a<C16410g0> {
        /* JADX INFO: renamed from: c */
        private final boolean m86018c(C16410g0 c16410g0) {
            return C15526s.m79938b(c16410g0.m82573c(), "jar:file");
        }

        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(C16410g0 c16410g0, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            if (m86018c(c16410g0)) {
                return new C17613o(c16410g0, c1536q);
            }
            return null;
        }
    }

    public C17613o(C16410g0 c16410g0, C1536q c1536q) {
        this.f90013a = c16410g0;
        this.f90014b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) {
        String strM82572b = this.f90013a.m82572b();
        if (strM82572b == null) {
            strM82572b = "";
        }
        String str = strM82572b;
        int iM93917l0 = C19614g0.m93917l0(str, '!', 0, false, 6, null);
        if (iM93917l0 == -1) {
            C16878b.m84288a("Invalid jar:file URI: ", this.f90013a);
            return null;
        }
        C18238m0.a aVar = C18238m0.f93349b;
        C18238m0 c18238m0M88703e = C18238m0.a.m88703e(aVar, str.substring(0, iM93917l0), false, 1, null);
        C18238m0 c18238m0M88703e2 = C18238m0.a.m88703e(aVar, str.substring(iM93917l0 + 1, str.length()), false, 1, null);
        return new C17615q(C16687u.m83537d(c18238m0M88703e2, C18219e0.m88563f(this.f90014b.m8125g(), c18238m0M88703e), null, null, null, 28, null), C13899v.f77221a.m73695a(C13888k.m73669e(c18238m0M88703e2)), EnumC16662f.DISK);
    }
}
