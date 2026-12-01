package com.baidu.xclient.gdid;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p089a.C4130e;
import com.baidu.mshield.p088b.p089a.C4132g;
import com.baidu.mshield.p088b.p090b.C4133a;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.xclient.gdid.jni.C8178c;
import com.baidu.xclient.gdid.p236g.C8166a;
import com.baidu.xclient.gdid.p238j.C8172c;
import com.baidu.xclient.gdid.p238j.C8173d;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.h */
/* JADX INFO: loaded from: classes3.dex */
public class C8168h {

    /* JADX INFO: renamed from: a */
    public static volatile C8168h f39571a;

    /* JADX INFO: renamed from: b */
    public AtomicBoolean f39572b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public final JSONObject m43233a(Context context, StringBuilder sb2) {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = C8161d.m43120a().m43140d()[0];
            String str2 = "";
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject.put("15028", str);
            String strM43258a = C8172c.m43258a("02018", C8161d.m43120a().m43138c("arid"), sb2);
            if (!TextUtils.isEmpty(strM43258a)) {
                str2 = strM43258a;
            }
            jSONObject.put("02018", str2);
            jSONObject.put("15003", C4133a.m17961a(context));
            jSONObject.put("02003", C8161d.m43120a().m43138c("mod"));
            jSONObject.put("02002", C8178c.m43295a(context).m43308f());
            String strM17958b = C4132g.m17958b(context);
            String strM17960c = C4132g.m17960c(context);
            jSONObject.put("15029", strM17958b);
            jSONObject.put("15030", strM17960c);
            jSONObject.put("p", C4130e.m17950c() ? "1" : "0");
            jSONObject.put("02020", C8173d.m43265b());
            jSONObject.put("02015", C8161d.m43120a().m43138c("arv"));
            jSONObject.put("s", C8178c.m43295a(context).m43297a());
            return jSONObject;
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8168h m43232a() {
        if (f39571a == null) {
            synchronized (C8168h.class) {
                try {
                    if (f39571a == null) {
                        f39571a = new C8168h();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39571a;
    }

    /* JADX INFO: renamed from: a */
    public void m43234a(Context context) {
        if (this.f39572b.get()) {
            return;
        }
        try {
            this.f39572b.set(true);
            if (!C8164e.m43150e().m43219x() && C8173d.m43263a(context) && C4139a.m17997d(context)) {
                long jM43209n = C8164e.m43150e().m43209n();
                long jM43210o = C8164e.m43150e().m43210o();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - jM43209n >= jM43210o) {
                    StringBuilder sb2 = new StringBuilder();
                    JSONObject jSONObjectM43233a = m43233a(context, sb2);
                    jSONObjectM43233a.put("15057", sb2);
                    JSONObject jSONObjectM43261a = C8173d.m43261a(context, jSONObjectM43233a, "1072102");
                    if (jSONObjectM43261a != null && new C8166a(context, null).m43223a(jSONObjectM43261a) != null) {
                        C8164e.m43150e().m43175d();
                        C8164e.m43150e().m43191g(jCurrentTimeMillis);
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                C8173d.m43262a(th2);
            } finally {
                this.f39572b.set(false);
            }
        }
    }
}
