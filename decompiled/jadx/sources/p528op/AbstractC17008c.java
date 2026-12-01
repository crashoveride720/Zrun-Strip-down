package p528op;

import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15557d;
import kp.AbstractC15558e;
import kp.AbstractC15565l;
import kp.AbstractC15566m;
import kp.InterfaceC15559f;
import mp.AbstractC16252b;
import mp.AbstractC16324p1;
import np.AbstractC16581b;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16583c;
import np.C16584c0;
import np.C16590f0;
import np.C16593h;
import np.C16601l;
import np.C16614y;
import np.InterfaceC16595i;
import p399ip.C14681h;
import p399ip.C14684k;
import p399ip.InterfaceC14674a;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15834e;
import p563pp.AbstractC17522c;
import p687vo.C19606c0;
import p687vo.C19618i0;
import p687vo.C19620j0;
import p739xn.C20224g;

/* JADX INFO: renamed from: op.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17008c extends AbstractC16324p1 implements InterfaceC16595i {

    /* JADX INFO: renamed from: d */
    public final AbstractC16581b f87580d;

    /* JADX INFO: renamed from: e */
    public final AbstractC16597j f87581e;

    /* JADX INFO: renamed from: f */
    public final String f87582f;

    /* JADX INFO: renamed from: g */
    public final C16593h f87583g;

    public AbstractC17008c(AbstractC16581b abstractC16581b, AbstractC16597j abstractC16597j, String str) {
        this.f87580d = abstractC16581b;
        this.f87581e = abstractC16597j;
        this.f87582f = str;
        this.f87583g = mo83218d().m83165c();
    }

    /* JADX INFO: renamed from: A0 */
    public final Void m84521A0(AbstractC16596i0 abstractC16596i0, String str, String str2) {
        StringBuilder sb2 = C19606c0.m93828U(str, C11807bt.f67025aI, false, 2, null) ? new StringBuilder("an ") : new StringBuilder("a ");
        sb2.append(str);
        throw C17041u.m84624e(-1, "Failed to parse literal '" + abstractC16596i0 + "' as " + sb2.toString() + " value at element: " + m84537z0(str2), m84523l0().toString());
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: E */
    public boolean mo80885E() {
        return !(m84523l0() instanceof C16584c0);
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: a */
    public void mo80892a(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: b */
    public AbstractC17522c mo80944b() {
        return mo83218d().m83166d();
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: c */
    public InterfaceC15832c mo80893c(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        AbstractC16597j abstractC16597jM84523l0 = m84523l0();
        AbstractC15565l abstractC15565lMo79985d = interfaceC15559f.mo79985d();
        if (C15526s.m79938b(abstractC15565lMo79985d, AbstractC15566m.b.f83419a) || (abstractC15565lMo79985d instanceof AbstractC15557d)) {
            AbstractC16581b abstractC16581bMo83218d = mo83218d();
            String strMo79990i = interfaceC15559f.mo79990i();
            if (abstractC16597jM84523l0 instanceof C16583c) {
                return new C17011d0(abstractC16581bMo83218d, (C16583c) abstractC16597jM84523l0);
            }
            throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(C16583c.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jM84523l0.getClass()).mo79884h() + " as the serialized body of " + strMo79990i + " at element: " + m82386h0(), abstractC16597jM84523l0.toString());
        }
        if (!C15526s.m79938b(abstractC15565lMo79985d, AbstractC15566m.c.f83420a)) {
            AbstractC16581b abstractC16581bMo83218d2 = mo83218d();
            String strMo79990i2 = interfaceC15559f.mo79990i();
            if (abstractC16597jM84523l0 instanceof C16590f0) {
                return new C17009c0(abstractC16581bMo83218d2, (C16590f0) abstractC16597jM84523l0, this.f87582f, null, 8, null);
            }
            throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(C16590f0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jM84523l0.getClass()).mo79884h() + " as the serialized body of " + strMo79990i2 + " at element: " + m82386h0(), abstractC16597jM84523l0.toString());
        }
        AbstractC16581b abstractC16581bMo83218d3 = mo83218d();
        InterfaceC15559f interfaceC15559fM84612a = C17037q0.m84612a(interfaceC15559f.mo79989h(0), abstractC16581bMo83218d3.m83166d());
        AbstractC15565l abstractC15565lMo79985d2 = interfaceC15559fM84612a.mo79985d();
        if ((abstractC15565lMo79985d2 instanceof AbstractC15558e) || C15526s.m79938b(abstractC15565lMo79985d2, AbstractC15565l.b.f83417a)) {
            AbstractC16581b abstractC16581bMo83218d4 = mo83218d();
            String strMo79990i3 = interfaceC15559f.mo79990i();
            if (abstractC16597jM84523l0 instanceof C16590f0) {
                return new C17013e0(abstractC16581bMo83218d4, (C16590f0) abstractC16597jM84523l0);
            }
            throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(C16590f0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jM84523l0.getClass()).mo79884h() + " as the serialized body of " + strMo79990i3 + " at element: " + m82386h0(), abstractC16597jM84523l0.toString());
        }
        if (!abstractC16581bMo83218d3.m83165c().m83201c()) {
            throw C17041u.m84622c(interfaceC15559fM84612a);
        }
        AbstractC16581b abstractC16581bMo83218d5 = mo83218d();
        String strMo79990i4 = interfaceC15559f.mo79990i();
        if (abstractC16597jM84523l0 instanceof C16583c) {
            return new C17011d0(abstractC16581bMo83218d5, (C16583c) abstractC16597jM84523l0);
        }
        throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(C16583c.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jM84523l0.getClass()).mo79884h() + " as the serialized body of " + strMo79990i4 + " at element: " + m82386h0(), abstractC16597jM84523l0.toString());
    }

    @Override // np.InterfaceC16595i
    /* JADX INFO: renamed from: d */
    public AbstractC16581b mo83218d() {
        return this.f87580d;
    }

    @Override // mp.AbstractC16324p1
    /* JADX INFO: renamed from: d0 */
    public String mo82382d0(String str, String str2) {
        str.getClass();
        str2.getClass();
        return str2;
    }

    @Override // np.InterfaceC16595i
    /* JADX INFO: renamed from: j */
    public AbstractC16597j mo83219j() {
        return m84523l0();
    }

    /* JADX INFO: renamed from: k0 */
    public abstract AbstractC16597j mo84522k0(String str);

    /* JADX INFO: renamed from: l0 */
    public final AbstractC16597j m84523l0() {
        AbstractC16597j abstractC16597jMo84522k0;
        String strM82180X = m82180X();
        return (strM82180X == null || (abstractC16597jMo84522k0 = mo84522k0(strM82180X)) == null) ? mo84536y0() : abstractC16597jMo84522k0;
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public boolean mo82169M(String str) {
        str.getClass();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        if (!(abstractC16597jMo84522k0 instanceof AbstractC16596i0)) {
            throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of boolean at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
        }
        AbstractC16596i0 abstractC16596i0 = (AbstractC16596i0) abstractC16597jMo84522k0;
        try {
            Boolean boolM83233f = C16601l.m83233f(abstractC16596i0);
            if (boolM83233f != null) {
                return boolM83233f.booleanValue();
            }
            m84521A0(abstractC16596i0, "boolean", str);
            throw new C20224g();
        } catch (IllegalArgumentException unused) {
            m84521A0(abstractC16596i0, "boolean", str);
            C19620j0.m93943a();
            return false;
        }
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public byte mo82170N(String str) {
        str.getClass();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        if (!(abstractC16597jMo84522k0 instanceof AbstractC16596i0)) {
            throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of byte at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
        }
        AbstractC16596i0 abstractC16596i0 = (AbstractC16596i0) abstractC16597jMo84522k0;
        try {
            long jM83244q = C16601l.m83244q(abstractC16596i0);
            Byte bValueOf = (-128 > jM83244q || jM83244q > 127) ? null : Byte.valueOf((byte) jM83244q);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            m84521A0(abstractC16596i0, "byte", str);
            throw new C20224g();
        } catch (IllegalArgumentException unused) {
            m84521A0(abstractC16596i0, "byte", str);
            C19620j0.m93943a();
            return (byte) 0;
        }
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public char mo82171O(String str) {
        str.getClass();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        if (abstractC16597jMo84522k0 instanceof AbstractC16596i0) {
            AbstractC16596i0 abstractC16596i0 = (AbstractC16596i0) abstractC16597jMo84522k0;
            try {
                return C19618i0.m93941t1(abstractC16596i0.mo83174e());
            } catch (IllegalArgumentException unused) {
                m84521A0(abstractC16596i0, "char", str);
                C19620j0.m93943a();
                return (char) 0;
            }
        }
        throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of char at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
    }

    @Override // mp.AbstractC16251a3, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: p */
    public <T> T mo80903p(InterfaceC14674a<? extends T> interfaceC14674a) {
        AbstractC16596i0 abstractC16596i0M83240m;
        interfaceC14674a.getClass();
        if (!(interfaceC14674a instanceof AbstractC16252b) || mo83218d().m83165c().m83214p()) {
            return interfaceC14674a.deserialize(this);
        }
        AbstractC16252b abstractC16252b = (AbstractC16252b) interfaceC14674a;
        String strM84566c = C17017g0.m84566c(abstractC16252b.getDescriptor(), mo83218d());
        AbstractC16597j abstractC16597jMo83219j = mo83219j();
        String strMo79990i = abstractC16252b.getDescriptor().mo79990i();
        if (abstractC16597jMo83219j instanceof C16590f0) {
            C16590f0 c16590f0 = (C16590f0) abstractC16597jMo83219j;
            AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f0.get(strM84566c);
            try {
                InterfaceC14674a interfaceC14674aM76320a = C14681h.m76320a((AbstractC16252b) interfaceC14674a, this, (abstractC16597j == null || (abstractC16596i0M83240m = C16601l.m83240m(abstractC16597j)) == null) ? null : C16601l.m83234g(abstractC16596i0M83240m));
                interfaceC14674aM76320a.getClass();
                return (T) C17033o0.m84609a(mo83218d(), strM84566c, c16590f0, interfaceC14674aM76320a);
            } catch (C14684k e10) {
                String message = e10.getMessage();
                message.getClass();
                throw C17041u.m84624e(-1, message, c16590f0.toString());
            }
        }
        throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(C16590f0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo83219j.getClass()).mo79884h() + " as the serialized body of " + strMo79990i + " at element: " + m82386h0(), abstractC16597jMo83219j.toString());
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public double mo82172P(String str) {
        str.getClass();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        if (!(abstractC16597jMo84522k0 instanceof AbstractC16596i0)) {
            throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of double at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
        }
        AbstractC16596i0 abstractC16596i0 = (AbstractC16596i0) abstractC16597jMo84522k0;
        try {
            double dM83235h = C16601l.m83235h(abstractC16596i0);
            if (mo83218d().m83165c().m83200b() || Math.abs(dM83235h) <= Double.MAX_VALUE) {
                return dM83235h;
            }
            throw C17041u.m84620a(Double.valueOf(dM83235h), str, m84523l0().toString());
        } catch (IllegalArgumentException unused) {
            m84521A0(abstractC16596i0, "double", str);
            C19620j0.m93943a();
            return 0.0d;
        }
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public int mo82173Q(String str, InterfaceC15559f interfaceC15559f) {
        str.getClass();
        interfaceC15559f.getClass();
        AbstractC16581b abstractC16581bMo83218d = mo83218d();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        String strMo79990i = interfaceC15559f.mo79990i();
        if (abstractC16597jMo84522k0 instanceof AbstractC16596i0) {
            return C17043w.m84640j(interfaceC15559f, abstractC16581bMo83218d, ((AbstractC16596i0) abstractC16597jMo84522k0).mo83174e(), null, 4, null);
        }
        throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of " + strMo79990i + " at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public float mo82174R(String str) {
        str.getClass();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        if (!(abstractC16597jMo84522k0 instanceof AbstractC16596i0)) {
            throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of float at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
        }
        AbstractC16596i0 abstractC16596i0 = (AbstractC16596i0) abstractC16597jMo84522k0;
        try {
            float fM83236i = C16601l.m83236i(abstractC16596i0);
            if (mo83218d().m83165c().m83200b() || Math.abs(fM83236i) <= Float.MAX_VALUE) {
                return fM83236i;
            }
            throw C17041u.m84620a(Float.valueOf(fM83236i), str, m84523l0().toString());
        } catch (IllegalArgumentException unused) {
            m84521A0(abstractC16596i0, "float", str);
            C19620j0.m93943a();
            return LlmConfig.TEMPERATURE_MIN;
        }
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public InterfaceC15834e mo82175S(String str, InterfaceC15559f interfaceC15559f) {
        str.getClass();
        interfaceC15559f.getClass();
        if (!C17023j0.m84596b(interfaceC15559f)) {
            return super.mo82175S(str, interfaceC15559f);
        }
        AbstractC16581b abstractC16581bMo83218d = mo83218d();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        String strMo79990i = interfaceC15559f.mo79990i();
        if (abstractC16597jMo84522k0 instanceof AbstractC16596i0) {
            return new C17034p(C17027l0.m84599a(abstractC16581bMo83218d, ((AbstractC16596i0) abstractC16597jMo84522k0).mo83174e()), mo83218d());
        }
        throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of " + strMo79990i + " at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public int mo82176T(String str) {
        str.getClass();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        if (!(abstractC16597jMo84522k0 instanceof AbstractC16596i0)) {
            throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of int at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
        }
        AbstractC16596i0 abstractC16596i0 = (AbstractC16596i0) abstractC16597jMo84522k0;
        try {
            long jM83244q = C16601l.m83244q(abstractC16596i0);
            Integer numValueOf = (-2147483648L > jM83244q || jM83244q > 2147483647L) ? null : Integer.valueOf((int) jM83244q);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            m84521A0(abstractC16596i0, "int", str);
            throw new C20224g();
        } catch (IllegalArgumentException unused) {
            m84521A0(abstractC16596i0, "int", str);
            C19620j0.m93943a();
            return 0;
        }
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public long mo82177U(String str) {
        str.getClass();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        if (abstractC16597jMo84522k0 instanceof AbstractC16596i0) {
            AbstractC16596i0 abstractC16596i0 = (AbstractC16596i0) abstractC16597jMo84522k0;
            try {
                return C16601l.m83244q(abstractC16596i0);
            } catch (IllegalArgumentException unused) {
                m84521A0(abstractC16596i0, "long", str);
                C19620j0.m93943a();
                return 0L;
            }
        }
        throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of long at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public short mo82178V(String str) {
        str.getClass();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        if (!(abstractC16597jMo84522k0 instanceof AbstractC16596i0)) {
            throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of short at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
        }
        AbstractC16596i0 abstractC16596i0 = (AbstractC16596i0) abstractC16597jMo84522k0;
        try {
            long jM83244q = C16601l.m83244q(abstractC16596i0);
            Short shValueOf = (-32768 > jM83244q || jM83244q > 32767) ? null : Short.valueOf((short) jM83244q);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            m84521A0(abstractC16596i0, "short", str);
            throw new C20224g();
        } catch (IllegalArgumentException unused) {
            m84521A0(abstractC16596i0, "short", str);
            C19620j0.m93943a();
            return (short) 0;
        }
    }

    @Override // mp.AbstractC16251a3
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public String mo82179W(String str) {
        str.getClass();
        AbstractC16597j abstractC16597jMo84522k0 = mo84522k0(str);
        if (!(abstractC16597jMo84522k0 instanceof AbstractC16596i0)) {
            throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(AbstractC16596i0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jMo84522k0.getClass()).mo79884h() + " as the serialized body of string at element: " + m84537z0(str), abstractC16597jMo84522k0.toString());
        }
        AbstractC16596i0 abstractC16596i0 = (AbstractC16596i0) abstractC16597jMo84522k0;
        if (!(abstractC16596i0 instanceof C16614y)) {
            throw C17041u.m84624e(-1, "Expected string value for a non-null key '" + str + "', got null literal instead at element: " + m84537z0(str), m84523l0().toString());
        }
        C16614y c16614y = (C16614y) abstractC16596i0;
        if (c16614y.mo83175i() || mo83218d().m83165c().m83215q()) {
            return c16614y.mo83174e();
        }
        throw C17041u.m84624e(-1, "String literal for key '" + str + "' should be quoted at element: " + m84537z0(str) + ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", m84523l0().toString());
    }

    @Override // mp.AbstractC16251a3, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: x */
    public InterfaceC15834e mo80910x(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return m82180X() != null ? super.mo80910x(interfaceC15559f) : new C17045y(mo83218d(), mo84536y0(), this.f87582f).mo80910x(interfaceC15559f);
    }

    /* JADX INFO: renamed from: x0 */
    public final String m84535x0() {
        return this.f87582f;
    }

    /* JADX INFO: renamed from: y0 */
    public abstract AbstractC16597j mo84536y0();

    /* JADX INFO: renamed from: z0 */
    public final String m84537z0(String str) {
        str.getClass();
        return m82386h0() + '.' + str;
    }

    public /* synthetic */ AbstractC17008c(AbstractC16581b abstractC16581b, AbstractC16597j abstractC16597j, String str, int i10, C15509j c15509j) {
        this(abstractC16581b, abstractC16597j, (i10 & 4) != 0 ? null : str, null);
    }

    public /* synthetic */ AbstractC17008c(AbstractC16581b abstractC16581b, AbstractC16597j abstractC16597j, String str, C15509j c15509j) {
        this(abstractC16581b, abstractC16597j, str);
    }
}
