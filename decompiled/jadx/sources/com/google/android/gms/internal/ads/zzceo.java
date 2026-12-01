package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p781zd.C21195q0;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzceo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzceo> CREATOR = new fo0();
    public final String zza;
    public final String zzb;
    public final boolean zzc;
    public final boolean zzd;
    public final List zze;
    public final boolean zzf;
    public final boolean zzg;
    public final List zzh;

    public zzceo(String str, String str2, boolean z10, boolean z11, List list, boolean z12, boolean z13, List list2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = z10;
        this.zzd = z11;
        this.zze = list;
        this.zzf = z12;
        this.zzg = z13;
        this.zzh = list2 == null ? new ArrayList() : list2;
    }

    public static zzceo zza(JSONObject jSONObject) throws JSONException {
        return new zzceo(jSONObject.optString("click_string", ""), jSONObject.optString("report_url", ""), jSONObject.optBoolean("rendered_ad_enabled", false), jSONObject.optBoolean("non_malicious_reporting_enabled", false), C21195q0.m98951a(jSONObject.optJSONArray("allowed_headers"), null), jSONObject.optBoolean("protection_enabled", false), jSONObject.optBoolean("malicious_reporting_enabled", false), C21195q0.m98951a(jSONObject.optJSONArray("webview_permissions"), null));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 2, str, false);
        C17456b.m85402y(parcel, 3, this.zzb, false);
        C17456b.m85384g(parcel, 4, this.zzc);
        C17456b.m85384g(parcel, 5, this.zzd);
        C17456b.m85371A(parcel, 6, this.zze, false);
        C17456b.m85384g(parcel, 7, this.zzf);
        C17456b.m85384g(parcel, 8, this.zzg);
        C17456b.m85371A(parcel, 9, this.zzh, false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
