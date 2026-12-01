package com.baidu.p055ar;

import com.jieli.component.audio.AudioConfig;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.dr */
/* JADX INFO: loaded from: classes.dex */
public class C3076dr {

    /* JADX INFO: renamed from: com.baidu.ar.dr$a */
    public static class a {

        /* JADX INFO: renamed from: pG */
        private String f14689pG;

        /* JADX INFO: renamed from: pH */
        private boolean f14690pH;
        private String type;

        /* JADX INFO: renamed from: f */
        public static a m13526f(JSONObject jSONObject) {
            a aVar = null;
            if (jSONObject != null) {
                try {
                    a aVar2 = new a();
                    try {
                        if (jSONObject.has("content")) {
                            aVar2.m13527aj(jSONObject.getString("content"));
                        }
                        if (jSONObject.has("completed")) {
                            aVar2.m13528v(jSONObject.getBoolean("completed"));
                        }
                        if (jSONObject.has("type")) {
                            aVar2.setType(jSONObject.getString("type"));
                        }
                        return aVar2;
                    } catch (Exception e10) {
                        e = e10;
                        aVar = aVar2;
                        e.printStackTrace();
                        return aVar;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
            return aVar;
        }

        /* JADX INFO: renamed from: aj */
        public void m13527aj(String str) {
            this.f14689pG = str;
        }

        public String getContent() {
            return this.f14689pG;
        }

        public String getType() {
            return this.type;
        }

        public boolean isCompleted() {
            return this.f14690pH;
        }

        public void setType(String str) {
            this.type = str;
        }

        /* JADX INFO: renamed from: v */
        public void m13528v(boolean z10) {
            this.f14690pH = z10;
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.dr$b */
    public static class b {

        /* JADX INFO: renamed from: id */
        private String f14691id;

        /* JADX INFO: renamed from: pI */
        private boolean f14692pI;

        /* JADX INFO: renamed from: pJ */
        private boolean f14693pJ;

        /* JADX INFO: renamed from: pK */
        private int f14694pK;

        /* JADX INFO: renamed from: pL */
        private c f14695pL;

        /* JADX INFO: renamed from: com.baidu.ar.dr$b$b, reason: collision with other inner class name */
        public static class C21504b {

            /* JADX INFO: renamed from: pO */
            private a f14698pO;

            /* JADX INFO: renamed from: i */
            public static C21504b m13540i(JSONObject jSONObject) {
                C21504b c21504b = null;
                if (jSONObject != null) {
                    try {
                        C21504b c21504b2 = new C21504b();
                        try {
                            if (!jSONObject.has("agent")) {
                                return c21504b2;
                            }
                            c21504b2.m13541a(a.m13535h(jSONObject.getJSONObject("agent")));
                            return c21504b2;
                        } catch (Exception e10) {
                            e = e10;
                            c21504b = c21504b2;
                            e.printStackTrace();
                            return c21504b;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
                return c21504b;
            }

            /* JADX INFO: renamed from: a */
            public void m13541a(a aVar) {
                this.f14698pO = aVar;
            }

            /* JADX INFO: renamed from: dg */
            public a m13542dg() {
                return this.f14698pO;
            }
        }

        /* JADX INFO: renamed from: com.baidu.ar.dr$b$c */
        public static class c {

            /* JADX INFO: renamed from: pP */
            private C21504b f14699pP;

            /* JADX INFO: renamed from: j */
            public static c m13543j(JSONObject jSONObject) {
                c cVar = null;
                if (jSONObject != null) {
                    try {
                        c cVar2 = new c();
                        try {
                            if (!jSONObject.has("animation")) {
                                return cVar2;
                            }
                            cVar2.m13544a(C21504b.m13540i(jSONObject.getJSONObject("animation")));
                            return cVar2;
                        } catch (Exception e10) {
                            e = e10;
                            cVar = cVar2;
                            e.printStackTrace();
                            return cVar;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
                return cVar;
            }

            /* JADX INFO: renamed from: a */
            public void m13544a(C21504b c21504b) {
                this.f14699pP = c21504b;
            }

            /* JADX INFO: renamed from: dh */
            public C21504b m13545dh() {
                return this.f14699pP;
            }
        }

        /* JADX INFO: renamed from: g */
        public static b m13529g(JSONObject jSONObject) {
            b bVar = null;
            if (jSONObject != null) {
                try {
                    b bVar2 = new b();
                    try {
                        if (jSONObject.has("id")) {
                            bVar2.setId(jSONObject.getString("id"));
                        }
                        if (jSONObject.has("initial")) {
                            bVar2.m13533w(jSONObject.getBoolean("initial"));
                        }
                        if (jSONObject.has("last")) {
                            bVar2.m13534x(jSONObject.getBoolean("last"));
                        }
                        if (jSONObject.has("frame_size")) {
                            bVar2.setFrameSize(jSONObject.getInt("frame_size"));
                        }
                        if (jSONObject.has("frame")) {
                            bVar2.m13530a(c.m13543j(jSONObject.getJSONObject("frame")));
                        }
                        return bVar2;
                    } catch (Exception e10) {
                        e = e10;
                        bVar = bVar2;
                        e.printStackTrace();
                        return bVar;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
            return bVar;
        }

        /* JADX INFO: renamed from: a */
        public void m13530a(c cVar) {
            this.f14695pL = cVar;
        }

        /* JADX INFO: renamed from: dc */
        public boolean m13531dc() {
            return this.f14692pI;
        }

        /* JADX INFO: renamed from: dd */
        public c m13532dd() {
            return this.f14695pL;
        }

        public int getFrameSize() {
            return this.f14694pK;
        }

        public boolean isLast() {
            return this.f14693pJ;
        }

        public void setFrameSize(int i10) {
            this.f14694pK = i10;
        }

        public void setId(String str) {
            this.f14691id = str;
        }

        /* JADX INFO: renamed from: w */
        public void m13533w(boolean z10) {
            this.f14692pI = z10;
        }

        /* JADX INFO: renamed from: x */
        public void m13534x(boolean z10) {
            this.f14693pJ = z10;
        }

        /* JADX INFO: renamed from: com.baidu.ar.dr$b$a */
        public static class a {

            /* JADX INFO: renamed from: pM */
            private String f14696pM;

            /* JADX INFO: renamed from: pN */
            private HashMap<String, Double> f14697pN;

            /* JADX INFO: renamed from: h */
            public static a m13535h(JSONObject jSONObject) {
                a aVar = null;
                if (jSONObject != null) {
                    try {
                        a aVar2 = new a();
                        try {
                            if (jSONObject.has(AudioConfig.DIR_AUDIO)) {
                                aVar2.m13536ak(jSONObject.getString(AudioConfig.DIR_AUDIO));
                            }
                            if (jSONObject.has("values")) {
                                HashMap<String, Double> map = new HashMap<>();
                                JSONObject jSONObject2 = jSONObject.getJSONObject("values");
                                Iterator<String> itKeys = jSONObject2.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map.put(next, Double.valueOf(jSONObject2.getDouble(next)));
                                }
                                aVar2.m13539h(map);
                            }
                            return aVar2;
                        } catch (Exception e10) {
                            e = e10;
                            aVar = aVar2;
                            e.printStackTrace();
                            return aVar;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
                return aVar;
            }

            /* JADX INFO: renamed from: ak */
            public void m13536ak(String str) {
                this.f14696pM = str;
            }

            /* JADX INFO: renamed from: de */
            public String m13537de() {
                return this.f14696pM;
            }

            /* JADX INFO: renamed from: df */
            public HashMap<String, Double> m13538df() {
                return this.f14697pN;
            }

            /* JADX INFO: renamed from: h */
            public void m13539h(HashMap<String, Double> map) {
                this.f14697pN = map;
            }
        }
    }
}
