package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C8688j;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public final class ComplianceOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ComplianceOptions> CREATOR;
    public static final ComplianceOptions zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final boolean zze;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.ComplianceOptions$a */
    public static final class C8622a {

        /* JADX INFO: renamed from: a */
        public int f42199a = -1;

        /* JADX INFO: renamed from: b */
        public int f42200b = -1;

        /* JADX INFO: renamed from: c */
        public int f42201c = 0;

        /* JADX INFO: renamed from: d */
        public boolean f42202d = true;

        /* JADX INFO: renamed from: a */
        public ComplianceOptions m45594a() {
            return new ComplianceOptions(this.f42199a, this.f42200b, this.f42201c, this.f42202d);
        }

        /* JADX INFO: renamed from: b */
        public C8622a m45595b(int i10) {
            this.f42199a = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C8622a m45596c(int i10) {
            this.f42200b = i10;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public C8622a m45597d(boolean z10) {
            this.f42202d = z10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public C8622a m45598e(int i10) {
            this.f42201c = i10;
            return this;
        }
    }

    static {
        C8622a c8622aNewBuilder = newBuilder();
        c8622aNewBuilder.m45595b(-1);
        c8622aNewBuilder.m45596c(-1);
        c8622aNewBuilder.m45598e(0);
        c8622aNewBuilder.m45597d(true);
        zza = c8622aNewBuilder.m45594a();
        CREATOR = new C8641r();
    }

    public ComplianceOptions(int i10, int i11, int i12, boolean z10) {
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = i12;
        this.zze = z10;
    }

    public static C8622a newBuilder() {
        return new C8622a();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComplianceOptions)) {
            return false;
        }
        ComplianceOptions complianceOptions = (ComplianceOptions) obj;
        return this.zzb == complianceOptions.zzb && this.zzc == complianceOptions.zzc && this.zzd == complianceOptions.zzd && this.zze == complianceOptions.zze;
    }

    public final int hashCode() {
        return C8688j.m45786b(Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), Boolean.valueOf(this.zze));
    }

    public C8622a toBuilder() {
        C8622a c8622a = new C8622a();
        c8622a.m45595b(this.zzb);
        c8622a.m45596c(this.zzc);
        c8622a.m45598e(this.zzd);
        c8622a.m45597d(this.zze);
        return c8622a;
    }

    public final String toString() {
        int i10 = this.zzb;
        int length = String.valueOf(i10).length();
        int i11 = this.zzc;
        int length2 = String.valueOf(i11).length();
        int i12 = this.zzd;
        int length3 = String.valueOf(i12).length();
        boolean z10 = this.zze;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z10).length() + 1);
        sb2.append("ComplianceOptions{callerProductId=");
        sb2.append(i10);
        sb2.append(", dataOwnerProductId=");
        sb2.append(i11);
        sb2.append(", processingReason=");
        sb2.append(i12);
        sb2.append(", isUserData=");
        sb2.append(z10);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zzb;
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, i11);
        C17456b.m85393p(parcel, 2, this.zzc);
        C17456b.m85393p(parcel, 3, this.zzd);
        C17456b.m85384g(parcel, 4, this.zze);
        C17456b.m85379b(parcel, iM85378a);
    }

    public static final C8622a newBuilder(Context context) {
        return newBuilder();
    }
}
