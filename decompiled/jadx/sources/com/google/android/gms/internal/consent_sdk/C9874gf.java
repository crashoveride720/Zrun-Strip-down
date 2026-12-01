package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.gf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9874gf implements InterfaceC10056pi {

    /* JADX INFO: renamed from: a */
    public final AbstractC9853ff f61800a;

    public C9874gf(AbstractC9853ff abstractC9853ff) {
        Charset charset = C9833eg.f61743a;
        this.f61800a = abstractC9853ff;
        abstractC9853ff.f61765a = this;
    }

    /* JADX INFO: renamed from: K */
    public static C9874gf m59061K(AbstractC9853ff abstractC9853ff) {
        Object obj = abstractC9853ff.f61765a;
        return obj != null ? (C9874gf) obj : new C9874gf(abstractC9853ff);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: A */
    public final void mo59062A(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10253zf)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58910o(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC9853ff.mo58899B(i12);
            while (i11 < list.size()) {
                abstractC9853ff.mo58911p(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C10253zf c10253zf = (C10253zf) list;
        if (!z10) {
            while (i11 < c10253zf.size()) {
                this.f61800a.mo58910o(i10, c10253zf.m59502g(i11));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c10253zf.size(); i15++) {
            c10253zf.m59502g(i15);
            i14 += 4;
        }
        abstractC9853ff2.mo58899B(i14);
        while (i11 < c10253zf.size()) {
            abstractC9853ff2.mo58911p(c10253zf.m59502g(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: B */
    public final void mo59063B(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10253zf)) {
            if (!z10) {
                while (i11 < list.size()) {
                    AbstractC9853ff abstractC9853ff = this.f61800a;
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    abstractC9853ff.mo58898A(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff2 = this.f61800a;
            abstractC9853ff2.mo58921z(i10, 2);
            int iM59001d = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iM59001d += AbstractC9853ff.m59001d((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            abstractC9853ff2.mo58899B(iM59001d);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                abstractC9853ff2.mo58899B((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        C10253zf c10253zf = (C10253zf) list;
        if (!z10) {
            while (i11 < c10253zf.size()) {
                AbstractC9853ff abstractC9853ff3 = this.f61800a;
                int iM59502g = c10253zf.m59502g(i11);
                abstractC9853ff3.mo58898A(i10, (iM59502g >> 31) ^ (iM59502g + iM59502g));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff4 = this.f61800a;
        abstractC9853ff4.mo58921z(i10, 2);
        int iM59001d2 = 0;
        for (int i13 = 0; i13 < c10253zf.size(); i13++) {
            int iM59502g2 = c10253zf.m59502g(i13);
            iM59001d2 += AbstractC9853ff.m59001d((iM59502g2 >> 31) ^ (iM59502g2 + iM59502g2));
        }
        abstractC9853ff4.mo58899B(iM59001d2);
        while (i11 < c10253zf.size()) {
            int iM59502g3 = c10253zf.m59502g(i11);
            abstractC9853ff4.mo58899B((iM59502g3 >> 31) ^ (iM59502g3 + iM59502g3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: C */
    public final void mo59064C(int i10, List list) throws IOException {
        int i11 = 0;
        if (!(list instanceof InterfaceC10014ng)) {
            while (i11 < list.size()) {
                this.f61800a.mo58919x(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        InterfaceC10014ng interfaceC10014ng = (InterfaceC10014ng) list;
        while (i11 < list.size()) {
            Object objM59222k = interfaceC10014ng.m59222k();
            boolean z10 = objM59222k instanceof String;
            AbstractC9853ff abstractC9853ff = this.f61800a;
            if (z10) {
                abstractC9853ff.mo58919x(i10, (String) objM59222k);
            } else {
                abstractC9853ff.mo58908m(i10, (AbstractC10192we) objM59222k);
            }
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: D */
    public final void mo59065D(int i10, float f10) throws IOException {
        this.f61800a.mo58910o(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: E */
    public final void mo59066E(int i10, Object obj) throws IOException {
        boolean z10 = obj instanceof AbstractC10192we;
        AbstractC9853ff abstractC9853ff = this.f61800a;
        if (z10) {
            abstractC9853ff.mo58918w(i10, (AbstractC10192we) obj);
        } else {
            abstractC9853ff.mo58917v(i10, (InterfaceC9792ch) obj);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: F */
    public final void mo59067F(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10074qg)) {
            if (!z10) {
                while (i11 < list.size()) {
                    AbstractC9853ff abstractC9853ff = this.f61800a;
                    long jLongValue = ((Long) list.get(i11)).longValue();
                    abstractC9853ff.mo58900C(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff2 = this.f61800a;
            abstractC9853ff2.mo58921z(i10, 2);
            int iM59002e = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                long jLongValue2 = ((Long) list.get(i12)).longValue();
                iM59002e += AbstractC9853ff.m59002e((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            abstractC9853ff2.mo58899B(iM59002e);
            while (i11 < list.size()) {
                long jLongValue3 = ((Long) list.get(i11)).longValue();
                abstractC9853ff2.mo58901D((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i11++;
            }
            return;
        }
        C10074qg c10074qg = (C10074qg) list;
        if (!z10) {
            while (i11 < c10074qg.size()) {
                AbstractC9853ff abstractC9853ff3 = this.f61800a;
                long jM59298g = c10074qg.m59298g(i11);
                abstractC9853ff3.mo58900C(i10, (jM59298g >> 63) ^ (jM59298g + jM59298g));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff4 = this.f61800a;
        abstractC9853ff4.mo58921z(i10, 2);
        int iM59002e2 = 0;
        for (int i13 = 0; i13 < c10074qg.size(); i13++) {
            long jM59298g2 = c10074qg.m59298g(i13);
            iM59002e2 += AbstractC9853ff.m59002e((jM59298g2 >> 63) ^ (jM59298g2 + jM59298g2));
        }
        abstractC9853ff4.mo58899B(iM59002e2);
        while (i11 < c10074qg.size()) {
            long jM59298g3 = c10074qg.m59298g(i11);
            abstractC9853ff4.mo58901D((jM59298g3 >> 63) ^ (jM59298g3 + jM59298g3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: G */
    public final void mo59068G(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C9894hf)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58912q(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Double) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC9853ff.mo58899B(i12);
            while (i11 < list.size()) {
                abstractC9853ff.mo58913r(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        C9894hf c9894hf = (C9894hf) list;
        if (!z10) {
            while (i11 < c9894hf.size()) {
                this.f61800a.mo58912q(i10, Double.doubleToRawLongBits(c9894hf.m59113g(i11)));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c9894hf.size(); i15++) {
            c9894hf.m59113g(i15);
            i14 += 8;
        }
        abstractC9853ff2.mo58899B(i14);
        while (i11 < c9894hf.size()) {
            abstractC9853ff2.mo58913r(Double.doubleToRawLongBits(c9894hf.m59113g(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: H */
    public final void mo59069H(int i10, long j10) throws IOException {
        this.f61800a.mo58912q(i10, j10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: I */
    public final void mo59070I(int i10, long j10) throws IOException {
        this.f61800a.mo58900C(i10, j10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: J */
    public final void mo59071J(int i10, Object obj, InterfaceC10015nh interfaceC10015nh) throws IOException {
        AbstractC9853ff abstractC9853ff = this.f61800a;
        AbstractC9952ke abstractC9952ke = (AbstractC9952ke) obj;
        abstractC9853ff.mo58921z(i10, 2);
        abstractC9853ff.mo58899B(abstractC9952ke.mo59175c(interfaceC10015nh));
        interfaceC10015nh.mo59025f(abstractC9952ke, this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: a */
    public final void mo59072a(int i10, int i11) throws IOException {
        this.f61800a.mo58910o(i10, i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: b */
    public final void mo59073b(int i10, List list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f61800a.mo58908m(i10, (AbstractC10192we) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: c */
    public final void mo59074c(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10253zf)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58914s(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int iM59002e = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM59002e += AbstractC9853ff.m59002e(((Integer) list.get(i12)).intValue());
            }
            abstractC9853ff.mo58899B(iM59002e);
            while (i11 < list.size()) {
                abstractC9853ff.mo58915t(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C10253zf c10253zf = (C10253zf) list;
        if (!z10) {
            while (i11 < c10253zf.size()) {
                this.f61800a.mo58914s(i10, c10253zf.m59502g(i11));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int iM59002e2 = 0;
        for (int i13 = 0; i13 < c10253zf.size(); i13++) {
            iM59002e2 += AbstractC9853ff.m59002e(c10253zf.m59502g(i13));
        }
        abstractC9853ff2.mo58899B(iM59002e2);
        while (i11 < c10253zf.size()) {
            abstractC9853ff2.mo58915t(c10253zf.m59502g(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: d */
    public final void mo59075d(int i10, long j10) throws IOException {
        this.f61800a.mo58900C(i10, j10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: e */
    public final void mo59076e(int i10, boolean z10) throws IOException {
        this.f61800a.mo58906j(i10, z10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: f */
    public final void mo59077f(int i10, String str) throws IOException {
        this.f61800a.mo58919x(i10, str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: g */
    public final void mo59078g(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10074qg)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58900C(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int iM59002e = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM59002e += AbstractC9853ff.m59002e(((Long) list.get(i12)).longValue());
            }
            abstractC9853ff.mo58899B(iM59002e);
            while (i11 < list.size()) {
                abstractC9853ff.mo58901D(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C10074qg c10074qg = (C10074qg) list;
        if (!z10) {
            while (i11 < c10074qg.size()) {
                this.f61800a.mo58900C(i10, c10074qg.m59298g(i11));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int iM59002e2 = 0;
        for (int i13 = 0; i13 < c10074qg.size(); i13++) {
            iM59002e2 += AbstractC9853ff.m59002e(c10074qg.m59298g(i13));
        }
        abstractC9853ff2.mo58899B(iM59002e2);
        while (i11 < c10074qg.size()) {
            abstractC9853ff2.mo58901D(c10074qg.m59298g(i11));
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
    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: h */
    public final void mo59079h(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10012ne)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58906j(i10, ((Boolean) list.get(i11)).booleanValue());
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Boolean) list.get(i13)).getClass();
                i12++;
            }
            abstractC9853ff.mo58899B(i12);
            while (i11 < list.size()) {
                abstractC9853ff.mo58905i(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
                i11++;
            }
            return;
        }
        C10012ne c10012ne = (C10012ne) list;
        if (!z10) {
            while (i11 < c10012ne.size()) {
                this.f61800a.mo58906j(i10, c10012ne.m59220g(i11));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c10012ne.size(); i15++) {
            c10012ne.m59220g(i15);
            i14++;
        }
        abstractC9853ff2.mo58899B(i14);
        while (i11 < c10012ne.size()) {
            abstractC9853ff2.mo58905i(c10012ne.m59220g(i11) ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: i */
    public final void mo59080i(int i10, int i11) throws IOException {
        this.f61800a.mo58914s(i10, i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: j */
    public final void mo59081j(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10074qg)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58912q(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC9853ff.mo58899B(i12);
            while (i11 < list.size()) {
                abstractC9853ff.mo58913r(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C10074qg c10074qg = (C10074qg) list;
        if (!z10) {
            while (i11 < c10074qg.size()) {
                this.f61800a.mo58912q(i10, c10074qg.m59298g(i11));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c10074qg.size(); i15++) {
            c10074qg.m59298g(i15);
            i14 += 8;
        }
        abstractC9853ff2.mo58899B(i14);
        while (i11 < c10074qg.size()) {
            abstractC9853ff2.mo58913r(c10074qg.m59298g(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: k */
    public final void mo59082k(int i10, double d10) throws IOException {
        this.f61800a.mo58912q(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: l */
    public final void mo59083l(int i10, long j10) throws IOException {
        this.f61800a.mo58900C(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: m */
    public final void mo59084m(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10074qg)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58900C(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int iM59002e = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM59002e += AbstractC9853ff.m59002e(((Long) list.get(i12)).longValue());
            }
            abstractC9853ff.mo58899B(iM59002e);
            while (i11 < list.size()) {
                abstractC9853ff.mo58901D(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C10074qg c10074qg = (C10074qg) list;
        if (!z10) {
            while (i11 < c10074qg.size()) {
                this.f61800a.mo58900C(i10, c10074qg.m59298g(i11));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int iM59002e2 = 0;
        for (int i13 = 0; i13 < c10074qg.size(); i13++) {
            iM59002e2 += AbstractC9853ff.m59002e(c10074qg.m59298g(i13));
        }
        abstractC9853ff2.mo58899B(iM59002e2);
        while (i11 < c10074qg.size()) {
            abstractC9853ff2.mo58901D(c10074qg.m59298g(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: n */
    public final void mo59085n(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10074qg)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58912q(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            abstractC9853ff.mo58899B(i12);
            while (i11 < list.size()) {
                abstractC9853ff.mo58913r(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C10074qg c10074qg = (C10074qg) list;
        if (!z10) {
            while (i11 < c10074qg.size()) {
                this.f61800a.mo58912q(i10, c10074qg.m59298g(i11));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c10074qg.size(); i15++) {
            c10074qg.m59298g(i15);
            i14 += 8;
        }
        abstractC9853ff2.mo58899B(i14);
        while (i11 < c10074qg.size()) {
            abstractC9853ff2.mo58913r(c10074qg.m59298g(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: o */
    public final void mo59086o(int i10, Object obj, InterfaceC10015nh interfaceC10015nh) throws IOException {
        AbstractC9853ff abstractC9853ff = this.f61800a;
        abstractC9853ff.mo58921z(i10, 3);
        interfaceC10015nh.mo59025f((AbstractC9952ke) obj, this);
        abstractC9853ff.mo58921z(i10, 4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: p */
    public final void mo59087p(int i10, int i11) throws IOException {
        this.f61800a.mo58910o(i10, i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: q */
    public final void mo59088q(int i10, int i11) throws IOException {
        this.f61800a.mo58898A(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: r */
    public final void mo59089r(int i10, C10154ug c10154ug, Map map) throws IOException {
        for (Map.Entry entry : map.entrySet()) {
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            abstractC9853ff.mo58899B(C10174vg.m59406b(c10154ug, entry.getKey(), entry.getValue()));
            Object key = entry.getKey();
            Object value = entry.getValue();
            C10093rf.m59329i(abstractC9853ff, c10154ug.f62138a, 1, key);
            C10093rf.m59329i(abstractC9853ff, c10154ug.f62139b, 2, value);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: s */
    public final void mo59090s(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10133tf)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58910o(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Float) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC9853ff.mo58899B(i12);
            while (i11 < list.size()) {
                abstractC9853ff.mo58911p(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        C10133tf c10133tf = (C10133tf) list;
        if (!z10) {
            while (i11 < c10133tf.size()) {
                this.f61800a.mo58910o(i10, Float.floatToRawIntBits(c10133tf.m59359g(i11)));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c10133tf.size(); i15++) {
            c10133tf.m59359g(i15);
            i14 += 4;
        }
        abstractC9853ff2.mo58899B(i14);
        while (i11 < c10133tf.size()) {
            abstractC9853ff2.mo58911p(Float.floatToRawIntBits(c10133tf.m59359g(i11)));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: t */
    public final void mo59091t(int i10, int i11) throws IOException {
        this.f61800a.mo58898A(i10, i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: u */
    public final void mo59092u(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10253zf)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58914s(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int iM59002e = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM59002e += AbstractC9853ff.m59002e(((Integer) list.get(i12)).intValue());
            }
            abstractC9853ff.mo58899B(iM59002e);
            while (i11 < list.size()) {
                abstractC9853ff.mo58915t(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C10253zf c10253zf = (C10253zf) list;
        if (!z10) {
            while (i11 < c10253zf.size()) {
                this.f61800a.mo58914s(i10, c10253zf.m59502g(i11));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int iM59002e2 = 0;
        for (int i13 = 0; i13 < c10253zf.size(); i13++) {
            iM59002e2 += AbstractC9853ff.m59002e(c10253zf.m59502g(i13));
        }
        abstractC9853ff2.mo58899B(iM59002e2);
        while (i11 < c10253zf.size()) {
            abstractC9853ff2.mo58915t(c10253zf.m59502g(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: v */
    public final void mo59093v(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10253zf)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58910o(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC9853ff.mo58899B(i12);
            while (i11 < list.size()) {
                abstractC9853ff.mo58911p(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C10253zf c10253zf = (C10253zf) list;
        if (!z10) {
            while (i11 < c10253zf.size()) {
                this.f61800a.mo58910o(i10, c10253zf.m59502g(i11));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c10253zf.size(); i15++) {
            c10253zf.m59502g(i15);
            i14 += 4;
        }
        abstractC9853ff2.mo58899B(i14);
        while (i11 < c10253zf.size()) {
            abstractC9853ff2.mo58911p(c10253zf.m59502g(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: w */
    public final void mo59094w(int i10, int i11) throws IOException {
        this.f61800a.mo58914s(i10, i11);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: x */
    public final void mo59095x(int i10, List list, boolean z10) throws IOException {
        int i11 = 0;
        if (!(list instanceof C10253zf)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f61800a.mo58898A(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC9853ff abstractC9853ff = this.f61800a;
            abstractC9853ff.mo58921z(i10, 2);
            int iM59001d = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iM59001d += AbstractC9853ff.m59001d(((Integer) list.get(i12)).intValue());
            }
            abstractC9853ff.mo58899B(iM59001d);
            while (i11 < list.size()) {
                abstractC9853ff.mo58899B(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        C10253zf c10253zf = (C10253zf) list;
        if (!z10) {
            while (i11 < c10253zf.size()) {
                this.f61800a.mo58898A(i10, c10253zf.m59502g(i11));
                i11++;
            }
            return;
        }
        AbstractC9853ff abstractC9853ff2 = this.f61800a;
        abstractC9853ff2.mo58921z(i10, 2);
        int iM59001d2 = 0;
        for (int i13 = 0; i13 < c10253zf.size(); i13++) {
            iM59001d2 += AbstractC9853ff.m59001d(c10253zf.m59502g(i13));
        }
        abstractC9853ff2.mo58899B(iM59001d2);
        while (i11 < c10253zf.size()) {
            abstractC9853ff2.mo58899B(c10253zf.m59502g(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: y */
    public final void mo59096y(int i10, long j10) throws IOException {
        this.f61800a.mo58912q(i10, j10);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC10056pi
    /* JADX INFO: renamed from: z */
    public final void mo59097z(int i10, AbstractC10192we abstractC10192we) throws IOException {
        this.f61800a.mo58908m(i10, abstractC10192we);
    }
}
