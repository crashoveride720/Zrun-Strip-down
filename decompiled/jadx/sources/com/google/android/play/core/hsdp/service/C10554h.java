package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import bf.InterfaceC1595g;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import java.util.List;
import java.util.Map;
import p372hg.AbstractC14318b;
import p372hg.C14320c;
import p372hg.C14338l;
import p372hg.C14351r0;
import p372hg.C14354t;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.play.core.hsdp.service.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C10554h implements InterfaceC10547a {

    /* JADX INFO: renamed from: a */
    public final Context f64003a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1595g f64004b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1595g f64005c;

    /* JADX INFO: renamed from: d */
    public final boolean f64006d;

    /* JADX INFO: renamed from: e */
    public final boolean f64007e;

    /* JADX INFO: renamed from: f */
    public final boolean f64008f;

    /* JADX INFO: renamed from: g */
    public final C14354t f64009g;

    /* JADX INFO: renamed from: h */
    public Application.ActivityLifecycleCallbacks f64010h;

    public C10554h(Context context, InterfaceC1595g interfaceC1595g, InterfaceC1595g interfaceC1595g2, boolean z10, boolean z11, boolean z12) {
        boolean z13 = false;
        if (z12 && (context instanceof Activity)) {
            z13 = true;
        }
        C14354t c14354t = context instanceof Activity ? new C14354t((Activity) context) : null;
        this.f64010h = null;
        this.f64003a = context;
        this.f64004b = interfaceC1595g;
        this.f64005c = interfaceC1595g2;
        this.f64006d = z10;
        this.f64007e = z11;
        this.f64008f = z13;
        this.f64009g = c14354t;
    }

    /* JADX INFO: renamed from: f */
    public static void m61622f(String str, InterfaceC10547a.a aVar, Map map, InterfaceC10557k interfaceC10557k, Activity activity) {
        interfaceC10557k.mo61629a(str, C14320c.m75094c(activity), C14320c.m75093b(activity), aVar, map);
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a
    /* JADX INFO: renamed from: a */
    public final void mo61584a(String str, String str2, InterfaceC10547a.a aVar, Map<String, String> map, boolean z10) throws PackageManager.NameNotFoundException {
        Context context = this.f64003a;
        Intent intentM75117b = C14351r0.m75117b(str, str2, context.getPackageName(), map);
        if (!this.f64007e) {
            Activity activity = (Activity) context;
            if (this.f64009g == null) {
                C18248r0.m88772a("hsdpLoadingPanel cannot be null when using activity-based HSDP.");
                return;
            }
            intentM75117b.addFlags(536870912);
            intentM75117b.addFlags(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
            if (activity.getPackageManager().resolveActivity(intentM75117b, 65536) != null) {
                m61624e();
                Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity found.");
                activity.startActivityForResult(intentM75117b, 0);
                aVar.mo61588a();
                m61622f(str, aVar, map, (InterfaceC10557k) this.f64004b.mo8288k(), activity);
                return;
            }
            if (!this.f64006d) {
                activity.startActivityForResult(C14351r0.m75116a(str, str2, map), 0);
                return;
            } else {
                Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity not found. Ignoring error and still showing HPOA affordance.");
                m61622f(str, aVar, map, (InterfaceC10557k) this.f64004b.mo8288k(), activity);
                return;
            }
        }
        Uri data = intentM75117b.getData();
        if (data == null) {
            Bundle bundle = new Bundle();
            bundle.putString("errorMessage", "Deeplink URL is null.");
            aVar.mo61587E(bundle);
            return;
        }
        String string = data.toString();
        if (context instanceof Activity) {
            InterfaceC1595g interfaceC1595g = this.f64005c;
            Activity activity2 = (Activity) context;
            if (!((InterfaceC10560n) interfaceC1595g.mo8288k()).mo61610G0()) {
                m61624e();
            }
            ((InterfaceC10560n) interfaceC1595g.mo8288k()).mo61614b(str, string, activity2.getWindow().getDecorView().getWindowToken(), C14320c.m75094c(activity2), C14320c.m75093b(activity2), z10, !this.f64008f ? new C10551e(this, aVar, activity2, str, str2, map) : new C10552f(this, aVar, activity2, str, str2, map));
            return;
        }
        Intent intent = new Intent(context, (Class<?>) HsdpShimActivity.class);
        intent.putExtra("target_package_name", str);
        intent.putExtra("referrer", str2);
        intent.putExtra("auto_trigger", z10);
        intent.putExtra("deeplink_url", string);
        if (map != null) {
            Bundle bundle2 = new Bundle();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle2.putString(entry.getKey(), entry.getValue());
            }
            intent.putExtra("extra_query_params_bundle", bundle2);
        }
        intent.addFlags(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
        intent.addFlags(268435456);
        Log.i("HsdpDeepLinkServiceImpl", "Starting HSDP Shim Activity.");
        context.startActivity(intent);
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a
    /* JADX INFO: renamed from: b */
    public final void mo61585b(List<AbstractC14318b> list, InterfaceC10547a.b bVar) {
        ((InterfaceC10560n) this.f64005c.mo8288k()).mo61613a(list, bVar);
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a
    /* JADX INFO: renamed from: c */
    public final void mo61586c(String str) {
        ((InterfaceC10560n) this.f64005c.mo8288k()).mo61609F(str);
        m61623d();
    }

    /* JADX INFO: renamed from: d */
    public final void m61623d() {
        if (this.f64008f) {
            Context context = this.f64003a;
            C14354t c14354t = this.f64009g;
            Activity activity = (Activity) context;
            if (c14354t == null) {
                C18248r0.m88772a("hsdpLoadingPanel cannot be null when loading panel is enabled.");
                return;
            }
            c14354t.m75121b();
            if (this.f64010h != null) {
                activity.getApplication().unregisterActivityLifecycleCallbacks(this.f64010h);
                this.f64010h = null;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m61624e() throws PackageManager.NameNotFoundException {
        if (this.f64008f) {
            Context context = this.f64003a;
            C14354t c14354t = this.f64009g;
            Activity activity = (Activity) context;
            if (c14354t == null) {
                C18248r0.m88772a("hsdpLoadingPanel cannot be null when enabling loading panel.");
                return;
            }
            if (c14354t.f79026c == null) {
                if (this.f64010h != null) {
                    activity.getApplication().unregisterActivityLifecycleCallbacks(this.f64010h);
                }
                this.f64010h = new C14338l(this, activity);
                activity.getApplication().registerActivityLifecycleCallbacks(this.f64010h);
                c14354t.m75122c();
            }
        }
    }
}
