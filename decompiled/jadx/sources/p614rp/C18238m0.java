package p614rp;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p627sp.C18531e;

/* JADX INFO: renamed from: rp.m0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18238m0 implements Comparable<C18238m0> {

    /* JADX INFO: renamed from: b */
    public static final a f93349b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final String f93350c;

    /* JADX INFO: renamed from: a */
    public final C18241o f93351a;

    static {
        String str = File.separator;
        str.getClass();
        f93350c = str;
    }

    public C18238m0(C18241o c18241o) {
        c18241o.getClass();
        this.f93351a = c18241o;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ C18238m0 m88689n(C18238m0 c18238m0, C18238m0 c18238m1, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return c18238m0.m88699m(c18238m1, z10);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C18238m0 c18238m0) {
        c18238m0.getClass();
        return m88691b().compareTo(c18238m0.m88691b());
    }

    /* JADX INFO: renamed from: b */
    public final C18241o m88691b() {
        return this.f93351a;
    }

    /* JADX INFO: renamed from: c */
    public final C18238m0 m88692c() {
        int iM89867o = C18531e.m89867o(this);
        if (iM89867o == -1) {
            return null;
        }
        return new C18238m0(m88691b().mo88721H(0, iM89867o));
    }

    /* JADX INFO: renamed from: d */
    public final List<C18241o> m88693d() {
        ArrayList arrayList = new ArrayList();
        int iM89867o = C18531e.m89867o(this);
        if (iM89867o == -1) {
            iM89867o = 0;
        } else if (iM89867o < m88691b().m88719F() && m88691b().m88730f(iM89867o) == 92) {
            iM89867o++;
        }
        int iM88719F = m88691b().m88719F();
        int i10 = iM89867o;
        while (iM89867o < iM88719F) {
            if (m88691b().m88730f(iM89867o) == 47 || m88691b().m88730f(iM89867o) == 92) {
                arrayList.add(m88691b().mo88721H(i10, iM89867o));
                i10 = iM89867o + 1;
            }
            iM89867o++;
        }
        if (i10 < m88691b().m88719F()) {
            arrayList.add(m88691b().mo88721H(i10, m88691b().m88719F()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final String m88694e() {
        return m88695f().m88724L();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18238m0) && C15526s.m79938b(((C18238m0) obj).m88691b(), m88691b());
    }

    /* JADX INFO: renamed from: f */
    public final C18241o m88695f() {
        int iM89864l = C18531e.m89864l(this);
        if (iM89864l != -1) {
            return C18241o.m88709I(m88691b(), iM89864l + 1, 0, 2, null);
        }
        return (m88701q() == null || m88691b().m88719F() != 2) ? m88691b() : C18241o.f93359e;
    }

    /* JADX INFO: renamed from: g */
    public final C18238m0 m88696g() {
        if (C15526s.m79938b(m88691b(), C18531e.f94295d) || C15526s.m79938b(m88691b(), C18531e.f94292a) || C15526s.m79938b(m88691b(), C18531e.f94293b) || C18531e.m89866n(this)) {
            return null;
        }
        int iM89864l = C18531e.m89864l(this);
        if (iM89864l == 2 && m88701q() != null) {
            if (m88691b().m88719F() == 3) {
                return null;
            }
            return new C18238m0(C18241o.m88709I(m88691b(), 0, 3, 1, null));
        }
        if (iM89864l == 1 && m88691b().m88720G(C18531e.f94293b)) {
            return null;
        }
        if (iM89864l != -1 || m88701q() == null) {
            if (iM89864l == -1) {
                return new C18238m0(C18531e.f94295d);
            }
            return iM89864l == 0 ? new C18238m0(C18241o.m88709I(m88691b(), 0, 1, 1, null)) : new C18238m0(C18241o.m88709I(m88691b(), 0, iM89864l, 1, null));
        }
        if (m88691b().m88719F() == 2) {
            return null;
        }
        return new C18238m0(C18241o.m88709I(m88691b(), 0, 2, 1, null));
    }

    /* JADX INFO: renamed from: h */
    public final C18238m0 m88697h(C18238m0 c18238m0) {
        c18238m0.getClass();
        if (!C15526s.m79938b(m88692c(), c18238m0.m88692c())) {
            C18236l0.m88687a("Paths of different roots cannot be relative to each other: ", this, " and ", c18238m0);
            return null;
        }
        List<C18241o> listM88693d = m88693d();
        List<C18241o> listM88693d2 = c18238m0.m88693d();
        int iMin = Math.min(listM88693d.size(), listM88693d2.size());
        int i10 = 0;
        while (i10 < iMin && C15526s.m79938b(listM88693d.get(i10), listM88693d2.get(i10))) {
            i10++;
        }
        if (i10 == iMin && m88691b().m88719F() == c18238m0.m88691b().m88719F()) {
            return a.m88703e(f93349b, ".", false, 1, null);
        }
        if (listM88693d2.subList(i10, listM88693d2.size()).indexOf(C18531e.f94296e) != -1) {
            C18236l0.m88687a("Impossible relative path to resolve: ", this, " and ", c18238m0);
            return null;
        }
        if (C15526s.m79938b(c18238m0.m88691b(), C18531e.f94295d)) {
            return this;
        }
        C18231j c18231j = new C18231j();
        C18241o c18241oM89865m = C18531e.m89865m(c18238m0);
        if (c18241oM89865m == null && (c18241oM89865m = C18531e.m89865m(this)) == null) {
            c18241oM89865m = C18531e.m89871s(f93350c);
        }
        int size = listM88693d2.size();
        for (int i11 = i10; i11 < size; i11++) {
            c18231j.mo88627Y(C18531e.f94296e);
            c18231j.mo88627Y(c18241oM89865m);
        }
        int size2 = listM88693d.size();
        while (i10 < size2) {
            c18231j.mo88627Y(listM88693d.get(i10));
            c18231j.mo88627Y(c18241oM89865m);
            i10++;
        }
        return C18531e.m89869q(c18231j, false);
    }

    public int hashCode() {
        return m88691b().hashCode();
    }

    public final boolean isAbsolute() {
        return C18531e.m89867o(this) != -1;
    }

    /* JADX INFO: renamed from: l */
    public final C18238m0 m88698l(String str) {
        str.getClass();
        return C18531e.m89862j(this, C18531e.m89869q(new C18231j().mo88620O(str), false), false);
    }

    /* JADX INFO: renamed from: m */
    public final C18238m0 m88699m(C18238m0 c18238m0, boolean z10) {
        c18238m0.getClass();
        return C18531e.m89862j(this, c18238m0, z10);
    }

    /* JADX INFO: renamed from: o */
    public final Path m88700o() {
        Path path = Paths.get(toString(), new String[0]);
        path.getClass();
        return path;
    }

    /* JADX INFO: renamed from: q */
    public final Character m88701q() {
        if (C18241o.m88711r(m88691b(), C18531e.f94292a, 0, 2, null) != -1 || m88691b().m88719F() < 2 || m88691b().m88730f(1) != 58) {
            return null;
        }
        char cM88730f = (char) m88691b().m88730f(0);
        if (('a' > cM88730f || cM88730f >= '{') && ('A' > cM88730f || cM88730f >= '[')) {
            return null;
        }
        return Character.valueOf(cM88730f);
    }

    public final File toFile() {
        return new File(toString());
    }

    public String toString() {
        return m88691b().m88724L();
    }

    /* JADX INFO: renamed from: rp.m0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ C18238m0 m88702d(a aVar, File file, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.m88705a(file, z10);
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ C18238m0 m88703e(a aVar, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.m88706b(str, z10);
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ C18238m0 m88704f(a aVar, Path path, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return aVar.m88707c(path, z10);
        }

        /* JADX INFO: renamed from: a */
        public final C18238m0 m88705a(File file, boolean z10) {
            file.getClass();
            String string = file.toString();
            string.getClass();
            return m88706b(string, z10);
        }

        /* JADX INFO: renamed from: b */
        public final C18238m0 m88706b(String str, boolean z10) {
            str.getClass();
            return C18531e.m89863k(str, z10);
        }

        /* JADX INFO: renamed from: c */
        public final C18238m0 m88707c(Path path, boolean z10) {
            path.getClass();
            return m88706b(path.toString(), z10);
        }

        public a() {
        }
    }
}
