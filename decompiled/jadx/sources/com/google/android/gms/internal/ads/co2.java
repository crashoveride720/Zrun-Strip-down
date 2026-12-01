package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzm;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class co2 implements vw2 {

    /* JADX INFO: renamed from: a */
    public final t53 f45430a;

    /* JADX INFO: renamed from: b */
    public final long f45431b;

    /* JADX INFO: renamed from: c */
    public final long f45432c;

    public co2(t53 t53Var, long j10, long j11) {
        this.f45430a = t53Var;
        this.f45431b = j10;
        this.f45432c = j11;
    }

    @Override // com.google.android.gms.internal.ads.vw2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46581a(Object obj) {
        Bundle bundle = (Bundle) obj;
        t53 t53Var = this.f45430a;
        zzm zzmVar = t53Var.f56827d;
        bundle.putInt("http_timeout_millis", zzmVar.zzw);
        bundle.putString("slotname", t53Var.f56830g);
        int i10 = t53Var.f56839p.f48157a;
        if (i10 == 0) {
            throw null;
        }
        int i11 = i10 - 1;
        if (i11 == 1) {
            bundle.putBoolean("is_new_rewarded", true);
        } else if (i11 == 2) {
            bundle.putBoolean("is_rewarded_interstitial", true);
        }
        long j10 = this.f45431b;
        bundle.putLong("start_signals_timestamp", j10);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43400Cf)).booleanValue()) {
            bundle.putLong("tsi", j10 - this.f45432c);
        }
        i63.m50618d(bundle, "is_sdk_preload", true, zzmVar.zzc());
        i63.m50616b(bundle, "prefetch_type", "zenith_v2", zzmVar.zzd());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
        long j11 = zzmVar.zzb;
        i63.m50616b(bundle, "cust_age", simpleDateFormat.format(new Date(j11)), j11 != -1);
        i63.m50620f(bundle, "extras", zzmVar.zzc);
        int i12 = zzmVar.zzd;
        i63.m50617c(bundle, "cust_gender", i12, i12 != -1);
        i63.m50621g(bundle, "kw", zzmVar.zze);
        int i13 = zzmVar.zzg;
        i63.m50617c(bundle, "tag_for_child_directed_treatment", i13, i13 != -1);
        if (zzmVar.zzf) {
            bundle.putBoolean("test_request", true);
        }
        bundle.putInt("ppt_p13n", zzmVar.zzy);
        int i14 = zzmVar.zza;
        i63.m50617c(bundle, "d_imp_hdr", 1, i14 >= 2 && zzmVar.zzh);
        String str = zzmVar.zzi;
        i63.m50616b(bundle, "ppid", str, i14 >= 2 && !TextUtils.isEmpty(str));
        Location location = zzmVar.zzk;
        if (location != null) {
            float accuracy = location.getAccuracy() * 1000.0f;
            long time = location.getTime() * 1000;
            double latitude = location.getLatitude() * 1.0E7d;
            double longitude = 1.0E7d * location.getLongitude();
            Bundle bundle2 = new Bundle();
            bundle2.putFloat("radius", accuracy);
            bundle2.putLong("lat", (long) latitude);
            bundle2.putLong("long", (long) longitude);
            bundle2.putLong("time", time);
            bundle.putBundle("uule", bundle2);
        }
        i63.m50619e(bundle, "url", zzmVar.zzl);
        i63.m50621g(bundle, "neighboring_content_urls", zzmVar.zzv);
        i63.m50620f(bundle, "custom_targeting", zzmVar.zzn);
        i63.m50621g(bundle, "category_exclusions", zzmVar.zzo);
        i63.m50619e(bundle, "request_agent", zzmVar.zzp);
        i63.m50619e(bundle, "request_pkg", zzmVar.zzq);
        i63.m50618d(bundle, "is_designed_for_families", zzmVar.zzr, i14 >= 7);
        if (i14 >= 8) {
            int i15 = zzmVar.zzt;
            i63.m50617c(bundle, "tag_for_under_age_of_consent", i15, i15 != -1);
            i63.m50619e(bundle, "max_ad_content_rating", zzmVar.zzu);
        }
        int i16 = zzmVar.zzB;
        i63.m50617c(bundle, "tfat", i16, i16 != -1);
        Bundle bundle3 = t53Var.f56828e;
        i63.m50622h(bundle, "plcs", Integer.valueOf(bundle3.getInt("plcs")));
        i63.m50622h(bundle, "plbs", Integer.valueOf(bundle3.getInt("plbs")));
        i63.m50619e(bundle, "plid", bundle3.getString("plid"));
        i63.m50617c(bundle, "s2s_rr", 1, t53Var.f56845v && !(zzmVar.zzs == null && zzmVar.zzx == null));
    }
}
