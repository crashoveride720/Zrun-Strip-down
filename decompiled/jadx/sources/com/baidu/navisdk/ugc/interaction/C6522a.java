package com.baidu.navisdk.ugc.interaction;

import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.util.common.EnumC7268i;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.interaction.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6522a {

    /* JADX INFO: renamed from: a */
    public String f30631a;

    /* JADX INFO: renamed from: b */
    public String f30632b;

    /* JADX INFO: renamed from: c */
    public int f30633c;

    /* JADX INFO: renamed from: d */
    public int f30634d;

    /* JADX INFO: renamed from: e */
    public String f30635e;

    /* JADX INFO: renamed from: f */
    public boolean f30636f = false;

    /* JADX INFO: renamed from: g */
    public int f30637g;

    /* JADX INFO: renamed from: a */
    public boolean m32478a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_Interaction", "start parseData content: " + str);
        }
        m32477a();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("eventid", null);
            this.f30632b = strOptString;
            this.f30631a = JNITrajectoryControl.sInstance.eventIdEncode(Long.valueOf(strOptString).longValue());
            this.f30633c = jSONObject.optInt("etype", 0);
            this.f30634d = jSONObject.optInt("identity", 0);
            this.f30635e = jSONObject.optString("des", null);
            this.f30637g = jSONObject.optInt("navistate", 0);
            if (!enumC7268i.m38120d()) {
                return true;
            }
            enumC7268i.m38122e("UgcModule_Interaction", "parseData done, " + toString());
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38117c()) {
                enumC7268i2.m38116c("UgcModule_Interaction", "InteractionData parseData exception " + e10.toString());
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m32479b() {
        return !TextUtils.isEmpty(this.f30631a);
    }

    public String toString() {
        return "InteractionData{eventId='" + this.f30631a + "', eventType=" + this.f30633c + ", userIden=" + this.f30634d + ", des='" + this.f30635e + "', isReportServer=" + this.f30636f + ", page=" + this.f30637g + ", unencryptedEventId: " + this.f30632b + '}';
    }

    /* JADX INFO: renamed from: a */
    public void m32477a() {
        this.f30631a = null;
        this.f30633c = 0;
        this.f30634d = 0;
        this.f30635e = null;
        this.f30636f = false;
        this.f30637g = 0;
    }
}
