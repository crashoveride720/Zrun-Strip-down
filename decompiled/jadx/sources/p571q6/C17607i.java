package p571q6;

import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import okhttp3.C16878b;
import p029b7.C1536q;
import p443ko.C15489c;
import p490n6.C16410g0;
import p490n6.InterfaceC16424r;
import p508o6.C16687u;
import p508o6.EnumC16662f;
import p614rp.C18231j;
import p687vo.C19614g0;

/* JADX INFO: renamed from: q6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C17607i implements InterfaceC17610l {

    /* JADX INFO: renamed from: c */
    public static final a f90003c = new a(null);

    /* JADX INFO: renamed from: a */
    public final C16410g0 f90004a;

    /* JADX INFO: renamed from: b */
    public final C1536q f90005b;

    /* JADX INFO: renamed from: q6.i$b */
    public static final class b implements InterfaceC17610l.a<C16410g0> {
        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(C16410g0 c16410g0, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            if (C15526s.m79938b(c16410g0.m82573c(), "data")) {
                return new C17607i(c16410g0, c1536q);
            }
            return null;
        }
    }

    public C17607i(C16410g0 c16410g0, C1536q c1536q) {
        this.f90004a = c16410g0;
        this.f90005b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) {
        int iM93919m0 = C19614g0.m93919m0(this.f90004a.toString(), ";base64,", 0, false, 6, null);
        C16410g0 c16410g0 = this.f90004a;
        if (iM93919m0 == -1) {
            C16878b.m84288a("invalid data uri: ", c16410g0);
            return null;
        }
        int iM93917l0 = C19614g0.m93917l0(c16410g0.toString(), ':', 0, false, 6, null);
        C16410g0 c16410g1 = this.f90004a;
        if (iM93917l0 == -1) {
            C16878b.m84288a("invalid data uri: ", c16410g1);
            return null;
        }
        String strSubstring = c16410g1.toString().substring(iM93917l0 + 1, iM93919m0);
        byte[] bArrM79854g = C15489c.m79854g(C15489c.f83299f, this.f90004a.toString(), iM93919m0 + 8, 0, 4, null);
        C18231j c18231j = new C18231j();
        c18231j.write(bArrM79854g);
        return new C17615q(C16687u.m83536c(c18231j, this.f90005b.m8125g(), null, 4, null), strSubstring, EnumC16662f.MEMORY);
    }

    /* JADX INFO: renamed from: q6.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
