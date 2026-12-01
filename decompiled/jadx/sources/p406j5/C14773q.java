package p406j5;

import ao.C1301a;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C15526s;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19633v;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: j5.q */
/* JADX INFO: loaded from: classes.dex */
public final class C14773q {

    /* JADX INFO: renamed from: j5.q$a */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return C1301a.m6936a(((C14772p.a) t10).f80485a, ((C14772p.a) t11).f80485a);
        }
    }

    /* JADX INFO: renamed from: j5.q$b */
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return C1301a.m6936a(((C14772p.d) t10).f80498a, ((C14772p.d) t11).f80498a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m76563a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            int i13 = i12 + 1;
            if (i12 == 0 && cCharAt != '(') {
                return false;
            }
            if (cCharAt == '(') {
                i11++;
            } else if (cCharAt == ')' && (i11 = i11 - 1) == 0 && i12 != str.length() - 1) {
                return false;
            }
            i10++;
            i12 = i13;
        }
        return i11 == 0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m76564b(String str, String str2) {
        str.getClass();
        if (C15526s.m79938b(str, str2)) {
            return true;
        }
        if (m76563a(str)) {
            return C15526s.m79938b(C19614g0.m93920m1(str.substring(1, str.length() - 1)).toString(), str2);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m76565c(C14772p.a aVar, Object obj) {
        aVar.getClass();
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof C14772p.a)) {
            return false;
        }
        C14772p.a aVar2 = (C14772p.a) obj;
        if (aVar.m76560a() != aVar2.m76560a() || !C15526s.m79938b(aVar.f80485a, aVar2.f80485a) || aVar.f80487c != aVar2.f80487c) {
            return false;
        }
        String str = aVar.f80489e;
        String str2 = aVar2.f80489e;
        if (aVar.f80490f == 1 && aVar2.f80490f == 2 && str != null && !m76564b(str, str2)) {
            return false;
        }
        if (aVar.f80490f == 2 && aVar2.f80490f == 1 && str2 != null && !m76564b(str2, str)) {
            return false;
        }
        int i10 = aVar.f80490f;
        return (i10 == 0 || i10 != aVar2.f80490f || (str == null ? str2 == null : m76564b(str, str2))) && aVar.f80491g == aVar2.f80491g;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m76566d(C14772p.c cVar, Object obj) {
        cVar.getClass();
        if (cVar == obj) {
            return true;
        }
        if (!(obj instanceof C14772p.c)) {
            return false;
        }
        C14772p.c cVar2 = (C14772p.c) obj;
        if (C15526s.m79938b(cVar.f80492a, cVar2.f80492a) && C15526s.m79938b(cVar.f80493b, cVar2.f80493b) && C15526s.m79938b(cVar.f80494c, cVar2.f80494c) && C15526s.m79938b(cVar.f80495d, cVar2.f80495d)) {
            return C15526s.m79938b(cVar.f80496e, cVar2.f80496e);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m76567e(C14772p.d dVar, Object obj) {
        dVar.getClass();
        if (dVar == obj) {
            return true;
        }
        if (!(obj instanceof C14772p.d)) {
            return false;
        }
        C14772p.d dVar2 = (C14772p.d) obj;
        if (dVar.f80499b == dVar2.f80499b && C15526s.m79938b(dVar.f80500c, dVar2.f80500c) && C15526s.m79938b(dVar.f80501d, dVar2.f80501d)) {
            return C19606c0.m93828U(dVar.f80498a, "index_", false, 2, null) ? C19606c0.m93828U(dVar2.f80498a, "index_", false, 2, null) : C15526s.m79938b(dVar.f80498a, dVar2.f80498a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m76568f(C14772p c14772p, Object obj) {
        Set<C14772p.d> set;
        c14772p.getClass();
        if (c14772p == obj) {
            return true;
        }
        if (!(obj instanceof C14772p)) {
            return false;
        }
        C14772p c14772p2 = (C14772p) obj;
        if (!C15526s.m79938b(c14772p.f80480a, c14772p2.f80480a) || !C15526s.m79938b(c14772p.f80481b, c14772p2.f80481b) || !C15526s.m79938b(c14772p.f80482c, c14772p2.f80482c)) {
            return false;
        }
        Set<C14772p.d> set2 = c14772p.f80483d;
        if (set2 == null || (set = c14772p2.f80483d) == null) {
            return true;
        }
        return C15526s.m79938b(set2, set);
    }

    /* JADX INFO: renamed from: g */
    public static final String m76569g(Collection<?> collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return " }";
        }
        return C19633v.m94001j(C20771a0.m97542h0(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null) + "},";
    }

    /* JADX INFO: renamed from: h */
    public static final int m76570h(C14772p.a aVar) {
        aVar.getClass();
        return (((((aVar.f80485a.hashCode() * 31) + aVar.f80491g) * 31) + (aVar.f80487c ? 1231 : 1237)) * 31) + aVar.f80488d;
    }

    /* JADX INFO: renamed from: i */
    public static final int m76571i(C14772p.c cVar) {
        cVar.getClass();
        return (((((((cVar.f80492a.hashCode() * 31) + cVar.f80493b.hashCode()) * 31) + cVar.f80494c.hashCode()) * 31) + cVar.f80495d.hashCode()) * 31) + cVar.f80496e.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public static final int m76572j(C14772p.d dVar) {
        dVar.getClass();
        return ((((((C19606c0.m93828U(dVar.f80498a, "index_", false, 2, null) ? -1184239155 : dVar.f80498a.hashCode()) * 31) + (dVar.f80499b ? 1 : 0)) * 31) + dVar.f80500c.hashCode()) * 31) + dVar.f80501d.hashCode();
    }

    /* JADX INFO: renamed from: k */
    public static final int m76573k(C14772p c14772p) {
        c14772p.getClass();
        return (((c14772p.f80480a.hashCode() * 31) + c14772p.f80481b.hashCode()) * 31) + c14772p.f80482c.hashCode();
    }

    /* JADX INFO: renamed from: l */
    public static final String m76574l(Collection<?> collection) {
        return C19633v.m94001j(C20771a0.m97542h0(collection, SystemInfoUtil.COMMA, null, null, 0, null, null, 62, null), null, 1, null) + C19633v.m94001j(" }", null, 1, null);
    }

    /* JADX INFO: renamed from: m */
    public static final String m76575m(Collection<?> collection) {
        return C19633v.m94001j(C20771a0.m97542h0(collection, SystemInfoUtil.COMMA, null, null, 0, null, null, 62, null), null, 1, null) + C19633v.m94001j("},", null, 1, null);
    }

    /* JADX INFO: renamed from: n */
    public static final String m76576n(C14772p.a aVar) {
        aVar.getClass();
        StringBuilder sb2 = new StringBuilder("\n            |Column {\n            |   name = '");
        sb2.append(aVar.f80485a);
        sb2.append("',\n            |   type = '");
        sb2.append(aVar.f80486b);
        sb2.append("',\n            |   affinity = '");
        sb2.append(aVar.f80491g);
        sb2.append("',\n            |   notNull = '");
        sb2.append(aVar.f80487c);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(aVar.f80488d);
        sb2.append("',\n            |   defaultValue = '");
        String str = aVar.f80489e;
        if (str == null) {
            str = "undefined";
        }
        sb2.append(str);
        sb2.append("'\n            |}\n        ");
        return C19633v.m94001j(C19633v.m94007p(sb2.toString(), null, 1, null), null, 1, null);
    }

    /* JADX INFO: renamed from: o */
    public static final String m76577o(C14772p.c cVar) {
        cVar.getClass();
        return C19633v.m94001j(C19633v.m94007p("\n            |ForeignKey {\n            |   referenceTable = '" + cVar.f80492a + "',\n            |   onDelete = '" + cVar.f80493b + "',\n            |   onUpdate = '" + cVar.f80494c + "',\n            |   columnNames = {" + m76575m(C20771a0.m97554t0(cVar.f80495d)) + "\n            |   referenceColumnNames = {" + m76574l(C20771a0.m97554t0(cVar.f80496e)) + "\n            |}\n        ", null, 1, null), null, 1, null);
    }

    /* JADX INFO: renamed from: p */
    public static final String m76578p(C14772p.d dVar) {
        dVar.getClass();
        return C19633v.m94001j(C19633v.m94007p("\n            |Index {\n            |   name = '" + dVar.f80498a + "',\n            |   unique = '" + dVar.f80499b + "',\n            |   columns = {" + m76575m(dVar.f80500c) + "\n            |   orders = {" + m76574l(dVar.f80501d) + "\n            |}\n        ", null, 1, null), null, 1, null);
    }

    /* JADX INFO: renamed from: q */
    public static final String m76579q(C14772p c14772p) {
        List listM97725l;
        c14772p.getClass();
        StringBuilder sb2 = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb2.append(c14772p.f80480a);
        sb2.append("',\n            |    columns = {");
        sb2.append(m76569g(C20771a0.m97555u0(c14772p.f80481b.values(), new a())));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(m76569g(c14772p.f80482c));
        sb2.append("\n            |    indices = {");
        Set<C14772p.d> set = c14772p.f80483d;
        if (set == null || (listM97725l = C20771a0.m97555u0(set, new b())) == null) {
            listM97725l = C20803r.m97725l();
        }
        sb2.append(m76569g(listM97725l));
        sb2.append("\n            |}\n        ");
        return C19633v.m94007p(sb2.toString(), null, 1, null);
    }
}
