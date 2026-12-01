package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C8688j;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class ApiMetadata extends AbstractSafeParcelable {
    public static final ApiMetadata zza;
    private final ComplianceOptions zzc;
    private final boolean zzd;
    private boolean zze;
    public static final Parcelable.Creator<ApiMetadata> CREATOR = C8639p.m45641a();
    private static final ApiMetadata zzb = newBuilder().m45590a();

    /* JADX INFO: renamed from: com.google.android.gms.common.api.ApiMetadata$a */
    public static final class C8621a {

        /* JADX INFO: renamed from: a */
        public ComplianceOptions f42196a;

        /* JADX INFO: renamed from: b */
        public boolean f42197b = false;

        /* JADX INFO: renamed from: c */
        public boolean f42198c;

        /* JADX INFO: renamed from: a */
        public ApiMetadata m45590a() {
            ApiMetadata apiMetadata = new ApiMetadata(this.f42196a, this.f42197b);
            apiMetadata.zza(this.f42198c);
            return apiMetadata;
        }

        /* JADX INFO: renamed from: b */
        public C8621a m45591b(boolean z10) {
            this.f42197b = z10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C8621a m45592c(ComplianceOptions complianceOptions) {
            this.f42196a = complianceOptions;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C8621a m45593d(boolean z10) {
            this.f42198c = z10;
            return this;
        }
    }

    static {
        C8621a c8621aNewBuilder = newBuilder();
        c8621aNewBuilder.m45593d(true);
        zza = c8621aNewBuilder.m45590a();
    }

    public ApiMetadata(ComplianceOptions complianceOptions, boolean z10) {
        this.zzc = complianceOptions;
        this.zzd = z10;
    }

    public static final ApiMetadata fromComplianceOptions(ComplianceOptions complianceOptions) {
        C8621a c8621aNewBuilder = newBuilder();
        c8621aNewBuilder.m45592c(complianceOptions);
        return c8621aNewBuilder.m45590a();
    }

    public static final ApiMetadata getEmptyInstance() {
        return zzb;
    }

    public static C8621a newBuilder() {
        return new C8621a();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ApiMetadata)) {
            return false;
        }
        ApiMetadata apiMetadata = (ApiMetadata) obj;
        return C8688j.m45785a(this.zzc, apiMetadata.zzc) && this.zze == apiMetadata.zze && this.zzd == apiMetadata.zzd;
    }

    public final int hashCode() {
        return C8688j.m45786b(this.zzc, Boolean.valueOf(this.zze), Boolean.valueOf(this.zzd));
    }

    public C8621a toBuilder() {
        C8621a c8621aNewBuilder = newBuilder();
        c8621aNewBuilder.m45592c(this.zzc);
        c8621aNewBuilder.m45591b(this.zzd);
        c8621aNewBuilder.m45593d(this.zze);
        return c8621aNewBuilder;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzc);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 31);
        sb2.append("ApiMetadata(complianceOptions=");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (this.zze) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85401x(parcel, 1, this.zzc, i10, false);
        C17456b.m85384g(parcel, 2, this.zzd);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final /* synthetic */ void zza(boolean z10) {
        this.zze = z10;
    }
}
