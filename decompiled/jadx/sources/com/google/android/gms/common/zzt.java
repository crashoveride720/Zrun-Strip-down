package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractBinderC8677e1;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new C8647c0();
    private final String zza;
    private final AbstractBinderC8747v zzb;
    private final boolean zzc;
    private final boolean zzd;

    public zzt(String str, IBinder iBinder, boolean z10, boolean z11) {
        this.zza = str;
        BinderC8748w binderC8748w = null;
        if (iBinder != null) {
            try {
                InterfaceC19071a interfaceC19071aMo45765j = AbstractBinderC8677e1.m45768X(iBinder).mo45765j();
                byte[] bArr = interfaceC19071aMo45765j == null ? null : (byte[]) BinderC19072b.m92463z0(interfaceC19071aMo45765j);
                if (bArr != null) {
                    binderC8748w = new BinderC8748w(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e10) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e10);
            }
        }
        this.zzb = binderC8748w;
        this.zzc = z10;
        this.zzd = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        String str = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85402y(parcel, 1, str, false);
        AbstractBinderC8747v abstractBinderC8747v = this.zzb;
        if (abstractBinderC8747v == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            abstractBinderC8747v = null;
        }
        C17456b.m85392o(parcel, 2, abstractBinderC8747v, false);
        C17456b.m85384g(parcel, 3, this.zzc);
        C17456b.m85384g(parcel, 4, this.zzd);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zzt(String str, AbstractBinderC8747v abstractBinderC8747v, boolean z10, boolean z11) {
        this.zza = str;
        this.zzb = abstractBinderC8747v;
        this.zzc = z10;
        this.zzd = z11;
    }
}
