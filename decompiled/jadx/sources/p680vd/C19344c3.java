package p680vd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzee;
import pe.C17455a;

/* JADX INFO: renamed from: vd.c3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19344c3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            if (C17455a.m85366v(iM85370z) != 2) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                iM85337B = C17455a.m85337B(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzee(iM85337B);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzee[i10];
    }
}
