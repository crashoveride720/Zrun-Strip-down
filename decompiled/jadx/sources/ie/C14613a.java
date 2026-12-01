package ie;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.s30;
import com.google.android.gms.internal.ads.y64;
import com.umeng.analytics.pro.C11807bt;
import ge.C13943a;
import java.util.List;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: renamed from: ie.a */
/* JADX INFO: loaded from: classes3.dex */
public class C14613a {

    /* JADX INFO: renamed from: a */
    public final Context f80039a;

    /* JADX INFO: renamed from: b */
    public final String f80040b;

    /* JADX INFO: renamed from: c */
    public final String f80041c;

    /* JADX INFO: renamed from: d */
    public final PackageInfo f80042d;

    /* JADX INFO: renamed from: e */
    public final String f80043e;

    /* JADX INFO: renamed from: f */
    public final C13943a f80044f;

    public C14613a(Context context, VersionInfoParcel versionInfoParcel, PackageInfo packageInfo, String str, C13943a c13943a) {
        this.f80039a = context;
        this.f80040b = context.getPackageName();
        this.f80041c = versionInfoParcel.afmaVersion;
        this.f80042d = packageInfo;
        this.f80043e = str;
        this.f80044f = c13943a;
    }

    /* JADX INFO: renamed from: a */
    public void m76124a(Map<String, String> map) {
        PackageInfo packageInfo;
        map.put("s", "gmob_sdk");
        map.put(C11807bt.f67027aK, "3");
        map.put(C11807bt.f67116x, Build.VERSION.RELEASE);
        map.put("api_v", Build.VERSION.SDK);
        C19070s.m92441g();
        map.put("device", C21148d2.m98821e0());
        map.put("app", this.f80040b);
        C19070s.m92441g();
        Context context = this.f80039a;
        map.put("is_lite_sdk", true != C21148d2.m98826h(context) ? "0" : "1");
        s30 s30Var = b40.f43792a;
        List listM55961f = C19327a0.m93450b().m55961f();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43837c8)).booleanValue()) {
            listM55961f.addAll(C19070s.m92446l().m57519t().mo98911L0().m55213h());
        }
        map.put("e", TextUtils.join(SystemInfoUtil.COMMA, listM55961f));
        map.put("sdkVersion", this.f80041c);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43932hd)).booleanValue()) {
            C19070s.m92441g();
            map.put("is_bstar", true != C21148d2.m98820e(context) ? "0" : "1");
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43876eb)).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44047o3)).booleanValue()) {
                map.put("plugin", y64.m58145a(C19070s.m92446l().m57525z()));
            }
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44075pd)).booleanValue()) {
            map.put("uev", y64.m58145a(this.f80043e));
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43922h3)).booleanValue()) {
            map.put("mem_tier", this.f80044f.m73766a().name());
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43940i3)).booleanValue()) {
            map.put("proc_tier", this.f80044f.m73767b().name());
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43957j3)).booleanValue() || (packageInfo = this.f80042d) == null) {
            return;
        }
        map.put("vc", String.valueOf(packageInfo.versionCode));
        map.put("vn", String.valueOf(packageInfo.versionName));
    }
}
