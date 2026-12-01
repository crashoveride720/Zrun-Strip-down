package com.baidu.p055ar;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.ij */
/* JADX INFO: loaded from: classes.dex */
public final class C3213ij implements Cloneable {

    /* JADX INFO: renamed from: tz */
    private static volatile boolean f15233tz = false;

    /* JADX INFO: renamed from: yK */
    private static final Object f15234yK = new Object();

    /* JADX INFO: renamed from: yL */
    private static C3213ij f15235yL;

    /* JADX INFO: renamed from: yM */
    private static int f15236yM;

    /* JADX INFO: renamed from: yJ */
    private C3213ij f15238yJ = null;

    /* JADX INFO: renamed from: yI */
    private JSONObject f15237yI = new JSONObject();

    private C3213ij(String str) {
        m14151bA(str);
        setTimestamp(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: b */
    public static String m14144b(C3213ij c3213ij) {
        JSONObject jSONObject;
        if (c3213ij == null || (jSONObject = c3213ij.f15237yI) == null) {
            return null;
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: bG */
    public static C3213ij m14145bG(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str.trim());
                C3213ij c3213ijM14146bz = m14146bz(jSONObject.getString("event_id"));
                c3213ijM14146bz.f15237yI = jSONObject;
                return c3213ijM14146bz;
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bz */
    public static C3213ij m14146bz(String str) {
        if (!f15233tz) {
            synchronized (f15234yK) {
                try {
                    C3213ij c3213ij = f15235yL;
                    if (c3213ij != null) {
                        f15235yL = c3213ij.f15238yJ;
                        c3213ij.f15238yJ = null;
                        f15236yM--;
                        if (c3213ij.f15237yI == null) {
                            c3213ij.f15237yI = new JSONObject();
                        }
                        c3213ij.m14151bA(str);
                        c3213ij.setTimestamp(System.currentTimeMillis());
                        return c3213ij;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return new C3213ij(str);
    }

    /* JADX INFO: renamed from: fR */
    private void m14147fR() {
        this.f15237yI = null;
        int i10 = f15236yM;
        if (i10 < 500) {
            this.f15238yJ = f15235yL;
            f15235yL = this;
            f15236yM = i10 + 1;
        }
    }

    public static void release() {
        if (f15233tz) {
            return;
        }
        synchronized (f15234yK) {
            f15233tz = true;
            f15235yL = null;
            f15236yM = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m14149a(JSONObject jSONObject, Collection<String> collection) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            Iterator<String> itKeys = this.f15237yI.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (collection == null || !collection.contains(next)) {
                    jSONObject.put(next, this.f15237yI.get(next));
                }
            }
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: bA */
    public void m14151bA(String str) {
        try {
            this.f15237yI.putOpt("event_id", str);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: bB */
    public String m14152bB(String str) {
        return this.f15237yI.optString(str);
    }

    /* JADX INFO: renamed from: bC */
    public Object m14153bC(String str) {
        return this.f15237yI.opt(str);
    }

    /* JADX INFO: renamed from: bD */
    public long m14154bD(String str) {
        Object objM14153bC = m14153bC(str);
        if (objM14153bC instanceof Number) {
            return ((Number) objM14153bC).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: bE */
    public boolean m14155bE(String str) {
        return this.f15237yI.has(str);
    }

    /* JADX INFO: renamed from: bF */
    public void m14156bF(String str) {
        this.f15237yI.remove(str);
    }

    /* JADX INFO: renamed from: c */
    public void m14157c(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f15237yI.putOpt(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: cZ */
    public JSONObject m14158cZ() {
        return m14149a((JSONObject) null, (Collection<String>) null);
    }

    /* JADX INFO: renamed from: fS */
    public String m14159fS() {
        return this.f15237yI.optString("event_id");
    }

    /* JADX INFO: renamed from: fT */
    public String m14160fT() {
        String strM14144b = m14144b(this);
        if (strM14144b == null) {
            return null;
        }
        return C3274kp.m14505co(strM14144b);
    }

    /* JADX INFO: renamed from: fU, reason: merged with bridge method [inline-methods] */
    public C3213ij clone() {
        C3213ij c3213ijM14146bz = m14146bz("");
        try {
            c3213ijM14146bz.f15237yI = new JSONObject(this.f15237yI.toString());
            return c3213ijM14146bz;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return c3213ijM14146bz;
        }
    }

    public long getTimestamp() {
        return this.f15237yI.optLong("time");
    }

    public Iterator<String> keys() {
        return this.f15237yI.keys();
    }

    public void setTimestamp(long j10) {
        try {
            this.f15237yI.putOpt("time", Long.valueOf(j10));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m14148a(Collection<String> collection) {
        return m14149a((JSONObject) null, collection);
    }

    /* JADX INFO: renamed from: a */
    public static void m14142a(C3213ij c3213ij) {
        if (f15233tz) {
            return;
        }
        synchronized (f15234yK) {
            c3213ij.m14147fR();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m14150a(String str, Object obj) {
        try {
            this.f15237yI.putOpt(str, obj);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14143a(C3213ij... c3213ijArr) {
        if (f15233tz) {
            return;
        }
        synchronized (f15234yK) {
            if (c3213ijArr != null) {
                try {
                    for (C3213ij c3213ij : c3213ijArr) {
                        c3213ij.m14147fR();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
