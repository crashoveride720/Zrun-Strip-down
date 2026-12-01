package p680vd;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzc;
import com.google.android.gms.ads.internal.client.zzft;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.ArrayList;
import pe.C17455a;

/* JADX INFO: renamed from: vd.u4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19453u4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        boolean zM85367w = false;
        int iM85337B3 = 0;
        boolean zM85367w2 = false;
        boolean zM85367w3 = false;
        int iM85337B4 = 0;
        int iM85337B5 = 0;
        int iM85337B6 = 0;
        int iM85337B7 = 0;
        long jM85339D = 0;
        long jM85339D2 = 0;
        long jM85339D3 = 0;
        Bundle bundleM85350f = null;
        ArrayList<String> arrayListM85362r = null;
        String strM85360p = null;
        zzft zzftVar = null;
        Location location = null;
        String strM85360p2 = null;
        Bundle bundleM85350f2 = null;
        Bundle bundleM85350f3 = null;
        ArrayList<String> arrayListM85362r2 = null;
        String strM85360p3 = null;
        String strM85360p4 = null;
        zzc zzcVar = null;
        String strM85360p5 = null;
        ArrayList<String> arrayListM85362r3 = null;
        String strM85360p6 = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 1:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 2:
                    jM85339D = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 3:
                    bundleM85350f = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 4:
                    iM85337B2 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 5:
                    arrayListM85362r = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 6:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 7:
                    iM85337B3 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 8:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 9:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 10:
                    zzftVar = (zzft) C17455a.m85359o(parcel, iM85370z, zzft.CREATOR);
                    break;
                case 11:
                    location = (Location) C17455a.m85359o(parcel, iM85370z, Location.CREATOR);
                    break;
                case 12:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 13:
                    bundleM85350f2 = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 14:
                    bundleM85350f3 = C17455a.m85350f(parcel, iM85370z);
                    break;
                case 15:
                    arrayListM85362r2 = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 16:
                    strM85360p3 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 17:
                    strM85360p4 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 18:
                    zM85367w3 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 19:
                    zzcVar = (zzc) C17455a.m85359o(parcel, iM85370z, zzc.CREATOR);
                    break;
                case 20:
                    iM85337B4 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 21:
                    strM85360p5 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 22:
                    arrayListM85362r3 = C17455a.m85362r(parcel, iM85370z);
                    break;
                case 23:
                    iM85337B5 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 24:
                    strM85360p6 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 25:
                    iM85337B6 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 26:
                    jM85339D2 = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 27:
                    jM85339D3 = C17455a.m85339D(parcel, iM85370z);
                    break;
                case 28:
                    iM85337B7 = C17455a.m85337B(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzm(iM85337B, jM85339D, bundleM85350f, iM85337B2, arrayListM85362r, zM85367w, iM85337B3, zM85367w2, strM85360p, zzftVar, location, strM85360p2, bundleM85350f2, bundleM85350f3, arrayListM85362r2, strM85360p3, strM85360p4, zM85367w3, zzcVar, iM85337B4, strM85360p5, arrayListM85362r3, iM85337B5, strM85360p6, iM85337B6, jM85339D2, jM85339D3, iM85337B7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzm[i10];
    }
}
