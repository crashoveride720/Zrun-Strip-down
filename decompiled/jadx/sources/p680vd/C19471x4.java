package p680vd;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzr;
import pe.C17455a;

/* JADX INFO: renamed from: vd.x4 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19471x4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM85342G = C17455a.m85342G(parcel);
        int iM85337B = 0;
        int iM85337B2 = 0;
        boolean zM85367w = false;
        int iM85337B3 = 0;
        int iM85337B4 = 0;
        boolean zM85367w2 = false;
        boolean zM85367w3 = false;
        boolean zM85367w4 = false;
        boolean zM85367w5 = false;
        boolean zM85367w6 = false;
        boolean zM85367w7 = false;
        boolean zM85367w8 = false;
        boolean zM85367w9 = false;
        boolean zM85367w10 = false;
        String strM85360p = null;
        zzr[] zzrVarArr = null;
        while (parcel.dataPosition() < iM85342G) {
            int iM85370z = C17455a.m85370z(parcel);
            switch (C17455a.m85366v(iM85370z)) {
                case 2:
                    strM85360p = C17455a.m85360p(parcel, iM85370z);
                    break;
                case 3:
                    iM85337B = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 4:
                    iM85337B2 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 5:
                    zM85367w = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 6:
                    iM85337B3 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 7:
                    iM85337B4 = C17455a.m85337B(parcel, iM85370z);
                    break;
                case 8:
                    zzrVarArr = (zzr[]) C17455a.m85363s(parcel, iM85370z, zzr.CREATOR);
                    break;
                case 9:
                    zM85367w2 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 10:
                    zM85367w3 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 11:
                    zM85367w4 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 12:
                    zM85367w5 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 13:
                    zM85367w6 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 14:
                    zM85367w7 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 15:
                    zM85367w8 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 16:
                    zM85367w9 = C17455a.m85367w(parcel, iM85370z);
                    break;
                case 17:
                    zM85367w10 = C17455a.m85367w(parcel, iM85370z);
                    break;
                default:
                    C17455a.m85341F(parcel, iM85370z);
                    break;
            }
        }
        C17455a.m85365u(parcel, iM85342G);
        return new zzr(strM85360p, iM85337B, iM85337B2, zM85367w, iM85337B3, iM85337B4, zzrVarArr, zM85367w2, zM85367w3, zM85367w4, zM85367w5, zM85367w6, zM85367w7, zM85367w8, zM85367w9, zM85367w10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzr[i10];
    }
}
