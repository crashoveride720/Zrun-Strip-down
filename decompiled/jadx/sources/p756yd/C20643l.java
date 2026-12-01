package p756yd;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.overlay.zzc;
import pe.C17455a;

/* JADX INFO: renamed from: yd.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C20643l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        String strM85360p = null;
        String strM85360p2 = null;
        String strM85360p3 = null;
        String strM85360p4 = null;
        String strM85360p5 = null;
        String strM85360p6 = null;
        String strM85360p7 = null;
        Intent intent = null;
        IBinder iBinderM85336A = null;
        Bundle bundleM85350f = null;
        boolean zM85367w = false;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 2:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 3:
                    strM85360p2 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 4:
                    strM85360p3 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 5:
                    strM85360p4 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 6:
                    strM85360p5 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 7:
                    strM85360p6 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 8:
                    strM85360p7 = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 9:
                    intent = (Intent) C17455a.m85359o(parcel, iM85370z, Intent.CREATOR);
                    break;
                case 10:
                    iBinderM85336A = C17455a.m85336A(parcel, iM85370z);
                    break;
                case 11:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 12:
                    bundleM85350f = C17455a.m85350f(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzc(strM85360p, strM85360p2, strM85360p3, strM85360p4, strM85360p5, strM85360p6, strM85360p7, intent, iBinderM85336A, zM85367w, bundleM85350f);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzc[i10];
    }
}
