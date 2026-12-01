package p528op;

import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15565l;
import kp.InterfaceC15559f;
import mp.AbstractC16252b;
import np.AbstractC16581b;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16590f0;
import np.C16593h;
import np.C16601l;
import np.InterfaceC16595i;
import p399ip.C14676c;
import p399ip.C14681h;
import p399ip.C14684k;
import p399ip.InterfaceC14674a;
import p466lp.AbstractC15830a;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15834e;
import p563pp.AbstractC17522c;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20224g;

/* JADX INFO: renamed from: op.h0 */
/* JADX INFO: loaded from: classes5.dex */
public class C17019h0 extends AbstractC15830a implements InterfaceC16595i {

    /* JADX INFO: renamed from: b */
    public final AbstractC16581b f87622b;

    /* JADX INFO: renamed from: c */
    public final EnumC17035p0 f87623c;

    /* JADX INFO: renamed from: d */
    public final AbstractC17004a f87624d;

    /* JADX INFO: renamed from: e */
    public final AbstractC17522c f87625e;

    /* JADX INFO: renamed from: f */
    public int f87626f;

    /* JADX INFO: renamed from: g */
    public a f87627g;

    /* JADX INFO: renamed from: h */
    public final C16593h f87628h;

    /* JADX INFO: renamed from: i */
    public final C17038r f87629i;

    /* JADX INFO: renamed from: op.h0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f87630a;

        public a(String str) {
            this.f87630a = str;
        }
    }

    /* JADX INFO: renamed from: op.h0$b */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f87631a;

