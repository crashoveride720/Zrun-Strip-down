package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.baidu.p055ar.arplay.core.message.ARPMessage;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.ar.fw */
/* JADX INFO: loaded from: classes.dex */
public class C3144fw {
    private Context mContext;

    public C3144fw(Context context) {
        this.mContext = (Context) new WeakReference(context).get();
    }

    /* JADX INFO: renamed from: b */
    public static void m13755b(String str, int i10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", 9002);
        map.put("request_id", str);
        map.put("status", Integer.valueOf(i10));
        ARPMessage.getInstance().sendMessage(1902, map);
    }

    /* JADX INFO: renamed from: n */
    public static void m13756n(String str, String str2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", 9003);
        map.put("request_id", str);
        map.put("data", str2);
        ARPMessage.getInstance().sendMessage(1902, map);
    }

    /* JADX INFO: renamed from: ek */
    public boolean m13757ek() {
        Context context = this.mContext;
        if (context != null) {
            return C3275kq.m14510p(context);
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public void m13758l(HashMap<String, Object> map) {
        String str = (String) map.get("request_id");
        if (TextUtils.isEmpty(str)) {
            C3264kf.m14463cl("requestId can not be null!");
            return;
        }
        String str2 = (String) map.get("request_method");
        String str3 = (String) map.get("url");
        String str4 = (String) map.get("content");
        if (!m13757ek()) {
            m13755b(str, 1);
            return;
        }
        if (str3 == null || !str3.contains(BNWebViewClient.URL_HTTPS_PREFIX)) {
            m13755b(str, 2);
            return;
        }
        if (str2 == null) {
            m13755b(str, 2);
            return;
        }
        if ("get".equals(str2) || "GET".equals(str2)) {
            m13756n(str, C3272kn.m14496cn(str3));
        } else if ("post".equals(str2) || "POST".equals(str2)) {
            m13756n(str, C3272kn.m14497w(str3, str4));
        } else {
            m13755b(str, 2);
        }
    }
}
