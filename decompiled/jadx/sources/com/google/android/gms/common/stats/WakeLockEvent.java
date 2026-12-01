package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.List;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new C8744c();
    final int zza;
    private final long zzb;
    private final int zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final int zzg;
    private final List zzh;
    private final String zzi;
    private final long zzj;
    private final int zzk;
    private final String zzl;
    private final float zzm;
    private final long zzn;
    private final boolean zzo;

    public WakeLockEvent(int i10, long j10, int i11, String str, int i12, List list, String str2, long j11, int i13, String str3, String str4, float f10, long j12, String str5, boolean z10) {
        this.zza = i10;
        this.zzb = j10;
        this.zzc = i11;
        this.zzd = str;
        this.zze = str3;
        this.zzf = str5;
        this.zzg = i12;
        this.zzh = list;
        this.zzi = str2;
        this.zzj = j11;
        this.zzk = i13;
        this.zzl = str4;
        this.zzm = f10;
        this.zzn = j12;
        this.zzo = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, this.zza);
        C17456b.m85397t(parcel, 2, this.zzb);
        C17456b.m85402y(parcel, 4, this.zzd, false);
        C17456b.m85393p(parcel, 5, this.zzg);
        C17456b.m85371A(parcel, 6, this.zzh, false);
        C17456b.m85397t(parcel, 8, this.zzj);
        C17456b.m85402y(parcel, 10, this.zze, false);
        C17456b.m85393p(parcel, 11, this.zzc);
        C17456b.m85402y(parcel, 12, this.zzi, false);
        C17456b.m85402y(parcel, 13, this.zzl, false);
        C17456b.m85393p(parcel, 14, this.zzk);
        C17456b.m85390m(parcel, 15, this.zzm);
        C17456b.m85397t(parcel, 16, this.zzn);
        C17456b.m85402y(parcel, 17, this.zzf, false);
        C17456b.m85384g(parcel, 18, this.zzo);
        C17456b.m85379b(parcel, iM85378a);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String zzc() {
        List list = this.zzh;
        String strJoin = list == null ? "" : TextUtils.join(SystemInfoUtil.COMMA, list);
        int i10 = this.zzk;
        String str = this.zze;
        String str2 = this.zzl;
        float f10 = this.zzm;
        String str3 = this.zzf;
        int i11 = this.zzg;
        String str4 = this.zzd;
        boolean z10 = this.zzo;
        int length = String.valueOf(str4).length() + 2 + String.valueOf(i11).length() + 1 + String.valueOf(strJoin).length() + 1 + String.valueOf(i10).length();
        if (str == null) {
            str = "";
        }
        int length2 = length + 1 + str.length() + 1;
        if (str2 == null) {
            str2 = "";
        }
        int length3 = length2 + str2.length() + 1 + String.valueOf(f10).length() + 1;
        String str5 = str3 != null ? str3 : "";
        StringBuilder sb2 = new StringBuilder(length3 + str5.length() + 1 + String.valueOf(z10).length());
        sb2.append("\t");
        sb2.append(str4);
        sb2.append("\t");
        sb2.append(i11);
        sb2.append("\t");
        sb2.append(strJoin);
        sb2.append("\t");
        sb2.append(i10);
        sb2.append("\t");
        sb2.append(str);
        sb2.append("\t");
        sb2.append(str2);
        sb2.append("\t");
        sb2.append(f10);
        sb2.append("\t");
        sb2.append(str5);
        sb2.append("\t");
        sb2.append(z10);
        return sb2.toString();
    }
}
