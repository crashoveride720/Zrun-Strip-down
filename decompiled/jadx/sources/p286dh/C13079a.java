package p286dh;

import p614rp.C18248r0;

/* JADX INFO: renamed from: dh.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C13079a implements InterfaceC13085g {
    /* JADX INFO: renamed from: b */
    public static char m70360b(char c10, char c11) {
        if (C13088j.m70413f(c10) && C13088j.m70413f(c11)) {
            return (char) (((c10 - '0') * 10) + (c11 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c10 + c11);
    }

    @Override // p286dh.InterfaceC13085g
    /* JADX INFO: renamed from: a */
    public void mo70361a(C13086h c13086h) {
        if (C13088j.m70408a(c13086h.m70390d(), c13086h.f73743f) >= 2) {
            c13086h.m70404r(m70360b(c13086h.m70390d().charAt(c13086h.f73743f), c13086h.m70390d().charAt(c13086h.f73743f + 1)));
            c13086h.f73743f += 2;
            return;
        }
        char cM70389c = c13086h.m70389c();
        int iM70421n = C13088j.m70421n(c13086h.m70390d(), c13086h.f73743f, m70362c());
        if (iM70421n == m70362c()) {
            if (!C13088j.m70414g(cM70389c)) {
                c13086h.m70404r((char) (cM70389c + 1));
                c13086h.f73743f++;
                return;
            } else {
                c13086h.m70404r((char) 235);
                c13086h.m70404r((char) (cM70389c - 127));
                c13086h.f73743f++;
                return;
            }
        }
        if (iM70421n == 1) {
            c13086h.m70404r((char) 230);
            c13086h.m70401o(1);
            return;
        }
        if (iM70421n == 2) {
            c13086h.m70404r((char) 239);
            c13086h.m70401o(2);
            return;
        }
        if (iM70421n == 3) {
            c13086h.m70404r((char) 238);
            c13086h.m70401o(3);
        } else if (iM70421n == 4) {
            c13086h.m70404r((char) 240);
            c13086h.m70401o(4);
        } else if (iM70421n != 5) {
            C18248r0.m88772a("Illegal mode: ".concat(String.valueOf(iM70421n)));
        } else {
            c13086h.m70404r((char) 231);
            c13086h.m70401o(5);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m70362c() {
        return 0;
    }
}
