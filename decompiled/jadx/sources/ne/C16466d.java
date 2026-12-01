package ne;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appset.zza;
import pe.C17455a;

/* JADX INFO: renamed from: ne.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C16466d implements Parcelable.Creator<zza> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zza createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        String strM85360p = null;
        String strM85360p2 = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v != 2) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                strM85360p2 = C17455a.m85360p(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zza(strM85360p, strM85360p2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zza[] newArray(int i10) {
        return new zza[i10];
    }
}
