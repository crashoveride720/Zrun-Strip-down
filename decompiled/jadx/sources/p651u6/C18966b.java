package p651u6;

import p029b7.C1527h;
import p029b7.C1536q;
import p348g7.C13882f0;
import p490n6.C16410g0;
import p490n6.C16414i0;
import p614rp.C18238m0;

/* JADX INFO: renamed from: u6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C18966b implements InterfaceC18967c<C16410g0> {
    @Override // p651u6.InterfaceC18967c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String mo92168a(C16410g0 c16410g0, C1536q c1536q) {
        String strM82605d;
        if (!C13882f0.m73642k(c16410g0) || !C1527h.m8090c(c1536q) || (strM82605d = C16414i0.m82605d(c16410g0)) == null) {
            return null;
        }
        Long lM88768c = c1536q.m8125g().m88775P(C18238m0.a.m88703e(C18238m0.f93349b, strM82605d, false, 1, null)).m88768c();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c16410g0);
        sb2.append('-');
        sb2.append(lM88768c);
        return sb2.toString();
    }
}
