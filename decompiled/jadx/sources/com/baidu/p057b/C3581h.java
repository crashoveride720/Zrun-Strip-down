package com.baidu.p057b;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.android.common.util.DeviceId;
import com.baidu.p057b.p058a.C3519a;
import com.baidu.p057b.p059b.AbstractC3535a;
import com.baidu.p057b.p059b.C3537c;
import com.baidu.p057b.p065d.C3571b;
import com.baidu.p057b.p066e.C3575a;
import com.baidu.p057b.p067f.C3577a;
import com.baidu.p057b.p067f.C3579c;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.b.h */
/* JADX INFO: loaded from: classes.dex */
public class C3581h {

    /* JADX INFO: renamed from: b */
    private static String f16445b;

    /* JADX INFO: renamed from: a */
    C3542c f16446a;

    /* JADX INFO: renamed from: c */
    private Context f16447c;

    /* JADX INFO: renamed from: d */
    private C3575a.a f16448d;

    /* JADX INFO: renamed from: e */
    private C3537c f16449e;

    public C3581h(Context context, C3575a c3575a, C3542c c3542c) {
        if (context == null) {
            C3582i.m15514a("context should not be null!!!");
            throw null;
        }
        this.f16447c = context.getApplicationContext();
        C3575a.a aVarM15466a = c3575a.m15464b().m15466a("bohrium");
        this.f16448d = aVarM15466a;
        aVarM15466a.m15468a();
        this.f16446a = c3542c;
        m15499a(c3575a);
    }

    /* JADX INFO: renamed from: b */
    public static void m15500b(String str) {
        f16445b = str;
    }

