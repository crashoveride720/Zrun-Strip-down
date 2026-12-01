package com.google.android.gms.internal.consent_sdk;

import com.baidu.p055ar.C3050d0;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.rf */
/* JADX INFO: loaded from: classes4.dex */
public final class C10093rf {

    /* JADX INFO: renamed from: d */
    public static final C10093rf f62043d = new C10093rf(true);

    /* JADX INFO: renamed from: a */
    public final C10175vh f62044a = new C10075qh();

    /* JADX INFO: renamed from: b */
    public boolean f62045b;

    /* JADX INFO: renamed from: c */
    public boolean f62046c;

    public C10093rf(boolean z10) {
        m59336g();
        m59336g();
    }

    /* JADX INFO: renamed from: a */
    public static int m59325a(EnumC9996mi enumC9996mi, int i10, Object obj) {
        int iM59001d = AbstractC9853ff.m59001d(i10 << 3);
        if (enumC9996mi == EnumC9996mi.f61948l) {
            iM59001d += iM59001d;
        }
        return iM59001d + m59326b(enumC9996mi, obj);
    }

    /* JADX INFO: renamed from: b */
    public static int m59326b(EnumC9996mi enumC9996mi, Object obj) {
        int iMo59323h;
        int iM59001d;
        EnumC9996mi enumC9996mi2 = EnumC9996mi.f61939c;
        EnumC10036oi enumC10036oi = EnumC10036oi.INT;
        switch (enumC9996mi.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = AbstractC9853ff.f61763b;
                return 8;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC9853ff.f61763b;
                return 4;
            case 2:
                return AbstractC9853ff.m59002e(((Long) obj).longValue());
            case 3:
                return AbstractC9853ff.m59002e(((Long) obj).longValue());
            case 4:
                return AbstractC9853ff.m59002e(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC9853ff.f61763b;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC9853ff.f61763b;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC9853ff.f61763b;
                return 1;
            case 8:
                if (!(obj instanceof AbstractC10192we)) {
                    return AbstractC9853ff.m59000c((String) obj);
                }
                Logger logger6 = AbstractC9853ff.f61763b;
                iMo59323h = ((AbstractC10192we) obj).mo59323h();
                iM59001d = AbstractC9853ff.m59001d(iMo59323h);
                break;
                break;
            case 9:
                return ((InterfaceC9792ch) obj).mo58938O0();
            case 10:
                if (!(obj instanceof C9954kg)) {
                    return AbstractC9853ff.m58999b((InterfaceC9792ch) obj);
                }
                iMo59323h = ((C9954kg) obj).m59199a();
                iM59001d = AbstractC9853ff.m59001d(iMo59323h);
                break;
                break;
            case 11:
                if (!(obj instanceof AbstractC10192we)) {
                    Logger logger7 = AbstractC9853ff.f61763b;
                    iMo59323h = ((byte[]) obj).length;
                    iM59001d = AbstractC9853ff.m59001d(iMo59323h);
                } else {
                    Logger logger8 = AbstractC9853ff.f61763b;
                    iMo59323h = ((AbstractC10192we) obj).mo59323h();
                    iM59001d = AbstractC9853ff.m59001d(iMo59323h);
                }
                break;
            case 12:
                return AbstractC9853ff.m59001d(((Integer) obj).intValue());
            case 13:
                return obj instanceof InterfaceC9749ag ? AbstractC9853ff.m59002e(((InterfaceC9749ag) obj).m58879k()) : AbstractC9853ff.m59002e(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                Logger logger9 = AbstractC9853ff.f61763b;
                return 4;
            case 15:
                ((Long) obj).getClass();
                Logger logger10 = AbstractC9853ff.f61763b;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return AbstractC9853ff.m59001d((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return AbstractC9853ff.m59002e((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                C3552j.m15396a("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
        return iM59001d + iMo59323h;
    }

    /* JADX INFO: renamed from: c */
    public static int m59327c(InterfaceC10073qf interfaceC10073qf, Object obj) {
        EnumC9996mi enumC9996miMo59294p = interfaceC10073qf.mo59294p();
        int iMo59293k = interfaceC10073qf.mo59293k();
        if (!interfaceC10073qf.mo59291i()) {
            return m59325a(enumC9996miMo59294p, iMo59293k, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i10 = 0;
        if (!interfaceC10073qf.mo59292j()) {
            int iM59325a = 0;
            while (i10 < size) {
                iM59325a += m59325a(enumC9996miMo59294p, iMo59293k, list.get(i10));
                i10++;
            }
            return iM59325a;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM59326b = 0;
        while (i10 < size) {
            iM59326b += m59326b(enumC9996miMo59294p, list.get(i10));
            i10++;
        }
        return AbstractC9853ff.m59001d(iMo59293k << 3) + iM59326b + AbstractC9853ff.m59001d(iM59326b);
    }

    /* JADX INFO: renamed from: e */
    public static C10093rf m59328e() {
        return f62043d;
    }

    /* JADX INFO: renamed from: i */
    public static void m59329i(AbstractC9853ff abstractC9853ff, EnumC9996mi enumC9996mi, int i10, Object obj) throws IOException {
        if (enumC9996mi == EnumC9996mi.f61948l) {
            abstractC9853ff.mo58921z(i10, 3);
            ((InterfaceC9792ch) obj).mo58939a(abstractC9853ff);
            abstractC9853ff.mo58921z(i10, 4);
            return;
        }
        abstractC9853ff.mo58921z(i10, enumC9996mi.m59203k());
        EnumC10036oi enumC10036oi = EnumC10036oi.INT;
        switch (enumC9996mi.ordinal()) {
            case 0:
                abstractC9853ff.mo58913r(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                abstractC9853ff.mo58911p(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                abstractC9853ff.mo58901D(((Long) obj).longValue());
                break;
            case 3:
                abstractC9853ff.mo58901D(((Long) obj).longValue());
                break;
            case 4:
                abstractC9853ff.mo58915t(((Integer) obj).intValue());
                break;
            case 5:
                abstractC9853ff.mo58913r(((Long) obj).longValue());
                break;
            case 6:
                abstractC9853ff.mo58911p(((Integer) obj).intValue());
                break;
            case 7:
                abstractC9853ff.mo58905i(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC10192we)) {
                    abstractC9853ff.mo58920y((String) obj);
                } else {
                    abstractC9853ff.mo58909n((AbstractC10192we) obj);
                }
                break;
            case 9:
                ((InterfaceC9792ch) obj).mo58939a(abstractC9853ff);
                break;
            case 10:
                abstractC9853ff.mo58916u((InterfaceC9792ch) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC10192we)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC9853ff.mo58907k(bArr, 0, bArr.length);
                } else {
                    abstractC9853ff.mo58909n((AbstractC10192we) obj);
                }
                break;
            case 12:
                abstractC9853ff.mo58899B(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof InterfaceC9749ag)) {
                    abstractC9853ff.mo58915t(((Integer) obj).intValue());
                } else {
                    abstractC9853ff.mo58915t(((InterfaceC9749ag) obj).m58879k());
                }
                break;
            case 14:
                abstractC9853ff.mo58911p(((Integer) obj).intValue());
                break;
            case 15:
                abstractC9853ff.mo58913r(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                abstractC9853ff.mo58899B((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                abstractC9853ff.mo58901D((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m59330k(Map.Entry entry) {
        InterfaceC10073qf interfaceC10073qf = (InterfaceC10073qf) entry.getKey();
        if (interfaceC10073qf.zzc() != EnumC10036oi.MESSAGE) {
            return true;
        }
        if (!interfaceC10073qf.mo59291i()) {
            return m59331l(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!m59331l(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m59331l(Object obj) {
        if (obj instanceof InterfaceC9813dh) {
            return ((InterfaceC9813dh) obj).mo58959P0();
        }
        if (obj instanceof C9954kg) {
            return true;
        }
        C16412h0.m82600a("Wrong object type used with protocol message reflection.");
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final int m59332m(Map.Entry entry) {
        int i10;
        int iM59001d;
        int iM59001d2;
        InterfaceC10073qf interfaceC10073qf = (InterfaceC10073qf) entry.getKey();
        Object value = entry.getValue();
        if (interfaceC10073qf.zzc() != EnumC10036oi.MESSAGE || interfaceC10073qf.mo59291i() || interfaceC10073qf.mo59292j()) {
            return m59327c(interfaceC10073qf, value);
        }
        if (value instanceof C9954kg) {
            int iMo59293k = ((InterfaceC10073qf) entry.getKey()).mo59293k();
            int iM59001d3 = AbstractC9853ff.m59001d(8);
            i10 = iM59001d3 + iM59001d3;
            iM59001d = AbstractC9853ff.m59001d(16) + AbstractC9853ff.m59001d(iMo59293k);
            int iM59001d4 = AbstractC9853ff.m59001d(24);
            int iM59199a = ((C9954kg) value).m59199a();
            iM59001d2 = iM59001d4 + AbstractC9853ff.m59001d(iM59199a) + iM59199a;
        } else {
            int iMo59293k2 = ((InterfaceC10073qf) entry.getKey()).mo59293k();
            int iM59001d5 = AbstractC9853ff.m59001d(8);
            i10 = iM59001d5 + iM59001d5;
            iM59001d = AbstractC9853ff.m59001d(16) + AbstractC9853ff.m59001d(iMo59293k2);
            iM59001d2 = AbstractC9853ff.m59001d(24) + AbstractC9853ff.m58999b((InterfaceC9792ch) value);
        }
        return i10 + iM59001d + iM59001d2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: n */
    public static final void m59333n(InterfaceC10073qf interfaceC10073qf, Object obj) {
        boolean z10;
        interfaceC10073qf.mo59294p();
        Charset charset = C9833eg.f61743a;
        obj.getClass();
        EnumC9996mi enumC9996mi = EnumC9996mi.f61939c;
        EnumC10036oi enumC10036oi = EnumC10036oi.INT;
        switch (r0.m59202a()) {
            case INT:
                z10 = obj instanceof Integer;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(interfaceC10073qf.mo59293k()), interfaceC10073qf.mo59294p().m59202a(), obj.getClass().getName()});
                break;
            case LONG:
                z10 = obj instanceof Long;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(interfaceC10073qf.mo59293k()), interfaceC10073qf.mo59294p().m59202a(), obj.getClass().getName()});
                break;
            case FLOAT:
                z10 = obj instanceof Float;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(interfaceC10073qf.mo59293k()), interfaceC10073qf.mo59294p().m59202a(), obj.getClass().getName()});
                break;
            case DOUBLE:
                z10 = obj instanceof Double;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(interfaceC10073qf.mo59293k()), interfaceC10073qf.mo59294p().m59202a(), obj.getClass().getName()});
                break;
            case BOOLEAN:
                z10 = obj instanceof Boolean;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(interfaceC10073qf.mo59293k()), interfaceC10073qf.mo59294p().m59202a(), obj.getClass().getName()});
                break;
            case STRING:
                z10 = obj instanceof String;
                if (z10) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(interfaceC10073qf.mo59293k()), interfaceC10073qf.mo59294p().m59202a(), obj.getClass().getName()});
                break;
            case BYTE_STRING:
                if ((obj instanceof AbstractC10192we) || (obj instanceof byte[])) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(interfaceC10073qf.mo59293k()), interfaceC10073qf.mo59294p().m59202a(), obj.getClass().getName()});
                break;
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof InterfaceC9749ag)) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(interfaceC10073qf.mo59293k()), interfaceC10073qf.mo59294p().m59202a(), obj.getClass().getName()});
                break;
            case MESSAGE:
                if ((obj instanceof InterfaceC9792ch) || (obj instanceof C9954kg)) {
                }
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(interfaceC10073qf.mo59293k()), interfaceC10073qf.mo59294p().m59202a(), obj.getClass().getName()});
                break;
            default:
                C3050d0.m13405a("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(interfaceC10073qf.mo59293k()), interfaceC10073qf.mo59294p().m59202a(), obj.getClass().getName()});
                break;
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        C10093rf c10093rf = new C10093rf();
        C10175vh c10175vh = this.f62044a;
        int iM59415c = c10175vh.m59415c();
        for (int i10 = 0; i10 < iM59415c; i10++) {
            Map.Entry entryM59418i = c10175vh.m59418i(i10);
            c10093rf.m59337h((InterfaceC10073qf) ((C10095rh) entryM59418i).m59340a(), entryM59418i.getValue());
        }
        for (Map.Entry entry : c10175vh.m59416d()) {
            c10093rf.m59337h((InterfaceC10073qf) entry.getKey(), entry.getValue());
        }
        c10093rf.f62046c = this.f62046c;
        return c10093rf;
    }

    /* JADX INFO: renamed from: d */
    public final int m59334d() {
        C10175vh c10175vh = this.f62044a;
        int iM59415c = c10175vh.m59415c();
        int iM59332m = 0;
        for (int i10 = 0; i10 < iM59415c; i10++) {
            iM59332m += m59332m(c10175vh.m59418i(i10));
        }
        Iterator it = c10175vh.m59416d().iterator();
        while (it.hasNext()) {
            iM59332m += m59332m((Map.Entry) it.next());
        }
        return iM59332m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10093rf) {
            return this.f62044a.equals(((C10093rf) obj).f62044a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Iterator m59335f() {
        C10175vh c10175vh = this.f62044a;
        if (c10175vh.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f62046c ? new C9914ig(c10175vh.entrySet().iterator()) : c10175vh.entrySet().iterator();
    }

    /* JADX INFO: renamed from: g */
    public final void m59336g() {
        if (this.f62045b) {
            return;
        }
        C10175vh c10175vh = this.f62044a;
        int iM59415c = c10175vh.m59415c();
        for (int i10 = 0; i10 < iM59415c; i10++) {
            Object value = c10175vh.m59418i(i10).getValue();
            if (value instanceof AbstractC10233yf) {
                ((AbstractC10233yf) value).m59486s();
            }
        }
        Iterator it = c10175vh.m59416d().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof AbstractC10233yf) {
                ((AbstractC10233yf) value2).m59486s();
            }
        }
        c10175vh.mo59299a();
        this.f62045b = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m59337h(InterfaceC10073qf interfaceC10073qf, Object obj) {
        if (!interfaceC10073qf.mo59291i()) {
            m59333n(interfaceC10073qf, obj);
        } else {
            if (!(obj instanceof List)) {
                C16412h0.m82600a("Wrong object type used with protocol message reflection.");
                return;
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                Object obj2 = list.get(i10);
                m59333n(interfaceC10073qf, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof C9954kg) {
            this.f62046c = true;
        }
        this.f62044a.put(interfaceC10073qf, obj);
    }

    public final int hashCode() {
        return this.f62044a.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m59338j() {
        C10175vh c10175vh = this.f62044a;
        int iM59415c = c10175vh.m59415c();
        for (int i10 = 0; i10 < iM59415c; i10++) {
            if (!m59330k(c10175vh.m59418i(i10))) {
                return false;
            }
        }
        Iterator it = c10175vh.m59416d().iterator();
        while (it.hasNext()) {
            if (!m59330k((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public C10093rf() {
    }
}
