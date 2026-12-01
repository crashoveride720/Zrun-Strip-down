package p657ud;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.zzl;
import pe.C17455a;

/* JADX INFO: renamed from: ud.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C19063l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        boolean zM85367w = false;
        boolean zM85367w2 = false;
        boolean zM85367w3 = false;
        int iM85337B = 0;
        boolean zM85367w4 = false;
        boolean zM85367w5 = false;
        boolean zM85367w6 = false;
        float fM85369y = 0.0f;
        String strM85360p = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 2:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 3:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 4:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 5:
                    zM85367w3 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 6:
                    fM85369y = C17455a.m85369y(parcel, iM85370z);
                    break;
                case 7:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 8:
                    zM85367w4 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 9:
                    zM85367w5 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 10:
                    zM85367w6 = C17455a.m85367w(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzl(zM85367w, zM85367w2, strM85360p, zM85367w3, fM85369y, iM85337B, zM85367w4, zM85367w5, zM85367w6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzl[i10];
    }
}
