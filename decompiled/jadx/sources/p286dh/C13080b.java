package p286dh;

import androidx.recyclerview.widget.C1167l;
import p614rp.C18248r0;

/* JADX INFO: renamed from: dh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C13080b implements InterfaceC13085g {
    /* JADX INFO: renamed from: c */
    public static char m70363c(char c10, int i10) {
        int i11 = c10 + ((i10 * 149) % 255) + 1;
        return i11 <= 255 ? (char) i11 : (char) (i11 - 256);
    }

    @Override // p286dh.InterfaceC13085g
    /* JADX INFO: renamed from: a */
    public void mo70361a(C13086h c13086h) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (c13086h.m70395i()) {
            sb2.append(c13086h.m70389c());
            c13086h.f73743f++;
            if (C13088j.m70421n(c13086h.m70390d(), c13086h.f73743f, m70364b()) != m70364b()) {
                c13086h.m70401o(0);
                break;
            }
        }
        int length = sb2.length() - 1;
        int iM70387a = c13086h.m70387a() + length + 1;
        c13086h.m70403q(iM70387a);
        boolean z10 = c13086h.m70393g().m70424a() - iM70387a > 0;
        if (c13086h.m70395i() || z10) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else if (length > 1555) {
                C18248r0.m88772a("Message length not in valid ranges: ".concat(String.valueOf(length)));
                return;
            } else {
                sb2.setCharAt(0, (char) ((length / C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION) + 249));
                sb2.insert(1, (char) (length % C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION));
            }
        }
        int length2 = sb2.length();
        for (int i10 = 0; i10 < length2; i10++) {
            c13086h.m70404r(m70363c(sb2.charAt(i10), c13086h.m70387a() + 1));
        }
    }

    /* JADX INFO: renamed from: b */
    public int m70364b() {
        return 5;
    }
}
