package com.baidu.navisdk.framework.interfaces.asr;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.asr.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4675a {

    /* JADX INFO: renamed from: a */
    public boolean f22322a;

    /* JADX INFO: renamed from: b */
    public String f22323b;

    /* JADX INFO: renamed from: c */
    public String f22324c;

    /* JADX INFO: renamed from: d */
    public String f22325d;

    /* JADX INFO: renamed from: e */
    public String f22326e;

    /* JADX INFO: renamed from: f */
    public boolean f22327f;

    /* JADX INFO: renamed from: g */
    public boolean f22328g;

    /* JADX INFO: renamed from: h */
    public boolean f22329h;

    /* JADX INFO: renamed from: i */
    public String f22330i;

    /* JADX INFO: renamed from: j */
    public boolean f22331j;

    /* JADX INFO: renamed from: k */
    public boolean f22332k;

    /* JADX INFO: renamed from: l */
    public String f22333l;

    /* JADX INFO: renamed from: m */
    public boolean f22334m = true;

    /* JADX INFO: renamed from: n */
    public boolean f22335n = true;

    public String toString() {
        return "VoiceIntentResponse{success=" + this.f22322a + ", errorMsg='" + this.f22323b + "', displayString='" + this.f22324c + "', ttsString='" + this.f22325d + "', uploadInfo='" + this.f22326e + "', needVoiceInput=" + this.f22327f + ", needSecond=" + this.f22328g + ", isSceneAid=" + this.f22329h + ", speechId=" + this.f22330i + ", serverResponse=" + this.f22331j + ", needBroadcast=" + this.f22334m + ", needDisplay=" + this.f22335n + '}';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.asr.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private C4675a f22336a = new C4675a();

        /* JADX INFO: renamed from: a */
        public static String m21136a(String str, String str2) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (str != null) {
                    jSONObject = new JSONObject(str);
                }
                jSONObject.put("nActionMode", str2);
                return jSONObject.toString();
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public a m21140b(String str) {
            this.f22336a.f22325d = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m21143c(boolean z10) {
            this.f22336a.f22327f = z10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m21144d(boolean z10) {
            this.f22336a.f22331j = z10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m21145e(boolean z10) {
            this.f22336a.f22322a = z10;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m21141b(boolean z10) {
            this.f22336a.f22328g = z10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m21142c(String str) {
            this.f22336a.f22326e = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m21137a(String str) {
            C4675a c4675a = this.f22336a;
            c4675a.f22333l = m21136a(c4675a.f22333l, str);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m21138a(boolean z10) {
            this.f22336a.f22329h = z10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C4675a m21139a() {
            return this.f22336a;
        }
    }
}