        static {
            int[] iArr = new int[EnumC17035p0.values().length];
            try {
                iArr[EnumC17035p0.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC17035p0.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC17035p0.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC17035p0.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f87631a = iArr;
        }
    }

    public C17019h0(AbstractC16581b abstractC16581b, EnumC17035p0 enumC17035p0, AbstractC17004a abstractC17004a, InterfaceC15559f interfaceC15559f, a aVar) {
        abstractC16581b.getClass();
        enumC17035p0.getClass();
        abstractC17004a.getClass();
        interfaceC15559f.getClass();
        this.f87622b = abstractC16581b;
        this.f87623c = enumC17035p0;
        this.f87624d = abstractC17004a;
        this.f87625e = abstractC16581b.m83166d();
        this.f87626f = -1;
        this.f87627g = aVar;
        C16593h c16593hM83165c = abstractC16581b.m83165c();
        this.f87628h = c16593hM83165c;
        this.f87629i = c16593hM83165c.m83208j() ? null : new C17038r(interfaceC15559f);
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: A */
    public String mo80881A() {
        boolean zM83215q = this.f87628h.m83215q();
        AbstractC17004a abstractC17004a = this.f87624d;
        return zM83215q ? abstractC17004a.m84503t() : abstractC17004a.m84500q();
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: E */
    public boolean mo80885E() {
        C17038r c17038r = this.f87629i;
        return ((c17038r != null ? c17038r.m84615b() : false) || AbstractC17004a.m84466O(this.f87624d, false, 1, null)) ? false : true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: F */
    public <T> T mo80886F(InterfaceC15559f interfaceC15559f, int i10, InterfaceC14674a<? extends T> interfaceC14674a, T t10) {
        interfaceC15559f.getClass();
        interfaceC14674a.getClass();
        boolean z10 = this.f87623c == EnumC17035p0.MAP && (i10 & 1) == 0;
        if (z10) {
            this.f87624d.f87575b.m84647d();
        }
        T t11 = (T) super.mo80886F(interfaceC15559f, i10, interfaceC14674a, t10);
        if (z10) {
            this.f87624d.f87575b.m84649f(t11);
        }
        return t11;
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: G */
    public byte mo80887G() {
        long jM84498n = this.f87624d.m84498n();
        byte b10 = (byte) jM84498n;
        if (jM84498n == b10) {
            return b10;
        }
        AbstractC17004a.m84469z(this.f87624d, "Failed to parse byte for input '" + jM84498n + '\'', 0, null, 6, null);
        C19620j0.m93943a();
        return (byte) 0;
    }

    /* JADX INFO: renamed from: L */
    public final void m84585L() {
        if (this.f87624d.mo84475F() != 4) {
            return;
        }
        AbstractC17004a.m84469z(this.f87624d, "Unexpected leading comma", 0, null, 6, null);
        C19620j0.m93943a();
    }

    /* JADX INFO: renamed from: M */
    public final boolean m84586M(InterfaceC15559f interfaceC15559f, int i10) {
        String strM84476G;
        AbstractC16581b abstractC16581b = this.f87622b;
        boolean zMo79991j = interfaceC15559f.mo79991j(i10);
        InterfaceC15559f interfaceC15559fMo79989h = interfaceC15559f.mo79989h(i10);
        if (zMo79991j && !interfaceC15559fMo79989h.mo79983b() && this.f87624d.m84483N(true)) {
            return true;
        }
        if (!C15526s.m79938b(interfaceC15559fMo79989h.mo79985d(), AbstractC15565l.b.f83417a) || ((interfaceC15559fMo79989h.mo79983b() && this.f87624d.m84483N(false)) || (strM84476G = this.f87624d.m84476G(this.f87628h.m83215q())) == null)) {
            return false;
        }
        int iM84638h = C17043w.m84638h(interfaceC15559fMo79989h, abstractC16581b, strM84476G);
        boolean z10 = !abstractC16581b.m83165c().m83208j() && interfaceC15559fMo79989h.mo79983b();
        if (iM84638h == -3 && (zMo79991j || z10)) {
            this.f87624d.m84500q();
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    public final int m84587N() {
        boolean zM84482M = this.f87624d.m84482M();
        if (!this.f87624d.mo84490f()) {
            if (!zM84482M || this.f87622b.m83165c().m83202d()) {
                return -1;
            }
            C17041u.m84625f(this.f87624d, "array");
            C19620j0.m93943a();
            return 0;
        }
        int i10 = this.f87626f;
        if (i10 == -1 || zM84482M) {
            int i11 = i10 + 1;
            this.f87626f = i11;
            return i11;
        }
        AbstractC17004a.m84469z(this.f87624d, "Expected end of the array or comma", 0, null, 6, null);
        C19620j0.m93943a();
        return 0;
    }

    /* JADX INFO: renamed from: O */
    public final int m84588O() {
        int i10 = this.f87626f;
        boolean zM84482M = false;
        boolean z10 = i10 % 2 != 0;
        if (!z10) {
            this.f87624d.mo84497m(':');
        } else if (i10 != -1) {
            zM84482M = this.f87624d.m84482M();
        }
        if (!this.f87624d.mo84490f()) {
            if (!zM84482M || this.f87622b.m83165c().m83202d()) {
                return -1;
            }
            C17041u.m84626g(this.f87624d, null, 1, null);
            C19620j0.m93943a();
            return 0;
        }
        if (z10) {
            int i11 = this.f87626f;
            AbstractC17004a abstractC17004a = this.f87624d;
            if (i11 == -1) {
                int i12 = abstractC17004a.f87574a;
                if (zM84482M) {
                    AbstractC17004a.m84469z(abstractC17004a, "Unexpected leading comma", i12, null, 4, null);
                    C19620j0.m93943a();
                    return 0;
                }
            } else {
                int i13 = abstractC17004a.f87574a;
                if (!zM84482M) {
                    AbstractC17004a.m84469z(abstractC17004a, "Expected comma after the key-value pair", i13, null, 4, null);
                    C19620j0.m93943a();
                    return 0;
                }
            }
        }
        int i14 = this.f87626f + 1;
        this.f87626f = i14;
        return i14;
    }

    /* JADX INFO: renamed from: P */
    public final int m84589P(InterfaceC15559f interfaceC15559f) {
        boolean zM84482M;
        boolean zM84482M2 = this.f87624d.m84482M();
        while (true) {
            boolean z10 = true;
            if (!this.f87624d.mo84490f()) {
                if (zM84482M2 && !this.f87622b.m83165c().m83202d()) {
                    C17041u.m84626g(this.f87624d, null, 1, null);
                    C19620j0.m93943a();
                    return 0;
                }
                C17038r c17038r = this.f87629i;
                if (c17038r != null) {
                    return c17038r.m84617d();
                }
                return -1;
            }
            String strM84590Q = m84590Q();
            this.f87624d.mo84497m(':');
            int iM84638h = C17043w.m84638h(interfaceC15559f, this.f87622b, strM84590Q);
            if (iM84638h == -3) {
                zM84482M = false;
            } else {
                if (!this.f87628h.m83205g() || !m84586M(interfaceC15559f, iM84638h)) {
                    C17038r c17038r2 = this.f87629i;
                    if (c17038r2 != null) {
                        c17038r2.m84616c(iM84638h);
                    }
                    return iM84638h;
                }
                zM84482M = this.f87624d.m84482M();
                z10 = false;
            }
            zM84482M2 = z10 ? m84591R(interfaceC15559f, strM84590Q) : zM84482M;
        }
    }

    /* JADX INFO: renamed from: Q */
    public final String m84590Q() {
        boolean zM83215q = this.f87628h.m83215q();
        AbstractC17004a abstractC17004a = this.f87624d;
        return zM83215q ? abstractC17004a.m84503t() : abstractC17004a.mo84494j();
    }

    /* JADX INFO: renamed from: R */
    public final boolean m84591R(InterfaceC15559f interfaceC15559f, String str) {
        if (C17043w.m84642l(interfaceC15559f, this.f87622b) || m84593T(this.f87627g, str)) {
            this.f87624d.m84478I(this.f87628h.m83215q());
        } else {
            this.f87624d.f87575b.m84645b();
            this.f87624d.m84470A(str);
        }
        return this.f87624d.m84482M();
    }

    /* JADX INFO: renamed from: S */
    public final void m84592S(InterfaceC15559f interfaceC15559f) {
        while (mo80945g(interfaceC15559f) != -1) {
        }
    }

    /* JADX INFO: renamed from: T */
    public final boolean m84593T(a aVar, String str) {
        if (aVar == null || !C15526s.m79938b(aVar.f87630a, str)) {
            return false;
        }
        aVar.f87630a = null;
        return true;
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: a */
    public void mo80892a(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        if (interfaceC15559f.mo79986e() == 0 && C17043w.m84642l(interfaceC15559f, this.f87622b)) {
            m84592S(interfaceC15559f);
        }
        if (!this.f87624d.m84482M() || this.f87622b.m83165c().m83202d()) {
            this.f87624d.mo84497m(this.f87623c.f87660b);
            this.f87624d.f87575b.m84645b();
        } else {
            C17041u.m84625f(this.f87624d, "");
            C19620j0.m93943a();
        }
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: b */
    public AbstractC17522c mo80944b() {
        return this.f87625e;
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: c */
    public InterfaceC15832c mo80893c(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        EnumC17035p0 enumC17035p0M84613b = C17037q0.m84613b(this.f87622b, interfaceC15559f);
        this.f87624d.f87575b.m84646c(interfaceC15559f);
        this.f87624d.mo84497m(enumC17035p0M84613b.f87659a);
        m84585L();
        int i10 = b.f87631a[enumC17035p0M84613b.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return new C17019h0(this.f87622b, enumC17035p0M84613b, this.f87624d, interfaceC15559f, this.f87627g);
        }
        return (this.f87623c == enumC17035p0M84613b && this.f87622b.m83165c().m83208j()) ? this : new C17019h0(this.f87622b, enumC17035p0M84613b, this.f87624d, interfaceC15559f, this.f87627g);
    }

    @Override // np.InterfaceC16595i
    /* JADX INFO: renamed from: d */
    public final AbstractC16581b mo83218d() {
        return this.f87622b;
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: g */
    public int mo80945g(InterfaceC15559f interfaceC15559f) {
        int iM84588O;
        interfaceC15559f.getClass();
        int i10 = b.f87631a[this.f87623c.ordinal()];
        if (i10 != 2) {
            iM84588O = i10 != 4 ? m84587N() : m84589P(interfaceC15559f);
        } else {
            iM84588O = m84588O();
        }
        if (this.f87623c != EnumC17035p0.MAP) {
            this.f87624d.f87575b.m84650g(iM84588O);
        }
        return iM84588O;
    }

    @Override // np.InterfaceC16595i
    /* JADX INFO: renamed from: j */
    public AbstractC16597j mo83219j() {
        return new C17015f0(this.f87622b.m83165c(), this.f87624d).m84551e();
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: k */
    public int mo80898k() {
        long jM84498n = this.f87624d.m84498n();
        int i10 = (int) jM84498n;
        if (jM84498n == i10) {
            return i10;
        }
        AbstractC17004a.m84469z(this.f87624d, "Failed to parse int for input '" + jM84498n + '\'', 0, null, 6, null);
        C19620j0.m93943a();
        return 0;
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: l */
    public Void mo80899l() {
        return null;
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: m */
    public int mo80900m(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return C17043w.m84639i(interfaceC15559f, this.f87622b, mo80881A(), " at path " + this.f87624d.f87575b.m84644a());
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: n */
    public long mo80901n() {
        return this.f87624d.m84498n();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x014d  */
    /* JADX WARN: Code duplicated, block: B:44:0x014e  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x014e, please report this as an issue */
    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: p */
    public <T> T mo80903p(InterfaceC14674a<? extends T> interfaceC14674a) {
        String message;
        AbstractC16596i0 abstractC16596i0M83240m;
        interfaceC14674a.getClass();
        try {
            if ((interfaceC14674a instanceof AbstractC16252b) && !this.f87622b.m83165c().m83214p()) {
                String strM84566c = C17017g0.m84566c(((AbstractC16252b) interfaceC14674a).getDescriptor(), this.f87622b);
                String strMo84474E = this.f87624d.mo84474E(strM84566c, this.f87628h.m83215q());
                if (strMo84474E != null) {
                    try {
                        InterfaceC14674a interfaceC14674aM76320a = C14681h.m76320a((AbstractC16252b) interfaceC14674a, this, strMo84474E);
                        interfaceC14674aM76320a.getClass();
                        this.f87627g = new a(strM84566c);
                        return (T) interfaceC14674aM76320a.deserialize(this);
                    } catch (C14684k e10) {
                        String message2 = e10.getMessage();
                        message2.getClass();
                        String strM93870G0 = C19614g0.m93870G0(C19614g0.m93906f1(message2, '\n', null, 2, null), ".");
                        String message3 = e10.getMessage();
                        message3.getClass();
                        AbstractC17004a.m84469z(this.f87624d, strM93870G0, 0, C19614g0.m93886V0(message3, '\n', ""), 2, null);
                        throw new C20224g();
                    }
                }
                if (mo83218d().m83165c().m83214p()) {
                    return interfaceC14674a.deserialize(this);
                }
                String strM84566c2 = C17017g0.m84566c(((AbstractC16252b) interfaceC14674a).getDescriptor(), mo83218d());
                AbstractC16597j abstractC16597jMo83219j = mo83219j();
                String strMo79990i = ((AbstractC16252b) interfaceC14674a).getDescriptor().mo79990i();
                if (abstractC16597jMo83219j instanceof C16590f0) {
                    C16590f0 c16590f0 = (C16590f0) abstractC16597jMo83219j;
                    AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f0.get(strM84566c2);
                    try {
                        InterfaceC14674a interfaceC14674aM76320a2 = C14681h.m76320a((AbstractC16252b) interfaceC14674a, this, (abstractC16597j == null || (abstractC16596i0M83240m = C16601l.m83240m(abstractC16597j)) == null) ? null : C16601l.m83234g(abstractC16596i0M83240m));
                        interfaceC14674aM76320a2.getClass();
                        return (T) C17033o0.m84609a(mo83218d(), strM84566c2, c16590f0, interfaceC14674aM76320a2);
                    } catch (C14684k e11) {
                        String message4 = e11.getMessage();
                        message4.getClass();
                        throw C17041u.m84624e(-1, message4, c16590f0.toString());
                    }
                }
                throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(C16590f0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo83219j.getClass()).mo79884h() + " as the serialized body of " + strMo79990i + " at element: " + this.f87624d.f87575b.m84644a(), abstractC16597jMo83219j.toString());
                message = e.getMessage();
                message.getClass();
                if (C19614g0.m93895a0(message, "at path", false, 2, null)) {
                    throw e;
                }
                throw new C14676c(e.m76316a(), e.getMessage() + " at path: " + this.f87624d.f87575b.m84644a(), e);
            }
            return interfaceC14674a.deserialize(this);
        } catch (C14676c e12) {
            message = e12.getMessage();
            message.getClass();
            if (C19614g0.m93895a0(message, "at path", false, 2, null)) {
                throw e12;
            }
            throw new C14676c(e12.m76316a(), e12.getMessage() + " at path: " + this.f87624d.f87575b.m84644a(), e12);
        }
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: r */
    public short mo80905r() {
        long jM84498n = this.f87624d.m84498n();
        short s10 = (short) jM84498n;
        if (jM84498n == s10) {
            return s10;
        }
        AbstractC17004a.m84469z(this.f87624d, "Failed to parse short for input '" + jM84498n + '\'', 0, null, 6, null);
        C19620j0.m93943a();
        return (short) 0;
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: s */
    public float mo80906s() {
        AbstractC17004a abstractC17004a = this.f87624d;
        String strM84502s = abstractC17004a.m84502s();
        try {
            float f10 = Float.parseFloat(strM84502s);
            if (this.f87622b.m83165c().m83200b() || Math.abs(f10) <= Float.MAX_VALUE) {
                return f10;
            }
            C17041u.m84629j(this.f87624d, Float.valueOf(f10));
            C19620j0.m93943a();
            return LlmConfig.TEMPERATURE_MIN;
        } catch (IllegalArgumentException unused) {
            AbstractC17004a.m84469z(abstractC17004a, "Failed to parse type 'float' for input '" + strM84502s + '\'', 0, null, 6, null);
            C19620j0.m93943a();
        }
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: u */
    public double mo80907u() {
        AbstractC17004a abstractC17004a = this.f87624d;
        String strM84502s = abstractC17004a.m84502s();
        try {
            double d10 = Double.parseDouble(strM84502s);
            if (this.f87622b.m83165c().m83200b() || Math.abs(d10) <= Double.MAX_VALUE) {
                return d10;
            }
            C17041u.m84629j(this.f87624d, Double.valueOf(d10));
            C19620j0.m93943a();
            return 0.0d;
        } catch (IllegalArgumentException unused) {
            AbstractC17004a.m84469z(abstractC17004a, "Failed to parse type 'double' for input '" + strM84502s + '\'', 0, null, 6, null);
            C19620j0.m93943a();
        }
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: v */
    public boolean mo80908v() {
        return this.f87624d.m84492h();
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: w */
    public char mo80909w() {
        String strM84502s = this.f87624d.m84502s();
        if (strM84502s.length() == 1) {
            return strM84502s.charAt(0);
        }
        AbstractC17004a.m84469z(this.f87624d, "Expected single char, but got '" + strM84502s + '\'', 0, null, 6, null);
        C19620j0.m93943a();
        return (char) 0;
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: x */
    public InterfaceC15834e mo80910x(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return C17023j0.m84596b(interfaceC15559f) ? new C17034p(this.f87624d, this.f87622b) : super.mo80910x(interfaceC15559f);
    }
}
