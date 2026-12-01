package p680vd;

import ae.C0195o;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import p658ue.AbstractC19073c;
import p658ue.BinderC19072b;

/* JADX INFO: renamed from: vd.w3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19464w3 extends AbstractC19073c {
    public C19464w3() {
        super("com.google.android.gms.ads.MobileAdsSettingManagerCreatorImpl");
    }

    @Override // p658ue.AbstractC19073c
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo46295a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManagerCreator");
        return iInterfaceQueryLocalInterface instanceof C19468x1 ? (C19468x1) iInterfaceQueryLocalInterface : new C19468x1(iBinder);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC19462w1 m93620c(Context context) {
        try {
            IBinder iBinderM93631R1 = ((C19468x1) m92464b(context)).m93631R1(BinderC19072b.m92462n1(context), ModuleDescriptor.MODULE_VERSION);
            if (iBinderM93631R1 == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderM93631R1.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            return iInterfaceQueryLocalInterface instanceof InterfaceC19462w1 ? (InterfaceC19462w1) iInterfaceQueryLocalInterface : new C19450u1(iBinderM93631R1);
        } catch (RemoteException e10) {
            e = e10;
            C0195o.m908g("Could not get remote MobileAdsSettingManager.", e);
            return null;
        } catch (AbstractC19073c.a e11) {
            e = e11;
            C0195o.m908g("Could not get remote MobileAdsSettingManager.", e);
            return null;
        }
    }
}
