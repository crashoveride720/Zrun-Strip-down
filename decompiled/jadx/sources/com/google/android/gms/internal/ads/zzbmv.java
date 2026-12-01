package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p332fe.C13666c;
import p515od.C16769v;
import p604rd.C18095d;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbmv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbmv> CREATOR = new i70();
    public final int zza;
    public final boolean zzb;
    public final int zzc;
    public final boolean zzd;
    public final int zze;
    public final zzfw zzf;
    public final boolean zzg;
    public final int zzh;
    public final int zzi;
    public final boolean zzj;
    public final int zzk;

    @Deprecated
    public zzbmv(C18095d c18095d) {
        this(4, c18095d.m88254f(), c18095d.m88250b(), c18095d.m88253e(), c18095d.m88249a(), c18095d.m88252d() != null ? new zzfw(c18095d.m88252d()) : null, c18095d.m88255g(), c18095d.m88251c(), 0, false, 0);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    public static C13666c zza(zzbmv zzbmvVar) {
        C13666c.a aVar = new C13666c.a();
        if (zzbmvVar == null) {
            return aVar.m72962a();
        }
        int i10 = zzbmvVar.zza;
        int i11 = 2;
        if (i10 == 2) {
            aVar.m72964c(zzbmvVar.zze);
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    aVar.m72966e(zzbmvVar.zzg);
                    aVar.m72965d(zzbmvVar.zzh);
                    aVar.m72963b(zzbmvVar.zzi, zzbmvVar.zzj);
                    int i12 = zzbmvVar.zzk;
                    if (i12 == 0) {
                        i11 = 1;
                    } else if (i12 == 2) {
                        i11 = 3;
                    } else if (i12 != 1) {
                        i11 = 1;
                    }
                    aVar.m72978q(i11);
                }
            }
            zzfw zzfwVar = zzbmvVar.zzf;
            if (zzfwVar != null) {
                aVar.m72969h(new C16769v(zzfwVar));
            }
            aVar.m72964c(zzbmvVar.zze);
        }
        aVar.m72968g(zzbmvVar.zzb);
        aVar.m72967f(zzbmvVar.zzd);
        return aVar.m72962a();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85384g(parcel, 2, this.zzb);
        C17456b.m85393p(parcel, 3, this.zzc);
        C17456b.m85384g(parcel, 4, this.zzd);
        C17456b.m85393p(parcel, 5, this.zze);
        C17456b.m85401x(parcel, 6, this.zzf, i10, false);
        C17456b.m85384g(parcel, 7, this.zzg);
        C17456b.m85393p(parcel, 8, this.zzh);
        C17456b.m85393p(parcel, 9, this.zzi);
        C17456b.m85384g(parcel, 10, this.zzj);
        C17456b.m85393p(parcel, 11, this.zzk);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzbmv(int i10, boolean z10, int i11, boolean z11, int i12, zzfw zzfwVar, boolean z12, int i13, int i14, boolean z13, int i15) {
        this.zza = i10;
        this.zzb = z10;
        this.zzc = i11;
        this.zzd = z11;
        this.zze = i12;
        this.zzf = zzfwVar;
        this.zzg = z12;
        this.zzh = i13;
        this.zzj = z13;
        this.zzi = i14;
        this.zzk = i15;
    }
}
