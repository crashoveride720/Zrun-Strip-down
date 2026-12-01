package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3050d0;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public final class y85 {

    /* JADX INFO: renamed from: d */
    public static final y85 f60155d = new y85(true);

    /* JADX INFO: renamed from: a */
    public final nb5 f60156a = new nb5();

    /* JADX INFO: renamed from: b */
    public boolean f60157b;

    /* JADX INFO: renamed from: c */
    public boolean f60158c;

    public y85(boolean z10) {
        m58171b();
        m58171b();
    }

    /* JADX INFO: renamed from: a */
    public static y85 m58164a() {
        return f60155d;
    }

    /* JADX INFO: renamed from: e */
    public static void m58165e(o85 o85Var, fc5 fc5Var, int i10, Object obj) throws IOException {
        if (fc5Var == fc5.f47470l) {
            o85Var.mo51714e(i10, 3);
            ((ra5) obj).mo52158f(o85Var);
            o85Var.mo51714e(i10, 4);
            return;
        }
        o85Var.mo51714e(i10, fc5Var.m49185b());
        gc5 gc5Var = gc5.INT;
        switch (fc5Var.ordinal()) {
            case 0:
                o85Var.mo51733x(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                o85Var.mo51731v(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                o85Var.mo51732w(((Long) obj).longValue());
                break;
            case 3:
                o85Var.mo51732w(((Long) obj).longValue());
                break;
            case 4:
                o85Var.mo51729t(((Integer) obj).intValue());
                break;
            case 5:
                o85Var.mo51733x(((Long) obj).longValue());
                break;
            case 6:
                o85Var.mo51731v(((Integer) obj).intValue());
                break;
            case 7:
                o85Var.mo51728s(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof c85)) {
                    o85Var.mo51734y((String) obj);
                } else {
                    o85Var.mo51723n((c85) obj);
                }
                break;
            case 9:
                ((ra5) obj).mo52158f(o85Var);
                break;
            case 10:
                o85Var.mo51727r((ra5) obj);
                break;
            case 11:
                if (!(obj instanceof c85)) {
                    byte[] bArr = (byte[]) obj;
                    o85Var.mo51724o(bArr, 0, bArr.length);
                } else {
                    o85Var.mo51723n((c85) obj);
                }
                break;
            case 12:
                o85Var.mo51730u(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof p95)) {
                    o85Var.mo51729t(((Integer) obj).intValue());
                } else {
                    o85Var.mo51729t(((p95) obj).mo46754k());
                }
                break;
            case 14:
                o85Var.mo51731v(((Integer) obj).intValue());
                break;
            case 15:
                o85Var.mo51733x(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                o85Var.mo51730u((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                o85Var.mo51732w((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m58166f(fc5 fc5Var, int i10, Object obj) {
        int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6;
        if (fc5Var == fc5.f47470l) {
            iNumberOfLeadingZeros += iNumberOfLeadingZeros;
        }
        return iNumberOfLeadingZeros + m58167g(fc5Var, obj);
    }

    /* JADX INFO: renamed from: g */
    public static int m58167g(fc5 fc5Var, Object obj) {
        int iM48658b;
        int iNumberOfLeadingZeros;
        fc5 fc5Var2 = fc5.f47461c;
        gc5 gc5Var = gc5.INT;
        switch (fc5Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return (640 - (Long.numberOfLeadingZeros(((Long) obj).longValue()) * 9)) >>> 6;
            case 3:
                return (640 - (Long.numberOfLeadingZeros(((Long) obj).longValue()) * 9)) >>> 6;
            case 4:
                return (640 - (Long.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
            case 5:
                ((Long) obj).getClass();
                return 8;
            case 6:
                ((Integer) obj).getClass();
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                if (!(obj instanceof c85)) {
                    iM48658b = ec5.m48658b((String) obj);
                    iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(iM48658b);
                } else {
                    iM48658b = ((c85) obj).mo46096o();
                    iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(iM48658b);
                }
                break;
            case 9:
                return ((ra5) obj).mo52207g();
            case 10:
                if (!(obj instanceof aa5)) {
                    return o85.m53760c((ra5) obj);
                }
                iM48658b = ((aa5) obj).m46139b();
                iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(iM48658b);
                break;
                break;
            case 11:
                if (!(obj instanceof c85)) {
                    iM48658b = ((byte[]) obj).length;
                    iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(iM48658b);
                } else {
                    iM48658b = ((c85) obj).mo46096o();
                    iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(iM48658b);
                }
                break;
            case 12:
                return (352 - (Integer.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
            case 13:
                return obj instanceof p95 ? (640 - (Long.numberOfLeadingZeros(((p95) obj).mo46754k()) * 9)) >>> 6 : (640 - (Long.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case 15:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return (352 - (Integer.numberOfLeadingZeros((iIntValue >> 31) ^ (iIntValue + iIntValue)) * 9)) >>> 6;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return (640 - (Long.numberOfLeadingZeros((jLongValue >> 63) ^ (jLongValue + jLongValue)) * 9)) >>> 6;
            default:
                C3552j.m15396a("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + iM48658b;
    }

    /* JADX INFO: renamed from: h */
    public static int m58168h(x85 x85Var, Object obj) {
        fc5 fc5VarMo49666p = x85Var.mo49666p();
        int iMo49665k = x85Var.mo49665k();
        if (!x85Var.mo49664j()) {
            return m58166f(fc5VarMo49666p, iMo49665k, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!x85Var.mo49663i()) {
            int iM58166f = 0;
            while (i10 < size) {
                iM58166f += m58166f(fc5VarMo49666p, iMo49665k, list.get(i10));
                i10++;
            }
            return iM58166f;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM58167g = 0;
        while (i10 < size) {
            iM58167g += m58167g(fc5VarMo49666p, list.get(i10));
            i10++;
        }
        return ((352 - (Integer.numberOfLeadingZeros(iMo49665k << 3) * 9)) >>> 6) + iM58167g + ((352 - (Integer.numberOfLeadingZeros(iM58167g) * 9)) >>> 6);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m58169i(Object obj) {
        if (obj instanceof sa5) {
            return ((sa5) obj).mo48126b();
        }
        if (obj instanceof aa5) {
            return true;
        }
        C16412h0.m82600a("Wrong object type used with protocol message reflection.");
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: j */
    public static final void m58170j(x85 x85Var, Object obj) {
        boolean z10;
        x85Var.mo49666p();
        obj.getClass();
        fc5 fc5Var = fc5.f47461c;
        gc5 gc5Var = gc5.INT;
        switch (r0.m49184a()) {
            case INT:
                z10 = obj instanceof Integer;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(x85Var.mo49665k()), x85Var.mo49666p().m49184a(), obj.getClass().getName()});
                break;
            case LONG:
                z10 = obj instanceof Long;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(x85Var.mo49665k()), x85Var.mo49666p().m49184a(), obj.getClass().getName()});
                break;
            case FLOAT:
                z10 = obj instanceof Float;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(x85Var.mo49665k()), x85Var.mo49666p().m49184a(), obj.getClass().getName()});
                break;
            case DOUBLE:
                z10 = obj instanceof Double;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(x85Var.mo49665k()), x85Var.mo49666p().m49184a(), obj.getClass().getName()});
                break;
            case BOOLEAN:
                z10 = obj instanceof Boolean;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(x85Var.mo49665k()), x85Var.mo49666p().m49184a(), obj.getClass().getName()});
                break;
            case STRING:
                z10 = obj instanceof String;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(x85Var.mo49665k()), x85Var.mo49666p().m49184a(), obj.getClass().getName()});
                break;
            case BYTE_STRING:
                if ((obj instanceof c85) || (obj instanceof byte[])) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(x85Var.mo49665k()), x85Var.mo49666p().m49184a(), obj.getClass().getName()});
                break;
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof p95)) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(x85Var.mo49665k()), x85Var.mo49666p().m49184a(), obj.getClass().getName()});
                break;
            case MESSAGE:
                if ((obj instanceof ra5) || (obj instanceof aa5)) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(x85Var.mo49665k()), x85Var.mo49666p().m49184a(), obj.getClass().getName()});
                break;
            default:
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(x85Var.mo49665k()), x85Var.mo49666p().m49184a(), obj.getClass().getName()});
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m58171b() {
        if (this.f60157b) {
            return;
        }
        nb5 nb5Var = this.f60156a;
        int size = nb5Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object value = nb5Var.m53373b(i10).getValue();
            if (value instanceof l95) {
                ((l95) value).m52200N();
            }
        }
        nb5Var.m53372a();
        this.f60157b = true;
    }

    /* JADX INFO: renamed from: c */
    public final Iterator m58172c() {
        nb5 nb5Var = this.f60156a;
        if (nb5Var.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f60158c ? new z95(nb5Var.entrySet().iterator()) : nb5Var.entrySet().iterator();
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        y85 y85Var = new y85();
        nb5 nb5Var = this.f60156a;
        int size = nb5Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            Map.Entry entryM53373b = nb5Var.m53373b(i10);
            x85 x85VarM51767a = ((kb5) entryM53373b).m51767a();
            Object value = entryM53373b.getValue();
            if (!x85VarM51767a.mo49664j()) {
                m58170j(x85VarM51767a, value);
            } else {
                if (!(value instanceof List)) {
                    C16412h0.m82600a("Wrong object type used with protocol message reflection.");
                    return null;
                }
                List list = (List) value;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i11 = 0; i11 < size2; i11++) {
                    Object obj = list.get(i11);
                    m58170j(x85VarM51767a, obj);
                    arrayList.add(obj);
                }
                value = arrayList;
            }
            if (value instanceof aa5) {
                y85Var.f60158c = true;
            }
            y85Var.f60156a.m53374c(x85VarM51767a, value);
        }
        y85Var.f60158c = this.f60158c;
        return y85Var;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m58173d() {
        nb5 nb5Var = this.f60156a;
        int size = nb5Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            Map.Entry entryM53373b = nb5Var.m53373b(i10);
            x85 x85VarM51767a = ((kb5) entryM53373b).m51767a();
            if (x85VarM51767a.zzc() == gc5.MESSAGE) {
                if (x85VarM51767a.mo49664j()) {
                    List list = (List) entryM53373b.getValue();
                    int size2 = list.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        if (!m58169i(list.get(i11))) {
                            return false;
                        }
                    }
                } else if (!m58169i(entryM53373b.getValue())) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y85)) {
            return false;
        }
        nb5 nb5Var = this.f60156a;
        nb5 nb5Var2 = ((y85) obj).f60156a;
        if (nb5Var.size() != nb5Var2.size() || !nb5Var.keySet().equals(nb5Var2.keySet())) {
            return false;
        }
        for (Map.Entry entry : nb5Var.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = nb5Var2.get(key);
            if (value == obj2) {
                zEquals = true;
            } else if (value == null || obj2 == null) {
                zEquals = false;
            } else if (value instanceof aa5) {
                zEquals = value.equals(obj2);
            } else {
                zEquals = obj2 instanceof aa5 ? obj2.equals(value) : value.equals(obj2);
            }
            if (!zEquals) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f60156a.hashCode();
    }

    public y85() {
    }
}
