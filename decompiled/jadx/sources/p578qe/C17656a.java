package p578qe;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.internal.TelemetryData;
import ye.C20658a;
import ye.C20660c;

/* JADX INFO: renamed from: qe.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C17656a extends C20658a implements IInterface {
    public C17656a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    /* JADX INFO: renamed from: n1 */
    public final void m86204n1(TelemetryData telemetryData) throws RemoteException {
        Parcel parcelM97257P = m97257P();
        C20660c.m97261b(parcelM97257P, telemetryData);
        m97259z0(1, parcelM97257P);
    }
}
