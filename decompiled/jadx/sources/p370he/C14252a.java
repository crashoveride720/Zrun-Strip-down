package p370he;

import ae.C0195o;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.C9017gs;
import com.google.android.gms.internal.ads.C9054hs;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.j60;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.nd3;
import com.google.android.gms.internal.ads.p22;
import com.google.android.gms.internal.ads.tf4;
import com.google.android.gms.internal.ads.x53;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import ke.AbstractC15331b;
import ke.C15330a;
import org.json.JSONException;
import org.json.JSONObject;
import p515od.C16754g;
import p515od.EnumC16748c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;
import p781zd.C21184m2;

/* JADX INFO: renamed from: he.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C14252a {

    /* JADX INFO: renamed from: a */
    public final Context f78760a;

    /* JADX INFO: renamed from: b */
    public final WebView f78761b;

    /* JADX INFO: renamed from: c */
    public final C9017gs f78762c;

    /* JADX INFO: renamed from: d */
    public final x53 f78763d;

    /* JADX INFO: renamed from: e */
    public final int f78764e;

    /* JADX INFO: renamed from: f */
    public final p22 f78765f;

    /* JADX INFO: renamed from: g */
    public final boolean f78766g;

    /* JADX INFO: renamed from: h */
    public final tf4 f78767h = kq0.f51522f;

    /* JADX INFO: renamed from: i */
    public final nd3 f78768i;

    /* JADX INFO: renamed from: j */
    public final C14304u0 f78769j;

    /* JADX INFO: renamed from: k */
    public final C14255b f78770k;

    /* JADX INFO: renamed from: l */
    public final C14294p0 f78771l;

    public C14252a(WebView webView, C9017gs c9017gs, p22 p22Var, nd3 nd3Var, x53 x53Var, C14304u0 c14304u0, C14255b c14255b, C14294p0 c14294p0) {
        this.f78761b = webView;
        Context context = webView.getContext();
        this.f78760a = context;
        this.f78762c = c9017gs;
        this.f78765f = p22Var;
        b40.m46816a(context);
        this.f78764e = ((Integer) C19327a0.m93451c().m58502d(b40.f44109rb)).intValue();
        this.f78766g = ((Boolean) C19327a0.m93451c().m58502d(b40.f44127sb)).booleanValue();
        this.f78768i = nd3Var;
        this.f78763d = x53Var;
        this.f78769j = c14304u0;
        this.f78770k = c14255b;
        this.f78771l = c14294p0;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m74970a(Bundle bundle, AbstractC15331b abstractC15331b) {
        C21184m2 c21184m2M92444j = C19070s.m92444j();
        Context context = this.f78760a;
        CookieManager cookieManagerMo98860a = c21184m2M92444j.mo98860a(context);
        bundle.putBoolean("accept_3p_cookie", cookieManagerMo98860a != null ? cookieManagerMo98860a.acceptThirdPartyCookies(this.f78761b) : false);
        C15330a.m79277a(context, EnumC16748c.BANNER, new C16754g.a().m83858c(AdMobAdapter.class, bundle).m83885k(), abstractC15331b);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m74971b(String str) {
        x53 x53Var;
        Uri uriM49854d = Uri.parse(str);
        try {
            uriM49854d = (!((Boolean) C19327a0.m93451c().m58502d(b40.f43670Sd)).booleanValue() || (x53Var = this.f78763d) == null) ? this.f78762c.m49854d(uriM49854d, this.f78760a, this.f78761b, null) : x53Var.m57726a(uriM49854d, this.f78760a, this.f78761b, null);
        } catch (C9054hs e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m903b("Failed to append the click signal to URL: ", e10);
            C19070s.m92446l().m57511l(e10, "TaggingLibraryJsInterface.recordClick");
        }
        this.f78768i.m53395b(uriM49854d.toString(), null, null, null);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ WebView m74972c() {
        return this.f78761b;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ tf4 m74973d() {
        return this.f78767h;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C14255b m74974e() {
        return this.f78770k;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C14294p0 m74975f() {
        return this.f78771l;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        try {
            long jMo89628b = C19070s.m92449o().mo89628b();
            String strMo47244d = this.f78762c.m49852b().mo47244d(this.f78760a, str, this.f78761b);
            if (!this.f78766g) {
                return strMo47244d;
            }
            C14272g1.m75000e(this.f78765f, null, "csg", new Pair("clat", String.valueOf(C19070s.m92449o().mo89628b() - jMo89628b)));
            return strMo47244d;
        } catch (RuntimeException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Exception getting click signals. ", e10);
            C19070s.m92446l().m57511l(e10, "TaggingLibraryJsInterface.getClickSignals");
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public String getClickSignalsWithTimeout(final String str, int i10) {
        if (i10 <= 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 51);
            sb2.append("Invalid timeout for getting click signals. Timeout=");
            sb2.append(i10);
            String string = sb2.toString();
            int i11 = C21183m1.f102850b;
            C0195o.m904c(string);
            return "";
        }
        try {
            return (String) kq0.f51517a.submit(new Callable() { // from class: he.k0
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f78845a.getClickSignals(str);
                }
            }).get(Math.min(i10, this.f78764e), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            int i12 = C21183m1.f102850b;
            C0195o.m905d("Exception getting click signals with timeout. ", e10);
            C19070s.m92446l().m57511l(e10, "TaggingLibraryJsInterface.getClickSignalsWithTimeout");
            return e10 instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    public String getQueryInfo() {
        C19070s.m92441g();
        String string = UUID.randomUUID().toString();
        final Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_6");
        final C14277i0 c14277i0 = new C14277i0(this, string);
        if (((Boolean) j60.f50654e.m53280e()).booleanValue()) {
            this.f78769j.m75055b(this.f78761b, c14277i0);
            return string;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44163ub)).booleanValue()) {
            this.f78767h.execute(new Runnable() { // from class: he.m0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f78855a.m74970a(bundle, c14277i0);
                }
            });
            return string;
        }
        C15330a.m79277a(this.f78760a, EnumC16748c.BANNER, new C16754g.a().m83858c(AdMobAdapter.class, bundle).m83885k(), c14277i0);
        return string;
    }

    @JavascriptInterface
    public String getViewSignals() {
        try {
            long jMo89628b = C19070s.m92449o().mo89628b();
            String strMo47249i = this.f78762c.m49852b().mo47249i(this.f78760a, this.f78761b, null);
            if (!this.f78766g) {
                return strMo47249i;
            }
            C14272g1.m75000e(this.f78765f, null, "vsg", new Pair("vlat", String.valueOf(C19070s.m92449o().mo89628b() - jMo89628b)));
            return strMo47249i;
        } catch (RuntimeException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Exception getting view signals. ", e10);
            C19070s.m92446l().m57511l(e10, "TaggingLibraryJsInterface.getViewSignals");
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public String getViewSignalsWithTimeout(int i10) {
        if (i10 <= 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 50);
            sb2.append("Invalid timeout for getting view signals. Timeout=");
            sb2.append(i10);
            String string = sb2.toString();
            int i11 = C21183m1.f102850b;
            C0195o.m904c(string);
            return "";
        }
        try {
            return (String) kq0.f51517a.submit(new Callable() { // from class: he.j0
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f78838a.getViewSignals();
                }
            }).get(Math.min(i10, this.f78764e), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            int i12 = C21183m1.f102850b;
            C0195o.m905d("Exception getting view signals with timeout. ", e10);
            C19070s.m92446l().m57511l(e10, "TaggingLibraryJsInterface.getViewSignalsWithTimeout");
            return e10 instanceof TimeoutException ? "17" : "";
        }
    }

    @JavascriptInterface
    public void recordClick(final String str) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44199wb)).booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        kq0.f51517a.execute(new Runnable() { // from class: he.l0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f78852a.m74971b(str);
            }
        });
    }

    @JavascriptInterface
    public void reportTouchEvent(String str) {
        int i10;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i11 = jSONObject.getInt("x");
            int i12 = jSONObject.getInt("y");
            int i13 = jSONObject.getInt("duration_ms");
            float f10 = (float) jSONObject.getDouble("force");
            int i14 = jSONObject.getInt("type");
            if (i14 != 0) {
                i10 = 1;
                if (i14 != 1) {
                    i10 = 2;
                    if (i14 != 2) {
                        i10 = 3;
                        if (i14 != 3) {
                            i10 = -1;
                        }
                    }
                }
            } else {
                i10 = 0;
            }
            try {
                this.f78762c.m49853c(MotionEvent.obtain(0L, i13, i10, i11, i12, f10, 1.0f, 0, 1.0f, 1.0f, 0, 0));
            } catch (RuntimeException e10) {
                e = e10;
                int i15 = C21183m1.f102850b;
                C0195o.m905d("Failed to parse the touch string. ", e);
                C19070s.m92446l().m57511l(e, "TaggingLibraryJsInterface.reportTouchEvent");
            } catch (JSONException e11) {
                e = e11;
                int i16 = C21183m1.f102850b;
                C0195o.m905d("Failed to parse the touch string. ", e);
                C19070s.m92446l().m57511l(e, "TaggingLibraryJsInterface.reportTouchEvent");
            }
        } catch (RuntimeException | JSONException e12) {
            e = e12;
        }
    }
}
