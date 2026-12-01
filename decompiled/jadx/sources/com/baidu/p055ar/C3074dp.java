package com.baidu.p055ar;

import com.umeng.ccg.C11902a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.dp */
/* JADX INFO: loaded from: classes.dex */
public class C3074dp {

    /* JADX INFO: renamed from: com.baidu.ar.dp$a */
    public static class a {
        private String appId;

        /* JADX INFO: renamed from: pB */
        private String f14680pB;

        /* JADX INFO: renamed from: ad */
        public void m13512ad(String str) {
            this.f14680pB = str;
        }

        /* JADX INFO: renamed from: cY */
        public String m13513cY() {
            return this.f14680pB;
        }

        /* JADX INFO: renamed from: cZ */
        public JSONObject m13514cZ() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("appId", getAppId());
                jSONObject.put("appKey", m13513cY());
                return jSONObject;
            } catch (Exception e10) {
                e10.printStackTrace();
                return jSONObject;
            }
        }

        public String getAppId() {
            return this.appId;
        }

        public void setAppId(String str) {
            this.appId = str;
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.dp$b */
    public static class b {

        /* JADX INFO: renamed from: pC */
        private String f14681pC;

        /* JADX INFO: renamed from: pD */
        private String f14682pD;

        /* JADX INFO: renamed from: pE */
        private String f14683pE;

        /* JADX INFO: renamed from: pF */
        private String f14684pF;

        /* JADX INFO: renamed from: ae */
        public void m13515ae(String str) {
            this.f14681pC = str;
        }

        /* JADX INFO: renamed from: af */
        public void m13516af(String str) {
            this.f14682pD = str;
        }

        /* JADX INFO: renamed from: ag */
        public void m13517ag(String str) {
            this.f14683pE = str;
        }

        /* JADX INFO: renamed from: ah */
        public void m13518ah(String str) {
            this.f14684pF = str;
        }

        /* JADX INFO: renamed from: cZ */
        public JSONObject m13519cZ() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("requestId", m13520da());
                jSONObject.put(C11902a.f67838w, getAction());
                jSONObject.put("render", m13521db());
                jSONObject.put("body", getBody());
                return jSONObject;
            } catch (Exception e10) {
                e10.printStackTrace();
                return jSONObject;
            }
        }

        /* JADX INFO: renamed from: da */
        public String m13520da() {
            return this.f14681pC;
        }

        /* JADX INFO: renamed from: db */
        public String m13521db() {
            return this.f14683pE;
        }

        public String getAction() {
            return this.f14682pD;
        }

        public String getBody() {
            return this.f14684pF;
        }
    }
}
