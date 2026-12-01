package p286dh;

/* JADX INFO: renamed from: dh.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C13092n extends C13081c {
    @Override // p286dh.C13081c, p286dh.InterfaceC13085g
    /* JADX INFO: renamed from: a */
    public void mo70361a(C13086h c13086h) {
        StringBuilder sb2 = new StringBuilder();
        while (c13086h.m70395i()) {
            char cM70389c = c13086h.m70389c();
            c13086h.f73743f++;
            mo70368c(cM70389c, sb2);
            if (sb2.length() % 3 == 0) {
                C13081c.m70366g(c13086h, sb2);
                if (C13088j.m70421n(c13086h.m70390d(), c13086h.f73743f, mo70369e()) != mo70369e()) {
                    c13086h.m70401o(0);
                    break;
                }
            }
        }
        mo70370f(c13086h, sb2);
    }

    @Override // p286dh.C13081c
    /* JADX INFO: renamed from: c */
    public int mo70368c(char c10, StringBuilder sb2) {
        if (c10 == '\r') {
            sb2.append((char) 0);
        } else if (c10 == ' ') {
            sb2.append((char) 3);
        } else if (c10 == '*') {
            sb2.append((char) 1);
        } else if (c10 == '>') {
            sb2.append((char) 2);
        } else if (c10 >= '0' && c10 <= '9') {
            sb2.append((char) (c10 - ','));
        } else if (c10 < 'A' || c10 > 'Z') {
            C13088j.m70412e(c10);
        } else {
            sb2.append((char) (c10 - '3'));
        }
        return 1;
    }

    @Override // p286dh.C13081c
    /* JADX INFO: renamed from: e */
    public int mo70369e() {
        return 3;
    }

    @Override // p286dh.C13081c
    /* JADX INFO: renamed from: f */
    public void mo70370f(C13086h c13086h, StringBuilder sb2) {
        c13086h.m70402p();
        int iM70424a = c13086h.m70393g().m70424a() - c13086h.m70387a();
        c13086h.f73743f -= sb2.length();
        if (c13086h.m70392f() > 1 || iM70424a > 1 || c13086h.m70392f() != iM70424a) {
            c13086h.m70404r((char) 254);
        }
        if (c13086h.m70391e() < 0) {
            c13086h.m70401o(0);
        }
    }
}
