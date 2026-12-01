package p578qe;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.AbstractC8675e;
import com.google.android.gms.common.internal.C8672d;
import com.google.android.gms.common.internal.C8698o;
import p516oe.InterfaceC16783d;
import p516oe.InterfaceC16804k;
import ye.C20661d;

/* JADX INFO: renamed from: qe.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C17660e extends AbstractC8675e<C17656a> {

    /* JADX INFO: renamed from: I */
    public final C8698o f90265I;

    public C17660e(Context context, Looper looper, C8672d c8672d, C8698o c8698o, InterfaceC16783d interfaceC16783d, InterfaceC16804k interfaceC16804k) {
        super(context, looper, 270, c8672d, interfaceC16783d, interfaceC16804k);
        this.f90265I = c8698o;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: A */
    public final String mo45691A() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: D */
    public final boolean mo45694D() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: i */
    public final int mo45726i() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ IInterface mo45731n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof C17656a ? (C17656a) iInterfaceQueryLocalInterface : new C17656a(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: q */
    public final Feature[] mo45734q() {
        return C20661d.f101531b;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: v */
    public final Bundle mo45739v() {
        return this.f90265I.m45815b();
    }

    @Override // com.google.android.gms.common.internal.AbstractC8669c
    /* JADX INFO: renamed from: z */
    public final String mo45743z() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }
}
