package p286dh;

import p614rp.C18248r0;

/* JADX INFO: renamed from: dh.c */
/* JADX INFO: loaded from: classes4.dex */
public class C13081c implements InterfaceC13085g {
    /* JADX INFO: renamed from: d */
    public static String m70365d(CharSequence charSequence) {
        int iCharAt = (charSequence.charAt(0) * 1600) + (charSequence.charAt(1) * '(') + charSequence.charAt(2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    /* JADX INFO: renamed from: g */
    public static void m70366g(C13086h c13086h, StringBuilder sb2) {
        c13086h.m70405s(m70365d(sb2));
        sb2.delete(0, 3);
    }

    @Override // p286dh.InterfaceC13085g
    /* JADX INFO: renamed from: a */
    public void mo70361a(C13086h c13086h) {
        StringBuilder sb2 = new StringBuilder();
        while (c13086h.m70395i()) {
            char cM70389c = c13086h.m70389c();
            c13086h.f73743f++;
            int iMo70368c = mo70368c(cM70389c, sb2);
            int iM70387a = c13086h.m70387a() + ((sb2.length() / 3) << 1);
            c13086h.m70403q(iM70387a);
            int iM70424a = c13086h.m70393g().m70424a() - iM70387a;
            if (!c13086h.m70395i()) {
                StringBuilder sb3 = new StringBuilder();
                if (sb2.length() % 3 == 2 && iM70424a != 2) {
                    iMo70368c = m70367b(c13086h, sb2, sb3, iMo70368c);
                }
                while (sb2.length() % 3 == 1 && (iMo70368c > 3 || iM70424a != 1)) {
                    iMo70368c = m70367b(c13086h, sb2, sb3, iMo70368c);
                }
                break;
            }
            if (sb2.length() % 3 == 0 && C13088j.m70421n(c13086h.m70390d(), c13086h.f73743f, mo70369e()) != mo70369e()) {
                c13086h.m70401o(0);
                break;
            }
        }
        mo70370f(c13086h, sb2);
    }

    /* JADX INFO: renamed from: b */
    public final int m70367b(C13086h c13086h, StringBuilder sb2, StringBuilder sb3, int i10) {
        int length = sb2.length();
        sb2.delete(length - i10, length);
        c13086h.f73743f--;
        int iMo70368c = mo70368c(c13086h.m70389c(), sb3);
        c13086h.m70397k();
        return iMo70368c;
    }

    /* JADX INFO: renamed from: c */
    public int mo70368c(char c10, StringBuilder sb2) {
        if (c10 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c10 >= '0' && c10 <= '9') {
            sb2.append((char) (c10 - ','));
            return 1;
        }
        if (c10 >= 'A' && c10 <= 'Z') {
            sb2.append((char) (c10 - '3'));
            return 1;
        }
        if (c10 < ' ') {
            sb2.append((char) 0);
            sb2.append(c10);
            return 2;
        }
        if (c10 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - '!'));
            return 2;
        }
        if (c10 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - '+'));
            return 2;
        }
        if (c10 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - 'E'));
            return 2;
        }
        if (c10 > 127) {
            sb2.append("\u0001\u001e");
            return mo70368c((char) (c10 - 128), sb2) + 2;
        }
        sb2.append((char) 2);
        sb2.append((char) (c10 - '`'));
        return 2;
    }

    /* JADX INFO: renamed from: e */
    public int mo70369e() {
        return 1;
    }

    /* JADX INFO: renamed from: f */
    public void mo70370f(C13086h c13086h, StringBuilder sb2) {
        int length = (sb2.length() / 3) << 1;
        int length2 = sb2.length() % 3;
        int iM70387a = c13086h.m70387a() + length;
        c13086h.m70403q(iM70387a);
        int iM70424a = c13086h.m70393g().m70424a() - iM70387a;
        if (length2 == 2) {
            sb2.append((char) 0);
            while (sb2.length() >= 3) {
                m70366g(c13086h, sb2);
            }
            if (c13086h.m70395i()) {
                c13086h.m70404r((char) 254);
            }
        } else if (iM70424a == 1 && length2 == 1) {
            while (sb2.length() >= 3) {
                m70366g(c13086h, sb2);
            }
            if (c13086h.m70395i()) {
                c13086h.m70404r((char) 254);
            }
            c13086h.f73743f--;
        } else {
            if (length2 != 0) {
                C18248r0.m88772a("Unexpected case. Please report!");
                return;
            }
            while (sb2.length() >= 3) {
                m70366g(c13086h, sb2);
            }
            if (iM70424a > 0 || c13086h.m70395i()) {
                c13086h.m70404r((char) 254);
            }
        }
        c13086h.m70401o(0);
    }
}
