package com.umeng.analytics.pro;

import com.umeng.ccg.C11904c;
import com.umeng.ccg.C11905d;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ar */
/* JADX INFO: loaded from: classes3.dex */
public class RunnableC11777ar implements Runnable {

    /* JADX INFO: renamed from: a */
    public static final String f66847a = "https://ucc.umeng.com/v2/inn/fetch";

    /* JADX INFO: renamed from: b */
    private String f66848b;

    /* JADX INFO: renamed from: c */
    private String f66849c;

    /* JADX INFO: renamed from: d */
    private String f66850d;

    public RunnableC11777ar(String str, JSONObject jSONObject, String str2) {
        this.f66848b = str;
        this.f66849c = jSONObject.toString();
        this.f66850d = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = null;
        try {
            byte[] bArrM64598a = C11775ap.m64598a(this.f66848b, this.f66849c);
            if (bArrM64598a != null) {
                JSONObject jSONObject2 = new JSONObject(new String(bArrM64598a));
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("sourceIucc", this.f66850d);
                    jSONObject3.put("config", jSONObject2);
                } catch (Throwable unused) {
                }
                jSONObject = jSONObject3;
            }
        } catch (Throwable unused2) {
        }
        C11904c.m65281a(UMGlobalContext.getAppContext(), 102, C11905d.m65287a(), jSONObject);
    }
}
