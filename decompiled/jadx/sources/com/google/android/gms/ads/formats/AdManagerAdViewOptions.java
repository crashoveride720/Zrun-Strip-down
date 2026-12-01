package com.google.android.gms.ads.formats;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p604rd.C18098g;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class AdManagerAdViewOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AdManagerAdViewOptions> CREATOR = new C18098g();
    private final boolean zza;

    /* JADX INFO: renamed from: com.google.android.gms.ads.formats.AdManagerAdViewOptions$a */
    public static final class C8602a {
    }

    public AdManagerAdViewOptions(boolean z10) {
        this.zza = z10;
    }

    public boolean getManualImpressionsEnabled() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85384g(parcel, 1, getManualImpressionsEnabled());
        C17456b.m85379b(parcel, iM85378a);
    }

    public /* synthetic */ AdManagerAdViewOptions(C8602a c8602a, byte[] bArr) {
        throw null;
    }
}
