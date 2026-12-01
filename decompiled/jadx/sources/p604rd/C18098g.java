package p604rd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import pe.C17455a;

/* JADX INFO: renamed from: rd.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C18098g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        boolean zM85367w = false;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            if (C17455a.m85366v(iM85370z) != 1) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                zM85367w = C17455a.m85367w(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new AdManagerAdViewOptions(zM85367w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new AdManagerAdViewOptions[i10];
    }
}
