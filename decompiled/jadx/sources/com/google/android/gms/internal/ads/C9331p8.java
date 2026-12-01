package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.p8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9331p8 extends AbstractC9406r8 {

    /* JADX INFO: renamed from: b */
    public long f54271b;

    /* JADX INFO: renamed from: c */
    public long[] f54272c;

    /* JADX INFO: renamed from: d */
    public long[] f54273d;

    public C9331p8() {
        super(new C9664y5());
        this.f54271b = -9223372036854775807L;
        this.f54272c = new long[0];
        this.f54273d = new long[0];
    }

    /* JADX INFO: renamed from: g */
    public static Double m54134g(rq2 rq2Var) {
        return Double.valueOf(Double.longBitsToDouble(rq2Var.m55260d()));
    }

    /* JADX INFO: renamed from: h */
    public static String m54135h(rq2 rq2Var) {
        int iM55250S = rq2Var.m55250S();
        int iM55237F = rq2Var.m55237F();
        rq2Var.m55241J(iM55250S);
        return new String(rq2Var.m55239H(), iM55237F, iM55250S);
    }

    /* JADX INFO: renamed from: i */
    public static HashMap m54136i(rq2 rq2Var) {
        int iM55264h = rq2Var.m55264h();
        HashMap map = new HashMap(iM55264h);
        for (int i10 = 0; i10 < iM55264h; i10++) {
            String strM54135h = m54135h(rq2Var);
            Object objM54137j = m54137j(rq2Var, rq2Var.m55249R());
            if (objM54137j != null) {
                map.put(strM54135h, objM54137j);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public static Object m54137j(rq2 rq2Var, int i10) {
        if (i10 == 0) {
            return m54134g(rq2Var);
        }
        if (i10 == 1) {
            return Boolean.valueOf(rq2Var.m55249R() == 1);
        }
        if (i10 == 2) {
            return m54135h(rq2Var);
        }
        if (i10 != 3) {
            if (i10 == 8) {
                return m54136i(rq2Var);
            }
            if (i10 != 10) {
                if (i10 != 11) {
                    return null;
                }
                Date date = new Date((long) m54134g(rq2Var).doubleValue());
                rq2Var.m55241J(2);
                return date;
            }
            int iM55264h = rq2Var.m55264h();
            ArrayList arrayList = new ArrayList(iM55264h);
            for (int i11 = 0; i11 < iM55264h; i11++) {
                Object objM54137j = m54137j(rq2Var, rq2Var.m55249R());
                if (objM54137j != null) {
                    arrayList.add(objM54137j);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strM54135h = m54135h(rq2Var);
            int iM55249R = rq2Var.m55249R();
            if (iM55249R == 9) {
                return map;
            }
            Object objM54137j2 = m54137j(rq2Var, iM55249R);
            if (objM54137j2 != null) {
                map.put(strM54135h, objM54137j2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9406r8
    /* JADX INFO: renamed from: a */
    public final boolean mo52159a(rq2 rq2Var) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9406r8
    /* JADX INFO: renamed from: b */
    public final boolean mo52160b(rq2 rq2Var, long j10) {
        if (rq2Var.m55249R() == 2 && "onMetaData".equals(m54135h(rq2Var)) && rq2Var.m55234C() != 0 && rq2Var.m55249R() == 8) {
            HashMap mapM54136i = m54136i(rq2Var);
            Object obj = mapM54136i.get("duration");
            if (obj instanceof Double) {
                double dDoubleValue = ((Double) obj).doubleValue();
                if (dDoubleValue > 0.0d) {
                    this.f54271b = (long) (dDoubleValue * 1000000.0d);
                }
            }
            Object obj2 = mapM54136i.get("keyframes");
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object obj3 = map.get("filepositions");
                Object obj4 = map.get("times");
                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                    List list = (List) obj3;
                    List list2 = (List) obj4;
                    int size = list2.size();
                    this.f54272c = new long[size];
                    this.f54273d = new long[size];
                    for (int i10 = 0; i10 < size; i10++) {
                        Object obj5 = list.get(i10);
                        Object obj6 = list2.get(i10);
                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                            this.f54272c = new long[0];
                            this.f54273d = new long[0];
                            break;
                        }
                        this.f54272c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.f54273d[i10] = ((Double) obj5).longValue();
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final long m54138d() {
        return this.f54271b;
    }

    /* JADX INFO: renamed from: e */
    public final long[] m54139e() {
        return this.f54272c;
    }

    /* JADX INFO: renamed from: f */
    public final long[] m54140f() {
        return this.f54273d;
    }
}
