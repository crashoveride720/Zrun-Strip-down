package com.baidu.lbsapi.auth;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.e */
/* JADX INFO: loaded from: classes2.dex */
class C3616e {

    /* JADX INFO: renamed from: a */
    private Context f16516a;

    /* JADX INFO: renamed from: b */
    private HashMap f16517b = null;

    /* JADX INFO: renamed from: c */
    private a f16518c = null;

    /* JADX INFO: renamed from: com.baidu.lbsapi.auth.e$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo15642a(Object obj);
    }

    public C3616e(Context context) {
        this.f16516a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15639a(String str) {
        JSONObject jSONObject;
        if (str == null) {
            str = "";
        }
        try {
            jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("status", -1);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        a aVar = this.f16518c;
        if (aVar != null) {
            aVar.mo15642a(jSONObject.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private HashMap m15637a(HashMap map) {
        HashMap map2 = new HashMap();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            String string = ((String) it.next()).toString();
            map2.put(string, map.get(string));
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public void m15641a(HashMap map, String str, int i10, String str2, String str3, a aVar) {
        this.f16517b = m15637a(map);
        this.f16518c = aVar;
        new Thread(new RunnableC3617f(this, str, i10, str2, str3)).start();
    }
}
