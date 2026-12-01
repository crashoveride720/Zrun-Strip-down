package com.baidu.p057b.p059b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.p057b.C3581h;
import com.baidu.p057b.p066e.C3575a;
import java.util.Comparator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.b.b.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3535a {

    /* JADX INFO: renamed from: a */
    public static Comparator f16293a = new C3536b();

    /* JADX INFO: renamed from: b */
    protected a f16294b;

    /* JADX INFO: renamed from: c */
    protected C3575a.a f16295c;

    /* JADX INFO: renamed from: d */
    private final String f16296d;

    /* JADX INFO: renamed from: e */
    private long f16297e;

    /* JADX INFO: renamed from: com.baidu.b.b.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Context f16298a;

        /* JADX INFO: renamed from: b */
        public C3575a f16299b;
    }

    /* JADX INFO: renamed from: com.baidu.b.b.a$c */
    public static class c {
    }

    /* JADX INFO: renamed from: com.baidu.b.b.a$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public boolean f16304a;
    }

    public AbstractC3535a(String str, long j10) {
        this.f16296d = str;
        this.f16297e = j10;
    }

    /* JADX INFO: renamed from: a */
    public abstract e mo15303a(String str, d dVar);

    /* JADX INFO: renamed from: a */
    public final void m15305a(a aVar) {
        this.f16294b = aVar;
        this.f16295c = aVar.f16299b.m15464b().m15466a("cs");
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo15306a(c cVar);

    /* JADX INFO: renamed from: b */
    public long m15307b() {
        return this.f16297e;
    }

    /* JADX INFO: renamed from: com.baidu.b.b.a$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public C3581h.a f16305a;

        /* JADX INFO: renamed from: b */
        public int f16306b;

        /* JADX INFO: renamed from: c */
        public Exception f16307c;

        public e(int i10, C3581h.a aVar, Exception exc) {
            this.f16306b = i10;
            this.f16305a = aVar;
            this.f16307c = exc;
        }

        /* JADX INFO: renamed from: a */
        public static e m15313a() {
            return new e(-1, null, null);
        }

        /* JADX INFO: renamed from: b */
        public boolean m15316b() {
            return this.f16306b == 0;
        }

        /* JADX INFO: renamed from: a */
        public static e m15314a(int i10) {
            return new e(i10, null, null);
        }

        /* JADX INFO: renamed from: a */
        public static e m15315a(C3581h.a aVar) {
            return new e(0, aVar, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m15304a() {
        return this.f16296d;
    }

    /* JADX INFO: renamed from: com.baidu.b.b.a$b */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        private C3575a.a f16300a;

        /* JADX INFO: renamed from: b */
        private String f16301b;

        /* JADX INFO: renamed from: c */
        private String f16302c;

        /* JADX INFO: renamed from: d */
        private boolean f16303d = true;

        public b(C3575a.a aVar, String str) {
            this.f16300a = aVar;
            this.f16301b = str;
            this.f16302c = "target-pkg-" + Base64.encodeToString(str.getBytes(), 3);
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo15308a(JSONObject jSONObject) throws JSONException;

        /* JADX INFO: renamed from: a */
        public boolean m15310a() throws Throwable {
            String strM15467a = this.f16300a.m15467a(this.f16302c, true);
            if (!TextUtils.isEmpty(strM15467a)) {
                try {
                    mo15308a(new JSONObject(strM15467a));
                    m15309a(false);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo15311b(JSONObject jSONObject) throws JSONException;

        /* JADX INFO: renamed from: b */
        public boolean m15312b() {
            if (this.f16303d) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    mo15311b(jSONObject);
                    this.f16300a.m15469a(this.f16302c, jSONObject.toString(), true);
                    m15309a(false);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        public void m15309a(boolean z10) {
            this.f16303d = z10;
        }
    }
}
