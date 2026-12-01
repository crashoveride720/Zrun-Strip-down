package p781zd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.zzba;
import pe.C17455a;

/* JADX INFO: renamed from: zd.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21142c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        String strM85360p = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v != 2) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzba(strM85360p, iM85337B);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzba[i10];
    }
}
