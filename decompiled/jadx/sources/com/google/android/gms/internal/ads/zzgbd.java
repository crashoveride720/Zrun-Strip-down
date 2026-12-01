package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.p055ar.C3007c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p614rp.C18248r0;
import pe.C17456b;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgbd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgbd> CREATOR = new al3();
    public final int zza;
    private C9572vp zzb = null;
    private byte[] zzc;

    public zzgbd(int i10, byte[] bArr) {
        this.zza = i10;
        this.zzc = bArr;
        zzb();
    }

    private final void zzb() {
        C9572vp c9572vp = this.zzb;
        if (c9572vp != null || this.zzc == null) {
            if (c9572vp == null || this.zzc != null) {
                if (c9572vp != null && this.zzc != null) {
                    C18248r0.m88772a("Invalid internal representation - full");
                } else if (c9572vp == null && this.zzc == null) {
                    C18248r0.m88772a("Invalid internal representation - empty");
                } else {
                    C18248r0.m88772a("Impossible");
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        byte[] bArrM51687e = this.zzc;
        if (bArrM51687e == null) {
            bArrM51687e = this.zzb.m51687e();
        }
        C17456b.m85387j(parcel, 2, bArrM51687e, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final C9572vp zza() {
        if (this.zzb == null) {
            try {
                this.zzb = C9572vp.m57060n1(this.zzc, t85.m56047b());
                this.zzc = null;
            } catch (ca5 | NullPointerException e10) {
                C3007c0.m13286a(e10);
                return null;
            }
        }
        zzb();
        return this.zzb;
    }
}
