package com.google.android.gms.ads.formats;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p604rd.C18102k;
import p680vd.AbstractBinderC19378i1;
import p680vd.InterfaceC19384j1;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class PublisherAdViewOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublisherAdViewOptions> CREATOR = new C18102k();
    private final boolean zza;
    private final InterfaceC19384j1 zzb;
    private final IBinder zzc;

    public PublisherAdViewOptions(boolean z10, IBinder iBinder, IBinder iBinder2) {
        this.zza = z10;
        this.zzb = iBinder != null ? AbstractBinderC19378i1.m93558a6(iBinder) : null;
        this.zzc = iBinder2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85384g(parcel, 1, this.zza);
        InterfaceC19384j1 interfaceC19384j1 = this.zzb;
        C17456b.m85392o(parcel, 2, interfaceC19384j1 == null ? null : interfaceC19384j1.asBinder(), false);
        C17456b.m85392o(parcel, 3, this.zzc, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final boolean zza() {
        return this.zza;
    }

    public final InterfaceC19384j1 zzb() {
        return this.zzb;
    }
}
