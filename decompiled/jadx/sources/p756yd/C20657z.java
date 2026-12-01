package p756yd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import pe.C17455a;

/* JADX INFO: renamed from: yd.z */
/* JADX INFO: loaded from: classes3.dex */
public final class C20657z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        long jM85339D = 0;
        boolean zM85367w = false;
        int iM85337B = 0;
        int iM85337B2 = 0;
        boolean zM85367w2 = false;
        zzc zzcVar = null;
        IBinder iBinderM85336A = null;
        IBinder iBinderM85336A2 = null;
        IBinder iBinderM85336A3 = null;
        IBinder iBinderM85336A4 = null;
        String strM85360p = null;
        String strM85360p2 = null;
        IBinder iBinderM85336A5 = null;
        String strM85360p3 = null;
        VersionInfoParcel versionInfoParcel = null;
        String strM85360p4 = null;
        zzl zzlVar = null;
        IBinder iBinderM85336A6 = null;
        String strM85360p5 = null;
        String strM85360p6 = null;
        String strM85360p7 = null;
        IBinder iBinderM85336A7 = null;
        IBinder iBinderM85336A8 = null;
        IBinder iBinderM85336A9 = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 2:
                    zzcVar = (zzc) C17455a.m85359o(parcel, iM85370z, zzc.CREATOR);
                    break;
                case 3:
                    iBinderM85336A = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 4:
                    iBinderM85336A2 = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 5:
                    iBinderM85336A3 = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 6:
                    iBinderM85336A4 = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 7:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 8:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 9:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 10:
                    iBinderM85336A5 = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 11:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 12:
                    iM85337B2 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 13:
                    strM85360p3 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 14:
                    versionInfoParcel = (VersionInfoParcel) C17455a.m85359o(parcel, iM85370z, VersionInfoParcel.CREATOR);
                    break;
                case 15:
                case 20:
                case 21:
                case 22:
                case 23:
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
                case 16:
                    strM85360p4 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 17:
                    zzlVar = (zzl) C17455a.m85359o(parcel, iM85370z, zzl.CREATOR);
                    break;
                case 18:
                    iBinderM85336A6 = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 19:
                    strM85360p5 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 24:
                    strM85360p6 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 25:
                    strM85360p7 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 26:
                    iBinderM85336A7 = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 27:
                    iBinderM85336A8 = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 28:
                    iBinderM85336A9 = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 29:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 30:
                    jM85339D = C17455a.m85339D(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new AdOverlayInfoParcel(zzcVar, iBinderM85336A, iBinderM85336A2, iBinderM85336A3, iBinderM85336A4, strM85360p, zM85367w, strM85360p2, iBinderM85336A5, iM85337B, iM85337B2, strM85360p3, versionInfoParcel, strM85360p4, zzlVar, iBinderM85336A6, strM85360p5, strM85360p6, strM85360p7, iBinderM85336A7, iBinderM85336A8, iBinderM85336A9, zM85367w2, jM85339D);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new AdOverlayInfoParcel[i10];
    }
}
