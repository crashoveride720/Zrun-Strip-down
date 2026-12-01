package p370he;

import ae.C0195o;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.C9017gs;
import com.google.android.gms.internal.ads.C9054hs;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.dp0;
import com.google.android.gms.internal.ads.fp0;
import com.google.android.gms.internal.ads.h50;
import com.google.android.gms.internal.ads.hb3;
import com.google.android.gms.internal.ads.j60;
import com.google.android.gms.internal.ads.jf4;
import com.google.android.gms.internal.ads.kb3;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.ly0;
import com.google.android.gms.internal.ads.nd3;
import com.google.android.gms.internal.ads.oe4;
import com.google.android.gms.internal.ads.p22;
import com.google.android.gms.internal.ads.pe4;
import com.google.android.gms.internal.ads.px1;
import com.google.android.gms.internal.ads.s12;
import com.google.android.gms.internal.ads.s30;
import com.google.android.gms.internal.ads.s53;
import com.google.android.gms.internal.ads.sk0;
import com.google.android.gms.internal.ads.t63;
import com.google.android.gms.internal.ads.tf4;
import com.google.android.gms.internal.ads.wk1;
import com.google.android.gms.internal.ads.x50;
import com.google.android.gms.internal.ads.x53;
import com.google.android.gms.internal.ads.x54;
import com.google.android.gms.internal.ads.xa3;
import com.google.android.gms.internal.ads.y64;
import com.google.android.gms.internal.ads.zd1;
import com.google.android.gms.internal.ads.ze4;
import com.google.android.gms.internal.ads.zzcax;
import com.google.android.gms.internal.ads.zzcfu;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import p501o.C16617b;
import p501o.C16618c;
import p515od.C16756i;
import p515od.EnumC16748c;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p680vd.C19447t4;
import p680vd.C19466x;
import p781zd.C21183m1;
import p781zd.C21204t0;

