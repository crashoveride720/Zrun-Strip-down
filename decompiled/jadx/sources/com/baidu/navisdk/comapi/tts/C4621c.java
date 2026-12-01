package com.baidu.navisdk.comapi.tts;

import android.text.TextUtils;
import kotlin.jvm.internal.C15509j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4621c {

    /* JADX INFO: renamed from: a */
    private int f22069a;

    /* JADX INFO: renamed from: b */
    private String f22070b;

    /* JADX INFO: renamed from: c */
    private String f22071c;

    /* JADX INFO: renamed from: d */
    private String f22072d;

    /* JADX INFO: renamed from: e */
    private boolean f22073e;

    /* JADX INFO: renamed from: f */
    private String f22074f;

    /* JADX INFO: renamed from: g */
    private int f22075g;

    /* JADX INFO: renamed from: h */
    private boolean f22076h;

    private C4621c() {
        this.f22076h = true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m20709a() {
        return this.f22073e;
    }

    /* JADX INFO: renamed from: b */
    public final int m20710b() {
        return this.f22069a;
    }

    /* JADX INFO: renamed from: c */
    public final String m20714c() {
        return this.f22071c;
    }

    /* JADX INFO: renamed from: d */
    public final String m20717d() {
        return this.f22070b;
    }

    /* JADX INFO: renamed from: e */
    public final String m20719e() {
        return this.f22072d;
    }

    public String toString() {
        return "TTSModel{speechId='" + this.f22072d + "', speech='" + this.f22070b + "', model=" + this.f22069a + ", pstrTag='" + this.f22071c + "', bPreempt=" + this.f22073e + ", scene='" + this.f22074f + "', insertType=" + this.f22075g + ", isEnableInsert=" + this.f22076h + '}';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f22077a;

        /* JADX INFO: renamed from: b */
        private int f22078b;

        /* JADX INFO: renamed from: c */
        private String f22079c;

        /* JADX INFO: renamed from: d */
        private String f22080d;

        /* JADX INFO: renamed from: e */
        private boolean f22081e;

        /* JADX INFO: renamed from: f */
        private String f22082f;

        /* JADX INFO: renamed from: g */
        private boolean f22083g;

        /* JADX INFO: renamed from: h */
        private int f22084h;

        /* JADX INFO: renamed from: i */
        private boolean f22085i;

        /* JADX INFO: renamed from: j */
        private String f22086j;

        public a(String str) {
            str.getClass();
            this.f22077a = str;
            this.f22083g = true;
            this.f22085i = true;
        }

        /* JADX INFO: renamed from: a */
        public final C4621c m20728a() {
            C4621c c4621c = new C4621c(null);
            c4621c.m20711b(this.f22078b);
            c4621c.m20718d(this.f22077a);
            c4621c.m20712b(this.f22079c);
            c4621c.m20720e(this.f22080d);
            c4621c.m20708a(this.f22081e);
            c4621c.m20715c(this.f22082f);
            c4621c.m20716c(this.f22083g);
            c4621c.m20706a(this.f22084h);
            c4621c.m20713b(this.f22085i);
            c4621c.m20707a(this.f22086j);
            m20722a(c4621c);
            return c4621c;
        }

        /* JADX INFO: renamed from: b */
        public final a m20729b(String str) {
            str.getClass();
            return m20721a(this, str, null, false, 6, null);
        }

        /* JADX INFO: renamed from: c */
        public final a m20731c(String str) {
            this.f22079c = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m20733d(String str) {
            this.f22082f = str;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final a m20734e(String str) {
            this.f22080d = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m20732c(boolean z10) {
            this.f22083g = z10;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m20730b(boolean z10) {
            this.f22085i = z10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m20727a(boolean z10) {
            this.f22081e = z10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m20723a(int i10) {
            this.f22084h = i10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m20724a(String str) {
            this.f22086j = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ a m20721a(a aVar, String str, String str2, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            return aVar.m20726a(str, str2, z10);
        }

        /* JADX INFO: renamed from: a */
        public final a m20726a(String str, String str2, boolean z10) throws JSONException {
            str.getClass();
            str2.getClass();
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("nActionMode", str);
            }
            jSONObject.put("JavirsDisplayText", str2);
            jSONObject.put("bIsJavirsCanInterrupt", z10);
            this.f22086j = jSONObject.toString();
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m20725a(String str, String str2) {
            str.getClass();
            str2.getClass();
            return m20721a(this, str, str2, false, 4, null);
        }

        /* JADX INFO: renamed from: a */
        private final void m20722a(C4621c c4621c) {
            try {
                String str = this.f22086j;
                JSONObject jSONObject = str != null ? new JSONObject(str) : null;
                if (jSONObject == null || !jSONObject.has("bIsJavirsCanInterrupt")) {
                    return;
                }
                int i10 = jSONObject.optBoolean("bIsJavirsCanInterrupt", false) ? 2 : 0;
                this.f22084h = i10;
                c4621c.m20706a(i10);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m20707a(String str) {
    }

    /* JADX INFO: renamed from: b */
    public final void m20711b(int i10) {
        this.f22069a = i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m20716c(boolean z10) {
    }

    /* JADX INFO: renamed from: d */
    public final void m20718d(String str) {
        this.f22070b = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m20720e(String str) {
        this.f22072d = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m20708a(boolean z10) {
        this.f22073e = z10;
    }

    /* JADX INFO: renamed from: b */
    public final void m20712b(String str) {
        this.f22071c = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m20715c(String str) {
        this.f22074f = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m20706a(int i10) {
        this.f22075g = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m20713b(boolean z10) {
        this.f22076h = z10;
    }

    public /* synthetic */ C4621c(C15509j c15509j) {
        this();
    }
}
