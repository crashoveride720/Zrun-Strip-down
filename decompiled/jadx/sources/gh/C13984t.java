package gh;

import java.util.Map;
import p580qg.C17668c;
import p580qg.C17669d;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.t */
/* JADX INFO: loaded from: classes4.dex */
public final class C13984t extends AbstractC13989y {

    /* JADX INFO: renamed from: i */
    public final AbstractC13989y f77439i = new C13973i();

    /* JADX INFO: renamed from: s */
    public static C17683r m73844s(C17683r c17683r) throws C17673h {
        String strM86259f = c17683r.m86259f();
        if (strM86259f.charAt(0) != '0') {
            throw C17673h.m86239a();
        }
        C17683r c17683r2 = new C17683r(strM86259f.substring(1), null, c17683r.m86258e(), EnumC17666a.UPC_A);
        if (c17683r.m86257d() != null) {
            c17683r2.m86260g(c17683r.m86257d());
        }
        return c17683r2;
    }

    @Override // gh.AbstractC13982r, p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: a */
    public C17683r mo1149a(C17668c c17668c) throws C17678m, C17673h {
        return m73844s(this.f77439i.mo1149a(c17668c));
    }

    @Override // gh.AbstractC13982r, p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: b */
    public C17683r mo1150b(C17668c c17668c, Map<EnumC17670e, ?> map) throws C17678m, C17673h {
        return m73844s(this.f77439i.mo1150b(c17668c, map));
    }

    @Override // gh.AbstractC13989y, gh.AbstractC13982r
    /* JADX INFO: renamed from: c */
    public C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d {
        return m73844s(this.f77439i.mo73792c(i10, c20164a, map));
    }

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: l */
    public int mo73802l(C20164a c20164a, int[] iArr, StringBuilder sb2) throws C17678m {
        return this.f77439i.mo73802l(c20164a, iArr, sb2);
    }

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: m */
    public C17683r mo73845m(int i10, C20164a c20164a, int[] iArr, Map<EnumC17670e, ?> map) throws C17678m, C17673h, C17669d {
        return m73844s(this.f77439i.mo73845m(i10, c20164a, iArr, map));
    }

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: q */
    public EnumC17666a mo73803q() {
        return EnumC17666a.UPC_A;
    }
}
