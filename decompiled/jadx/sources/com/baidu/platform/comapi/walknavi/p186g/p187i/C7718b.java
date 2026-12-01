package com.baidu.platform.comapi.walknavi.p186g.p187i;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p188e.C7721a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p188e.C7722b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p190g.C7724a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.C7726b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.AsyncTaskC7735b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.C7738e;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.InterfaceC7734a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.InterfaceC7736c;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.InterfaceC7739f;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7740a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7743d;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7745f;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7746g;
import java.io.File;
import java.lang.ref.SoftReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7718b {

    /* JADX INFO: renamed from: a */
    public static boolean f37437a = true;

    /* JADX INFO: renamed from: b */
    private Context f37438b;

    /* JADX INFO: renamed from: c */
    private InterfaceC7717a f37439c;

    /* JADX INFO: renamed from: d */
    private AsyncTaskC7735b f37440d;

    /* JADX INFO: renamed from: f */
    private c f37442f;

    /* JADX INFO: renamed from: g */
    private b f37443g;

    /* JADX INFO: renamed from: i */
    private C7722b f37445i;

    /* JADX INFO: renamed from: l */
    private C7726b f37448l;

    /* JADX INFO: renamed from: m */
    private C7720d f37449m;

    /* JADX INFO: renamed from: e */
    private InterfaceC7736c f37441e = null;

    /* JADX INFO: renamed from: h */
    private C7721a f37444h = new C7721a();

    /* JADX INFO: renamed from: j */
    private d f37446j = d.INITIAL_STATE;

    /* JADX INFO: renamed from: k */
    private boolean f37447k = false;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.b$a */
    public class a implements C7726b.b {
        public a() {
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.C7726b.b
        /* JADX INFO: renamed from: a */
        public void mo41298a(boolean z10, boolean z11) {
            C7718b.this.f37447k = z11;
            C7740a.m41416a("download so finished");
            C7718b c7718b = C7718b.this;
            if (z10) {
                c7718b.m41285d();
            } else {
                c7718b.f37443g.mo41302a("download so failed");
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p191h.C7726b.b
        public void onDownloadProgress(int i10) {
            C7740a.m41416a("so progress: " + i10);
            C7718b.this.f37443g.mo41301a(i10 / 2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.b$d */
    public enum d {
        INITIAL_STATE,
        QUERYING,
        DOWNLOADING,
        DOWNLOAD_FINISHED
    }

    public C7718b(Context context) {
        this.f37438b = context;
        this.f37448l = new C7726b(context);
        this.f37449m = new C7720d(this.f37438b);
        C7745f.m41428b(this.f37438b.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m41279a(JSONObject jSONObject) {
        InterfaceC7717a interfaceC7717a;
        if (jSONObject != null) {
            C7740a.m41416a("AR query response: " + jSONObject.toString());
        } else {
            C7740a.m41416a("AR query response is null");
        }
        C7722b c7722bM41346a = C7724a.m41346a(jSONObject);
        this.f37445i = c7722bM41346a;
        if (c7722bM41346a == null && (interfaceC7717a = this.f37439c) != null) {
            interfaceC7717a.mo41265a(-1, "ar resource is null");
        }
        if (this.f37445i.m41330b() == 0) {
            if (!this.f37445i.m41345h() && this.f37445i.m41343g()) {
                this.f37441e = null;
                m41289f();
                return;
            }
            this.f37446j = d.INITIAL_STATE;
            InterfaceC7717a interfaceC7717a2 = this.f37439c;
            if (interfaceC7717a2 != null) {
                interfaceC7717a2.mo41265a(2, "not support AR");
            }
            this.f37441e = null;
            return;
        }
        this.f37446j = d.INITIAL_STATE;
        int iM41330b = this.f37445i.m41330b();
        if (iM41330b != 1051) {
            InterfaceC7717a interfaceC7717a3 = this.f37439c;
            if (iM41330b != 1052) {
                if (interfaceC7717a3 != null) {
                    interfaceC7717a3.mo41265a(-1, this.f37445i.m41334c());
                }
                C7740a.m41416a("error code = " + this.f37445i.m41330b() + ", error msg = " + this.f37445i.m41334c());
            } else if (interfaceC7717a3 != null) {
                interfaceC7717a3.mo41265a(4, this.f37445i.m41334c());
            }
        } else {
            InterfaceC7717a interfaceC7717a4 = this.f37439c;
            if (interfaceC7717a4 != null) {
                interfaceC7717a4.mo41265a(3, this.f37445i.m41334c());
            }
        }
        this.f37441e = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m41285d() {
        this.f37440d = C7738e.m41411a(this.f37445i.m41336d(), this.f37445i.m41340f(), this.f37445i.m41338e(), C7743d.f37520d, this.f37443g);
    }

    /* JADX INFO: renamed from: e */
    private void m41287e() {
        C7740a.m41416a("download start");
        C7722b c7722b = this.f37445i;
        if (c7722b == null) {
            C7740a.m41416a("ERROR!! bundle data is null");
        } else if (TextUtils.isEmpty(c7722b.m41325a())) {
            this.f37443g.mo41302a("so url is null");
        } else {
            this.f37448l.m41367a(new a());
            this.f37448l.m41370e(c7722b.m41325a());
        }
    }

    /* JADX INFO: renamed from: f */
    private void m41289f() {
        C7722b c7722b = this.f37445i;
        if (c7722b == null) {
            C7740a.m41416a("ERROR!! mARResource is null");
        } else {
            if (TextUtils.isEmpty(c7722b.m41338e())) {
                return;
            }
            this.f37446j = d.DOWNLOADING;
            this.f37443g = new b(this);
            m41287e();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m41291h() {
        InterfaceC7717a interfaceC7717a;
        d dVar = this.f37446j;
        if (dVar == d.INITIAL_STATE || dVar == d.DOWNLOAD_FINISHED) {
            m41278a(this.f37444h);
            return;
        }
        if (dVar == d.QUERYING) {
            InterfaceC7717a interfaceC7717a2 = this.f37439c;
            if (interfaceC7717a2 != null) {
                interfaceC7717a2.mo41265a(7, "query in progress");
                return;
            }
            return;
        }
        if (dVar != d.DOWNLOADING || (interfaceC7717a = this.f37439c) == null) {
            return;
        }
        interfaceC7717a.mo41265a(8, "download in progress");
    }

    /* JADX INFO: renamed from: b */
    public void m41295b(String str, InterfaceC7717a interfaceC7717a) {
        m41296c();
        f37437a = true;
        this.f37444h.m41321a(str);
        this.f37444h.m41320a(4);
        this.f37439c = interfaceC7717a;
        if (C7746g.m41430a(this.f37438b) != null) {
            m41291h();
            return;
        }
        InterfaceC7717a interfaceC7717a2 = this.f37439c;
        if (interfaceC7717a2 != null) {
            interfaceC7717a2.mo41265a(1, "no network");
        }
    }

    /* JADX INFO: renamed from: c */
    public void m41296c() {
        m41281b();
        m41276a();
    }

    /* JADX INFO: renamed from: g */
    public boolean m41297g() {
        return this.f37448l.m41368c();
    }

    /* JADX INFO: renamed from: b */
    private void m41281b() {
        InterfaceC7736c interfaceC7736c = this.f37441e;
        if (interfaceC7736c != null) {
            interfaceC7736c.mo41408a();
            this.f37441e = null;
        }
        c cVar = this.f37442f;
        if (cVar != null) {
            cVar.m41305a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.b$c */
    public static class c implements InterfaceC7739f<JSONObject> {

        /* JADX INFO: renamed from: a */
        private SoftReference<C7718b> f37452a;

        public c(C7718b c7718b) {
            this.f37452a = new SoftReference<>(c7718b);
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.InterfaceC7739f
        /* JADX INFO: renamed from: a */
        public void mo41302a(String str) {
            C7740a.m41416a("http error msg = " + str);
            try {
                if (this.f37452a.get() != null) {
                    this.f37452a.get().f37446j = d.INITIAL_STATE;
                    if (this.f37452a.get().f37439c != null) {
                        this.f37452a.get().f37439c.mo41265a(5, str);
                    }
                    this.f37452a.get().f37441e = null;
                }
            } catch (Exception e10) {
                C7740a.m41416a("query onErrorResponse exception: " + e10.getMessage());
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.InterfaceC7739f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResponse(JSONObject jSONObject) {
            try {
                if (this.f37452a.get() != null) {
                    this.f37452a.get().m41279a(jSONObject);
                }
            } catch (Exception e10) {
                C7740a.m41416a("query onResponse exception: " + e10.getMessage());
            }
        }

        /* JADX INFO: renamed from: a */
        public void m41305a() {
            try {
                if (this.f37452a.get() != null) {
                    this.f37452a.get().f37446j = d.INITIAL_STATE;
                }
                this.f37452a.clear();
            } catch (Exception e10) {
                C7740a.m41416a("query destroy exception: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.b$b */
    public static class b implements InterfaceC7734a<String> {

        /* JADX INFO: renamed from: a */
        private SoftReference<C7718b> f37451a;

        public b(C7718b c7718b) {
            this.f37451a = new SoftReference<>(c7718b);
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.InterfaceC7734a
        /* JADX INFO: renamed from: a */
        public void mo41303a(boolean z10, float f10) {
            try {
                if (this.f37451a.get() != null) {
                    this.f37451a.get().f37446j = d.DOWNLOAD_FINISHED;
                    if (this.f37451a.get().f37439c != null) {
                        C7740a.m41416a("isUpdate=" + z10 + ", size=" + f10);
                        if (this.f37451a.get().f37448l != null && this.f37451a.get().f37445i != null && this.f37451a.get().f37448l.m41369d(this.f37451a.get().f37445i.m41325a())) {
                            z10 = true;
                        }
                        this.f37451a.get().f37439c.mo41266a(z10, f10);
                    }
                }
            } catch (Exception e10) {
                C7740a.m41416a("download onUpdate exception: " + e10.getMessage());
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.InterfaceC7739f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onResponse(String str) {
            try {
                C7740a.m41416a("download res finished");
                if (this.f37451a.get() != null) {
                    this.f37451a.get().f37446j = d.DOWNLOAD_FINISHED;
                    if (this.f37451a.get().f37439c != null) {
                        this.f37451a.get().f37439c.mo41265a(0, str);
                        if (this.f37451a.get().f37445i != null) {
                            this.f37451a.get().f37449m.m41318a(this.f37451a.get().f37445i.m41336d(), str);
                        }
                    }
                }
            } catch (Exception e10) {
                C7740a.m41416a("download onResponse exception: " + e10.getMessage());
            }
        }

        /* JADX INFO: renamed from: b */
        private int m41299b(int i10) {
            return (this.f37451a.get() == null || !this.f37451a.get().f37447k) ? i10 : (i10 / 2) + 50;
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.InterfaceC7734a
        /* JADX INFO: renamed from: a */
        public void mo41301a(int i10) {
            try {
                if (this.f37451a.get() == null || this.f37451a.get().f37439c == null) {
                    return;
                }
                this.f37451a.get().f37439c.mo41264a(m41299b(i10));
            } catch (Exception e10) {
                C7740a.m41416a("download onProgress exception: " + e10.getMessage());
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.InterfaceC7739f
        /* JADX INFO: renamed from: a */
        public void mo41302a(String str) {
            try {
                if (this.f37451a.get() != null) {
                    this.f37451a.get().f37446j = d.DOWNLOAD_FINISHED;
                    if (this.f37451a.get().f37439c != null) {
                        this.f37451a.get().f37439c.mo41265a(6, str);
                    }
                }
            } catch (Exception e10) {
                C7740a.m41416a("download onErrorResponse exception: " + e10.getMessage());
            }
        }

        /* JADX INFO: renamed from: a */
        public void m41300a() {
            try {
                if (this.f37451a.get() != null) {
                    this.f37451a.get().f37446j = d.INITIAL_STATE;
                }
                this.f37451a.clear();
            } catch (Exception e10) {
                C7740a.m41416a("download destroy exception: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41293a(String str, InterfaceC7717a interfaceC7717a) {
        m41296c();
        f37437a = false;
        this.f37444h.m41321a(str);
        this.f37444h.m41320a(4);
        this.f37439c = interfaceC7717a;
        if (C7746g.m41430a(this.f37438b) != null) {
            m41291h();
            return;
        }
        InterfaceC7717a interfaceC7717a2 = this.f37439c;
        if (interfaceC7717a2 != null) {
            interfaceC7717a2.mo41265a(1, "no network");
        }
    }

    /* JADX INFO: renamed from: a */
    public String m41292a(String str) {
        if (this.f37448l.m41368c()) {
            return this.f37449m.m41317a(str);
        }
        C7740a.m41416a("so not loaded");
        return "";
    }

    /* JADX INFO: renamed from: a */
    public boolean m41294a(String str, boolean z10) {
        File[] fileArrListFiles;
        if (z10) {
            File file = new File(C7745f.m41423a(str, 4));
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                String strM41292a = m41292a(str);
                for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
                    File file2 = fileArrListFiles[i10];
                    if (file2 != null && !file2.getAbsolutePath().contains(strM41292a)) {
                        C7745f.m41425a(new File(fileArrListFiles[i10].getAbsolutePath()));
                    }
                }
            }
            return true;
        }
        return C7745f.m41425a(new File(C7745f.m41423a(str, 4)));
    }

    /* JADX INFO: renamed from: a */
    private void m41278a(C7721a c7721a) {
        this.f37446j = d.QUERYING;
        c cVar = new c(this);
        this.f37442f = cVar;
        InterfaceC7736c interfaceC7736cM41412a = C7738e.m41412a(this.f37438b, c7721a, cVar);
        this.f37441e = interfaceC7736cM41412a;
        if (interfaceC7736cM41412a == null) {
            C7740a.m41416a("Http Request Occur Error! Please Check");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41276a() {
        AsyncTaskC7735b asyncTaskC7735b = this.f37440d;
        if (asyncTaskC7735b != null) {
            asyncTaskC7735b.cancel(true);
            this.f37440d = null;
        }
        b bVar = this.f37443g;
        if (bVar != null) {
            bVar.m41300a();
        }
        C7726b c7726b = this.f37448l;
        if (c7726b != null) {
            c7726b.m41366a();
        }
    }
}
