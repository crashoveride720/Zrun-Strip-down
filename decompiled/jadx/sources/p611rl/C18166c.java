package p611rl;

import java.util.ArrayList;
import java.util.List;
import no.InterfaceC16567l;
import p687vo.C19601a;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p765yn.C20771a0;
import p765yn.C20808w;

/* JADX INFO: renamed from: rl.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C18166c {

    /* JADX INFO: renamed from: a */
    public final List<String> f93265a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static CharSequence m88480a(String str) {
        str.getClass();
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (C19601a.m93796c(str.charAt(i10))) {
                return "\"" + C19606c0.m93824Q(C19606c0.m93824Q(str, "\\", "\\\\", false, 4, null), "\"", "\\\"", false, 4, null) + "\"";
            }
        }
        if (!C19614g0.m93893Z(str, '\"', false, 2, null)) {
            return str;
        }
        return "\"" + C19606c0.m93824Q(C19606c0.m93824Q(str, "\\", "\\\\", false, 4, null), "\"", "\\\"", false, 4, null) + "\"";
    }

    /* JADX INFO: renamed from: b */
    public final C18166c m88481b(String... strArr) {
        strArr.getClass();
        C20808w.m97741B(this.f93265a, strArr);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final String[] m88482c() {
        return (String[]) this.f93265a.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: d */
    public final String m88483d() {
        return C20771a0.m97542h0(this.f93265a, " ", null, null, 0, null, new InterfaceC16567l() { // from class: rl.b
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C18166c.m88480a((String) obj);
            }
        }, 30, null);
    }
}
