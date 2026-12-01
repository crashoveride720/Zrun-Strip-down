package p781zd;

import ae.C0195o;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.C9394qx;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.rp0;
import com.google.android.gms.internal.ads.s30;
import com.google.android.gms.internal.ads.v50;
import com.google.android.gms.internal.ads.w50;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: zd.r1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21199r1 implements InterfaceC21190o1 {

    /* JADX INFO: renamed from: b */
    public boolean f102874b;

    /* JADX INFO: renamed from: d */
    public InterfaceFutureC16850n f102876d;

    /* JADX INFO: renamed from: f */
    public SharedPreferences f102878f;

    /* JADX INFO: renamed from: g */
    public SharedPreferences.Editor f102879g;

    /* JADX INFO: renamed from: i */
    public String f102881i;

    /* JADX INFO: renamed from: j */
    public String f102882j;

    /* JADX INFO: renamed from: a */
    public final Object f102873a = new Object();

    /* JADX INFO: renamed from: c */
    public final List f102875c = new ArrayList();

    /* JADX INFO: renamed from: e */
    public C9394qx f102877e = null;

    /* JADX INFO: renamed from: h */
    public boolean f102880h = true;

    /* JADX INFO: renamed from: k */
    public boolean f102883k = true;

    /* JADX INFO: renamed from: l */
    public String f102884l = "-1";

    /* JADX INFO: renamed from: m */
    public int f102885m = -1;

    /* JADX INFO: renamed from: n */
    public rp0 f102886n = new rp0("", 0);

    /* JADX INFO: renamed from: o */
    public long f102887o = 0;

    /* JADX INFO: renamed from: p */
    public long f102888p = 0;

    /* JADX INFO: renamed from: q */
    public int f102889q = -1;

    /* JADX INFO: renamed from: r */
    public int f102890r = 0;

    /* JADX INFO: renamed from: s */
    public Set f102891s = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: t */
    public JSONObject f102892t = new JSONObject();

    /* JADX INFO: renamed from: u */
    public boolean f102893u = true;

    /* JADX INFO: renamed from: v */
    public boolean f102894v = true;

    /* JADX INFO: renamed from: w */
    public String f102895w = null;

    /* JADX INFO: renamed from: x */
    public String f102896x = "";

    /* JADX INFO: renamed from: y */
    public boolean f102897y = false;

    /* JADX INFO: renamed from: z */
    public String f102898z = "";

    /* JADX INFO: renamed from: A */
    public String f102866A = "{}";

    /* JADX INFO: renamed from: B */
    public int f102867B = -1;

    /* JADX INFO: renamed from: C */
    public int f102868C = -1;

    /* JADX INFO: renamed from: D */
    public long f102869D = 0;

    /* JADX INFO: renamed from: E */
    public boolean f102870E = false;

    /* JADX INFO: renamed from: F */
    public int f102871F = 0;

    /* JADX INFO: renamed from: G */
    public int f102872G = 0;

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: A */
    public final void mo98905A(Runnable runnable) {
        this.f102875c.add(runnable);
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: B */
    public final void mo98906B(long j10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102888p == j10) {
                    return;
                }
                this.f102888p = j10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putLong("first_ad_req_time_ms", j10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: C */
    public final String mo98907C() {
        String str;
        m98970F();
        synchronized (this.f102873a) {
            str = this.f102896x;
        }
        return str;
    }

    /* JADX INFO: renamed from: D */
    public final C9394qx m98968D() {
        if (!this.f102874b) {
            return null;
        }
        if ((zzc() && mo98930i()) || !((Boolean) v50.f58331b.m53280e()).booleanValue()) {
            return null;
        }
        synchronized (this.f102873a) {
            try {
                if (Looper.getMainLooper() == null) {
                    return null;
                }
                if (this.f102877e == null) {
                    this.f102877e = new C9394qx();
                }
                this.f102877e.m54878a();
                int i10 = C21183m1.f102850b;
                C0195o.m906e("start fetching content...");
                return this.f102877e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0034  */
    /* JADX INFO: renamed from: E */
    public final /* synthetic */ void m98969E(Context context, String str) {
        boolean z10;
        SharedPreferences.Editor editor;
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        try {
            s30 s30Var = b40.f44153u1;
            if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                int i10 = defaultSharedPreferences.getInt("IABTCF_gdprApplies", -1);
                int i11 = defaultSharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                if (i10 != 0 && i10 != -1) {
                    z10 = true;
                } else if (i11 == 1 || i11 == -1) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            synchronized (this.f102873a) {
                try {
                    this.f102878f = sharedPreferences;
                    this.f102879g = editorEdit;
                    NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
                    this.f102880h = this.f102878f.getBoolean("use_https", this.f102880h);
                    this.f102893u = this.f102878f.getBoolean("content_url_opted_out", this.f102893u);
                    this.f102881i = this.f102878f.getString("content_url_hashes", this.f102881i);
                    if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() && !this.f102878f.getBoolean("gad_has_migrated_idless_default", false) && (editor = this.f102879g) != null) {
                        editor.remove("gad_idless");
                        this.f102879g.putBoolean("gad_has_migrated_idless_default", true);
                        this.f102879g.apply();
                    }
                    this.f102883k = this.f102878f.getBoolean("gad_idless", z10);
                    this.f102894v = this.f102878f.getBoolean("content_vertical_opted_out", this.f102894v);
                    this.f102882j = this.f102878f.getString("content_vertical_hashes", this.f102882j);
                    this.f102890r = this.f102878f.getInt("version_code", this.f102890r);
                    if (((Boolean) w50.f58918g.m53280e()).booleanValue() && C19327a0.m93451c().m58501c()) {
                        this.f102886n = new rp0("", 0L);
                    } else {
                        this.f102886n = new rp0(this.f102878f.getString("app_settings_json", this.f102886n.m55209d()), this.f102878f.getLong("app_settings_last_update_ms", this.f102886n.m55207b()));
                    }
                    this.f102887o = this.f102878f.getLong("app_last_background_time_ms", this.f102887o);
                    this.f102889q = this.f102878f.getInt("request_in_session_count", this.f102889q);
                    this.f102888p = this.f102878f.getLong("first_ad_req_time_ms", this.f102888p);
                    this.f102891s = this.f102878f.getStringSet("never_pool_slots", this.f102891s);
                    this.f102895w = this.f102878f.getString("display_cutout", this.f102895w);
                    this.f102867B = this.f102878f.getInt("app_measurement_npa", this.f102867B);
                    this.f102868C = this.f102878f.getInt("sd_app_measure_npa", this.f102868C);
                    this.f102869D = this.f102878f.getLong("sd_app_measure_npa_ts", this.f102869D);
                    this.f102896x = this.f102878f.getString("inspector_info", this.f102896x);
                    this.f102897y = this.f102878f.getBoolean("linked_device", this.f102897y);
                    this.f102898z = this.f102878f.getString("linked_ad_unit", this.f102898z);
                    this.f102866A = this.f102878f.getString("inspector_ui_storage", this.f102866A);
                    this.f102884l = this.f102878f.getString("IABTCF_TCString", this.f102884l);
                    this.f102885m = this.f102878f.getInt("gad_has_consent_for_cookies", this.f102885m);
                    this.f102870E = this.f102878f.getBoolean("is_install_referrer_reported", this.f102870E);
                    this.f102871F = this.f102878f.getInt("total_inflight_ad_limit", this.f102871F);
                    this.f102872G = this.f102878f.getInt("default_queue_capacity", this.f102872G);
                    try {
                        this.f102892t = new JSONObject(this.f102878f.getString("native_advanced_settings", "{}"));
                    } catch (JSONException e10) {
                        int i12 = C21183m1.f102850b;
                        C0195o.m908g("Could not convert native advanced settings to json object", e10);
                    }
                    m98971G();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            C19070s.m92446l().m57511l(th3, "AdSharedPreferenceManagerImpl.initializeOnBackgroundThread");
            C21183m1.m98903l("AdSharedPreferenceManagerImpl.initializeOnBackgroundThread, errorMessage = ", th3);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m98970F() {
        InterfaceFutureC16850n interfaceFutureC16850n = this.f102876d;
        if (interfaceFutureC16850n == null || interfaceFutureC16850n.isDone()) {
            return;
        }
        try {
            this.f102876d.get(1L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Interrupted while waiting for preferences loaded.", e10);
        } catch (CancellationException e11) {
            e = e11;
            int i11 = C21183m1.f102850b;
            C0195o.m905d("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (ExecutionException e12) {
            e = e12;
            int i12 = C21183m1.f102850b;
            C0195o.m905d("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (TimeoutException e13) {
            e = e13;
            int i13 = C21183m1.f102850b;
            C0195o.m905d("Fail to initialize AdSharedPreferenceManager.", e);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m98971G() {
        kq0.f51517a.execute(new Runnable() { // from class: zd.p1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f102855a.m98968D();
            }
        });
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: H */
    public final void mo98908H(String str) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                long jMo89628b = C19070s.m92449o().mo89628b();
                if (str != null && !str.equals(this.f102886n.m55209d())) {
                    this.f102886n = new rp0(str, jMo89628b);
                    SharedPreferences.Editor editor = this.f102879g;
                    if (editor != null) {
                        editor.putString("app_settings_json", str);
                        this.f102879g.putLong("app_settings_last_update_ms", jMo89628b);
                        this.f102879g.apply();
                    }
                    m98971G();
                    Iterator it = this.f102875c.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                this.f102886n.m55206a(jMo89628b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: I */
    public final String mo98909I() {
        m98970F();
        return this.f102884l;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: I0 */
    public final rp0 mo98910I0() {
        rp0 rp0Var;
        synchronized (this.f102873a) {
            rp0Var = this.f102886n;
        }
        return rp0Var;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: L0 */
    public final rp0 mo98911L0() {
        rp0 rp0Var;
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43380Bd)).booleanValue() && this.f102886n.m55215j()) {
                    Iterator it = this.f102875c.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
                rp0Var = this.f102886n;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rp0Var;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: M0 */
    public final long mo98912M0() {
        long j10;
        m98970F();
        synchronized (this.f102873a) {
            j10 = this.f102887o;
        }
        return j10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: N0 */
    public final long mo98913N0() {
        long j10;
        m98970F();
        synchronized (this.f102873a) {
            j10 = this.f102888p;
        }
        return j10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: P */
    public final String mo98914P() {
        String str;
        m98970F();
        synchronized (this.f102873a) {
            str = this.f102898z;
        }
        return str;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: P0 */
    public final int mo98915P0() {
        int i10;
        m98970F();
        synchronized (this.f102873a) {
            i10 = this.f102889q;
        }
        return i10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: Q */
    public final void mo98916Q(String str) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (TextUtils.equals(this.f102895w, str)) {
                    return;
                }
                this.f102895w = str;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putString("display_cutout", str);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: Q0 */
    public final void mo98917Q0() {
        m98970F();
        synchronized (this.f102873a) {
            try {
                this.f102892t = new JSONObject();
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.remove("native_advanced_settings");
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: R0 */
    public final boolean mo98918R0() {
        boolean z10;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44045o1)).booleanValue()) {
            return false;
        }
        m98970F();
        synchronized (this.f102873a) {
            z10 = this.f102883k;
        }
        return z10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: V0 */
    public final void mo98919V0(boolean z10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (z10 == this.f102883k) {
                    return;
                }
                this.f102883k = z10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putBoolean("gad_idless", z10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: a */
    public final void mo98920a(boolean z10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102894v == z10) {
                    return;
                }
                this.f102894v = z10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putBoolean("content_vertical_opted_out", z10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: a0 */
    public final int mo98921a0() {
        int i10;
        m98970F();
        synchronized (this.f102873a) {
            i10 = this.f102872G;
        }
        return i10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: b */
    public final String mo98922b() {
        String str;
        m98970F();
        synchronized (this.f102873a) {
            str = this.f102866A;
        }
        return str;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: b0 */
    public final boolean mo98923b0() {
        boolean z10;
        m98970F();
        synchronized (this.f102873a) {
            z10 = this.f102870E;
        }
        return z10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: c */
    public final void mo98924c(int i10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102890r == i10) {
                    return;
                }
                this.f102890r = i10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putInt("version_code", i10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: d */
    public final boolean mo98925d() {
        boolean z10;
        m98970F();
        synchronized (this.f102873a) {
            z10 = this.f102897y;
        }
        return z10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: e */
    public final int mo98926e() {
        int i10;
        m98970F();
        synchronized (this.f102873a) {
            i10 = this.f102890r;
        }
        return i10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: f */
    public final JSONObject mo98927f() {
        JSONObject jSONObject;
        m98970F();
        synchronized (this.f102873a) {
            jSONObject = this.f102892t;
        }
        return jSONObject;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: g */
    public final void mo98928g(final Context context) {
        synchronized (this.f102873a) {
            try {
                if (this.f102878f != null) {
                    return;
                }
                final String str = "admob";
                this.f102876d = kq0.f51517a.submit(new Runnable(context, str) { // from class: zd.q1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ Context f102859b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ String f102860c = "admob";

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f102858a.m98969E(this.f102859b, this.f102860c);
                    }
                });
                this.f102874b = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: h */
    public final void mo98929h(int i10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102871F == i10) {
                    return;
                }
                this.f102871F = i10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putInt("total_inflight_ad_limit", i10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: i */
    public final boolean mo98930i() {
        boolean z10;
        m98970F();
        synchronized (this.f102873a) {
            z10 = this.f102894v;
        }
        return z10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: j */
    public final void mo98931j(int i10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                this.f102885m = i10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    if (i10 == -1) {
                        editor.remove("gad_has_consent_for_cookies");
                    } else {
                        editor.putInt("gad_has_consent_for_cookies", i10);
                    }
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: j0 */
    public final int mo98932j0() {
        int i10;
        m98970F();
        synchronized (this.f102873a) {
            i10 = this.f102871F;
        }
        return i10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: k */
    public final void mo98933k(String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43412Da)).booleanValue()) {
            m98970F();
            synchronized (this.f102873a) {
                try {
                    if (this.f102896x.equals(str)) {
                        return;
                    }
                    this.f102896x = str;
                    SharedPreferences.Editor editor = this.f102879g;
                    if (editor != null) {
                        editor.putString("inspector_info", str);
                        this.f102879g.apply();
                    }
                    m98971G();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: l */
    public final void mo98934l(int i10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102872G == i10) {
                    return;
                }
                this.f102872G = i10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putInt("default_queue_capacity", i10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: m */
    public final String mo98935m() {
        String str;
        m98970F();
        synchronized (this.f102873a) {
            str = this.f102895w;
        }
        return str;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: m0 */
    public final void mo98936m0(boolean z10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() + ((Long) C19327a0.m93451c().m58502d(b40.f44002lc)).longValue();
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putBoolean("is_topics_ad_personalization_allowed", z10);
                    this.f102879g.putLong("topics_consent_expiry_time_ms", jCurrentTimeMillis);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: n */
    public final void mo98937n(boolean z10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102893u == z10) {
                    return;
                }
                this.f102893u = z10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putBoolean("content_url_opted_out", z10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: o */
    public final void mo98938o(boolean z10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102870E) {
                    return;
                }
                this.f102870E = true;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putBoolean("is_install_referrer_reported", true);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: p */
    public final void mo98939p(long j10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102869D == j10) {
                    return;
                }
                this.f102869D = j10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putLong("sd_app_measure_npa_ts", j10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: q */
    public final boolean mo98940q() {
        m98970F();
        synchronized (this.f102873a) {
            try {
                SharedPreferences sharedPreferences = this.f102878f;
                boolean z10 = false;
                if (sharedPreferences == null) {
                    return false;
                }
                if (sharedPreferences.getLong("topics_consent_expiry_time_ms", 0L) < System.currentTimeMillis()) {
                    return false;
                }
                if (this.f102878f.getBoolean("is_topics_ad_personalization_allowed", false) && !this.f102883k) {
                    z10 = true;
                }
                return z10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: r */
    public final void mo98941r(String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue()) {
            m98970F();
            synchronized (this.f102873a) {
                try {
                    if (this.f102898z.equals(str)) {
                        return;
                    }
                    this.f102898z = str;
                    SharedPreferences.Editor editor = this.f102879g;
                    if (editor != null) {
                        editor.putString("linked_ad_unit", str);
                        this.f102879g.apply();
                    }
                    m98971G();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: s */
    public final void mo98942s(int i10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102868C == i10) {
                    return;
                }
                this.f102868C = i10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putInt("sd_app_measure_npa", i10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: t */
    public final void mo98943t(String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43912gb)).booleanValue()) {
            m98970F();
            synchronized (this.f102873a) {
                try {
                    if (this.f102866A.equals(str)) {
                        return;
                    }
                    this.f102866A = str;
                    SharedPreferences.Editor editor = this.f102879g;
                    if (editor != null) {
                        editor.putString("inspector_ui_storage", str);
                        this.f102879g.apply();
                    }
                    m98971G();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: u */
    public final void mo98944u(String str) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                this.f102884l = str;
                if (this.f102879g != null) {
                    boolean zEquals = str.equals("-1");
                    SharedPreferences.Editor editor = this.f102879g;
                    if (zEquals) {
                        editor.remove("IABTCF_TCString");
                    } else {
                        editor.putString("IABTCF_TCString", str);
                    }
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: v */
    public final long mo98945v() {
        long j10;
        m98970F();
        synchronized (this.f102873a) {
            j10 = this.f102869D;
        }
        return j10;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: w */
    public final void mo98946w(boolean z10) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue()) {
            m98970F();
            synchronized (this.f102873a) {
                try {
                    if (this.f102897y == z10) {
                        return;
                    }
                    this.f102897y = z10;
                    SharedPreferences.Editor editor = this.f102879g;
                    if (editor != null) {
                        editor.putBoolean("linked_device", z10);
                        this.f102879g.apply();
                    }
                    m98971G();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: w0 */
    public final void mo98947w0(long j10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102887o == j10) {
                    return;
                }
                this.f102887o = j10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putLong("app_last_background_time_ms", j10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: x */
    public final int mo98948x() {
        m98970F();
        return this.f102885m;
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: y */
    public final void mo98949y(int i10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                if (this.f102889q == i10) {
                    return;
                }
                this.f102889q = i10;
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putInt("request_in_session_count", i10);
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    /* JADX INFO: renamed from: z */
    public final void mo98950z(String str, String str2, boolean z10) {
        m98970F();
        synchronized (this.f102873a) {
            try {
                JSONArray jSONArrayOptJSONArray = this.f102892t.optJSONArray(str);
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                int length = jSONArrayOptJSONArray.length();
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject == null) {
                        return;
                    }
                    if (str2.equals(jSONObjectOptJSONObject.optString("template_id"))) {
                        if (!z10 || !jSONObjectOptJSONObject.optBoolean("uses_media_view", false)) {
                            length = i10;
                            break;
                        }
                        return;
                    }
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("template_id", str2);
                    jSONObject.put("uses_media_view", z10);
                    jSONObject.put("timestamp_ms", C19070s.m92449o().mo89628b());
                    jSONArrayOptJSONArray.put(length, jSONObject);
                    this.f102892t.put(str, jSONArrayOptJSONArray);
                } catch (JSONException e10) {
                    int i11 = C21183m1.f102850b;
                    C0195o.m908g("Could not update native advanced settings", e10);
                }
                SharedPreferences.Editor editor = this.f102879g;
                if (editor != null) {
                    editor.putString("native_advanced_settings", this.f102892t.toString());
                    this.f102879g.apply();
                }
                m98971G();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p781zd.InterfaceC21190o1
    public final boolean zzc() {
        boolean z10;
        m98970F();
        synchronized (this.f102873a) {
            z10 = this.f102893u;
        }
        return z10;
    }
}
