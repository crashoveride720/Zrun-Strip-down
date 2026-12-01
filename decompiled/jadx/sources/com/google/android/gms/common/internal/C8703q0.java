package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.q0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8703q0 extends AbstractC8679f0 {

    /* JADX INFO: renamed from: g */
    public final IBinder f42349g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC8669c f42350h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8703q0(AbstractC8669c abstractC8669c, int i10, IBinder iBinder, Bundle bundle) {
        super(abstractC8669c, i10, bundle);
        Objects.requireNonNull(abstractC8669c);
        this.f42350h = abstractC8669c;
        this.f42349g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.AbstractC8679f0
    /* JADX INFO: renamed from: e */
    public final boolean mo45776e() {
        try {
            IBinder iBinder = this.f42349g;
            C8690k.m45797i(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC8669c abstractC8669c = this.f42350h;
            if (!abstractC8669c.mo45743z().equals(interfaceDescriptor)) {
                String strMo45743z = abstractC8669c.mo45743z();
                StringBuilder sb2 = new StringBuilder(String.valueOf(strMo45743z).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb2.append("service descriptor mismatch: ");
                sb2.append(strMo45743z);
                sb2.append(" vs. ");
                sb2.append(interfaceDescriptor);
                Log.w("GmsClient", sb2.toString());
                return false;
            }
            IInterface iInterfaceMo45731n = abstractC8669c.mo45731n(this.f42349g);
            if (iInterfaceMo45731n == null || !(abstractC8669c.m45709S(2, 4, iInterfaceMo45731n) || abstractC8669c.m45709S(3, 4, iInterfaceMo45731n))) {
                return false;
            }
            abstractC8669c.m45720b0(null);
            AbstractC8669c.a aVarM45715Y = abstractC8669c.m45715Y();
            Bundle bundleM45736s = abstractC8669c.m45736s();
            if (aVarM45715Y == null) {
                return true;
            }
            abstractC8669c.m45715Y().mo45744P(bundleM45736s);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC8679f0
    /* JADX INFO: renamed from: f */
    public final void mo45777f(ConnectionResult connectionResult) {
        AbstractC8669c abstractC8669c = this.f42350h;
        if (abstractC8669c.m45716Z() != null) {
            abstractC8669c.m45716Z().mo45746z0(connectionResult);
        }
        abstractC8669c.m45697G(connectionResult);
    }
}
