package p703wd;

import ae.C0195o;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.hsdp.HsdpDeepLinkServiceWrapper;
import com.google.android.gms.ads.internal.client.hsdp.InterfaceC8604b;
import com.google.android.play.core.hsdp.service.InterfaceC10547a;
import java.util.Objects;

/* JADX INFO: renamed from: wd.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C19702a implements InterfaceC10547a.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC8604b f98407a;

    public C19702a(HsdpDeepLinkServiceWrapper hsdpDeepLinkServiceWrapper, InterfaceC8604b interfaceC8604b) {
        this.f98407a = interfaceC8604b;
        Objects.requireNonNull(hsdpDeepLinkServiceWrapper);
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.b
    /* JADX INFO: renamed from: E */
    public final void mo61593E(Bundle bundle) {
        InterfaceC8604b interfaceC8604b = this.f98407a;
        if (interfaceC8604b != null) {
            try {
                interfaceC8604b.mo45562E(bundle);
            } catch (RemoteException e10) {
                C0195o.m905d("RemoteException in HsdpPrewarmListener.onError", e10);
            }
        }
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.b
    /* JADX INFO: renamed from: a */
    public final void mo61594a(Bundle bundle) {
        InterfaceC8604b interfaceC8604b = this.f98407a;
        if (interfaceC8604b != null) {
            try {
                interfaceC8604b.mo45563F2(bundle);
            } catch (RemoteException e10) {
                C0195o.m905d("RemoteException in HsdpPrewarmListener.onCompleted", e10);
            }
        }
    }
}
