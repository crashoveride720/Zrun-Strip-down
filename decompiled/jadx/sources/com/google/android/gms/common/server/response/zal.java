package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Map;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new C8740d();
    final int zaa;
    final String zab;
    final ArrayList<zam> zac;

    public zal(String str, Map<String, FastJsonResponse.Field<?, ?>> map) {
        ArrayList<zam> arrayList;
        this.zaa = 1;
        this.zab = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList<>();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, map.get(str2)));
            }
        }
        this.zac = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, this.zaa);
        C17456b.m85402y(parcel, 2, this.zab, false);
        C17456b.m85373C(parcel, 3, this.zac, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public zal(int i10, String str, ArrayList<zam> arrayList) {
        this.zaa = i10;
        this.zab = str;
        this.zac = arrayList;
    }
}
