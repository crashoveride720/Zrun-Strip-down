package p703wd;

import ae.C0195o;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.hsdp.HsdpDeepLinkServiceWrapper;
import com.google.android.gms.ads.internal.client.hsdp.InterfaceC8605c;
import com.google.android.play.core.hsdp.service.InterfaceC10547a;
import java.util.Objects;

/* JADX INFO: renamed from: wd.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C19703b implements InterfaceC10547a.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC8605c f98408a;

    public C19703b(HsdpDeepLinkServiceWrapper hsdpDeepLinkServiceWrapper, InterfaceC8605c interfaceC8605c) {
        this.f98408a = interfaceC8605c;
        Objects.requireNonNull(hsdpDeepLinkServiceWrapper);
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: E */
    public final void mo61587E(Bundle bundle) {
        InterfaceC8605c interfaceC8605c = this.f98408a;
        if (interfaceC8605c != null) {
            try {
                interfaceC8605c.mo45565E(bundle);
            } catch (RemoteException e10) {
                C0195o.m905d("RemoteException in onError", e10);
            }
        }
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: a */
    public final void mo61588a() {
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: b */
    public final void mo61589b() {
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: c */
    public final void mo61590c() {
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: j0 */
    public final void mo61591j0(Bundle bundle) {
        InterfaceC8605c interfaceC8605c = this.f98408a;
        if (interfaceC8605c != null) {
            try {
                interfaceC8605c.mo45566j0(bundle);
            } catch (RemoteException e10) {
                C0195o.m905d("RemoteException in onDismissed", e10);
            }
        }
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10547a.a
    /* JADX INFO: renamed from: t0 */
    public final void mo61592t0(Bundle bundle) {
        InterfaceC8605c interfaceC8605c = this.f98408a;
        if (interfaceC8605c != null) {
            try {
                interfaceC8605c.mo45567t0(bundle);
            } catch (RemoteException e10) {
                C0195o.m905d("RemoteException in onShown", e10);
            }
        }
    }
}
