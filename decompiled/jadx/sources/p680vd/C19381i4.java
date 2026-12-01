package p680vd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzfp;
import com.google.android.gms.ads.internal.client.zzm;
import pe.C17455a;

/* JADX INFO: renamed from: vd.i4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19381i4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        boolean zM85367w = false;
        String strM85360p = null;
        zzm zzmVar = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v == 2) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 3) {
                zzmVar = (zzm) C17455a.m85359o(parcel, iM85370z, zzm.CREATOR);
            } else if (iM85366v == 4) {
                iM85337B2 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v != 5) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                zM85367w = C17455a.m85367w(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzfp(strM85360p, iM85337B, zzmVar, iM85337B2, zM85367w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzfp[i10];
    }
}
