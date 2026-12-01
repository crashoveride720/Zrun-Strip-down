package com.baidu.p057b.p059b;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.baidu.p057b.C3581h;
import com.baidu.p057b.p066e.C3575a;
import com.baidu.p057b.p067f.C3578b;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.b.b.d */
/* JADX INFO: loaded from: classes.dex */
public class C3538d extends AbstractC3535a {

    /* JADX INFO: renamed from: d */
    C3575a.a f16310d;

    /* JADX INFO: renamed from: e */
    private a f16311e;

    public C3538d() {
        super("isc", 8000000L);
        this.f16311e = new a();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[PHI: r2
      0x0041: PHI (r2v1 com.baidu.b.b.d$b) = (r2v0 com.baidu.b.b.d$b), (r2v2 com.baidu.b.b.d$b), (r2v2 com.baidu.b.b.d$b) binds: [B:11:0x001a, B:13:0x002c, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    @Override // com.baidu.p057b.p059b.AbstractC3535a
    /* JADX INFO: renamed from: a */
    public AbstractC3535a.e mo15303a(String str, AbstractC3535a.d dVar) throws Throwable {
        PackageInfo packageInfo;
        a aVar;
        C3581h.a aVarM15322b;
        b bVar = null;
        try {
            packageInfo = this.f16294b.f16298a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return AbstractC3535a.e.m15314a(-2);
        }
        if (dVar.f16304a) {
            bVar = new b(str);
            bVar.m15310a();
            if (str.equals(bVar.m15328c()) && packageInfo.lastUpdateTime == bVar.m15331e()) {
                aVarM15322b = bVar.m15330d();
            } else {
                aVar = new a();
                if (!aVar.m15321a(packageInfo)) {
                    return AbstractC3535a.e.m15314a(-2);
                }
                if (dVar.f16304a && bVar != null) {
                    bVar.m15323a(aVar);
                    bVar.m15324a(System.currentTimeMillis());
                    bVar.m15329c(packageInfo.lastUpdateTime);
                    bVar.m15326a(str);
                    bVar.m15312b();
                }
                aVarM15322b = aVar.m15322b();
            }
        } else {
            aVar = new a();
            if (!aVar.m15321a(packageInfo)) {
                return AbstractC3535a.e.m15314a(-2);
            }
            if (dVar.f16304a) {
                bVar.m15323a(aVar);
                bVar.m15324a(System.currentTimeMillis());
                bVar.m15329c(packageInfo.lastUpdateTime);
                bVar.m15326a(str);
                bVar.m15312b();
            }
            aVarM15322b = aVar.m15322b();
        }
        return AbstractC3535a.e.m15315a(aVarM15322b);
    }

    /* JADX INFO: renamed from: com.baidu.b.b.d$b */
    public class b extends AbstractC3535a.b {

        /* JADX INFO: renamed from: b */
        private int f16320b;

        /* JADX INFO: renamed from: c */
        private String f16321c;

        /* JADX INFO: renamed from: d */
        private long f16322d;

        /* JADX INFO: renamed from: e */
        private long f16323e;

        /* JADX INFO: renamed from: f */
        private long f16324f;

        /* JADX INFO: renamed from: g */
        private C3581h.a f16325g;

        public b(String str) {
            super(C3538d.this.f16310d, str);
        }

        @Override // com.baidu.p057b.p059b.AbstractC3535a.b
        /* JADX INFO: renamed from: a */
        public void mo15308a(JSONObject jSONObject) throws JSONException {
            this.f16321c = jSONObject.getString("pkg");
            this.f16323e = jSONObject.getInt("tar_pkg_lst_pub_ts");
            this.f16322d = jSONObject.getLong("last_fe_ts");
            this.f16325g = C3581h.m15496a(jSONObject.getString("info"));
            this.f16324f = jSONObject.getLong("tar_pkg_lst_up_ts");
            this.f16320b = jSONObject.getInt("d_form_ver");
        }

        @Override // com.baidu.p057b.p059b.AbstractC3535a.b
        /* JADX INFO: renamed from: b */
        public void mo15311b(JSONObject jSONObject) throws JSONException {
            jSONObject.put("pkg", this.f16321c);
            jSONObject.put("last_fe_ts", this.f16322d);
            jSONObject.put("tar_pkg_lst_pub_ts", this.f16323e);
            jSONObject.put("info", this.f16325g.m15512a());
            jSONObject.put("tar_pkg_lst_up_ts", this.f16324f);
            jSONObject.put("d_form_ver", 1);
        }

        /* JADX INFO: renamed from: c */
        public boolean m15329c(long j10) {
            if (this.f16324f == j10) {
                return false;
            }
            this.f16324f = j10;
            m15309a(true);
            return true;
        }

        /* JADX INFO: renamed from: d */
        public C3581h.a m15330d() {
            return this.f16325g;
        }

        /* JADX INFO: renamed from: e */
        public long m15331e() {
            return this.f16324f;
        }

        /* JADX INFO: renamed from: c */
        public String m15328c() {
            return this.f16321c;
        }

        /* JADX INFO: renamed from: b */
        public boolean m15327b(long j10) {
            if (this.f16323e == j10) {
                return false;
            }
            this.f16323e = j10;
            m15309a(true);
            return true;
        }

        /* JADX INFO: renamed from: a */
        public void m15323a(a aVar) {
            m15325a(aVar.m15322b());
            m15327b(aVar.m15320a());
        }

        /* JADX INFO: renamed from: a */
        public boolean m15324a(long j10) {
            if (this.f16322d == j10) {
                return false;
            }
            this.f16322d = j10;
            m15309a(true);
            return true;
        }

        /* JADX INFO: renamed from: a */
        public boolean m15325a(C3581h.a aVar) {
            if (aVar.equals(this.f16325g)) {
                return false;
            }
            this.f16325g = aVar;
            m15309a(true);
            return true;
        }

        /* JADX INFO: renamed from: a */
        public boolean m15326a(String str) {
            if (str.equals(this.f16321c)) {
                return false;
            }
            this.f16321c = str;
            m15309a(true);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.b.b.d$a */
    public class a {

        /* JADX INFO: renamed from: c */
        private long f16314c;

        /* JADX INFO: renamed from: d */
        private C3581h.a f16315d;

        /* JADX INFO: renamed from: e */
        private boolean f16316e;

        /* JADX INFO: renamed from: g */
        private int f16318g;

        /* JADX INFO: renamed from: b */
        private C3578b f16313b = new C3578b();

        /* JADX INFO: renamed from: f */
        private boolean f16317f = true;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        private boolean m15319a(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.f16314c = jSONObject.getLong("pub_lst_ts");
                    this.f16315d = C3581h.m15496a(jSONObject.getString("pub_info"));
                    this.f16318g = jSONObject.getInt("d_form_ver");
                    this.f16316e = false;
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public C3581h.a m15322b() {
            return this.f16315d;
        }

        /* JADX INFO: renamed from: a */
        public boolean m15321a(PackageInfo packageInfo) throws Throwable {
            String strM15467a = C3538d.this.f16310d.m15465a(new File(packageInfo.applicationInfo.dataDir)).m15467a("pub.dat", true);
            this.f16317f = false;
            return m15319a(strM15467a);
        }

        /* JADX INFO: renamed from: a */
        public long m15320a() {
            return this.f16314c;
        }
    }

    @Override // com.baidu.p057b.p059b.AbstractC3535a
    /* JADX INFO: renamed from: a */
    public void mo15306a(AbstractC3535a.c cVar) {
        this.f16310d = this.f16295c.m15466a("isc");
    }
}
