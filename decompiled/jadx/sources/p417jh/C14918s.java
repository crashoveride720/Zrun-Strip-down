package p417jh;

import androidx.recyclerview.widget.C1167l;
import com.jieli.jl_rcsp.constant.Command;
import p580qg.C17673h;
import p580qg.C17678m;
import p614rp.C18248r0;
import p732xg.C20164a;

/* JADX INFO: renamed from: jh.s */
/* JADX INFO: loaded from: classes4.dex */
public final class C14918s {

    /* JADX INFO: renamed from: a */
    public final C20164a f81110a;

    /* JADX INFO: renamed from: b */
    public final C14912m f81111b = new C14912m();

    /* JADX INFO: renamed from: c */
    public final StringBuilder f81112c = new StringBuilder();

    public C14918s(C20164a c20164a) {
        this.f81110a = c20164a;
    }

    /* JADX INFO: renamed from: g */
    public static int m77358g(C20164a c20164a, int i10, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            if (c20164a.m95401h(i10 + i13)) {
                i12 |= 1 << ((i11 - i13) - 1);
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: a */
    public String m77359a(StringBuilder sb2, int i10) throws C17678m, C17673h {
        String str = null;
        while (true) {
            C14914o c14914oM77361c = m77361c(i10, str);
            String strM77355a = C14917r.m77355a(c14914oM77361c.m77347b());
            if (strM77355a != null) {
                sb2.append(strM77355a);
            }
            String strValueOf = c14914oM77361c.m77349d() ? String.valueOf(c14914oM77361c.m77348c()) : null;
            if (i10 == c14914oM77361c.m77354a()) {
                return sb2.toString();
            }
            i10 = c14914oM77361c.m77354a();
            str = strValueOf;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C14913n m77360b(int i10) {
        char c10;
        int iM77364f = m77364f(i10, 5);
        if (iM77364f == 15) {
            return new C14913n(i10 + 5, '$');
        }
        if (iM77364f >= 5 && iM77364f < 15) {
            return new C14913n(i10 + 5, (char) (iM77364f + 43));
        }
        int iM77364f2 = m77364f(i10, 6);
        if (iM77364f2 >= 32 && iM77364f2 < 58) {
            return new C14913n(i10 + 6, (char) (iM77364f2 + 33));
        }
        switch (iM77364f2) {
            case 58:
                c10 = '*';
                break;
            case 59:
                c10 = ',';
                break;
            case 60:
                c10 = '-';
                break;
            case 61:
                c10 = '.';
                break;
            case 62:
                c10 = '/';
                break;
            default:
                C18248r0.m88772a("Decoding invalid alphanumeric value: ".concat(String.valueOf(iM77364f2)));
                return null;
        }
        return new C14913n(i10 + 6, c10);
    }

    /* JADX INFO: renamed from: c */
    public C14914o m77361c(int i10, String str) throws C17673h {
        this.f81112c.setLength(0);
        if (str != null) {
            this.f81112c.append(str);
        }
        this.f81111b.m77344h(i10);
        C14914o c14914oM77372o = m77372o();
        return (c14914oM77372o == null || !c14914oM77372o.m77349d()) ? new C14914o(this.f81111b.m77337a(), this.f81112c.toString()) : new C14914o(this.f81111b.m77337a(), this.f81112c.toString(), c14914oM77372o.m77348c());
    }

    /* JADX INFO: renamed from: d */
    public final C14913n m77362d(int i10) throws C17673h {
        int iM77364f = m77364f(i10, 5);
        if (iM77364f == 15) {
            return new C14913n(i10 + 5, '$');
        }
        char c10 = '+';
        if (iM77364f >= 5 && iM77364f < 15) {
            return new C14913n(i10 + 5, (char) (iM77364f + 43));
        }
        int iM77364f2 = m77364f(i10, 7);
        if (iM77364f2 >= 64 && iM77364f2 < 90) {
            return new C14913n(i10 + 7, (char) (iM77364f2 + 1));
        }
        if (iM77364f2 >= 90 && iM77364f2 < 116) {
            return new C14913n(i10 + 7, (char) (iM77364f2 + 7));
        }
        switch (m77364f(i10, 8)) {
            case 232:
                c10 = '!';
                break;
            case 233:
                c10 = '\"';
                break;
            case 234:
                c10 = '%';
                break;
            case 235:
                c10 = '&';
                break;
            case 236:
                c10 = '\'';
                break;
            case 237:
                c10 = '(';
                break;
            case 238:
                c10 = ')';
                break;
            case 239:
                c10 = '*';
                break;
            case 240:
                break;
            case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                c10 = ',';
                break;
            case Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE /* 242 */:
                c10 = '-';
                break;
            case 243:
                c10 = '.';
                break;
            case 244:
                c10 = '/';
                break;
            case 245:
                c10 = ':';
                break;
            case 246:
                c10 = ';';
                break;
            case 247:
                c10 = '<';
                break;
            case 248:
                c10 = '=';
                break;
            case 249:
                c10 = '>';
                break;
            case C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION /* 250 */:
                c10 = '?';
                break;
            case 251:
                c10 = '_';
                break;
            case 252:
                c10 = ' ';
                break;
            default:
                throw C17673h.m86239a();
        }
        return new C14913n(i10 + 8, c10);
    }

    /* JADX INFO: renamed from: e */
    public final C14915p m77363e(int i10) throws C17673h {
        int i11 = i10 + 7;
        if (i11 <= this.f81110a.m95405l()) {
            int iM77364f = m77364f(i10, 7) - 8;
            return new C14915p(i11, iM77364f / 11, iM77364f % 11);
        }
        int iM77364f2 = m77364f(i10, 4);
        C20164a c20164a = this.f81110a;
        return iM77364f2 == 0 ? new C14915p(c20164a.m95405l(), 10, 10) : new C14915p(c20164a.m95405l(), iM77364f2 - 1, 10);
    }

    /* JADX INFO: renamed from: f */
    public int m77364f(int i10, int i11) {
        return m77358g(this.f81110a, i10, i11);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m77365h(int i10) {
        int i11 = i10 + 3;
        if (i11 > this.f81110a.m95405l()) {
            return false;
        }
        while (i10 < i11) {
            if (this.f81110a.m95401h(i10)) {
                return false;
            }
            i10++;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m77366i(int i10) {
        int i11;
        if (i10 + 1 > this.f81110a.m95405l()) {
            return false;
        }
        for (int i12 = 0; i12 < 5 && (i11 = i12 + i10) < this.f81110a.m95405l(); i12++) {
            C20164a c20164a = this.f81110a;
            if (i12 == 2) {
                if (!c20164a.m95401h(i10 + 2)) {
                    return false;
                }
            } else if (c20164a.m95401h(i11)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m77367j(int i10) {
        int i11;
        if (i10 + 1 > this.f81110a.m95405l()) {
            return false;
        }
        for (int i12 = 0; i12 < 4 && (i11 = i12 + i10) < this.f81110a.m95405l(); i12++) {
            if (this.f81110a.m95401h(i11)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m77368k(int i10) {
        int iM77364f;
        if (i10 + 5 > this.f81110a.m95405l()) {
            return false;
        }
        int iM77364f2 = m77364f(i10, 5);
        if (iM77364f2 < 5 || iM77364f2 >= 16) {
            return i10 + 6 <= this.f81110a.m95405l() && (iM77364f = m77364f(i10, 6)) >= 16 && iM77364f < 63;
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m77369l(int i10) {
        int iM77364f;
        if (i10 + 5 > this.f81110a.m95405l()) {
            return false;
        }
        int iM77364f2 = m77364f(i10, 5);
        if (iM77364f2 >= 5 && iM77364f2 < 16) {
            return true;
        }
        if (i10 + 7 > this.f81110a.m95405l()) {
            return false;
        }
        int iM77364f3 = m77364f(i10, 7);
        if (iM77364f3 < 64 || iM77364f3 >= 116) {
            return i10 + 8 <= this.f81110a.m95405l() && (iM77364f = m77364f(i10, 8)) >= 232 && iM77364f < 253;
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m77370m(int i10) {
        if (i10 + 7 > this.f81110a.m95405l()) {
            return i10 + 4 <= this.f81110a.m95405l();
        }
        int i11 = i10;
        while (true) {
            int i12 = i10 + 3;
            C20164a c20164a = this.f81110a;
            if (i11 >= i12) {
                return c20164a.m95401h(i12);
            }
            if (c20164a.m95401h(i11)) {
                return true;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: n */
    public final C14911l m77371n() {
        while (true) {
            boolean zM77368k = m77368k(this.f81111b.m77337a());
            C14912m c14912m = this.f81111b;
            if (!zM77368k) {
                boolean zM77365h = m77365h(c14912m.m77337a());
                C14912m c14912m2 = this.f81111b;
                if (zM77365h) {
                    c14912m2.m77338b(3);
                    this.f81111b.m77343g();
                } else if (m77366i(c14912m2.m77337a())) {
                    int iM77337a = this.f81111b.m77337a() + 5;
                    int iM95405l = this.f81110a.m95405l();
                    C14912m c14912m3 = this.f81111b;
                    if (iM77337a < iM95405l) {
                        c14912m3.m77338b(5);
                    } else {
                        c14912m3.m77344h(this.f81110a.m95405l());
                    }
                    this.f81111b.m77342f();
                }
                return new C14911l(false);
            }
            C14913n c14913nM77360b = m77360b(c14912m.m77337a());
            this.f81111b.m77344h(c14913nM77360b.m77354a());
            if (c14913nM77360b.m77346c()) {
                return new C14911l(new C14914o(this.f81111b.m77337a(), this.f81112c.toString()), true);
            }
            this.f81112c.append(c14913nM77360b.m77345b());
        }
    }

    /* JADX INFO: renamed from: o */
    public final C14914o m77372o() throws C17673h {
        C14911l c14911lM77374q;
        boolean zM77336b;
        do {
            int iM77337a = this.f81111b.m77337a();
            if (this.f81111b.m77339c()) {
                c14911lM77374q = m77371n();
                zM77336b = c14911lM77374q.m77336b();
            } else if (this.f81111b.m77340d()) {
                c14911lM77374q = m77373p();
                zM77336b = c14911lM77374q.m77336b();
            } else {
                c14911lM77374q = m77374q();
                zM77336b = c14911lM77374q.m77336b();
            }
            if (iM77337a == this.f81111b.m77337a() && !zM77336b) {
                break;
            }
        } while (!zM77336b);
        return c14911lM77374q.m77335a();
    }

    /* JADX INFO: renamed from: p */
    public final C14911l m77373p() throws C17673h {
        while (true) {
            boolean zM77369l = m77369l(this.f81111b.m77337a());
            C14912m c14912m = this.f81111b;
            if (!zM77369l) {
                boolean zM77365h = m77365h(c14912m.m77337a());
                C14912m c14912m2 = this.f81111b;
                if (zM77365h) {
                    c14912m2.m77338b(3);
                    this.f81111b.m77343g();
                } else if (m77366i(c14912m2.m77337a())) {
                    int iM77337a = this.f81111b.m77337a() + 5;
                    int iM95405l = this.f81110a.m95405l();
                    C14912m c14912m3 = this.f81111b;
                    if (iM77337a < iM95405l) {
                        c14912m3.m77338b(5);
                    } else {
                        c14912m3.m77344h(this.f81110a.m95405l());
                    }
                    this.f81111b.m77341e();
                }
                return new C14911l(false);
            }
            C14913n c14913nM77362d = m77362d(c14912m.m77337a());
            this.f81111b.m77344h(c14913nM77362d.m77354a());
            if (c14913nM77362d.m77346c()) {
                return new C14911l(new C14914o(this.f81111b.m77337a(), this.f81112c.toString()), true);
            }
            this.f81112c.append(c14913nM77362d.m77345b());
        }
    }

    /* JADX INFO: renamed from: q */
    public final C14911l m77374q() throws C17673h {
        while (true) {
            boolean zM77370m = m77370m(this.f81111b.m77337a());
            C14912m c14912m = this.f81111b;
            if (!zM77370m) {
                if (m77367j(c14912m.m77337a())) {
                    this.f81111b.m77341e();
                    this.f81111b.m77338b(4);
                }
                return new C14911l(false);
            }
            C14915p c14915pM77363e = m77363e(c14912m.m77337a());
            this.f81111b.m77344h(c14915pM77363e.m77354a());
            if (c14915pM77363e.m77352d()) {
                boolean zM77353e = c14915pM77363e.m77353e();
                C14912m c14912m2 = this.f81111b;
                return new C14911l(zM77353e ? new C14914o(c14912m2.m77337a(), this.f81112c.toString()) : new C14914o(c14912m2.m77337a(), this.f81112c.toString(), c14915pM77363e.m77351c()), true);
            }
            this.f81112c.append(c14915pM77363e.m77350b());
            if (c14915pM77363e.m77353e()) {
                return new C14911l(new C14914o(this.f81111b.m77337a(), this.f81112c.toString()), true);
            }
            this.f81112c.append(c14915pM77363e.m77351c());
        }
    }
}
