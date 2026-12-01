package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.vshelper.InterfaceC11900a;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.x */
/* JADX INFO: loaded from: classes3.dex */
public class C11887x {

    /* JADX INFO: renamed from: c */
    private static final int f67759c = 5;

    /* JADX INFO: renamed from: d */
    private static JSONArray f67760d = new JSONArray();

    /* JADX INFO: renamed from: e */
    private static Object f67761e = new Object();

    /* JADX INFO: renamed from: f */
    private final Map<String, Long> f67764f = new HashMap();

    /* JADX INFO: renamed from: a */
    Stack<String> f67762a = new Stack<>();

    /* JADX INFO: renamed from: b */
    InterfaceC11900a f67763b = PageNameMonitor.getInstance();

    /* JADX INFO: renamed from: a */
    public void m65249a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (UMConfigure.isDebugLog() && this.f67762a.size() != 0) {
            String[] strArr = {this.f67762a.peek()};
            UMLog.m65375aq(C11875l.f67566F, 0, "\\|", new String[]{"@"}, strArr, null, null);
        }
        this.f67763b.customPageBegin(str);
        synchronized (this.f67764f) {
            try {
                this.f67764f.put(str, Long.valueOf(System.currentTimeMillis()));
                if (UMConfigure.isDebugLog()) {
                    this.f67762a.push(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m65251b(String str) {
        Long l10;
        Context appContext;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!this.f67764f.containsKey(str)) {
            if (UMConfigure.isDebugLog() && this.f67762a.size() == 0) {
                UMLog.m65375aq(C11875l.f67567G, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
                return;
            }
            return;
        }
        synchronized (this.f67764f) {
            l10 = this.f67764f.get(str);
            this.f67764f.remove(str);
        }
        if (l10 == null) {
            return;
        }
        if (UMConfigure.isDebugLog() && this.f67762a.size() > 0 && str.equals(this.f67762a.peek())) {
            this.f67762a.pop();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l10.longValue();
        synchronized (f67761e) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C11869f.f67461v, str);
                jSONObject.put("duration", jCurrentTimeMillis);
                jSONObject.put(C11869f.f67463x, l10);
                jSONObject.put("type", mo65108a());
                f67760d.put(jSONObject);
                if (f67760d.length() >= 5 && (appContext = UMGlobalContext.getAppContext(null)) != null) {
                    UMWorkDispatch.sendEvent(appContext, 4099, CoreProtocol.getInstance(appContext), null);
                }
            } catch (Throwable unused) {
            }
        }
        if (!UMConfigure.isDebugLog() || this.f67762a.size() == 0) {
            return;
        }
        UMLog.m65375aq(C11875l.f67565E, 0, "\\|", new String[]{"@"}, new String[]{str}, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m65248a(Context context) {
        String string;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f67761e) {
                    string = f67760d.toString();
                    f67760d = new JSONArray();
                }
                if (string.length() > 0) {
                    jSONObject.put("__a", new JSONArray(string));
                    if (jSONObject.length() > 0) {
                        C11874k.m65073a(context).m65092a(C11886w.m65230a().m65244c(), jSONObject, C11874k.a.PAGE);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int mo65108a() {
        return 2;
    }

    /* JADX INFO: renamed from: b */
    public void m65250b() {
        String key;
        synchronized (this.f67764f) {
            try {
                key = null;
                long j10 = 0;
                for (Map.Entry<String, Long> entry : this.f67764f.entrySet()) {
                    if (entry.getValue().longValue() > j10) {
                        long jLongValue = entry.getValue().longValue();
                        key = entry.getKey();
                        j10 = jLongValue;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (key != null) {
            m65251b(key);
        }
    }
}
