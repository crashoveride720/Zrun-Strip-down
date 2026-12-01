package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Map;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcax> CREATOR = new vk0();
    public final View zza;
    public final Map zzb;

    public zzcax(IBinder iBinder, IBinder iBinder2) {
        this.zza = (View) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder));
        this.zzb = (Map) BinderC19072b.m92463z0(InterfaceC19071a.a.m92461X(iBinder2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        View view = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85392o(parcel, 1, BinderC19072b.m92462n1(view).asBinder(), false);
        C17456b.m85392o(parcel, 2, BinderC19072b.m92462n1(this.zzb).asBinder(), false);
        C17456b.m85379b(parcel, iM85378a);
    }
}
