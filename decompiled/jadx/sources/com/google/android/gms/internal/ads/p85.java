package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class p85 {

    /* JADX INFO: renamed from: a */
    public final o85 f54284a;

    public p85(o85 o85Var) {
        o85Var.getClass();
        this.f54284a = o85Var;
        o85Var.f53732a = this;
    }

    /* JADX INFO: renamed from: n */
    public static p85 m54144n(o85 o85Var) {
        Object obj = o85Var.f53732a;
        return obj != null ? (p85) obj : new p85(o85Var);
    }

    /* JADX INFO: renamed from: A */
    public final void m54145A(int i10, c85 c85Var) throws IOException {
        this.f54284a.mo51722m(i10, c85Var);
    }

    /* JADX INFO: renamed from: B */
    public final void m54146B(int i10, int i11) throws IOException {
        this.f54284a.mo51716g(i10, i11);
    }

    /* JADX INFO: renamed from: C */
    public final void m54147C(int i10, int i11) throws IOException {
        this.f54284a.mo51716g(i10, (i11 >> 31) ^ (i11 + i11));
    }

    /* JADX INFO: renamed from: D */
    public final void m54148D(int i10, long j10) throws IOException {
        this.f54284a.mo51718i(i10, (j10 >> 63) ^ (j10 + j10));
    }

    /* JADX INFO: renamed from: E */
    public final void m54149E(int i10, Object obj, hb5 hb5Var) throws IOException {
        o85 o85Var = this.f54284a;
        k75 k75Var = (k75) obj;
        o85Var.mo51714e(i10, 2);
        o85Var.mo51730u(k75Var.mo51690l(hb5Var));
        hb5Var.mo50308h(k75Var, this);
    }

    /* JADX INFO: renamed from: F */
    public final void m54150F(int i10, Object obj, hb5 hb5Var) throws IOException {
        o85 o85Var = this.f54284a;
        o85Var.mo51714e(i10, 3);
        hb5Var.mo50308h((k75) obj, this);
        o85Var.mo51714e(i10, 4);
    }

    @Deprecated
    /* JADX INFO: renamed from: G */
    public final void m54151G(int i10) throws IOException {
        this.f54284a.mo51714e(i10, 3);
    }

    @Deprecated
    /* JADX INFO: renamed from: H */
    public final void m54152H(int i10) throws IOException {
        this.f54284a.mo51714e(i10, 4);
    }

    /* JADX INFO: renamed from: I */
    public final void m54153I(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof c85;
        o85 o85Var = this.f54284a;
        if (z10) {
            o85Var.mo51726q(i10, (c85) obj);
        } else {
            o85Var.mo51725p(i10, (ra5) obj);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m54154J(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof m95)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51715f(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i12)).intValue()) * 9)) >>> 6;
            }
            o85Var.mo51730u(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                o85Var.mo51729t(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        m95 m95Var = (m95) list;
        if (!z10) {
            while (i11 < m95Var.size()) {
                this.f54284a.mo51715f(i10, m95Var.m52748i(i11));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < m95Var.size(); i13++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(m95Var.m52748i(i13)) * 9)) >>> 6;
        }
        o85Var2.mo51730u(iNumberOfLeadingZeros2);
        while (i11 < m95Var.size()) {
            o85Var2.mo51729t(m95Var.m52748i(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m54155K(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof m95)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51717h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            o85Var.mo51730u(i12);
            while (i11 < list.size()) {
                o85Var.mo51731v(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        m95 m95Var = (m95) list;
        if (!z10) {
            while (i11 < m95Var.size()) {
                this.f54284a.mo51717h(i10, m95Var.m52748i(i11));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < m95Var.size(); i15++) {
            m95Var.m52748i(i15);
            i14 += 4;
        }
        o85Var2.mo51730u(i14);
        while (i11 < m95Var.size()) {
            o85Var2.mo51731v(m95Var.m52748i(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m54156L(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof ja5)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51718i(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i12)).longValue()) * 9)) >>> 6;
            }
            o85Var.mo51730u(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                o85Var.mo51732w(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        ja5 ja5Var = (ja5) list;
        if (!z10) {
            while (i11 < ja5Var.size()) {
                this.f54284a.mo51718i(i10, ja5Var.m51212h(i11));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < ja5Var.size(); i13++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(ja5Var.m51212h(i13)) * 9)) >>> 6;
        }
        o85Var2.mo51730u(iNumberOfLeadingZeros2);
        while (i11 < ja5Var.size()) {
            o85Var2.mo51732w(ja5Var.m51212h(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m54157M(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof ja5)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51718i(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i12)).longValue()) * 9)) >>> 6;
            }
            o85Var.mo51730u(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                o85Var.mo51732w(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        ja5 ja5Var = (ja5) list;
        if (!z10) {
            while (i11 < ja5Var.size()) {
                this.f54284a.mo51718i(i10, ja5Var.m51212h(i11));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < ja5Var.size(); i13++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(ja5Var.m51212h(i13)) * 9)) >>> 6;
        }
        o85Var2.mo51730u(iNumberOfLeadingZeros2);
        while (i11 < ja5Var.size()) {
            o85Var2.mo51732w(ja5Var.m51212h(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m54158a(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof ja5)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51719j(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            o85Var.mo51730u(i12);
            while (i11 < list.size()) {
                o85Var.mo51733x(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        ja5 ja5Var = (ja5) list;
        if (!z10) {
            while (i11 < ja5Var.size()) {
                this.f54284a.mo51719j(i10, ja5Var.m51212h(i11));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < ja5Var.size(); i15++) {
            ja5Var.m51212h(i15);
            i14 += 8;
        }
        o85Var2.mo51730u(i14);
        while (i11 < ja5Var.size()) {
            o85Var2.mo51733x(ja5Var.m51212h(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m54159b(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof a95)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51717h(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            o85Var.mo51730u(i12);
            while (i11 < list.size()) {
                o85Var.mo51731v(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        a95 a95Var = (a95) list;
        if (!z10) {
            while (i11 < a95Var.size()) {
                this.f54284a.mo51717h(i10, Float.floatToRawIntBits(a95Var.m46120i(i11)));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < a95Var.size(); i15++) {
            a95Var.m46120i(i15);
            i14 += 4;
        }
        o85Var2.mo51730u(i14);
        while (i11 < a95Var.size()) {
            o85Var2.mo51731v(Float.floatToRawIntBits(a95Var.m46120i(i11)));
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m54160c(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof q85)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51719j(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            o85Var.mo51730u(i12);
            while (i11 < list.size()) {
                o85Var.mo51733x(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        q85 q85Var = (q85) list;
        if (!z10) {
            while (i11 < q85Var.size()) {
                this.f54284a.mo51719j(i10, Double.doubleToRawLongBits(q85Var.m54629i(i11)));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < q85Var.size(); i15++) {
            q85Var.m54629i(i15);
            i14 += 8;
        }
        o85Var2.mo51730u(i14);
        while (i11 < q85Var.size()) {
            o85Var2.mo51733x(Double.doubleToRawLongBits(q85Var.m54629i(i11)));
            i11++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m54161d(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof m95)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51715f(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i12)).intValue()) * 9)) >>> 6;
            }
            o85Var.mo51730u(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                o85Var.mo51729t(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        m95 m95Var = (m95) list;
        if (!z10) {
            while (i11 < m95Var.size()) {
                this.f54284a.mo51715f(i10, m95Var.m52748i(i11));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < m95Var.size(); i13++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(m95Var.m52748i(i13)) * 9)) >>> 6;
        }
        o85Var2.mo51730u(iNumberOfLeadingZeros2);
        while (i11 < m95Var.size()) {
            o85Var2.mo51729t(m95Var.m52748i(i11));
            i11++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: e */
    public final void m54162e(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof s75)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51720k(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            o85Var.mo51730u(i12);
            while (i11 < list.size()) {
                o85Var.mo51728s(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        s75 s75Var = (s75) list;
        if (!z10) {
            while (i11 < s75Var.size()) {
                this.f54284a.mo51720k(i10, s75Var.m55566i(i11));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < s75Var.size(); i15++) {
            s75Var.m55566i(i15);
            i14++;
        }
        o85Var2.mo51730u(i14);
        while (i11 < s75Var.size()) {
            o85Var2.mo51728s(s75Var.m55566i(i11) ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m54163f(int i10, List list) throws IOException {
        int i11 = 0;
        if (!(list instanceof fa5)) {
            while (i11 < list.size()) {
                this.f54284a.mo51721l(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        fa5 fa5Var = (fa5) list;
        while (i11 < list.size()) {
            Object objZzc = fa5Var.zzc();
            boolean z10 = objZzc instanceof String;
            o85 o85Var = this.f54284a;
            if (z10) {
                o85Var.mo51721l(i10, (String) objZzc);
            } else {
                o85Var.mo51722m(i10, (c85) objZzc);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m54164g(int i10, List list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f54284a.mo51722m(i10, (c85) list.get(i11));
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m54165h(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof m95)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51716g(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i12)).intValue()) * 9)) >>> 6;
            }
            o85Var.mo51730u(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                o85Var.mo51730u(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        m95 m95Var = (m95) list;
        if (!z10) {
            while (i11 < m95Var.size()) {
                this.f54284a.mo51716g(i10, m95Var.m52748i(i11));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < m95Var.size(); i13++) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(m95Var.m52748i(i13)) * 9)) >>> 6;
        }
        o85Var2.mo51730u(iNumberOfLeadingZeros2);
        while (i11 < m95Var.size()) {
            o85Var2.mo51730u(m95Var.m52748i(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m54166i(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof m95)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51717h(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            o85Var.mo51730u(i12);
            while (i11 < list.size()) {
                o85Var.mo51731v(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        m95 m95Var = (m95) list;
        if (!z10) {
            while (i11 < m95Var.size()) {
                this.f54284a.mo51717h(i10, m95Var.m52748i(i11));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < m95Var.size(); i15++) {
            m95Var.m52748i(i15);
            i14 += 4;
        }
        o85Var2.mo51730u(i14);
        while (i11 < m95Var.size()) {
            o85Var2.mo51731v(m95Var.m52748i(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m54167j(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof ja5)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f54284a.mo51719j(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            o85Var.mo51730u(i12);
            while (i11 < list.size()) {
                o85Var.mo51733x(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        ja5 ja5Var = (ja5) list;
        if (!z10) {
            while (i11 < ja5Var.size()) {
                this.f54284a.mo51719j(i10, ja5Var.m51212h(i11));
                i11++;
            }
            return;
        }
        o85 o85Var2 = this.f54284a;
        o85Var2.mo51714e(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < ja5Var.size(); i15++) {
            ja5Var.m51212h(i15);
            i14 += 8;
        }
        o85Var2.mo51730u(i14);
        while (i11 < ja5Var.size()) {
            o85Var2.mo51733x(ja5Var.m51212h(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m54168k(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof m95)) {
            if (!z10) {
                while (i11 < list.size()) {
                    o85 o85Var = this.f54284a;
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    o85Var.mo51716g(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            o85 o85Var2 = this.f54284a;
            o85Var2.mo51714e(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2)) * 9)) >>> 6;
            }
            o85Var2.mo51730u(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                o85Var2.mo51730u((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        m95 m95Var = (m95) list;
        if (!z10) {
            while (i11 < m95Var.size()) {
                o85 o85Var3 = this.f54284a;
                int iM52748i = m95Var.m52748i(i11);
                o85Var3.mo51716g(i10, (iM52748i >> 31) ^ (iM52748i + iM52748i));
                i11++;
            }
            return;
        }
        o85 o85Var4 = this.f54284a;
        o85Var4.mo51714e(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < m95Var.size(); i13++) {
            int iM52748i2 = m95Var.m52748i(i13);
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros((iM52748i2 >> 31) ^ (iM52748i2 + iM52748i2)) * 9)) >>> 6;
        }
        o85Var4.mo51730u(iNumberOfLeadingZeros2);
        while (i11 < m95Var.size()) {
            int iM52748i3 = m95Var.m52748i(i11);
            o85Var4.mo51730u((iM52748i3 >> 31) ^ (iM52748i3 + iM52748i3));
            i11++;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m54169l(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof ja5)) {
            if (!z10) {
                while (i11 < list.size()) {
                    o85 o85Var = this.f54284a;
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    o85Var.mo51718i(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            o85 o85Var2 = this.f54284a;
            o85Var2.mo51714e(i10, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2)) * 9)) >>> 6;
            }
            o85Var2.mo51730u(iNumberOfLeadingZeros);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                o85Var2.mo51732w((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        ja5 ja5Var = (ja5) list;
        if (!z10) {
            while (i11 < ja5Var.size()) {
                o85 o85Var3 = this.f54284a;
                long jM51212h = ja5Var.m51212h(i11);
                o85Var3.mo51718i(i10, (jM51212h >> 63) ^ (jM51212h + jM51212h));
                i11++;
            }
            return;
        }
        o85 o85Var4 = this.f54284a;
        o85Var4.mo51714e(i10, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i13 = 0; i13 < ja5Var.size(); i13++) {
            long jM51212h2 = ja5Var.m51212h(i13);
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros((jM51212h2 >> 63) ^ (jM51212h2 + jM51212h2)) * 9)) >>> 6;
        }
        o85Var4.mo51730u(iNumberOfLeadingZeros2);
        while (i11 < ja5Var.size()) {
            long jM51212h3 = ja5Var.m51212h(i11);
            o85Var4.mo51732w((jM51212h3 >> 63) ^ (jM51212h3 + jM51212h3));
            i11++;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m54170m(int i10, ka5 ka5Var, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            o85 o85Var = this.f54284a;
            o85Var.mo51714e(i10, 2);
            o85Var.mo51730u(la5.m52226c(ka5Var, entry.getKey(), entry.getValue()));
            la5.m52225b(o85Var, ka5Var, entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m54171o(int i10, int i11) throws IOException {
        this.f54284a.mo51717h(i10, i11);
    }

    /* JADX INFO: renamed from: p */
    public final void m54172p(int i10, long j10) throws IOException {
        this.f54284a.mo51718i(i10, j10);
    }

    /* JADX INFO: renamed from: q */
    public final void m54173q(int i10, long j10) throws IOException {
        this.f54284a.mo51719j(i10, j10);
    }

    /* JADX INFO: renamed from: r */
    public final void m54174r(int i10, float f10) throws IOException {
        this.f54284a.mo51717h(i10, Float.floatToRawIntBits(f10));
    }

    /* JADX INFO: renamed from: s */
    public final void m54175s(int i10, double d10) throws IOException {
        this.f54284a.mo51719j(i10, Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: t */
    public final void m54176t(int i10, int i11) throws IOException {
        this.f54284a.mo51715f(i10, i11);
    }

    /* JADX INFO: renamed from: u */
    public final void m54177u(int i10, long j10) throws IOException {
        this.f54284a.mo51718i(i10, j10);
    }

    /* JADX INFO: renamed from: v */
    public final void m54178v(int i10, int i11) throws IOException {
        this.f54284a.mo51715f(i10, i11);
    }

    /* JADX INFO: renamed from: w */
    public final void m54179w(int i10, long j10) throws IOException {
        this.f54284a.mo51719j(i10, j10);
    }

    /* JADX INFO: renamed from: x */
    public final void m54180x(int i10, int i11) throws IOException {
        this.f54284a.mo51717h(i10, i11);
    }

    /* JADX INFO: renamed from: y */
    public final void m54181y(int i10, boolean z10) throws IOException {
        this.f54284a.mo51720k(i10, z10);
    }

    /* JADX INFO: renamed from: z */
    public final void m54182z(int i10, String str) throws IOException {
        this.f54284a.mo51721l(i10, str);
    }
}
