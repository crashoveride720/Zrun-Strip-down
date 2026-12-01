package p680vd;

import ae.C0198r;
import ae.C0199s;
import ae.InterfaceC0197q;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import java.util.Objects;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.s */
/* JADX INFO: loaded from: classes3.dex */
public final class C19436s extends AbstractC19460w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f97874b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19454v f97875c;

    public C19436s(C19454v c19454v, Context context) {
        this.f97874b = context;
        Objects.requireNonNull(c19454v);
        this.f97875c = c19454v;
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo93456a() {
        C19454v.m93595k(this.f97874b, "mobile_ads_settings");
        return new BinderC19351d4();
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo93457b() throws RemoteException {
        Context context = this.f97874b;
        b40.m46816a(context);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44200wc)).booleanValue()) {
            return this.f97875c.m93608n().m93620c(this.f97874b);
        }
        try {
            IBinder iBinderM93631R1 = ((C19468x1) C0199s.m915a(context, "com.google.android.gms.ads.ChimeraMobileAdsSettingManagerCreatorImpl", new InterfaceC0197q() { // from class: vd.r
                @Override // ae.InterfaceC0197q
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Object mo914a(Object obj) {
                    IBinder iBinder = (IBinder) obj;
                    if (iBinder == null) {
                        return null;
                    }
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
                    return iInterfaceQueryLocalInterface instanceof C19468x1 ? (C19468x1) iInterfaceQueryLocalInterface : new C19468x1(iBinder);
                }
            })).m93631R1(BinderC19072b.m92462n1(context), ModuleDescriptor.MODULE_VERSION);
            if (iBinderM93631R1 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderM93631R1.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            return iInterfaceQueryLocalInterface instanceof InterfaceC19462w1 ? (InterfaceC19462w1) iInterfaceQueryLocalInterface : new C19450u1(iBinderM93631R1);
        } catch (C0198r e10) {
            e = e10;
            C19454v c19454v = this.f97875c;
            c19454v.m93612r(al0.m46323c(this.f97874b));
            c19454v.m93611q().mo46331b(e, "ClientApiBroker.getMobileAdsSettingsManager");
            return null;
        } catch (RemoteException e11) {
            e = e11;
            C19454v c19454v2 = this.f97875c;
            c19454v2.m93612r(al0.m46323c(this.f97874b));
            c19454v2.m93611q().mo46331b(e, "ClientApiBroker.getMobileAdsSettingsManager");
            return null;
        } catch (NullPointerException e12) {
            e = e12;
            C19454v c19454v3 = this.f97875c;
            c19454v3.m93612r(al0.m46323c(this.f97874b));
            c19454v3.m93611q().mo46331b(e, "ClientApiBroker.getMobileAdsSettingsManager");
            return null;
        }
    }

    @Override // p680vd.AbstractC19460w
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException {
        return interfaceC19402m1.mo45552Y2(BinderC19072b.m92462n1(this.f97874b), ModuleDescriptor.MODULE_VERSION);
    }
}
