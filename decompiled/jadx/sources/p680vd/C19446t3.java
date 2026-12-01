package p680vd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zze;
import pe.C17455a;

/* JADX INFO: renamed from: vd.t3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19446t3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        String strM85360p = null;
        String strM85360p2 = null;
        zze zzeVar = null;
        IBinder iBinderM85336A = null;
        int iM85337B = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v == 3) {
                strM85360p2 = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v == 4) {
                zzeVar = (zze) C17455a.m85359o(parcel, iM85370z, zze.CREATOR);
            } else if (iM85366v != 5) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                iBinderM85336A = C17455a.m85336A(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zze(iM85337B, strM85360p, strM85360p2, zzeVar, iBinderM85336A);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zze[i10];
    }
}
