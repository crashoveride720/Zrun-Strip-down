package p657ud;

import ae.C0195o;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.client.zzft;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.q50;
import java.util.Map;
import java.util.TreeMap;
import p641te.C18881c;
import p781zd.C21145d;
import p781zd.C21183m1;

/* JADX INFO: renamed from: ud.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C19068q {

    /* JADX INFO: renamed from: a */
    public final Context f96686a;

    /* JADX INFO: renamed from: b */
    public final String f96687b;

    /* JADX INFO: renamed from: c */
    public final Map f96688c = new TreeMap();

    /* JADX INFO: renamed from: d */
    public String f96689d;

    /* JADX INFO: renamed from: e */
    public String f96690e;

    /* JADX INFO: renamed from: f */
    public final String f96691f;

    public C19068q(Context context, String str) {
        String strConcat;
        this.f96686a = context.getApplicationContext();
        this.f96687b = str;
        String packageName = context.getPackageName();
        try {
            String str2 = C18881c.m91789a(context).m91787f(context.getPackageName(), 0).versionName;
            StringBuilder sb2 = new StringBuilder(String.valueOf(packageName).length() + 1 + String.valueOf(str2).length());
            sb2.append(packageName);
            sb2.append("-");
            sb2.append(str2);
            strConcat = sb2.toString();
        } catch (PackageManager.NameNotFoundException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Unable to get package version name for reporting", e10);
            strConcat = String.valueOf(packageName).concat("-missing");
        }
        this.f96691f = strConcat;
    }

    /* JADX INFO: renamed from: a */
    public final String m92418a() {
        return this.f96690e;
    }

    /* JADX INFO: renamed from: b */
    public final String m92419b() {
        return this.f96689d;
    }

    /* JADX INFO: renamed from: c */
    public final String m92420c() {
        return this.f96687b;
    }

    /* JADX INFO: renamed from: d */
    public final String m92421d() {
        return this.f96691f;
    }

    /* JADX INFO: renamed from: e */
    public final Map m92422e() {
        return this.f96688c;
    }

    /* JADX INFO: renamed from: f */
    public final void m92423f(zzm zzmVar, VersionInfoParcel versionInfoParcel) {
        zzft zzftVar = zzmVar.zzj;
        if (zzftVar != null) {
            this.f96689d = zzftVar.zza;
        }
        Bundle bundle = zzmVar.zzm;
        Bundle bundle2 = bundle != null ? bundle.getBundle(AdMobAdapter.class.getName()) : null;
        if (bundle2 == null) {
            return;
        }
        String str = (String) q50.f54814c.m53280e();
        for (String str2 : bundle2.keySet()) {
            if (str.equals(str2)) {
                this.f96690e = bundle2.getString(str2);
            } else if (str2.startsWith("csa_")) {
                this.f96688c.put(str2.substring(4), bundle2.getString(str2));
            }
        }
        Map map = this.f96688c;
        map.put("SDKVersion", versionInfoParcel.afmaVersion);
        if (((Boolean) q50.f54812a.m53280e()).booleanValue()) {
            Bundle bundleM98794b = C21145d.m98794b(this.f96686a, (String) q50.f54813b.m53280e());
            for (String str3 : bundleM98794b.keySet()) {
                map.put(str3, bundleM98794b.get(str3).toString());
            }
        }
    }
}
