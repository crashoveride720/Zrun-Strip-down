package p032bc;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p456ld.C15681b0;
import p754yb.C20588g;

/* JADX INFO: renamed from: bc.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C1581d extends AbstractC1582e {

    /* JADX INFO: renamed from: b */
    public long f7233b;

    /* JADX INFO: renamed from: c */
    public long[] f7234c;

    /* JADX INFO: renamed from: d */
    public long[] f7235d;

    public C1581d() {
        super(new C20588g());
        this.f7233b = -9223372036854775807L;
        this.f7234c = new long[0];
        this.f7235d = new long[0];
    }

    /* JADX INFO: renamed from: g */
    public static Boolean m8250g(C15681b0 c15681b0) {
        return Boolean.valueOf(c15681b0.m80422D() == 1);
    }

    /* JADX INFO: renamed from: h */
    public static Object m8251h(C15681b0 c15681b0, int i10) {
        if (i10 == 0) {
            return m8253j(c15681b0);
        }
        if (i10 == 1) {
            return m8250g(c15681b0);
        }
        if (i10 == 2) {
            return m8257n(c15681b0);
        }
        if (i10 == 3) {
            return m8255l(c15681b0);
        }
        if (i10 == 8) {
            return m8254k(c15681b0);
        }
        if (i10 == 10) {
            return m8256m(c15681b0);
        }
        if (i10 != 11) {
            return null;
        }
        return m8252i(c15681b0);
    }

    /* JADX INFO: renamed from: i */
    public static Date m8252i(C15681b0 c15681b0) {
        Date date = new Date((long) m8253j(c15681b0).doubleValue());
        c15681b0.m80435Q(2);
        return date;
    }

    /* JADX INFO: renamed from: j */
    public static Double m8253j(C15681b0 c15681b0) {
        return Double.valueOf(Double.longBitsToDouble(c15681b0.m80458w()));
    }

    /* JADX INFO: renamed from: k */
    public static HashMap<String, Object> m8254k(C15681b0 c15681b0) {
        int iM80426H = c15681b0.m80426H();
        HashMap<String, Object> map = new HashMap<>(iM80426H);
        for (int i10 = 0; i10 < iM80426H; i10++) {
            String strM8257n = m8257n(c15681b0);
            Object objM8251h = m8251h(c15681b0, m8258o(c15681b0));
            if (objM8251h != null) {
                map.put(strM8257n, objM8251h);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: l */
    public static HashMap<String, Object> m8255l(C15681b0 c15681b0) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strM8257n = m8257n(c15681b0);
            int iM8258o = m8258o(c15681b0);
            if (iM8258o == 9) {
                return map;
            }
            Object objM8251h = m8251h(c15681b0, iM8258o);
            if (objM8251h != null) {
                map.put(strM8257n, objM8251h);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static ArrayList<Object> m8256m(C15681b0 c15681b0) {
        int iM80426H = c15681b0.m80426H();
        ArrayList<Object> arrayList = new ArrayList<>(iM80426H);
        for (int i10 = 0; i10 < iM80426H; i10++) {
            Object objM8251h = m8251h(c15681b0, m8258o(c15681b0));
            if (objM8251h != null) {
                arrayList.add(objM8251h);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public static String m8257n(C15681b0 c15681b0) {
        int iM80428J = c15681b0.m80428J();
        int iM80440e = c15681b0.m80440e();
        c15681b0.m80435Q(iM80428J);
        return new String(c15681b0.m80439d(), iM80440e, iM80428J);
    }

    /* JADX INFO: renamed from: o */
    public static int m8258o(C15681b0 c15681b0) {
        return c15681b0.m80422D();
    }

    @Override // p032bc.AbstractC1582e
    /* JADX INFO: renamed from: b */
    public boolean mo8240b(C15681b0 c15681b0) {
        return true;
    }

    @Override // p032bc.AbstractC1582e
    /* JADX INFO: renamed from: c */
    public boolean mo8241c(C15681b0 c15681b0, long j10) {
        if (m8258o(c15681b0) != 2 || !"onMetaData".equals(m8257n(c15681b0)) || c15681b0.m80436a() == 0 || m8258o(c15681b0) != 8) {
            return false;
        }
        HashMap<String, Object> mapM8254k = m8254k(c15681b0);
        Object obj = mapM8254k.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f7233b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapM8254k.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f7234c = new long[size];
                this.f7235d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f7234c = new long[0];
                        this.f7235d = new long[0];
                        break;
                    }
                    this.f7234c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f7235d[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public long m8259d() {
        return this.f7233b;
    }

    /* JADX INFO: renamed from: e */
    public long[] m8260e() {
        return this.f7235d;
    }

    /* JADX INFO: renamed from: f */
    public long[] m8261f() {
        return this.f7234c;
    }
}
