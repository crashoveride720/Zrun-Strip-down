package gg;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import bf.C1589a;
import bf.C1591c;
import java.util.List;

/* JADX INFO: renamed from: gg.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C13952f extends C1589a implements InterfaceC13954h {
    public C13952f(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.hsdp.protocol.IHsdpService");
    }

    @Override // gg.InterfaceC13954h
    /* JADX INFO: renamed from: L5 */
    public final void mo73783L5(String str, String str2, String str3, Bundle bundle, InterfaceC13956j interfaceC13956j) throws RemoteException {
        Parcel parcelM8278P = m8278P();
        parcelM8278P.writeString(str);
        parcelM8278P.writeString(str2);
        parcelM8278P.writeString(str3);
        C1591c.m8283c(parcelM8278P, bundle);
        C1591c.m8284d(parcelM8278P, interfaceC13956j);
        m8279X(2, parcelM8278P);
    }

    @Override // gg.InterfaceC13954h
    /* JADX INFO: renamed from: X3 */
    public final void mo73784X3(Bundle bundle, InterfaceC13956j interfaceC13956j) throws RemoteException {
        Parcel parcelM8278P = m8278P();
        C1591c.m8283c(parcelM8278P, bundle);
        C1591c.m8284d(parcelM8278P, interfaceC13956j);
        m8279X(4, parcelM8278P);
    }

    @Override // gg.InterfaceC13954h
    /* JADX INFO: renamed from: l5 */
    public final void mo73785l5(String str, List list, InterfaceC13958l interfaceC13958l) throws RemoteException {
        Parcel parcelM8278P = m8278P();
        parcelM8278P.writeString(str);
        parcelM8278P.writeTypedList(list);
        C1591c.m8284d(parcelM8278P, interfaceC13958l);
        m8279X(1, parcelM8278P);
    }
}
