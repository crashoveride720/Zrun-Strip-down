package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import p781zd.C21183m1;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbic extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbic> CREATOR = new C8911dz();
    public final String zza;
    public final long zzb;
    public final String zzc;
    public final String zzd;
    public final String zze;
    public final Bundle zzf;
    public final boolean zzg;
    public long zzh;
    public String zzi;
    public int zzj;

    public zzbic(String str, long j10, String str2, String str3, String str4, Bundle bundle, boolean z10, long j11, String str5, int i10) {
        this.zza = str;
        this.zzb = j10;
        this.zzc = str2 == null ? "" : str2;
        this.zzd = str3 == null ? "" : str3;
        this.zze = str4 == null ? "" : str4;
        this.zzf = bundle == null ? new Bundle() : bundle;
        this.zzg = z10;
        this.zzh = j11;
        this.zzi = str5;
        this.zzj = i10;
    }

    public static zzbic zza(Uri uri) {
        try {
            if (!"gcache".equals(uri.getScheme())) {
                return null;
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() != 2) {
                int size = pathSegments.size();
                StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 51);
                sb2.append("Expected 2 path parts for namespace and id, found :");
                sb2.append(size);
                String string = sb2.toString();
                int i10 = C21183m1.f102850b;
                C0195o.m907f(string);
                return null;
            }
            String str = pathSegments.get(0);
            String str2 = pathSegments.get(1);
            String host = uri.getHost();
            String queryParameter = uri.getQueryParameter("url");
            boolean zEquals = "1".equals(uri.getQueryParameter("read_only"));
            String queryParameter2 = uri.getQueryParameter("expiration");
            long j10 = queryParameter2 == null ? 0L : Long.parseLong(queryParameter2);
            Bundle bundle = new Bundle();
            for (String str3 : uri.getQueryParameterNames()) {
                if (str3.startsWith("tag.")) {
                    bundle.putString(str3.substring(4), uri.getQueryParameter(str3));
                }
            }
            return new zzbic(queryParameter, j10, host, str, str2, bundle, zEquals, 0L, "", 0);
        } catch (NullPointerException e10) {
            e = e10;
            int i11 = C21183m1.f102850b;
            C0195o.m908g("Unable to parse Uri into cache offering.", e);
            return null;
        } catch (NumberFormatException e11) {
            e = e11;
            int i12 = C21183m1.f102850b;
            C0195o.m908g("Unable to parse Uri into cache offering.", e);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 2, str, false);
        C17456b.m85397t(parcel, 3, this.zzb);
        C17456b.m85402y(parcel, 4, this.zzc, false);
        C17456b.m85402y(parcel, 5, this.zzd, false);
        C17456b.m85402y(parcel, 6, this.zze, false);
        C17456b.m85386i(parcel, 7, this.zzf, false);
        C17456b.m85384g(parcel, 8, this.zzg);
        C17456b.m85397t(parcel, 9, this.zzh);
        C17456b.m85402y(parcel, 10, this.zzi, false);
        C17456b.m85393p(parcel, 11, this.zzj);
        C17456b.m85379b(parcel, iM85378a);
    }
}
