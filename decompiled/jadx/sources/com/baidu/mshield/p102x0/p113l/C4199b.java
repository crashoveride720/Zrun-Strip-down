package com.baidu.mshield.p102x0.p113l;

import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.tts.client.SpeechSynthesizer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.l.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4199b {

    /* JADX INFO: renamed from: a */
    public String f20838a;

    /* JADX INFO: renamed from: b */
    public String f20839b;

    /* JADX INFO: renamed from: c */
    public String f20840c;

    /* JADX INFO: renamed from: d */
    public String f20841d;

    /* JADX INFO: renamed from: e */
    public String f20842e;

    /* JADX INFO: renamed from: a */
    public static C4199b m18419a(String str) {
        C4199b c4199b = new C4199b();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c4199b.f20838a = jSONObject.optString("0");
            c4199b.f20840c = jSONObject.optString("1");
            c4199b.f20841d = jSONObject.optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            c4199b.f20842e = jSONObject.optString("3");
            c4199b.f20839b = jSONObject.optString("4");
            return c4199b;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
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
            C4199b c4199b = (C4199b) obj;
            String str = this.f20841d;
            String str2 = c4199b.f20841d;
            if (str == null) {
                if (str2 != null) {
                    return false;
                }
            } else if (!str.equals(str2)) {
                return false;
            }
            String str3 = this.f20842e;
            String str4 = c4199b.f20842e;
            if (str3 == null) {
                if (str4 != null) {
                    return false;
                }
            } else if (!str3.equals(str4)) {
                return false;
            }
            String str5 = this.f20839b;
            String str6 = c4199b.f20839b;
            if (str5 == null) {
                if (str6 != null) {
                    return false;
                }
            } else if (!str5.equals(str6)) {
                return false;
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = 1;
        try {
            String str = this.f20841d;
            int iHashCode2 = 0;
            int iHashCode3 = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            String str2 = this.f20842e;
            iHashCode = (str2 == null ? 0 : str2.hashCode()) + iHashCode3;
            int i10 = iHashCode * 31;
            String str3 = this.f20839b;
            if (str3 != null) {
                iHashCode2 = str3.hashCode();
            }
            return i10 + iHashCode2;
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return iHashCode;
        }
    }
}
