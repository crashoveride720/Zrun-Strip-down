package np;

import jp.C15114a;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kp.InterfaceC15559f;
import mp.C16338s0;
import p528op.C17025k0;
import p528op.C17031n0;
import p528op.C17036q;
import p687vo.C19620j0;

/* JADX INFO: renamed from: np.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C16601l {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC15559f f86353a = C16338s0.m82420a("kotlinx.serialization.json.JsonUnquotedLiteral", C15114a.m78145C(C15518n0.f83341a));

    /* JADX INFO: renamed from: a */
    public static final AbstractC16596i0 m83228a(Boolean bool) {
        return bool == null ? C16584c0.INSTANCE : new C16614y(bool, false, null, 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC16596i0 m83229b(Number number) {
        return number == null ? C16584c0.INSTANCE : new C16614y(number, false, null, 4, null);
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC16596i0 m83230c(String str) {
        return str == null ? C16584c0.INSTANCE : new C16614y(str, true, null, 4, null);
    }

    /* JADX INFO: renamed from: d */
    public static final Void m83231d(AbstractC16597j abstractC16597j, String str) {
        throw new IllegalArgumentException("Element " + C15512k0.m79893b(abstractC16597j.getClass()) + " is not a " + str);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m83232e(AbstractC16596i0 abstractC16596i0) {
        abstractC16596i0.getClass();
        Boolean boolM84607d = C17031n0.m84607d(abstractC16596i0.mo83174e());
        if (boolM84607d != null) {
            return boolM84607d.booleanValue();
        }
        throw new IllegalStateException(abstractC16596i0 + " does not represent a Boolean");
    }

    /* JADX INFO: renamed from: f */
    public static final Boolean m83233f(AbstractC16596i0 abstractC16596i0) {
        abstractC16596i0.getClass();
        return C17031n0.m84607d(abstractC16596i0.mo83174e());
    }

    /* JADX INFO: renamed from: g */
    public static final String m83234g(AbstractC16596i0 abstractC16596i0) {
        abstractC16596i0.getClass();
        if (abstractC16596i0 instanceof C16584c0) {
            return null;
        }
        return abstractC16596i0.mo83174e();
    }

    /* JADX INFO: renamed from: h */
    public static final double m83235h(AbstractC16596i0 abstractC16596i0) {
        abstractC16596i0.getClass();
        return Double.parseDouble(abstractC16596i0.mo83174e());
    }

    /* JADX INFO: renamed from: i */
    public static final float m83236i(AbstractC16596i0 abstractC16596i0) {
        abstractC16596i0.getClass();
        return Float.parseFloat(abstractC16596i0.mo83174e());
    }

    /* JADX INFO: renamed from: j */
    public static final int m83237j(AbstractC16596i0 abstractC16596i0) {
        abstractC16596i0.getClass();
        try {
            long jM83244q = m83244q(abstractC16596i0);
            if (-2147483648L <= jM83244q && jM83244q <= 2147483647L) {
                return (int) jM83244q;
            }
            throw new NumberFormatException(abstractC16596i0.mo83174e() + " is not an Int");
        } catch (C17036q e10) {
            throw new NumberFormatException(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: k */
    public static final Integer m83238k(AbstractC16596i0 abstractC16596i0) {
        Long lValueOf;
        abstractC16596i0.getClass();
        try {
            lValueOf = Long.valueOf(m83244q(abstractC16596i0));
        } catch (C17036q unused) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (-2147483648L <= jLongValue && jLongValue <= 2147483647L) {
                return Integer.valueOf((int) jLongValue);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final C16590f0 m83239l(AbstractC16597j abstractC16597j) {
        abstractC16597j.getClass();
        C16590f0 c16590f0 = abstractC16597j instanceof C16590f0 ? (C16590f0) abstractC16597j : null;
        if (c16590f0 != null) {
            return c16590f0;
        }
        m83231d(abstractC16597j, "JsonObject");
        C19620j0.m93943a();
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final AbstractC16596i0 m83240m(AbstractC16597j abstractC16597j) {
        abstractC16597j.getClass();
        AbstractC16596i0 abstractC16596i0 = abstractC16597j instanceof AbstractC16596i0 ? (AbstractC16596i0) abstractC16597j : null;
        if (abstractC16596i0 != null) {
            return abstractC16596i0;
        }
        m83231d(abstractC16597j, "JsonPrimitive");
        C19620j0.m93943a();
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static final InterfaceC15559f m83241n() {
        return f86353a;
    }

    /* JADX INFO: renamed from: o */
    public static final long m83242o(AbstractC16596i0 abstractC16596i0) {
        abstractC16596i0.getClass();
        try {
            return m83244q(abstractC16596i0);
        } catch (C17036q e10) {
            throw new NumberFormatException(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: p */
    public static final Long m83243p(AbstractC16596i0 abstractC16596i0) {
        abstractC16596i0.getClass();
        try {
            return Long.valueOf(m83244q(abstractC16596i0));
        } catch (C17036q unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static final long m83244q(AbstractC16596i0 abstractC16596i0) {
        abstractC16596i0.getClass();
        return new C17025k0(abstractC16596i0.mo83174e()).m84499p();
    }
}
