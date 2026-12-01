package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcdf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcdf> CREATOR = new ym0();
    public final String zza;
    public final int zzb;

    public zzcdf(String str, int i10) {
        this.zza = str;
        this.zzb = i10;
    }

    public static zzcdf zza(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        return new zzcdf(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzcdf)) {
            return false;
        }
        zzcdf zzcdfVar = (zzcdf) obj;
        return Objects.equals(this.zza, zzcdfVar.zza) && Integer.valueOf(this.zzb).equals(Integer.valueOf(zzcdfVar.zzb));
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Integer.valueOf(this.zzb));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 2, str, false);
        C17456b.m85393p(parcel, 3, this.zzb);
        C17456b.m85379b(parcel, iM85378a);
    }
}
