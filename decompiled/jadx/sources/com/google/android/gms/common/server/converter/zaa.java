package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import p490n6.C16412h0;
import p614rp.C18248r0;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new C8733a();
    final int zaa;
    private final StringToIntConverter zab;

    private zaa(StringToIntConverter stringToIntConverter) {
        this.zaa = 1;
        this.zab = stringToIntConverter;
    }

    public static zaa zaa(FastJsonResponse.InterfaceC8736a<?, ?> interfaceC8736a) {
        if (interfaceC8736a instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) interfaceC8736a);
        }
        C16412h0.m82600a("Unsupported safe parcelable field converter class.");
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, this.zaa);
        C17456b.m85401x(parcel, 2, this.zab, i10, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final FastJsonResponse.InterfaceC8736a<?, ?> zab() {
        StringToIntConverter stringToIntConverter = this.zab;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        C18248r0.m88772a("There was no converter wrapped in this ConverterWrapper.");
        return null;
    }

    public zaa(int i10, StringToIntConverter stringToIntConverter) {
        this.zaa = i10;
        this.zab = stringToIntConverter;
    }
}
