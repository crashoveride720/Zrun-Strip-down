package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.IBinder;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Iterator;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21184m2;

/* JADX INFO: loaded from: classes4.dex */
public final class za3 implements xa3 {

    /* JADX INFO: renamed from: a */
    public final Context f60957a;

    /* JADX INFO: renamed from: p */
    public final int f60972p;

    /* JADX INFO: renamed from: b */
    public long f60958b = 0;

    /* JADX INFO: renamed from: c */
    public long f60959c = -1;

    /* JADX INFO: renamed from: d */
    public boolean f60960d = false;

    /* JADX INFO: renamed from: q */
    public int f60973q = 2;

    /* JADX INFO: renamed from: r */
    public int f60974r = 2;

    /* JADX INFO: renamed from: e */
    public int f60961e = 0;

    /* JADX INFO: renamed from: f */
    public String f60962f = "";

    /* JADX INFO: renamed from: g */
    public String f60963g = "";

    /* JADX INFO: renamed from: h */
    public String f60964h = "";

    /* JADX INFO: renamed from: i */
    public String f60965i = "";

    /* JADX INFO: renamed from: j */
    public mb3 f60966j = mb3.SCAR_REQUEST_TYPE_UNSPECIFIED;

    /* JADX INFO: renamed from: k */
    public String f60967k = "";

    /* JADX INFO: renamed from: l */
    public String f60968l = "";

    /* JADX INFO: renamed from: m */
    public String f60969m = "";

    /* JADX INFO: renamed from: n */
    public boolean f60970n = false;

    /* JADX INFO: renamed from: o */
    public boolean f60971o = false;

    public za3(Context context, int i10) {
        this.f60957a = context;
        this.f60972p = i10;
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ int m58585A() {
        return this.f60974r;
    }

    /* JADX INFO: renamed from: B */
    public final synchronized za3 m58586B() {
        Configuration configuration;
        C21184m2 c21184m2M92444j = C19070s.m92444j();
        Context context = this.f60957a;
        this.f60961e = c21184m2M92444j.mo98899j(context);
        Resources resources = context.getResources();
        int i10 = 2;
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            i10 = configuration.orientation == 2 ? 4 : 3;
        }
        this.f60974r = i10;
        this.f60958b = C19070s.m92449o().mo89627a();
        this.f60971o = true;
        return this;
    }

    /* JADX INFO: renamed from: C */
    public final synchronized za3 m58587C() {
        this.f60959c = C19070s.m92449o().mo89627a();
        return this;
    }

    /* JADX INFO: renamed from: D */
    public final synchronized za3 m58588D(boolean z10) {
        this.f60960d = z10;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public final synchronized za3 m58589E(String str) {
        this.f60965i = str;
        return this;
    }

    /* JADX INFO: renamed from: F */
    public final synchronized za3 m58590F(mb3 mb3Var) {
        this.f60966j = mb3Var;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public final synchronized za3 m58591G(k53 k53Var) {
        try {
            String str = k53Var.f51171b.f45117b;
            if (!TextUtils.isEmpty(str)) {
                this.f60962f = str;
            }
            Iterator it = k53Var.f51170a.iterator();
            while (it.hasNext()) {
                String str2 = ((z43) it.next()).f60744b0;
                if (!TextUtils.isEmpty(str2)) {
                    this.f60963g = str2;
                    break;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* JADX INFO: renamed from: H */
    public final synchronized za3 m58592H(zze zzeVar) {
        try {
            IBinder iBinder = zzeVar.zze;
            if (iBinder != null) {
                je1 je1Var = (je1) iBinder;
                String strM51282j = je1Var.m51282j();
                if (!TextUtils.isEmpty(strM51282j)) {
                    this.f60962f = strM51282j;
                }
                String strMo51273G0 = je1Var.mo51273G0();
                if (!TextUtils.isEmpty(strMo51273G0)) {
                    this.f60963g = strMo51273G0;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final synchronized za3 m58593I(String str) {
        this.f60964h = str;
        return this;
    }

    /* JADX INFO: renamed from: J */
    public final synchronized za3 m58594J(Throwable th2) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44108ra)).booleanValue()) {
            this.f60968l = al0.m46328h(th2);
            this.f60967k = (String) w64.m57262a(u54.m56421d('\n')).m57267f(al0.m46327g(th2)).iterator().next();
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: K */
    public final /* bridge */ /* synthetic */ xa3 mo48164K(String str) {
        m58593I(str);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: K0 */
    public final boolean mo48165K0() {
        return !TextUtils.isEmpty(this.f60964h);
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: L */
    public final /* bridge */ /* synthetic */ xa3 mo48166L(String str) {
        m58595M(str);
        return this;
    }

    /* JADX INFO: renamed from: M */
    public final synchronized za3 m58595M(String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44108ra)).booleanValue()) {
            this.f60969m = str;
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: M0 */
    public final synchronized ab3 mo48167M0() {
        try {
            if (this.f60970n) {
                return null;
            }
            this.f60970n = true;
            if (!this.f60971o) {
                m58586B();
            }
            if (this.f60959c < 0) {
                m58587C();
            }
            return new ab3(this, null);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ xa3 mo48168a(boolean z10) {
        m58588D(z10);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ xa3 mo48169b(Throwable th2) {
        m58594J(th2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ xa3 mo48170c(zze zzeVar) {
        m58592H(zzeVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ xa3 mo48171e(mb3 mb3Var) {
        m58590F(mb3Var);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ xa3 mo48172g(k53 k53Var) {
        m58591G(k53Var);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ xa3 mo48173h(int i10) {
        m58608x(i10);
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ long m58596i() {
        return this.f60958b;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long m58597j() {
        return this.f60959c;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: k */
    public final /* bridge */ /* synthetic */ xa3 mo48174k() {
        m58586B();
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean m58598l() {
        return this.f60960d;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int m58599m() {
        return this.f60961e;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String m58600n() {
        return this.f60962f;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String m58601o() {
        return this.f60963g;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: p */
    public final synchronized boolean mo48175p() {
        return this.f60971o;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String m58602q() {
        return this.f60964h;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String m58603r() {
        return this.f60965i;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    /* JADX INFO: renamed from: s */
    public final /* bridge */ /* synthetic */ xa3 mo48176s(String str) {
        m58589E(str);
        return this;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ mb3 m58604t() {
        return this.f60966j;
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ String m58605u() {
        return this.f60967k;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ String m58606v() {
        return this.f60968l;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ String m58607w() {
        return this.f60969m;
    }

    /* JADX INFO: renamed from: x */
    public final synchronized za3 m58608x(int i10) {
        this.f60973q = i10;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ int m58609y() {
        return this.f60972p;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ int m58610z() {
        return this.f60973q;
    }

    @Override // com.google.android.gms.internal.ads.xa3
    public final /* bridge */ /* synthetic */ xa3 zzc() {
        m58587C();
        return this;
    }
}
