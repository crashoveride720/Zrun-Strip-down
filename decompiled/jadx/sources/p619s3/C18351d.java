package p619s3;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p472m3.C15885n;
import p631t2.C18615i0;

/* JADX INFO: renamed from: s3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C18351d extends AbstractC18352e {

    /* JADX INFO: renamed from: b */
    public long f93694b;

    /* JADX INFO: renamed from: c */
    public long[] f93695c;

    /* JADX INFO: renamed from: d */
    public long[] f93696d;

    public C18351d() {
        super(new C15885n());
        this.f93694b = -9223372036854775807L;
        this.f93695c = new long[0];
        this.f93696d = new long[0];
    }

    /* JADX INFO: renamed from: g */
    public static Boolean m89048g(C18615i0 c18615i0) {
        return Boolean.valueOf(c18615i0.m90096L() == 1);
    }

    /* JADX INFO: renamed from: h */
    public static Object m89049h(C18615i0 c18615i0, int i10) {
        if (i10 == 0) {
            return m89051j(c18615i0);
        }
        if (i10 == 1) {
            return m89048g(c18615i0);
        }
        if (i10 == 2) {
            return m89055n(c18615i0);
        }
        if (i10 == 3) {
            return m89053l(c18615i0);
        }
        if (i10 == 8) {
            return m89052k(c18615i0);
        }
        if (i10 == 10) {
            return m89054m(c18615i0);
        }
        if (i10 != 11) {
            return null;
        }
        return m89050i(c18615i0);
    }

    /* JADX INFO: renamed from: i */
    public static Date m89050i(C18615i0 c18615i0) {
        Date date = new Date((long) m89051j(c18615i0).doubleValue());
        c18615i0.m90114b0(2);
        return date;
    }

    /* JADX INFO: renamed from: j */
    public static Double m89051j(C18615i0 c18615i0) {
        return Double.valueOf(Double.longBitsToDouble(c18615i0.m90089E()));
    }

    /* JADX INFO: renamed from: k */
    public static HashMap<String, Object> m89052k(C18615i0 c18615i0) {
        int iM90100P = c18615i0.m90100P();
        HashMap<String, Object> map = new HashMap<>(iM90100P);
        for (int i10 = 0; i10 < iM90100P; i10++) {
            String strM89055n = m89055n(c18615i0);
            Object objM89049h = m89049h(c18615i0, m89056o(c18615i0));
            if (objM89049h != null) {
                map.put(strM89055n, objM89049h);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: l */
    public static HashMap<String, Object> m89053l(C18615i0 c18615i0) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strM89055n = m89055n(c18615i0);
            int iM89056o = m89056o(c18615i0);
            if (iM89056o == 9) {
                return map;
            }
            Object objM89049h = m89049h(c18615i0, iM89056o);
            if (objM89049h != null) {
                map.put(strM89055n, objM89049h);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public static ArrayList<Object> m89054m(C18615i0 c18615i0) {
        int iM90100P = c18615i0.m90100P();
        ArrayList<Object> arrayList = new ArrayList<>(iM90100P);
        for (int i10 = 0; i10 < iM90100P; i10++) {
            Object objM89049h = m89049h(c18615i0, m89056o(c18615i0));
            if (objM89049h != null) {
                arrayList.add(objM89049h);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public static String m89055n(C18615i0 c18615i0) {
        int iM90104T = c18615i0.m90104T();
        int iM90120g = c18615i0.m90120g();
        c18615i0.m90114b0(iM90104T);
        return new String(c18615i0.m90119f(), iM90120g, iM90104T);
    }

    /* JADX INFO: renamed from: o */
    public static int m89056o(C18615i0 c18615i0) {
        return c18615i0.m90096L();
    }

    @Override // p619s3.AbstractC18352e
    /* JADX INFO: renamed from: b */
    public boolean mo89038b(C18615i0 c18615i0) {
        return true;
    }

    @Override // p619s3.AbstractC18352e
    /* JADX INFO: renamed from: c */
    public boolean mo89039c(C18615i0 c18615i0, long j10) {
        if (m89056o(c18615i0) != 2 || !"onMetaData".equals(m89055n(c18615i0)) || c18615i0.m90111a() == 0 || m89056o(c18615i0) != 8) {
            return false;
        }
        HashMap<String, Object> mapM89052k = m89052k(c18615i0);
        Object obj = mapM89052k.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f93694b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapM89052k.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f93695c = new long[size];
                this.f93696d = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj5 = list.get(i10);
                    Object obj6 = list2.get(i10);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f93695c = new long[0];
                        this.f93696d = new long[0];
                        break;
                    }
                    this.f93695c[i10] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f93696d[i10] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public long m89057d() {
        return this.f93694b;
    }

    /* JADX INFO: renamed from: e */
    public long[] m89058e() {
        return this.f93696d;
    }

    /* JADX INFO: renamed from: f */
    public long[] m89059f() {
        return this.f93695c;
    }
}
