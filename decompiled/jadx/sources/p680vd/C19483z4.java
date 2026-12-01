package p680vd;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzv;
import pe.C17455a;

/* JADX INFO: renamed from: vd.z4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19483z4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        String strM85360p = null;
        zze zzeVar = null;
        Bundle bundleM85350f = null;
        String strM85360p2 = null;
        String strM85360p3 = null;
        String strM85360p4 = null;
        String strM85360p5 = null;
        long jM85339D = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 2:
                    jM85339D = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 3:
                    zzeVar = (zze) C17455a.m85359o(parcel, iM85370z, zze.CREATOR);
                    break;
                case 4:
                    bundleM85350f = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 5:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 6:
                    strM85360p3 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 7:
                    strM85360p4 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 8:
                    strM85360p5 = C17455a.m85360p(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzv(strM85360p, jM85339D, zzeVar, bundleM85350f, strM85360p2, strM85360p3, strM85360p4, strM85360p5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzv[i10];
    }
}
