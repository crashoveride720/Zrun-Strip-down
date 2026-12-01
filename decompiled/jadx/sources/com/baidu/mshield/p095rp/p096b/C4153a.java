package com.baidu.mshield.p095rp.p096b;

import com.baidu.mshield.utility.C4162a;
import com.baidu.tts.client.SpeechSynthesizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.rp.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4153a {

    /* JADX INFO: renamed from: a */
    public String f20690a;

    /* JADX INFO: renamed from: b */
    public String f20691b;

    /* JADX INFO: renamed from: c */
    public String f20692c;

    /* JADX INFO: renamed from: d */
    public String f20693d;

    /* JADX INFO: renamed from: e */
    public String f20694e;

    /* JADX INFO: renamed from: a */
    public static C4153a m18048a(String str) {
        C4153a c4153a = new C4153a();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c4153a.f20690a = jSONObject.optString("0");
            c4153a.f20692c = jSONObject.optString("1");
            c4153a.f20693d = jSONObject.optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            c4153a.f20694e = jSONObject.optString("3");
            c4153a.f20691b = jSONObject.optString("4");
            return c4153a;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        try {
            if (getClass() != obj.getClass()) {
                return false;
            }
            C4153a c4153a = (C4153a) obj;
            String str = this.f20693d;
            String str2 = c4153a.f20693d;
            if (str == null) {
                if (str2 != null) {
                    return false;
                }
            } else if (!str.equals(str2)) {
                return false;
            }
            String str3 = this.f20694e;
            String str4 = c4153a.f20694e;
            if (str3 == null) {
                if (str4 != null) {
                    return false;
                }
            } else if (!str3.equals(str4)) {
                return false;
            }
            String str5 = this.f20691b;
            String str6 = c4153a.f20691b;
            if (str5 == null) {
                if (str6 != null) {
                    return false;
                }
            } else if (!str5.equals(str6)) {
                return false;
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 0;
        try {
            String str = this.f20693d;
            int iHashCode2 = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f20694e;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f20691b;
            if (str3 != null) {
                iHashCode = str3.hashCode();
            }
            return iHashCode3 + iHashCode;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18049a(C4153a c4153a) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0", c4153a.f20690a);
            jSONObject.put("1", c4153a.f20692c);
            jSONObject.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, c4153a.f20693d);
            jSONObject.put("3", c4153a.f20694e);
            jSONObject.put("4", c4153a.f20691b);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
        return jSONObject.toString();
    }
}
