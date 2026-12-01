package p395ih;

import java.util.List;
import p732xg.C20164a;

/* JADX INFO: renamed from: ih.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C14626a {
    /* JADX INFO: renamed from: a */
    public static C20164a m76148a(List<C14627b> list) {
        int size = list.size() << 1;
        int i10 = size - 1;
        if (list.get(list.size() - 1).m76151c() == null) {
            i10 = size - 2;
        }
        C20164a c20164a = new C20164a(i10 * 12);
        int i11 = 0;
        int iM75136b = list.get(0).m76151c().m75136b();
        for (int i12 = 11; i12 >= 0; i12--) {
            if (((1 << i12) & iM75136b) != 0) {
                c20164a.m95409q(i11);
            }
            i11++;
        }
        for (int i13 = 1; i13 < list.size(); i13++) {
            C14627b c14627b = list.get(i13);
            int iM75136b2 = c14627b.m76150b().m75136b();
            for (int i14 = 11; i14 >= 0; i14--) {
                if (((1 << i14) & iM75136b2) != 0) {
                    c20164a.m95409q(i11);
                }
                i11++;
            }
            if (c14627b.m76151c() != null) {
                int iM75136b3 = c14627b.m76151c().m75136b();
                for (int i15 = 11; i15 >= 0; i15--) {
                    if (((1 << i15) & iM75136b3) != 0) {
                        c20164a.m95409q(i11);
                    }
                    i11++;
                }
            }
        }
        return c20164a;
    }
}
