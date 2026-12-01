package com.google.android.gms.internal.ads;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import p614rp.C18227h;
import p614rp.C18237m;

/* JADX INFO: loaded from: classes4.dex */
public final class m65 extends i65 {

    /* JADX INFO: renamed from: a */
    public final Object f52466a;

    public m65(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f52466a = bool;
    }

    /* JADX INFO: renamed from: s */
    public static int m52660s(double d10) {
        long j10;
        long j11 = (long) d10;
        if (d10 == j11) {
            j10 = (j11 >>> 32) ^ j11;
        } else {
            long jDoubleToLongBits = Double.doubleToLongBits(d10);
            j10 = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
        }
        return (int) j10;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m52661t(m65 m65Var) {
        Object obj = m65Var.f52466a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.google.android.gms.internal.ads.i65
    /* JADX INFO: renamed from: e */
    public final String mo50185e() {
        Object obj = this.f52466a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Number) {
            return m52664m().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        C18227h.m88594a("Unexpected value type: ".concat(String.valueOf(obj.getClass())));
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m65.class != obj.getClass()) {
            return false;
        }
        m65 m65Var = (m65) obj;
        Object obj2 = this.f52466a;
        if (obj2 == null) {
            return m65Var.f52466a == null;
        }
        if (m52661t(this) && m52661t(m65Var)) {
            if ((obj2 instanceof BigInteger) || (m65Var.f52466a instanceof BigInteger)) {
                return m52667r().equals(m65Var.m52667r());
            }
            return m52664m().longValue() == m65Var.m52664m().longValue();
        }
        if (obj2 instanceof Number) {
            Object obj3 = m65Var.f52466a;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return m52666q().compareTo(m65Var.m52666q()) == 0;
                }
                double dM52665o = m52665o();
                double dM52665o2 = m65Var.m52665o();
                if (dM52665o != dM52665o2) {
                    return Double.isNaN(dM52665o) && Double.isNaN(dM52665o2);
                }
                return true;
            }
        }
        return obj2.equals(m65Var.f52466a);
    }

    public final int hashCode() {
        Object obj = this.f52466a;
        if (obj == null) {
            return 31;
        }
        if (!m52661t(this) && !(obj instanceof Number)) {
            return obj.hashCode();
        }
        return m52660s(m52664m().doubleValue());
    }

    /* JADX INFO: renamed from: j */
    public final boolean m52662j() {
        Object obj = this.f52466a;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(mo50185e());
    }

    /* JADX INFO: renamed from: k */
    public final boolean m52663k() {
        return this.f52466a instanceof Boolean;
    }

    /* JADX INFO: renamed from: m */
    public final Number m52664m() {
        Object obj = this.f52466a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new q65((String) obj);
        }
        C18237m.m88688a("Primitive is neither a number nor a string");
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final double m52665o() {
        return this.f52466a instanceof Number ? m52664m().doubleValue() : Double.parseDouble(mo50185e());
    }

    /* JADX INFO: renamed from: q */
    public final BigDecimal m52666q() {
        Object obj = this.f52466a;
        return obj instanceof BigDecimal ? (BigDecimal) obj : y65.m58150a(mo50185e());
    }

    /* JADX INFO: renamed from: r */
    public final BigInteger m52667r() {
        Object obj = this.f52466a;
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        return m52661t(this) ? BigInteger.valueOf(m52664m().longValue()) : y65.m58151b(mo50185e());
    }

    public final boolean zzc() {
        return this.f52466a instanceof Number;
    }

    public m65(Number number) {
        Objects.requireNonNull(number);
        this.f52466a = number;
    }

    public m65(String str) {
        Objects.requireNonNull(str);
        this.f52466a = str;
    }
}
