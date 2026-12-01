package com.baidu.lbsapi.auth;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.g */
/* JADX INFO: loaded from: classes2.dex */
class C3618g {

    /* JADX INFO: renamed from: a */
    private Context f16524a;

    /* JADX INFO: renamed from: b */
    private List f16525b = null;

    /* JADX INFO: renamed from: c */
    private a f16526c = null;

    /* JADX INFO: renamed from: com.baidu.lbsapi.auth.g$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo15649a(Object obj);
    }

    public C3618g(Context context) {
        this.f16524a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15647a(List list, String str, int i10, String str2, String str3) throws Throwable {
        int i11;
        C3613b.m15622a("syncConnect start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        if (list == null || list.size() == 0) {
            C3613b.m15624c("syncConnect failed,params list is null or size is 0");
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        while (i12 < list.size()) {
            C3613b.m15622a("syncConnect resuest " + i12 + "  start!!!");
            HashMap map = (HashMap) list.get(i12);
            C3620i c3620i = new C3620i(this.f16524a);
            if (c3620i.m15658a()) {
                String strM15657a = c3620i.m15657a(map, str, i10, str2, str3);
                if (strM15657a == null) {
                    strM15657a = "";
                }
                C3613b.m15622a("syncConnect resuest " + i12 + "  result:" + strM15657a);
                arrayList.add(strM15657a);
                try {
                    JSONObject jSONObject = new JSONObject(strM15657a);
                    if (jSONObject.has("status") && jSONObject.getInt("status") == 0) {
                        C3613b.m15622a("auth end and break");
                        m15646a(strM15657a);
                        return;
                    }
                } catch (JSONException unused) {
                    C3613b.m15622a("continue-------------------------------");
                }
            } else {
                C3613b.m15622a("Current network is not available.");
                arrayList.add(ErrorMessage.m15591a("Current network is not available."));
            }
            C3613b.m15622a("syncConnect end");
            i12++;
        }
        C3613b.m15622a("--iiiiii:" + i12 + "<><>paramList.size():" + list.size() + "<><>authResults.size():" + arrayList.size());
        if (list.size() <= 0 || i12 != list.size() || arrayList.size() <= 0 || i12 != arrayList.size() || (i11 = i12 - 1) <= 0) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject((String) arrayList.get(i11));
            if (!jSONObject2.has("status") || jSONObject2.getInt("status") == 0) {
                return;
            }
            C3613b.m15622a("i-1 result is not 0,return first result");
            m15646a((String) arrayList.get(0));
        } catch (JSONException e10) {
            m15646a(ErrorMessage.m15591a("JSONException:" + e10.getMessage()));
        }
    }

    /* JADX INFO: renamed from: a */
    private List m15644a(HashMap map, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        if (strArr == null || strArr.length <= 0) {
            HashMap map2 = new HashMap();
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String string = ((String) it.next()).toString();
                map2.put(string, map.get(string));
            }
            arrayList.add(map2);
            return arrayList;
        }
        for (String str : strArr) {
            HashMap map3 = new HashMap();
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                String string2 = ((String) it2.next()).toString();
                map3.put(string2, map.get(string2));
            }
            map3.put("mcode", str);
            arrayList.add(map3);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m15646a(String str) {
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
        a aVar = this.f16526c;
        if (aVar != null) {
            aVar.mo15649a(jSONObject.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15648a(HashMap map, String[] strArr, String str, int i10, String str2, String str3, a aVar) {
        this.f16525b = m15644a(map, strArr);
        this.f16526c = aVar;
        new Thread(new RunnableC3619h(this, str, i10, str2, str3)).start();
    }
}
