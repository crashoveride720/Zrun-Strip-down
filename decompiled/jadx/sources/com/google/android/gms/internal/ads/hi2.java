package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public abstract class hi2 implements ef2 {
    /* JADX INFO: renamed from: d */
    public static Bundle m50364d(Bundle bundle) {
        return bundle == null ? new Bundle() : new Bundle(bundle);
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46986a(l53 l53Var, z43 z43Var) {
        JSONObject jSONObject = z43Var.f60783v;
        String strOptString = jSONObject.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "");
        t53 t53Var = l53Var.f51865a.f49108a;
        s53 s53Var = new s53();
        s53Var.m55476a(t53Var);
        s53Var.m55459J(strOptString);
        s53Var.m55479b0(true);
        zzm zzmVar = t53Var.f56827d;
        Bundle bundleM50364d = m50364d(zzmVar.zzm);
        Bundle bundleM50364d2 = m50364d(bundleM50364d.getBundle("com.google.ads.mediation.admob.AdMobAdapter"));
        bundleM50364d2.putInt("gw", 1);
        String strOptString2 = jSONObject.optString("mad_hac", null);
        if (strOptString2 != null) {
            bundleM50364d2.putString("mad_hac", strOptString2);
        }
        String strOptString3 = jSONObject.optString("adJson", null);
        if (strOptString3 != null) {
            bundleM50364d2.putString("_ad", strOptString3);
        }
        bundleM50364d2.putBoolean("_noRefresh", true);
        JSONObject jSONObject2 = z43Var.f60709D;
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString4 = jSONObject2.optString(next, null);
            if (next != null) {
                bundleM50364d2.putString(next, strOptString4);
            }
        }
        bundleM50364d.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundleM50364d2);
        s53Var.m55450A(new zzm(zzmVar.zza, zzmVar.zzb, bundleM50364d2, zzmVar.zzd, zzmVar.zze, zzmVar.zzf, zzmVar.zzg, zzmVar.zzh, zzmVar.zzi, zzmVar.zzj, zzmVar.zzk, zzmVar.zzl, bundleM50364d, zzmVar.zzn, zzmVar.zzo, zzmVar.zzp, zzmVar.zzq, zzmVar.zzr, zzmVar.zzs, zzmVar.zzt, zzmVar.zzu, zzmVar.zzv, zzmVar.zzw, zzmVar.zzx, zzmVar.zzy, zzmVar.zzz, zzmVar.zzA, zzmVar.zzB));
        s53Var.m55481c0(z43Var.f60724K0);
        t53 t53VarM55478b = s53Var.m55478b();
        Bundle bundle = new Bundle();
        c53 c53Var = l53Var.f51866b.f51171b;
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("nofill_urls", new ArrayList<>(c53Var.f45116a));
        bundle2.putInt("refresh_interval", c53Var.f45118c);
        bundle2.putString("gws_query_id", c53Var.f45117b);
        bundle.putBundle("parent_common_config", bundle2);
        String str = t53Var.f56830g;
        Bundle bundle3 = new Bundle();
        bundle3.putString("initial_ad_unit_id", str);
        bundle3.putString("allocation_id", z43Var.f60785w);
        bundle3.putString("ad_source_name", z43Var.f60713F);
        bundle3.putStringArrayList("click_urls", new ArrayList<>(z43Var.f60745c));
        bundle3.putStringArrayList("imp_urls", new ArrayList<>(z43Var.f60747d));
        bundle3.putStringArrayList("manual_tracking_urls", new ArrayList<>(z43Var.f60771p));
        bundle3.putStringArrayList("fill_urls", new ArrayList<>(z43Var.f60765m));
        bundle3.putStringArrayList("video_start_urls", new ArrayList<>(z43Var.f60753g));
        bundle3.putStringArrayList("video_reward_urls", new ArrayList<>(z43Var.f60755h));
        bundle3.putStringArrayList("video_complete_urls", new ArrayList<>(z43Var.f60757i));
        bundle3.putString("transaction_id", z43Var.f60759j);
        bundle3.putString("valid_from_timestamp", z43Var.f60761k);
        bundle3.putBoolean("is_closable_area_disabled", z43Var.f60730P);
        bundle3.putString("recursive_server_response_data", z43Var.f60770o0);
        bundle3.putBoolean("is_analytics_logging_enabled", z43Var.f60737W);
        zzcdf zzcdfVar = z43Var.f60763l;
        if (zzcdfVar != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt("rb_amount", zzcdfVar.zzb);
            bundle4.putString("rb_type", zzcdfVar.zza);
            bundle3.putParcelableArray("rewards", new Bundle[]{bundle4});
        }
        bundle.putBundle("parent_ad_config", bundle3);
        return mo49268c(t53VarM55478b, bundle, z43Var, l53Var);
    }

    @Override // com.google.android.gms.internal.ads.ef2
    /* JADX INFO: renamed from: b */
    public final boolean mo46987b(l53 l53Var, z43 z43Var) {
        return !TextUtils.isEmpty(z43Var.f60783v.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, ""));
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceFutureC16850n mo49268c(t53 t53Var, Bundle bundle, z43 z43Var, l53 l53Var);
}