/* JADX INFO: renamed from: he.r */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC14297r extends fp0 {

    /* JADX INFO: renamed from: G */
    public static final List f78877G = new ArrayList(Arrays.asList("/aclk", "/pcs/click", "/dbm/clk"));

    /* JADX INFO: renamed from: H */
    public static final List f78878H = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com"));

    /* JADX INFO: renamed from: I */
    public static final List f78879I = new ArrayList(Arrays.asList("/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"));

    /* JADX INFO: renamed from: J */
    public static final List f78880J = new ArrayList(Arrays.asList(".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"));

    /* JADX INFO: renamed from: D */
    public final h50 f78884D;

    /* JADX INFO: renamed from: E */
    public final C14304u0 f78885E;

    /* JADX INFO: renamed from: F */
    public final C14255b f78886F;

    /* JADX INFO: renamed from: a */
    public final ly0 f78887a;

    /* JADX INFO: renamed from: b */
    public Context f78888b;

    /* JADX INFO: renamed from: c */
    public final C9017gs f78889c;

    /* JADX INFO: renamed from: d */
    public final x53 f78890d;

    /* JADX INFO: renamed from: e */
    public final t63 f78891e;

    /* JADX INFO: renamed from: f */
    public final tf4 f78892f;

    /* JADX INFO: renamed from: g */
    public final ScheduledExecutorService f78893g;

    /* JADX INFO: renamed from: h */
    public zzcax f78894h;

    /* JADX INFO: renamed from: k */
    public final p22 f78897k;

    /* JADX INFO: renamed from: l */
    public final nd3 f78898l;

    /* JADX INFO: renamed from: t */
    public final VersionInfoParcel f78906t;

    /* JADX INFO: renamed from: u */
    public String f78907u;

    /* JADX INFO: renamed from: w */
    public final List f78909w;

    /* JADX INFO: renamed from: x */
    public final List f78910x;

    /* JADX INFO: renamed from: y */
    public final List f78911y;

    /* JADX INFO: renamed from: z */
    public final List f78912z;

    /* JADX INFO: renamed from: i */
    public Point f78895i = new Point();

    /* JADX INFO: renamed from: j */
    public Point f78896j = new Point();

    /* JADX INFO: renamed from: s */
    public final AtomicInteger f78905s = new AtomicInteger(0);

    /* JADX INFO: renamed from: A */
    public final AtomicBoolean f78881A = new AtomicBoolean(false);

    /* JADX INFO: renamed from: B */
    public final AtomicBoolean f78882B = new AtomicBoolean(false);

    /* JADX INFO: renamed from: C */
    public final AtomicInteger f78883C = new AtomicInteger(0);

    /* JADX INFO: renamed from: m */
    public final boolean f78899m = ((Boolean) C19327a0.m93451c().m58502d(b40.f44214x8)).booleanValue();

    /* JADX INFO: renamed from: n */
    public final boolean f78900n = ((Boolean) C19327a0.m93451c().m58502d(b40.f44196w8)).booleanValue();

    /* JADX INFO: renamed from: o */
    public final boolean f78901o = ((Boolean) C19327a0.m93451c().m58502d(b40.f44250z8)).booleanValue();

    /* JADX INFO: renamed from: p */
    public final boolean f78902p = ((Boolean) C19327a0.m93451c().m58502d(b40.f43375B8)).booleanValue();

    /* JADX INFO: renamed from: q */
    public final String f78903q = (String) C19327a0.m93451c().m58502d(b40.f43357A8);

    /* JADX INFO: renamed from: r */
    public final String f78904r = (String) C19327a0.m93451c().m58502d(b40.f43393C8);

    /* JADX INFO: renamed from: v */
    public final String f78908v = (String) C19327a0.m93451c().m58502d(b40.f43410D8);

    public BinderC14297r(ly0 ly0Var, Context context, C9017gs c9017gs, t63 t63Var, tf4 tf4Var, ScheduledExecutorService scheduledExecutorService, p22 p22Var, nd3 nd3Var, VersionInfoParcel versionInfoParcel, h50 h50Var, x53 x53Var, C14304u0 c14304u0, C14255b c14255b) {
        List listM75009A6;
        this.f78887a = ly0Var;
        this.f78888b = context;
        this.f78889c = c9017gs;
        this.f78890d = x53Var;
        this.f78891e = t63Var;
        this.f78892f = tf4Var;
        this.f78893g = scheduledExecutorService;
        this.f78897k = p22Var;
        this.f78898l = nd3Var;
        this.f78906t = versionInfoParcel;
        this.f78884D = h50Var;
        this.f78885E = c14304u0;
        this.f78886F = c14255b;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43427E8)).booleanValue()) {
            this.f78909w = m75009A6((String) C19327a0.m93451c().m58502d(b40.f43444F8));
            this.f78910x = m75009A6((String) C19327a0.m93451c().m58502d(b40.f43461G8));
            this.f78911y = m75009A6((String) C19327a0.m93451c().m58502d(b40.f43478H8));
            listM75009A6 = m75009A6((String) C19327a0.m93451c().m58502d(b40.f43495I8));
        } else {
            this.f78909w = f78877G;
            this.f78910x = f78878H;
            this.f78911y = f78879I;
            listM75009A6 = f78880J;
        }
        this.f78912z = listM75009A6;
    }

    /* JADX INFO: renamed from: A6 */
    public static final List m75009A6(String str) {
        String[] strArrSplit = TextUtils.split(str, SystemInfoUtil.COMMA);
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (!y64.m58147c(str2)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: N6 */
    public static /* synthetic */ hb3 m75010N6(InterfaceFutureC16850n interfaceFutureC16850n, zzcfu zzcfuVar) {
        if (!kb3.m51760a() || !((Boolean) x50.f59554e.m53280e()).booleanValue()) {
            return null;
        }
        try {
            hb3 hb3VarMo50560b = ((AbstractC14278i1) jf4.m51337t(interfaceFutureC16850n)).mo50560b();
            hb3VarMo50560b.m50290b(new ArrayList(Collections.singletonList(zzcfuVar.zzb)));
            zzm zzmVar = zzcfuVar.zzd;
            hb3VarMo50560b.m50291c(zzmVar == null ? "" : zzmVar.zzp);
            hb3VarMo50560b.m50292d(zzmVar.zzm);
            return hb3VarMo50560b;
        } catch (ExecutionException e10) {
            C19070s.m92446l().m57511l(e10, "SignalGeneratorImpl.getConfiguredCriticalUserJourney");
            return null;
        }
    }

    /* JADX INFO: renamed from: q6 */
    public static final /* synthetic */ Uri m75012q6(Uri uri, String str) {
        return !TextUtils.isEmpty(str) ? m75015z6(uri, "nas", str) : uri;
    }

    /* JADX INFO: renamed from: v6 */
    public static boolean m75013v6(Uri uri, List list, List list2) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null && path != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (path.contains((String) it.next())) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (host.endsWith((String) it2.next())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y6 */
    private final boolean m75014y6() {
        Map map;
        zzcax zzcaxVar = this.f78894h;
        return (zzcaxVar == null || (map = zzcaxVar.zzb) == null || map.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: z6 */
    public static final Uri m75015z6(Uri uri, String str, String str2) {
        String string = uri.toString();
        int iIndexOf = string.indexOf("&adurl=");
        if (iIndexOf == -1) {
            iIndexOf = string.indexOf("?adurl=");
        }
        if (iIndexOf == -1) {
            return uri.buildUpon().appendQueryParameter(str, str2).build();
        }
        int i10 = iIndexOf + 1;
        return Uri.parse(string.substring(0, i10) + str + "=" + str2 + "&" + string.substring(i10));
    }

    /* JADX INFO: renamed from: B6 */
    public final boolean m75016B6(Uri uri) {
        return m75013v6(uri, this.f78911y, this.f78912z);
    }

    /* JADX INFO: renamed from: C6 */
    public final boolean m75017C6(Uri uri) {
        return m75013v6(uri, this.f78909w, this.f78910x);
    }

    @Override // com.google.android.gms.internal.ads.gp0
    /* JADX INFO: renamed from: D0 */
    public final void mo49815D0(List list, InterfaceC19071a interfaceC19071a, sk0 sk0Var) {
        m75044r6(list, interfaceC19071a, sk0Var, false);
    }

    /* JADX INFO: renamed from: D6 */
    public final /* synthetic */ AbstractC14278i1 m75018D6(zzcfu zzcfuVar, Bundle bundle) {
        return m75049w6(this.f78888b, zzcfuVar.zza, zzcfuVar.zzb, zzcfuVar.zzc, zzcfuVar.zzd, bundle);
    }

    /* JADX INFO: renamed from: E6 */
    public final /* synthetic */ ArrayList m75019E6(List list, InterfaceC19071a interfaceC19071a) throws Exception {
        C9017gs c9017gs = this.f78889c;
        String strMo47249i = c9017gs.m49852b() != null ? c9017gs.m49852b().mo47249i(this.f78888b, (View) BinderC19072b.m92463z0(interfaceC19071a), null) : "";
        if (TextUtils.isEmpty(strMo47249i)) {
            throw new Exception("Failed to get view signals.");
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (m75016B6(uri)) {
                arrayList.add(m75015z6(uri, "ms", strMo47249i));
            } else {
                String strValueOf = String.valueOf(uri);
                int i10 = C21183m1.f102850b;
                C0195o.m907f("Not a Google URL: ".concat(strValueOf));
                arrayList.add(uri);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Exception("Empty impression URLs result.");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F6 */
    public final /* synthetic */ InterfaceFutureC16850n m75020F6(final ArrayList arrayList) {
        return jf4.m51328k(m75050x6("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new x54() { // from class: he.l
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return this.f78850a.m75024J6(arrayList, (String) obj);
            }
        }, this.f78892f);
    }

    @Override // com.google.android.gms.internal.ads.gp0
    /* JADX INFO: renamed from: G1 */
    public final InterfaceC19071a mo49816G1(InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2, String str, InterfaceC19071a interfaceC19071a3) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43413Db)).booleanValue()) {
            return BinderC19072b.m92462n1(null);
        }
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        C16618c c16618c = (C16618c) BinderC19072b.m92463z0(interfaceC19071a2);
        C16617b c16617b = (C16617b) BinderC19072b.m92463z0(interfaceC19071a3);
        h50 h50Var = this.f78884D;
        h50Var.m50167a(context, c16618c, str, c16617b);
        if (((Boolean) j60.f50654e.m53280e()).booleanValue()) {
            this.f78885E.m75054a();
        }
        if (((Boolean) j60.f50652c.m53280e()).booleanValue()) {
            this.f78886F.m74977a(null);
        }
        return BinderC19072b.m92462n1(h50Var.m50168b());
    }

    /* JADX INFO: renamed from: G6 */
    public final /* synthetic */ Uri m75021G6(Uri uri, InterfaceC19071a interfaceC19071a) throws Exception {
        x53 x53Var;
        try {
            uri = (!((Boolean) C19327a0.m93451c().m58502d(b40.f43670Sd)).booleanValue() || (x53Var = this.f78890d) == null) ? this.f78889c.m49854d(uri, this.f78888b, (View) BinderC19072b.m92463z0(interfaceC19071a), null) : x53Var.m57726a(uri, this.f78888b, (View) BinderC19072b.m92463z0(interfaceC19071a), null);
        } catch (C9054hs e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("", e10);
        }
        if (uri.getQueryParameter("ms") != null) {
            return uri;
        }
        throw new Exception("Failed to append spam signals to click url.");
    }

    /* JADX INFO: renamed from: H6 */
    public final /* synthetic */ InterfaceFutureC16850n m75022H6(final Uri uri) {
        return jf4.m51328k(m75050x6("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new x54(this) { // from class: he.m
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return BinderC14297r.m75012q6(uri, (String) obj);
            }
        }, this.f78892f);
    }

    /* JADX INFO: renamed from: I6 */
    public final /* synthetic */ InterfaceFutureC16850n m75023I6() {
        try {
            return m75049w6(this.f78888b, null, EnumC16748c.BANNER.name(), null, null, new Bundle()).mo50559a();
        } catch (NullPointerException e10) {
            return jf4.m51320c(e10);
        }
    }

    /* JADX INFO: renamed from: J6 */
    public final /* synthetic */ ArrayList m75024J6(List list, String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (!m75016B6(uri) || TextUtils.isEmpty(str)) {
                arrayList.add(uri);
            } else {
                arrayList.add(m75015z6(uri, "nas", str));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K6 */
    public final /* synthetic */ InterfaceFutureC16850n m75025K6(px1[] px1VarArr, String str, px1 px1Var) throws JSONException {
        px1VarArr[0] = px1Var;
        Context context = this.f78888b;
        zzcax zzcaxVar = this.f78894h;
        Map map = zzcaxVar.zzb;
        JSONObject jSONObjectM98977e = C21204t0.m98977e(context, map, map, zzcaxVar.zza, null);
        JSONObject jSONObjectM98974b = C21204t0.m98974b(this.f78888b, this.f78894h.zza);
        JSONObject jSONObjectM98975c = C21204t0.m98975c(this.f78894h.zza);
        JSONObject jSONObjectM98976d = C21204t0.m98976d(this.f78888b, this.f78894h.zza);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("asset_view_signal", jSONObjectM98977e);
        jSONObject.put("ad_view_signal", jSONObjectM98974b);
        jSONObject.put("scroll_view_signal", jSONObjectM98975c);
        jSONObject.put("lock_screen_signal", jSONObjectM98976d);
        if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(str)) {
            jSONObject.put("click_signal", C21204t0.m98978f(null, this.f78888b, this.f78896j, this.f78895i));
        }
        return px1Var.m54461c(str, jSONObject);
    }

    /* JADX INFO: renamed from: L6 */
    public final /* synthetic */ void m75026L6(px1[] px1VarArr) {
        px1 px1Var = px1VarArr[0];
        if (px1Var != null) {
            this.f78891e.m56025c(jf4.m51318a(px1Var));
        }
    }

    /* JADX INFO: renamed from: M6 */
    public final /* synthetic */ void m75027M6(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (m75017C6((Uri) it.next())) {
                this.f78905s.getAndIncrement();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: O6 */
    public final /* synthetic */ Context m75028O6() {
        return this.f78888b;
    }

    /* JADX INFO: renamed from: P6 */
    public final /* synthetic */ p22 m75029P6() {
        return this.f78897k;
    }

    @Override // com.google.android.gms.internal.ads.gp0
    @SuppressLint({"AddJavascriptInterface"})
    /* JADX INFO: renamed from: W */
    public final void mo49817W(InterfaceC19071a interfaceC19071a) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44073pb)).booleanValue()) {
            s30 s30Var = b40.f43546L8;
            if (!((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                m75046t6();
            }
            WebView webView = (WebView) BinderC19072b.m92463z0(interfaceC19071a);
            if (webView == null) {
                int i10 = C21183m1.f102850b;
                C0195o.m904c("The webView cannot be null.");
                return;
            }
            C14255b c14255b = this.f78886F;
            C14294p0 c14294p0 = new C14294p0(webView, c14255b, kq0.f51522f);
            webView.addJavascriptInterface(new C14252a(webView, this.f78889c, this.f78897k, this.f78898l, this.f78890d, this.f78885E, c14255b, c14294p0), "gmaSdk");
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44253zb)).booleanValue()) {
                C19070s.m92446l().m57517r();
            }
            if (((Boolean) j60.f50652c.m53280e()).booleanValue()) {
                c14255b.m74977a(webView);
                if (((Boolean) j60.f50653d.m53280e()).booleanValue()) {
                    c14294p0.m75004b();
                }
            }
            if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                m75046t6();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.gp0
    /* JADX INFO: renamed from: W4 */
    public final void mo49818W4(List list, InterfaceC19071a interfaceC19071a, sk0 sk0Var) {
        m75044r6(list, interfaceC19071a, sk0Var, true);
    }

    @Override // com.google.android.gms.internal.ads.gp0
    /* JADX INFO: renamed from: X1 */
    public final void mo49819X1(zzcax zzcaxVar) {
        this.f78894h = zzcaxVar;
        this.f78891e.m56023a(1);
    }

    /* JADX INFO: renamed from: b6 */
    public final /* synthetic */ nd3 m75030b6() {
        return this.f78898l;
    }

    @Override // com.google.android.gms.internal.ads.gp0
    /* JADX INFO: renamed from: c5 */
    public final void mo49820c5(List list, InterfaceC19071a interfaceC19071a, sk0 sk0Var) {
        m75045s6(list, interfaceC19071a, sk0Var, true);
    }

    /* JADX INFO: renamed from: c6 */
    public final /* synthetic */ boolean m75031c6() {
        return this.f78899m;
    }

    /* JADX INFO: renamed from: d6 */
    public final /* synthetic */ boolean m75032d6() {
        return this.f78900n;
    }

    /* JADX INFO: renamed from: e6 */
    public final /* synthetic */ boolean m75033e6() {
        return this.f78901o;
    }

    /* JADX INFO: renamed from: f6 */
    public final /* synthetic */ boolean m75034f6() {
        return this.f78902p;
    }

    /* JADX INFO: renamed from: g6 */
    public final /* synthetic */ String m75035g6() {
        return this.f78903q;
    }

    /* JADX INFO: renamed from: h6 */
    public final /* synthetic */ String m75036h6() {
        return this.f78904r;
    }

    /* JADX INFO: renamed from: i6 */
    public final /* synthetic */ AtomicInteger m75037i6() {
        return this.f78905s;
    }

    /* JADX INFO: renamed from: j6 */
    public final /* synthetic */ VersionInfoParcel m75038j6() {
        return this.f78906t;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:18:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e0  */
    @Override // com.google.android.gms.internal.ads.gp0
    /* JADX INFO: renamed from: k1 */
    public final void mo48803k1(InterfaceC19071a interfaceC19071a, final zzcfu zzcfuVar, dp0 dp0Var) {
        InterfaceFutureC16850n interfaceFutureC16850nM51318a;
        InterfaceFutureC16850n interfaceFutureC16850nM51320c;
        InterfaceFutureC16850n interfaceFutureC16850nM51320c2;
        final Bundle bundle = new Bundle();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue()) {
            bundle.putLong(s12.PUBLIC_API_CALL.m55406a(), zzcfuVar.zzd.zzz);
            bundle.putLong(s12.DYNAMITE_ENTER.m55406a(), C19070s.m92449o().mo89628b());
        }
        this.f78888b = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44083q3)).booleanValue()) {
            C19466x.m93624c();
        }
        xa3 xa3VarM57782f = xa3.m57782f(this.f78888b, 22);
        xa3VarM57782f.mo48174k();
        if ("UNKNOWN".equals(zzcfuVar.zzb)) {
            List arrayList = new ArrayList();
            s30 s30Var = b40.f43563M8;
            if (!((String) C19327a0.m93451c().m58502d(s30Var)).isEmpty()) {
                arrayList = Arrays.asList(((String) C19327a0.m93451c().m58502d(s30Var)).split(SystemInfoUtil.COMMA));
            }
            if (arrayList.contains(C14272g1.m74998c(zzcfuVar.zzd))) {
                interfaceFutureC16850nM51320c2 = jf4.m51320c(new IllegalArgumentException("Unknown format is no longer supported."));
                interfaceFutureC16850nM51320c = jf4.m51320c(new IllegalArgumentException("Unknown format is no longer supported."));
            } else {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43703Uc)).booleanValue()) {
                    tf4 tf4Var = kq0.f51517a;
                    interfaceFutureC16850nM51318a = tf4Var.submit(new Callable() { // from class: he.q
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return this.f78871a.m75018D6(zzcfuVar, bundle);
                        }
                    });
                    try {
                        interfaceFutureC16850nM51320c = jf4.m51327j(interfaceFutureC16850nM51318a, new pe4() { // from class: he.e
                            @Override // com.google.android.gms.internal.ads.pe4
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                                return ((AbstractC14278i1) obj).mo50559a();
                            }
                        }, tf4Var);
                    } catch (NullPointerException e10) {
                        interfaceFutureC16850nM51320c = jf4.m51320c(e10);
                    }
                } else {
                    AbstractC14278i1 abstractC14278i1M75049w6 = m75049w6(this.f78888b, zzcfuVar.zza, zzcfuVar.zzb, zzcfuVar.zzc, zzcfuVar.zzd, bundle);
                    interfaceFutureC16850nM51318a = jf4.m51318a(abstractC14278i1M75049w6);
                    try {
                        interfaceFutureC16850nM51320c = abstractC14278i1M75049w6.mo50559a();
                    } catch (NullPointerException e11) {
                        interfaceFutureC16850nM51320c = jf4.m51320c(e11);
                    }
                }
                interfaceFutureC16850nM51320c2 = interfaceFutureC16850nM51318a;
            }
        } else {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43703Uc)).booleanValue()) {
                tf4 tf4Var2 = kq0.f51517a;
                interfaceFutureC16850nM51318a = tf4Var2.submit(new Callable() { // from class: he.q
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return this.f78871a.m75018D6(zzcfuVar, bundle);
                    }
                });
                interfaceFutureC16850nM51320c = jf4.m51327j(interfaceFutureC16850nM51318a, new pe4() { // from class: he.e
                    @Override // com.google.android.gms.internal.ads.pe4
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                        return ((AbstractC14278i1) obj).mo50559a();
                    }
                }, tf4Var2);
            } else {
                AbstractC14278i1 abstractC14278i1M75049w7 = m75049w6(this.f78888b, zzcfuVar.zza, zzcfuVar.zzb, zzcfuVar.zzc, zzcfuVar.zzd, bundle);
                interfaceFutureC16850nM51318a = jf4.m51318a(abstractC14278i1M75049w7);
                interfaceFutureC16850nM51320c = abstractC14278i1M75049w7.mo50559a();
            }
            interfaceFutureC16850nM51320c2 = interfaceFutureC16850nM51318a;
        }
        jf4.m51336s(interfaceFutureC16850nM51320c, new C14281j1(this, interfaceFutureC16850nM51320c2, zzcfuVar, dp0Var, xa3VarM57782f), this.f78887a.mo46771j());
    }

    /* JADX INFO: renamed from: k6 */
    public final /* synthetic */ String m75039k6() {
        return this.f78907u;
    }

    /* JADX INFO: renamed from: l6 */
    public final /* synthetic */ void m75040l6(String str) {
        this.f78907u = str;
    }

    /* JADX INFO: renamed from: m6 */
    public final /* synthetic */ String m75041m6() {
        return this.f78908v;
    }

    /* JADX INFO: renamed from: n6 */
    public final /* synthetic */ AtomicBoolean m75042n6() {
        return this.f78882B;
    }

    /* JADX INFO: renamed from: o6 */
    public final /* synthetic */ AtomicInteger m75043o6() {
        return this.f78883C;
    }

    @Override // com.google.android.gms.internal.ads.gp0
    /* JADX INFO: renamed from: q1 */
    public final void mo49821q1(List list, InterfaceC19071a interfaceC19071a, sk0 sk0Var) {
        m75045s6(list, interfaceC19071a, sk0Var, false);
    }

    /* JADX INFO: renamed from: r6 */
    public final void m75044r6(final List list, final InterfaceC19071a interfaceC19071a, sk0 sk0Var, boolean z10) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43580N8)).booleanValue()) {
            try {
                sk0Var.mo54721n("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e10) {
                int i10 = C21183m1.f102850b;
                C0195o.m905d("", e10);
                return;
            }
        }
        tf4 tf4Var = this.f78892f;
        InterfaceFutureC16850n interfaceFutureC16850nSubmit = tf4Var.submit(new Callable() { // from class: he.f
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f78813a.m75019E6(list, interfaceC19071a);
            }
        });
        if (m75014y6()) {
            interfaceFutureC16850nSubmit = jf4.m51327j(interfaceFutureC16850nSubmit, new pe4() { // from class: he.h
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    return this.f78829a.m75020F6((ArrayList) obj);
                }
            }, tf4Var);
        } else {
            int i11 = C21183m1.f102850b;
            C0195o.m906e("Asset view map is empty.");
        }
        jf4.m51336s(interfaceFutureC16850nSubmit, new C14284k1(this, sk0Var, z10), this.f78887a.mo46771j());
    }

    /* JADX INFO: renamed from: s6 */
    public final void m75045s6(List list, final InterfaceC19071a interfaceC19071a, sk0 sk0Var, boolean z10) {
        InterfaceFutureC16850n interfaceFutureC16850nSubmit;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43580N8)).booleanValue()) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("The updating URL feature is not enabled.");
            try {
                sk0Var.mo54721n("The updating URL feature is not enabled.");
                return;
            } catch (RemoteException e10) {
                C0195o.m905d("", e10);
                return;
            }
        }
        Iterator it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (m75017C6((Uri) it.next())) {
                i11++;
            }
        }
        if (i11 > 1) {
            String strValueOf = String.valueOf(list);
            int i12 = C21183m1.f102850b;
            C0195o.m907f("Multiple google urls found: ".concat(strValueOf));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            final Uri uri = (Uri) it2.next();
            if (m75017C6(uri)) {
                tf4 tf4Var = this.f78892f;
                interfaceFutureC16850nSubmit = tf4Var.submit(new Callable() { // from class: he.i
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return this.f78832a.m75021G6(uri, interfaceC19071a);
                    }
                });
                if (m75014y6()) {
                    interfaceFutureC16850nSubmit = jf4.m51327j(interfaceFutureC16850nSubmit, new pe4() { // from class: he.j
                        @Override // com.google.android.gms.internal.ads.pe4
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                            return this.f78837a.m75022H6((Uri) obj);
                        }
                    }, tf4Var);
                } else {
                    int i13 = C21183m1.f102850b;
                    C0195o.m906e("Asset view map is empty.");
                }
            } else {
                String strValueOf2 = String.valueOf(uri);
                int i14 = C21183m1.f102850b;
                C0195o.m907f("Not a Google URL: ".concat(strValueOf2));
                interfaceFutureC16850nSubmit = jf4.m51318a(uri);
            }
            arrayList.add(interfaceFutureC16850nSubmit);
        }
        jf4.m51336s(jf4.m51330m(arrayList), new C14258c(this, sk0Var, z10), this.f78887a.mo46771j());
    }

    /* JADX INFO: renamed from: t6 */
    public final void m75046t6() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44091qb)).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44145tb)).booleanValue()) {
                return;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44217xb)).booleanValue() && this.f78881A.getAndSet(true)) {
                return;
            }
            m75048w();
        }
    }

    /* JADX INFO: renamed from: u6, reason: merged with bridge method [inline-methods] */
    public final void m75048w() {
        BinderC14297r binderC14297r;
        InterfaceFutureC16850n interfaceFutureC16850nM51320c;
        if (((Boolean) j60.f50654e.m53280e()).booleanValue()) {
            this.f78885E.m75054a();
            return;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43703Uc)).booleanValue()) {
            interfaceFutureC16850nM51320c = jf4.m51323f(new oe4() { // from class: he.k
                @Override // com.google.android.gms.internal.ads.oe4
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceFutureC16850n mo46656k() {
                    return this.f78844a.m75023I6();
                }
            }, kq0.f51517a);
            binderC14297r = this;
        } else {
            try {
                binderC14297r = this;
                try {
                    interfaceFutureC16850nM51320c = binderC14297r.m75049w6(this.f78888b, null, EnumC16748c.BANNER.name(), null, null, new Bundle()).mo50559a();
                } catch (NullPointerException e10) {
                    e = e10;
                    interfaceFutureC16850nM51320c = jf4.m51320c(e);
                }
            } catch (NullPointerException e11) {
                e = e11;
                binderC14297r = this;
            }
        }
        jf4.m51336s(interfaceFutureC16850nM51320c, new C14261d(this), binderC14297r.f78887a.mo46771j());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX INFO: renamed from: w6 */
    public final AbstractC14278i1 m75049w6(Context context, String str, String str2, zzr zzrVar, zzm zzmVar, Bundle bundle) {
        s53 s53Var = new s53();
        if ("REWARDED".equals(str2)) {
            s53Var.m55462M().m49059a(2);
        } else if ("REWARDED_INTERSTITIAL".equals(str2)) {
            s53Var.m55462M().m49059a(3);
        }
        InterfaceC14275h1 interfaceC14275h1Mo46755A = this.f78887a.mo46755A();
        zd1 zd1Var = new zd1();
        zd1Var.m58620a(context);
        if (str == null) {
            str = "adUnitId";
        }
        s53Var.m55459J(str);
        if (zzmVar == null) {
            zzmVar = new C19447t4().m93585a();
        }
        s53Var.m55450A(zzmVar);
        if (zzrVar == null) {
            switch (str2) {
                case "NATIVE":
                    zzrVar = zzr.zzb();
                    break;
                case "APP_OPEN_AD":
                    zzrVar = zzr.zzd();
                    break;
                case "REWARDED":
                case "REWARDED_INTERSTITIAL":
                    zzrVar = zzr.zzc();
                    break;
                case "BANNER":
                    zzrVar = new zzr(context, C16756i.f87008j);
                    break;
                default:
                    zzrVar = new zzr();
                    break;
            }
        }
        s53Var.m55455F(zzrVar);
        s53Var.m55473X(true);
        s53Var.m55474Y(bundle);
        zd1Var.m58621b(s53Var.m55478b());
        interfaceC14275h1Mo46755A.mo50143b(zd1Var.m58624e());
        C14303u c14303u = new C14303u();
        c14303u.m75052a(str2);
        interfaceC14275h1Mo46755A.mo50142a(new C14305v(c14303u, null));
        new wk1();
        return interfaceC14275h1Mo46755A.mo50144k();
    }

    /* JADX INFO: renamed from: x6 */
    public final InterfaceFutureC16850n m75050x6(final String str) {
        final px1[] px1VarArr = new px1[1];
        InterfaceFutureC16850n interfaceFutureC16850nM56024b = this.f78891e.m56024b();
        pe4 pe4Var = new pe4() { // from class: he.p
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f78862a.m75025K6(px1VarArr, str, (px1) obj);
            }
        };
        tf4 tf4Var = this.f78892f;
        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(interfaceFutureC16850nM56024b, pe4Var, tf4Var);
        interfaceFutureC16850nM51327j.mo245e(new Runnable() { // from class: he.g
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f78825a.m75026L6(px1VarArr);
            }
        }, tf4Var);
        return (ze4) jf4.m51324g((ze4) jf4.m51328k((ze4) jf4.m51326i(ze4.m58686C(interfaceFutureC16850nM51327j), ((Integer) C19327a0.m93451c().m58502d(b40.f43597O8)).intValue(), TimeUnit.MILLISECONDS, this.f78893g), new x54() { // from class: he.n
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                List list = BinderC14297r.f78877G;
                return ((JSONObject) obj).optString("nas");
            }
        }, tf4Var), Exception.class, new x54() { // from class: he.o
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                List list = BinderC14297r.f78877G;
                int i10 = C21183m1.f102850b;
                C0195o.m905d("", (Exception) obj);
                return null;
            }
        }, tf4Var);
    }

    @Override // com.google.android.gms.internal.ads.gp0
    public final void zzf(InterfaceC19071a interfaceC19071a) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43580N8)).booleanValue()) {
            MotionEvent motionEvent = (MotionEvent) BinderC19072b.m92463z0(interfaceC19071a);
            zzcax zzcaxVar = this.f78894h;
            this.f78895i = C21204t0.m98980h(motionEvent, zzcaxVar == null ? null : zzcaxVar.zza);
            if (motionEvent.getAction() == 0) {
                this.f78896j = this.f78895i;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            Point point = this.f78895i;
            motionEventObtain.setLocation(point.x, point.y);
            this.f78889c.m49853c(motionEventObtain);
            motionEventObtain.recycle();
        }
    }
}
