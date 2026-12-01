package p286dh;

import p614rp.C18248r0;

/* JADX INFO: renamed from: dh.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C13084f implements InterfaceC13085g {
    /* JADX INFO: renamed from: b */
    public static void m70383b(char c10, StringBuilder sb2) {
        if (c10 >= ' ' && c10 <= '?') {
            sb2.append(c10);
        } else if (c10 < '@' || c10 > '^') {
            C13088j.m70412e(c10);
        } else {
            sb2.append((char) (c10 - '@'));
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m70384c(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            C18248r0.m88772a("StringBuilder must not be empty");
            return null;
        }
        int iCharAt = (charSequence.charAt(0) << 18) + ((length >= 2 ? charSequence.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(3) : (char) 0);
        char c10 = (char) ((iCharAt >> 16) & 255);
        char c11 = (char) ((iCharAt >> 8) & 255);
        char c12 = (char) (iCharAt & 255);
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c10);
        if (length >= 2) {
            sb2.append(c11);
        }
        if (length >= 3) {
            sb2.append(c12);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public static void m70385e(C13086h c13086h, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                c13086h.m70401o(0);
                return;
            }
            boolean z10 = true;
            if (length == 1) {
                c13086h.m70402p();
                int iM70424a = c13086h.m70393g().m70424a() - c13086h.m70387a();
                int iM70392f = c13086h.m70392f();
                if (iM70392f > iM70424a) {
                    c13086h.m70403q(c13086h.m70387a() + 1);
                    iM70424a = c13086h.m70393g().m70424a() - c13086h.m70387a();
                }
                if (iM70392f <= iM70424a && iM70424a <= 2) {
                    c13086h.m70401o(0);
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i10 = length - 1;
            String strM70384c = m70384c(charSequence);
            if (c13086h.m70395i() || i10 > 2) {
                z10 = false;
            }
            if (i10 <= 2) {
                c13086h.m70403q(c13086h.m70387a() + i10);
                if (c13086h.m70393g().m70424a() - c13086h.m70387a() >= 3) {
                    c13086h.m70403q(c13086h.m70387a() + strM70384c.length());
                    z10 = false;
                }
            }
            if (z10) {
                c13086h.m70397k();
                c13086h.f73743f -= i10;
            } else {
                c13086h.m70405s(strM70384c);
            }
            c13086h.m70401o(0);
        } catch (Throwable th2) {
            c13086h.m70401o(0);
            throw th2;
        }
    }

    @Override // p286dh.InterfaceC13085g
    /* JADX INFO: renamed from: a */
    public void mo70361a(C13086h c13086h) {
        StringBuilder sb2 = new StringBuilder();
        while (c13086h.m70395i()) {
            m70383b(c13086h.m70389c(), sb2);
            c13086h.f73743f++;
            if (sb2.length() >= 4) {
                c13086h.m70405s(m70384c(sb2));
                sb2.delete(0, 4);
                if (C13088j.m70421n(c13086h.m70390d(), c13086h.f73743f, m70386d()) != m70386d()) {
                    c13086h.m70401o(0);
                    break;
                }
            }
        }
        sb2.append((char) 31);
        m70385e(c13086h, sb2);
    }

    /* JADX INFO: renamed from: d */
    public int m70386d() {
        return 4;
    }
}
