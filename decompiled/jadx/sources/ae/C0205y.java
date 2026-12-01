package ae;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import pe.C17455a;

/* JADX INFO: renamed from: ae.y */
/* JADX INFO: loaded from: classes3.dex */
public final class C0205y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        boolean zM85367w = false;
        boolean zM85367w2 = false;
        String strM85360p = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 2) {
                strM85360p = C17455a.m85360p(parcel, iM85370z);
            } else if (iM85366v == 3) {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 4) {
                iM85337B2 = C17455a.m85337B(parcel, iM85370z);
            } else if (iM85366v == 5) {
                zM85367w = C17455a.m85367w(parcel, iM85370z);
            } else if (iM85366v != 6) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                zM85367w2 = C17455a.m85367w(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new VersionInfoParcel(strM85360p, iM85337B, iM85337B2, zM85367w, zM85367w2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new VersionInfoParcel[i10];
    }
}
