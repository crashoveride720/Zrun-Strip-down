package p604rd;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import pe.C17455a;

/* JADX INFO: renamed from: rd.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C18102k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        IBinder iBinderM85336A = null;
        boolean zM85367w = false;
        IBinder iBinderM85336A2 = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            int iM85366v = C17455a.m85366v(iM85370z);
            if (iM85366v == 1) {
                zM85367w = C17455a.m85367w(parcel, iM85370z);
            } else if (iM85366v == 2) {
                iBinderM85336A = C17455a.m85336A(parcel, iM85370z);
            } else if (iM85366v != 3) {
                C17455a.m85341F(parcel, iM85370z);
            } else {
                iBinderM85336A2 = C17455a.m85336A(parcel, iM85370z);
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new PublisherAdViewOptions(zM85367w, iBinderM85336A, iBinderM85336A2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PublisherAdViewOptions[i10];
    }
}
