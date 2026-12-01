package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.IntentSenderRequest;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.C8688j;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.umeng.analytics.pro.C11807bt;
import p317f.AbstractC13451b;
import pe.C17456b;
import se.C18476o;

/* JADX INFO: loaded from: classes3.dex */
public final class Status extends AbstractSafeParcelable implements InterfaceC8633j, ReflectedParcelable {
    private final int zza;
    private final String zzb;
    private final PendingIntent zzc;
    private final ConnectionResult zzd;
    public static final Status RESULT_SUCCESS_CACHE = new Status(-1);
    public static final Status RESULT_SUCCESS = new Status(0);
    public static final Status RESULT_INTERRUPTED = new Status(14);
    public static final Status RESULT_INTERNAL_ERROR = new Status(8);
    public static final Status RESULT_TIMEOUT = new Status(15);
    public static final Status RESULT_CANCELED = new Status(16);
    public static final Status RESULT_API_NOT_CONNECTED = new Status(17);
    public static final Status RESULT_DEAD_CLIENT = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new C8643t();

    public Status(int i10, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = pendingIntent;
        this.zzd = connectionResult;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.zza == status.zza && C8688j.m45785a(this.zzb, status.zzb) && C8688j.m45785a(this.zzc, status.zzc) && C8688j.m45785a(this.zzd, status.zzd);
    }

    public ConnectionResult getConnectionResult() {
        return this.zzd;
    }

    public PendingIntent getResolution() {
        return this.zzc;
    }

    @Override // com.google.android.gms.common.api.InterfaceC8633j
    public Status getStatus() {
        return this;
    }

    public int getStatusCode() {
        return this.zza;
    }

    public String getStatusMessage() {
        return this.zzb;
    }

    public boolean hasResolution() {
        return this.zzc != null;
    }

    public int hashCode() {
        return C8688j.m45786b(Integer.valueOf(this.zza), this.zzb, this.zzc, this.zzd);
    }

    public boolean isCanceled() {
        return this.zza == 16;
    }

    public boolean isInterrupted() {
        return this.zza == 14;
    }

    public boolean isSuccess() {
        return this.zza <= 0;
    }

    public void startResolutionForResult(Activity activity, int i10) throws IntentSender.SendIntentException {
        if (hasResolution()) {
            Bundle bundle = C18476o.m89663h() ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            PendingIntent pendingIntent = this.zzc;
            C8690k.m45797i(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i10, null, 0, 0, 0, bundle);
        }
    }

    public String toString() {
        C8688j.a aVarM45787c = C8688j.m45787c(this);
        aVarM45787c.m45788a("statusCode", zza());
        aVarM45787c.m45788a(C11807bt.f67118z, this.zzc);
        return aVarM45787c.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iM85378a = C17456b.m85378a(parcel);
        C17456b.m85393p(parcel, 1, getStatusCode());
        C17456b.m85402y(parcel, 2, getStatusMessage(), false);
        C17456b.m85401x(parcel, 3, this.zzc, i10, false);
        C17456b.m85401x(parcel, 4, getConnectionResult(), i10, false);
        C17456b.m85379b(parcel, iM85378a);
    }

    public final String zza() {
        String str = this.zzb;
        return str != null ? str : C8626d.m45618a(this.zza);
    }

    public Status(int i10) {
        this(i10, (String) null);
    }

    public Status(ConnectionResult connectionResult, String str) {
        this(connectionResult, str, 17);
    }

    public Status(int i10, String str) {
        this(i10, str, (PendingIntent) null);
    }

    @Deprecated
    public Status(ConnectionResult connectionResult, String str, int i10) {
        this(i10, str, connectionResult.getResolution(), connectionResult);
    }

    public Status(int i10, String str, PendingIntent pendingIntent) {
        this(i10, str, pendingIntent, null);
    }

    public void startResolutionForResult(AbstractC13451b<IntentSenderRequest> abstractC13451b) {
        if (hasResolution()) {
            PendingIntent pendingIntent = this.zzc;
            C8690k.m45797i(pendingIntent);
            abstractC13451b.m71989a(new IntentSenderRequest.C0479a(pendingIntent.getIntentSender()).m1755a());
        }
    }
}
