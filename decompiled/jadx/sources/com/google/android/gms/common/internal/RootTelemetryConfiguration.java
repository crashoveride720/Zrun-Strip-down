package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import pe.C17456b;

/* JADX INFO: loaded from: classes3.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new C8689j0();
    private final int zza;
    private final boolean zzb;
    private final boolean zzc;
    private final int zzd;
    private final int zze;

    public RootTelemetryConfiguration(int i10, boolean z10, boolean z11, int i11, int i12) {
        this.zza = i10;
        this.zzb = z10;
        this.zzc = z11;
        this.zzd = i11;
        this.zze = i12;
    }

    public int getBatchPeriodMillis() {
        return this.zzd;
    }

    public int getMaxMethodInvocationsInBatch() {
        return this.zze;
    }

    public boolean getMethodInvocationTelemetryEnabled() {
        return this.zzb;
    }

    public boolean getMethodTimingTelemetryEnabled() {
        return this.zzc;
    }

    public int getVersion() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, getVersion());
        C17456b.m85384g(parcel, 2, getMethodInvocationTelemetryEnabled());
        C17456b.m85384g(parcel, 3, getMethodTimingTelemetryEnabled());
        C17456b.m85393p(parcel, 4, getBatchPeriodMillis());
        C17456b.m85393p(parcel, 5, getMaxMethodInvocationsInBatch());
        C17456b.m85379b(parcel, iM85378a);
    }
}
