package com.baidu.platform.comapi.walknavi.p186g;

import android.text.TextUtils;
import com.baidu.p055ar.npc.BaiduArView;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.C7718b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.C7719c;
import com.baidu.platform.comapi.walknavi.p186g.p187i.InterfaceC7717a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p189f.InterfaceC7723a;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7866a;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7714f implements InterfaceC7723a {

    /* JADX INFO: renamed from: a */
    public static boolean f37412a = true;

    /* JADX INFO: renamed from: c */
    private InterfaceC7710b f37414c;

    /* JADX INFO: renamed from: d */
    private C7719c f37415d;

    /* JADX INFO: renamed from: f */
    private boolean f37417f;

    /* JADX INFO: renamed from: l */
    private boolean f37423l;

    /* JADX INFO: renamed from: o */
    private c f37426o;

    /* JADX INFO: renamed from: g */
    private boolean f37418g = false;

    /* JADX INFO: renamed from: h */
    private String f37419h = null;

    /* JADX INFO: renamed from: i */
    private boolean f37420i = false;

    /* JADX INFO: renamed from: j */
    private boolean f37421j = true;

    /* JADX INFO: renamed from: k */
    public String f37422k = "";

    /* JADX INFO: renamed from: m */
    private boolean f37424m = true;

    /* JADX INFO: renamed from: n */
    private boolean f37425n = false;

    /* JADX INFO: renamed from: b */
    public d f37413b = new d();

    /* JADX INFO: renamed from: e */
    private C7718b f37416e = new C7718b(C7866a.m42391a());

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.f$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo41267a(d dVar);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.f$d */
    public class d {

        /* JADX INFO: renamed from: a */
        public String f37431a;

        /* JADX INFO: renamed from: b */
        public String f37432b;

        /* JADX INFO: renamed from: c */
        public int f37433c;

        public d() {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41245a(String str) {
        if (TextUtils.isEmpty(this.f37419h)) {
            return TextUtils.equals(str, "enter");
        }
        return TextUtils.equals(str, "withoutGPS") || TextUtils.equals(str, "turnRight") || TextUtils.equals(str, "turnLeft") || TextUtils.equals(str, "helpless") || TextUtils.equals(str, "turnAndCry");
    }

    /* JADX INFO: renamed from: b */
    public String m41248b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM41292a = this.f37416e.m41292a(str);
        m41235a(jCurrentTimeMillis, "queryLocalResource");
        return strM41292a;
    }

    /* JADX INFO: renamed from: c */
    public void m41252c(String str) {
        C7699b.m41013m().m41121w().m42362b("walknavi_current_npc_token", str);
        this.f37422k = str;
        d dVar = this.f37413b;
        dVar.f37431a = str;
        c cVar = this.f37426o;
        if (cVar != null) {
            cVar.mo41267a(dVar);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m41254d() {
        return this.f37421j;
    }

    /* JADX INFO: renamed from: e */
    public boolean m41255e() {
        if (this.f37415d != null) {
            this.f37417f = true;
        } else {
            this.f37417f = false;
        }
        return this.f37417f;
    }

    /* JADX INFO: renamed from: f */
    public boolean m41256f() {
        return this.f37423l;
    }

    /* JADX INFO: renamed from: g */
    public boolean m41257g() {
        return this.f37416e.m41297g();
    }

    /* JADX INFO: renamed from: h */
    public void m41258h() {
        if (this.f37415d != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f37415d.m41307a();
            this.f37419h = null;
            this.f37417f = false;
            this.f37415d = null;
            this.f37414c = null;
            this.f37418g = false;
            this.f37423l = false;
            m41235a(jCurrentTimeMillis, "onDestroy");
        }
    }

    /* JADX INFO: renamed from: i */
    public void m41259i() {
        if (this.f37415d != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f37415d.m41312c();
            m41235a(jCurrentTimeMillis, "onPause");
        }
    }

    /* JADX INFO: renamed from: j */
    public void m41260j() {
        if (this.f37415d != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f37415d.m41314e();
            m41235a(jCurrentTimeMillis, "onResume");
        }
    }

    /* JADX INFO: renamed from: k */
    public void m41261k() {
        if (this.f37415d != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f37415d.m41313d();
            m41235a(jCurrentTimeMillis, "pauseByUser");
        }
    }

    /* JADX INFO: renamed from: l */
    public void m41262l() {
        if (this.f37415d != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f37415d.m41315f();
            m41235a(jCurrentTimeMillis, "resumeByUser");
        }
    }

    /* JADX INFO: renamed from: m */
    public void m41263m() {
        this.f37415d.m41308a(45.0f);
    }

    /* JADX INFO: renamed from: b */
    public BaiduArView m41247b() {
        C7719c c7719c = this.f37415d;
        if (c7719c != null) {
            return c7719c.m41311b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m41249b(String str, InterfaceC7711c interfaceC7711c) {
        this.f37416e.m41293a(str, new b(interfaceC7711c));
    }

    /* JADX INFO: renamed from: b */
    public void m41250b(boolean z10) {
        this.f37418g = z10;
    }

    /* JADX INFO: renamed from: c */
    public String m41251c() {
        return this.f37422k;
    }

    /* JADX INFO: renamed from: c */
    public void m41253c(boolean z10) {
        this.f37421j = z10;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.f$b */
    public class b implements InterfaceC7717a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC7711c f37429a;

        public b(InterfaceC7711c interfaceC7711c) {
            this.f37429a = interfaceC7711c;
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.InterfaceC7717a
        /* JADX INFO: renamed from: a */
        public void mo41266a(boolean z10, float f10) {
            C7799a.m42017b("aaaaa MainActivity isUpdate=" + z10 + ", size=" + f10);
            this.f37429a.mo41127a(z10, f10);
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.InterfaceC7717a
        /* JADX INFO: renamed from: a */
        public void mo41264a(int i10) {
            InterfaceC7711c interfaceC7711c = this.f37429a;
            if (interfaceC7711c != null) {
                interfaceC7711c.mo41125a(i10);
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.InterfaceC7717a
        /* JADX INFO: renamed from: a */
        public void mo41265a(int i10, String str) {
            InterfaceC7711c interfaceC7711c = this.f37429a;
            if (interfaceC7711c != null) {
                interfaceC7711c.mo41126a(i10, str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41244a(boolean z10) {
        this.f37423l = z10;
    }

    @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.p189f.InterfaceC7723a
    /* JADX INFO: renamed from: a */
    public void mo41239a(int i10, HashMap<String, Object> map) {
        InterfaceC7710b interfaceC7710b = this.f37414c;
        if (interfaceC7710b == null) {
            return;
        }
        interfaceC7710b.mo41192a(i10, map);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.f$a */
    public class a implements InterfaceC7717a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC7711c f37427a;

        public a(InterfaceC7711c interfaceC7711c) {
            this.f37427a = interfaceC7711c;
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.InterfaceC7717a
        /* JADX INFO: renamed from: a */
        public void mo41264a(int i10) {
            C7799a.m42019c("NpcSDKManagerImp", "download onProgress = " + i10);
            if (i10 == 100) {
                C7714f.this.f37425n = false;
                d dVar = C7714f.this.f37413b;
                dVar.f37433c = 0;
                dVar.f37432b = "";
            }
            if (C7714f.this.f37426o != null) {
                C7714f c7714f = C7714f.this;
                c7714f.f37413b.f37433c = i10;
                c7714f.f37426o.mo41267a(C7714f.this.f37413b);
            }
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.InterfaceC7717a
        /* JADX INFO: renamed from: a */
        public void mo41266a(boolean z10, float f10) {
        }

        @Override // com.baidu.platform.comapi.walknavi.p186g.p187i.InterfaceC7717a
        /* JADX INFO: renamed from: a */
        public void mo41265a(int i10, String str) {
            C7799a.m42019c("NpcSDKManagerImp", "download onResponse = " + this.f37427a);
            C7714f.this.f37425n = false;
            d dVar = C7714f.this.f37413b;
            dVar.f37433c = 0;
            dVar.f37432b = "";
            InterfaceC7711c interfaceC7711c = this.f37427a;
            if (interfaceC7711c != null) {
                interfaceC7711c.mo41126a(i10, str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41235a(long j10, String str) {
        if (f37412a) {
            C7799a.m42019c("NpcSDKManagerImp", str + "time:" + (System.currentTimeMillis() - j10));
            return;
        }
        C7799a.m42019c("NpcSDKManagerImp", str);
    }

    /* JADX INFO: renamed from: a */
    public void m41240a(InterfaceC7710b interfaceC7710b) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f37414c = interfaceC7710b;
        this.f37415d = new C7719c(C7866a.m42391a(), this);
        m41235a(jCurrentTimeMillis, "createArManager");
    }

    /* JADX INFO: renamed from: a */
    public void m41238a(double d10, double d11, double d12, String str) {
        C7719c c7719c;
        if (!this.f37418g || (c7719c = this.f37415d) == null) {
            return;
        }
        c7719c.m41309a((float) d10, (float) d11, (float) d12, str);
    }

    /* JADX INFO: renamed from: a */
    public void m41243a(String str, String str2) {
        if (this.f37415d == null || !this.f37421j) {
            return;
        }
        if (!TextUtils.equals(str2, this.f37419h) || TextUtils.equals(str2, "turnAndSayHi")) {
            this.f37415d.m41310a(str, str2);
            this.f37419h = str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41242a(String str, InterfaceC7711c interfaceC7711c) {
        C7799a.m42019c("NpcSDKManagerImp", "download start = ");
        this.f37425n = true;
        d dVar = this.f37413b;
        dVar.f37432b = str;
        c cVar = this.f37426o;
        if (cVar != null) {
            cVar.mo41267a(dVar);
        }
        this.f37416e.m41295b(str, new a(interfaceC7711c));
    }

    /* JADX INFO: renamed from: a */
    public void m41237a() {
        C7799a.m42019c("NpcSDKManagerImp", "downloadCancel");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f37416e.m41296c();
        m41235a(jCurrentTimeMillis, "downloadCancel");
        this.f37425n = false;
        d dVar = this.f37413b;
        dVar.f37433c = 0;
        dVar.f37432b = "";
    }

    /* JADX INFO: renamed from: a */
    public boolean m41246a(String str, boolean z10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zM41294a = this.f37416e.m41294a(str, z10);
        m41235a(jCurrentTimeMillis, "clearARResource");
        return zM41294a;
    }

    /* JADX INFO: renamed from: a */
    public void m41241a(c cVar) {
        this.f37426o = cVar;
    }
}
