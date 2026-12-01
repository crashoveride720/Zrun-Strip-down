package p571q6;

import bo.InterfaceC2014e;
import com.jieli.jl_rcsp.constant.WatchConstant;
import p029b7.C1536q;
import p348g7.C13884g0;
import p348g7.C13899v;
import p490n6.C16410g0;
import p490n6.C16414i0;
import p490n6.InterfaceC16424r;
import p508o6.C16652a;
import p508o6.C16687u;
import p508o6.EnumC16662f;
import p614rp.C18219e0;
import p765yn.C20771a0;

/* JADX INFO: renamed from: q6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17599a implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final C16410g0 f89991a;

    /* JADX INFO: renamed from: b */
    public final C1536q f89992b;

    /* JADX INFO: renamed from: q6.a$a */
    public static final class a implements InterfaceC17610l.a<C16410g0> {
        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(C16410g0 c16410g0, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            if (C13884g0.m73656h(c16410g0)) {
                return new C17599a(c16410g0, c1536q);
            }
            return null;
        }
    }

    public C17599a(C16410g0 c16410g0, C1536q c1536q) {
        this.f89991a = c16410g0;
        this.f89992b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) {
        String strM97542h0 = C20771a0.m97542h0(C20771a0.m97527S(C16414i0.m82607f(this.f89991a), 1), WatchConstant.FAT_FS_ROOT, null, null, 0, null, null, 62, null);
        return new C17615q(C16687u.m83534a(C18219e0.m88561d(C18219e0.m88570m(this.f89992b.m8121c().getAssets().open(strM97542h0))), this.f89992b.m8125g(), new C16652a(strM97542h0)), C13899v.f77221a.m73696b(strM97542h0), EnumC16662f.DISK);
    }
}
