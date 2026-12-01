package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzp> CREATOR = new C8620a0();
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;
    private final Context zzd;
    private final boolean zze;
    private final boolean zzf;
    private final boolean zzg;

    public zzp(String str, boolean z10, boolean z11, IBinder iBinder, boolean z12, boolean z13, boolean z14) {
        this.zza = str;
        this.zzb = z10;
        this.zzc = z11;
        this.zzd = (Context) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder));
        this.zze = z12;
        this.zzf = z13;
        this.zzg = z14;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, ue.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, str, false);
        C17456b.m85384g(parcel, 2, this.zzb);
        C17456b.m85384g(parcel, 3, this.zzc);
        C17456b.m85392o(parcel, 4, BinderC19072b.m92462n1(this.zzd), false);
        C17456b.m85384g(parcel, 5, this.zze);
        C17456b.m85384g(parcel, 6, this.zzf);
        C17456b.m85384g(parcel, 8, this.zzg);
        C17456b.m85379b(parcel, iM85378a);
    }
}