    /* JADX INFO: renamed from: d */
    private static String m15501d(String str) {
        try {
            return new C3577a("ABCDEFGHIJKLMNOPQRSTUVWXYZ234567=", false, false).m15484a(new C3519a().m15241a(str.getBytes("UTF-8")));
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public a m15502a() {
        a aVar;
        AbstractC3535a.d dVar = new AbstractC3535a.d();
        dVar.f16304a = true;
        List listM15318a = this.f16449e.m15318a();
        Collections.sort(listM15318a, AbstractC3535a.f16293a);
        List<C3534b> listM15365b = this.f16446a.m15365b(this.f16447c);
        if (listM15365b == null) {
            return null;
        }
        for (C3534b c3534b : listM15365b) {
            if (!c3534b.f16292d && c3534b.f16291c) {
                Iterator it = listM15318a.iterator();
                while (it.hasNext()) {
                    AbstractC3535a.e eVarMo15303a = ((AbstractC3535a) it.next()).mo15303a(c3534b.f16289a.packageName, dVar);
                    if (eVarMo15303a != null && eVarMo15303a.m15316b() && (aVar = eVarMo15303a.f16305a) != null) {
                        return aVar;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public a m15504c(String str) {
        String strM15454a = C3571b.m15454a(("com.baidu" + m15498a(this.f16447c)).getBytes(), true);
        a aVar = new a();
        aVar.f16454e = System.currentTimeMillis();
        aVar.f16456g = 1;
        aVar.f16451b = strM15454a;
        aVar.f16452c = "E";
        aVar.f16453d = m15501d(strM15454a);
        aVar.f16455f = "RO";
        return aVar;
    }

    /* JADX INFO: renamed from: com.baidu.b.h$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String[] f16450a = {"V", DeviceId.CUIDInfo.I_FIXED, "0"};

        /* JADX INFO: renamed from: b */
        private String f16451b;

        /* JADX INFO: renamed from: c */
        private String f16452c;

        /* JADX INFO: renamed from: d */
        private String f16453d;

        /* JADX INFO: renamed from: e */
        private long f16454e;

        /* JADX INFO: renamed from: f */
        private String f16455f;

        /* JADX INFO: renamed from: g */
        private int f16456g = 1;

        /* JADX INFO: renamed from: a */
        public String m15512a() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("dik", this.f16451b);
                jSONObject.put("v270fk", this.f16452c);
                jSONObject.put("cck", this.f16453d);
                jSONObject.put("vsk", this.f16456g);
                jSONObject.put("ctk", this.f16454e);
                jSONObject.put("ek", this.f16455f);
                return jSONObject.toString();
            } catch (JSONException e10) {
                C3579c.m15487a(e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public String m15513b() {
            String str = this.f16452c;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f16451b);
            sb2.append("|");
            sb2.append(str);
            if ("V".equals(str)) {
                sb2.append(this.f16453d);
            }
            if (!TextUtils.isEmpty(this.f16455f)) {
                sb2.append(this.f16455f);
            }
            return sb2.toString().trim();
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f16456g == aVar.f16456g && this.f16451b.equals(aVar.f16451b) && this.f16452c.equals(aVar.f16452c) && this.f16453d.equals(aVar.f16453d) && ((str = this.f16455f) == (str2 = aVar.f16455f) || (str != null && str.equals(str2)))) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f16451b, this.f16452c, this.f16453d, this.f16455f, Integer.valueOf(this.f16456g)});
        }
    }

    /* JADX INFO: renamed from: a */
    public a m15503a(C3576f c3576f) {
        if (c3576f == null) {
            C16412h0.m82600a("arg non-nullable is expected");
            return null;
        }
        a aVar = new a();
        aVar.f16454e = System.currentTimeMillis();
        aVar.f16456g = 1;
        try {
            aVar.f16452c = c3576f.f16436b.substring(0, 1);
            aVar.f16451b = c3576f.f16435a;
            aVar.f16453d = m15501d(c3576f.f16435a);
            for (String str : a.f16450a) {
                if (str.equals(aVar.f16452c)) {
                    return aVar;
                }
            }
            String str2 = c3576f.f16436b;
            if (str2 != null && str2.length() >= 2) {
                aVar.f16455f = c3576f.f16436b.substring(1);
            }
            return aVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m15496a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("dik", "");
            String strOptString2 = jSONObject.optString("cck", "");
            long jOptLong = jSONObject.optLong("ctk", 0L);
            int iOptInt = jSONObject.optInt("vsk", 1);
            String strOptString3 = jSONObject.optString("ek", "");
            String strOptString4 = jSONObject.optString("v270fk", "V");
            if (!TextUtils.isEmpty(strOptString)) {
                a aVar = new a();
                aVar.f16451b = strOptString;
                aVar.f16453d = strOptString2;
                aVar.f16454e = jOptLong;
                aVar.f16456g = iOptInt;
                aVar.f16455f = strOptString3;
                aVar.f16452c = strOptString4;
                return aVar;
            }
        } catch (Exception e10) {
            C3579c.m15487a(e10);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static a m15497a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String strM15501d = m15501d(str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                a aVar = new a();
                aVar.f16451b = str;
                aVar.f16453d = strM15501d;
                aVar.f16454e = jCurrentTimeMillis;
                aVar.f16456g = 1;
                aVar.f16455f = str3;
                aVar.f16452c = str2;
                return aVar;
            } catch (Exception e10) {
                C3579c.m15487a(e10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private String m15498a(Context context) {
        String str = f16445b;
        return TextUtils.isEmpty(str) ? "123456" : str;
    }

    /* JADX INFO: renamed from: a */
    private void m15499a(C3575a c3575a) {
        C3537c c3537c = new C3537c(new C3518a());
        AbstractC3535a.a aVar = new AbstractC3535a.a();
        aVar.f16298a = this.f16447c;
        aVar.f16299b = c3575a;
        AbstractC3535a.c cVar = new AbstractC3535a.c();
        for (AbstractC3535a abstractC3535a : c3537c.m15318a()) {
            abstractC3535a.m15305a(aVar);
            abstractC3535a.mo15306a(cVar);
        }
        this.f16449e = c3537c;
    }
}
