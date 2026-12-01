package p680vd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzt;
import pe.C17455a;

/* JADX INFO: renamed from: vd.y4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19477y4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        long jM85339D = 0;
        String strM85360p = null;
        int iM85337B = 0;
        int iM85337B2 = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 2) {
                iM85337B2 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 3) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v != 4) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                jM85339D = C17455a.m85339D(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzt(iM85337B, iM85337B2, strM85360p, jM85339D);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzt[i10];
    }
}
