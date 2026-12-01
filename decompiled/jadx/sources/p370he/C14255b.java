package p370he;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Base64;
import android.webkit.WebView;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.j60;
import com.google.android.gms.internal.ads.l30;
import com.google.android.gms.internal.ads.w94;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p641te.C18881c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p695w5.C19665f;
import p695w5.C19666g;

/* JADX INFO: renamed from: he.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C14255b {

    /* JADX INFO: renamed from: a */
    public final Context f78780a;

    /* JADX INFO: renamed from: b */
    public final ApplicationInfo f78781b;

    /* JADX INFO: renamed from: c */
    public final List f78782c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f78783d;

    /* JADX INFO: renamed from: e */
    public final JSONObject f78784e = new JSONObject();

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f78785f = new AtomicBoolean(false);

    public C14255b(Context context, l30 l30Var, List list, VersionInfoParcel versionInfoParcel) {
        this.f78780a = context;
        this.f78781b = context.getApplicationInfo();
        this.f78782c = list;
        this.f78783d = versionInfoParcel;
    }

    /* JADX INFO: renamed from: a */
    public final void m74977a(WebView webView) {
        if (this.f78785f.getAndSet(true)) {
            return;
        }
        PackageInfo packageInfoM91787f = null;
        try {
            ApplicationInfo applicationInfo = this.f78781b;
            if (applicationInfo != null) {
                packageInfoM91787f = C18881c.m91789a(this.f78780a).m91787f(applicationInfo.packageName, 0);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (packageInfoM91787f != null) {
            try {
                JSONObject jSONObject = this.f78784e;
                jSONObject.put("vc", packageInfoM91787f.versionCode);
                jSONObject.put("vnm", packageInfoM91787f.versionName);
            } catch (JSONException e10) {
                C19070s.m92446l().m57511l(e10, "PawAppSignalGenerator.initialize");
            }
        }
        ApplicationInfo applicationInfo2 = this.f78781b;
        if (applicationInfo2 != null) {
            this.f78784e.put("pn", applicationInfo2.packageName);
        }
        JSONObject jSONObject2 = this.f78784e;
        List list = this.f78782c;
        ArrayList arrayList = new ArrayList();
        for (String str : ((String) C19327a0.m93451c().m58502d(b40.f43396Cb)).split(SystemInfoUtil.COMMA, -1)) {
            if (list.contains(str)) {
                arrayList.add(str);
            }
        }
        jSONObject2.put("eid", arrayList);
        jSONObject2.put("js", this.f78783d.afmaVersion);
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject2.get(next);
            if (obj != null) {
                jSONObject2.put(next, Base64.encodeToString(obj.toString().getBytes(), 2));
            }
        }
        if (((Boolean) j60.f50651b.m53280e()).booleanValue() && C19666g.m94096a("DOCUMENT_START_SCRIPT") && webView != null) {
            C19665f.m94085a(webView, String.format(Locale.getDefault(), (String) C19327a0.m93451c().m58502d(b40.f43378Bb), m74978b()), w94.m57300r("*"));
        }
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m74978b() {
        if (!this.f78785f.get()) {
            m74977a(null);
        }
        return this.f78784e;
    }
}
