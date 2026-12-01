package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class jb5 {

    /* JADX INFO: renamed from: a */
    public static final tb5 f50709a = new vb5();

    /* JADX INFO: renamed from: A */
    public static int m51217A(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ja5)) {
            int iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i10)).longValue()) * 9)) >>> 6;
                i10++;
            }
            return iNumberOfLeadingZeros;
        }
        ja5 ja5Var = (ja5) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i10 < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(ja5Var.m51212h(i10)) * 9)) >>> 6;
            i10++;
        }
        return iNumberOfLeadingZeros2;
    }

    /* JADX INFO: renamed from: B */
    public static int m51218B(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ja5)) {
            int iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i10)).longValue()) * 9)) >>> 6;
                i10++;
            }
            return iNumberOfLeadingZeros;
        }
        ja5 ja5Var = (ja5) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i10 < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(ja5Var.m51212h(i10)) * 9)) >>> 6;
            i10++;
        }
        return iNumberOfLeadingZeros2;
    }

    /* JADX INFO: renamed from: C */
    public static int m51219C(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof ja5)) {
            int iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue >> 63) ^ (jLongValue + jLongValue)) * 9)) >>> 6;
                i10++;
            }
            return iNumberOfLeadingZeros;
        }
        ja5 ja5Var = (ja5) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i10 < size) {
            long jM51212h = ja5Var.m51212h(i10);
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros((jM51212h >> 63) ^ (jM51212h + jM51212h)) * 9)) >>> 6;
            i10++;
        }
        return iNumberOfLeadingZeros2;
    }

    /* JADX INFO: renamed from: D */
    public static int m51220D(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof m95)) {
            int iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i10)).intValue()) * 9)) >>> 6;
                i10++;
            }
            return iNumberOfLeadingZeros;
        }
        m95 m95Var = (m95) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i10 < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(m95Var.m52748i(i10)) * 9)) >>> 6;
            i10++;
        }
        return iNumberOfLeadingZeros2;
    }

    /* JADX INFO: renamed from: E */
    public static int m51221E(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof m95)) {
            int iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i10)).intValue()) * 9)) >>> 6;
                i10++;
            }
            return iNumberOfLeadingZeros;
        }
        m95 m95Var = (m95) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i10 < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(m95Var.m52748i(i10)) * 9)) >>> 6;
            i10++;
        }
        return iNumberOfLeadingZeros2;
    }

    /* JADX INFO: renamed from: F */
    public static int m51222F(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof m95)) {
            int iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i10)).intValue()) * 9)) >>> 6;
                i10++;
            }
            return iNumberOfLeadingZeros;
        }
        m95 m95Var = (m95) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i10 < size) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(m95Var.m52748i(i10)) * 9)) >>> 6;
            i10++;
        }
        return iNumberOfLeadingZeros2;
    }

    /* JADX INFO: renamed from: G */
    public static int m51223G(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof m95)) {
            int iNumberOfLeadingZeros = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros((iIntValue >> 31) ^ (iIntValue + iIntValue)) * 9)) >>> 6;
                i10++;
            }
            return iNumberOfLeadingZeros;
        }
        m95 m95Var = (m95) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i10 < size) {
            int iM52748i = m95Var.m52748i(i10);
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros((iM52748i >> 31) ^ (iM52748i + iM52748i)) * 9)) >>> 6;
            i10++;
        }
        return iNumberOfLeadingZeros2;
    }

    /* JADX INFO: renamed from: H */
    public static int m51224H(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (((352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6) + 4);
    }

    /* JADX INFO: renamed from: a */
    public static int m51225a(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (((352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6) + 8);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static int m51226b(int i10, ra5 ra5Var, hb5 hb5Var) {
        int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6;
        return iNumberOfLeadingZeros + iNumberOfLeadingZeros + ((k75) ra5Var).mo51690l(hb5Var);
    }

    /* JADX INFO: renamed from: c */
    public static tb5 m51227c() {
        return f50709a;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m51228d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static void m51229e(u85 u85Var, Object obj, Object obj2) {
        if (((f95) obj2).zza.f60156a.isEmpty()) {
            return;
        }
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static void m51230f(tb5 tb5Var, Object obj, Object obj2) {
        l95 l95Var = (l95) obj;
        ub5 ub5VarM56500c = l95Var.zzt;
        ub5 ub5Var = ((l95) obj2).zzt;
        if (!ub5.m56498a().equals(ub5Var)) {
            if (ub5.m56498a().equals(ub5VarM56500c)) {
                ub5VarM56500c = ub5.m56500c(ub5VarM56500c, ub5Var);
            } else {
                ub5VarM56500c.m56509l(ub5Var);
            }
        }
        l95Var.zzt = ub5VarM56500c;
    }

    /* JADX INFO: renamed from: g */
    public static Object m51231g(Object obj, int i10, List list, r95 r95Var, Object obj2, tb5 tb5Var) {
        if (r95Var == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!r95Var.mo46219a(iIntValue)) {
                    obj2 = m51232h(obj, i10, iIntValue, obj2, tb5Var);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (r95Var.mo46219a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = m51232h(obj, i10, iIntValue2, obj2, tb5Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }

    /* JADX INFO: renamed from: h */
    public static Object m51232h(Object obj, int i10, int i11, Object obj2, tb5 tb5Var) {
        if (obj2 == null) {
            obj2 = vb5.m56919j(obj);
        }
        vb5.m56918i((ub5) obj2, i10, i11);
        return obj2;
    }

    /* JADX INFO: renamed from: i */
    public static void m51233i(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54160c(i10, list, z10);
    }

    /* JADX INFO: renamed from: j */
    public static void m51234j(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54159b(i10, list, z10);
    }

    /* JADX INFO: renamed from: k */
    public static void m51235k(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54156L(i10, list, z10);
    }

    /* JADX INFO: renamed from: l */
    public static void m51236l(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54157M(i10, list, z10);
    }

    /* JADX INFO: renamed from: m */
    public static void m51237m(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54169l(i10, list, z10);
    }

    /* JADX INFO: renamed from: n */
    public static void m51238n(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54158a(i10, list, z10);
    }

    /* JADX INFO: renamed from: o */
    public static void m51239o(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54167j(i10, list, z10);
    }

    /* JADX INFO: renamed from: p */
    public static void m51240p(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54154J(i10, list, z10);
    }

    /* JADX INFO: renamed from: q */
    public static void m51241q(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54165h(i10, list, z10);
    }

    /* JADX INFO: renamed from: r */
    public static void m51242r(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54168k(i10, list, z10);
    }

    /* JADX INFO: renamed from: s */
    public static void m51243s(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54155K(i10, list, z10);
    }

    /* JADX INFO: renamed from: t */
    public static void m51244t(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54166i(i10, list, z10);
    }

    /* JADX INFO: renamed from: u */
    public static void m51245u(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54161d(i10, list, z10);
    }

    /* JADX INFO: renamed from: v */
    public static void m51246v(int i10, List list, p85 p85Var, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54162e(i10, list, z10);
    }

    /* JADX INFO: renamed from: w */
    public static void m51247w(int i10, List list, p85 p85Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54163f(i10, list);
    }

    /* JADX INFO: renamed from: x */
    public static void m51248x(int i10, List list, p85 p85Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        p85Var.m54164g(i10, list);
    }

    /* JADX INFO: renamed from: y */
    public static void m51249y(int i10, List list, p85 p85Var, hb5 hb5Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            p85Var.m54149E(i10, list.get(i11), hb5Var);
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m51250z(int i10, List list, p85 p85Var, hb5 hb5Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            p85Var.m54150F(i10, list.get(i11), hb5Var);
        }
    }
}
