package p680vd;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.o60;
import com.google.android.gms.internal.ads.z50;
import com.umeng.ccg.C11902a;

/* JADX INFO: renamed from: vd.w */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC19460w {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC19402m1 f97902a;

    static {
        InterfaceC19402m1 c19390k1 = null;
        try {
            Object objNewInstance = C19454v.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(null).newInstance(null);
            if (objNewInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) objNewInstance;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
                c19390k1 = iInterfaceQueryLocalInterface instanceof InterfaceC19402m1 ? (InterfaceC19402m1) iInterfaceQueryLocalInterface : new C19390k1(iBinder);
            } else {
                C0195o.m907f("ClientApi class is not an instance of IBinder.");
            }
        } catch (Exception unused) {
            C0195o.m907f("Failed to instantiate ClientApi class.");
        }
        f97902a = c19390k1;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo93456a();

    /* JADX INFO: renamed from: b */
    public abstract Object mo93457b() throws RemoteException;

    /* JADX INFO: renamed from: c */
    public abstract Object mo93458c(InterfaceC19402m1 interfaceC19402m1) throws RemoteException;

    /* JADX INFO: renamed from: d */
    public final Object m93616d(Context context, boolean z10) {
        boolean z11;
        Object objM93617e;
        if (!z10) {
            C19466x.m93622a();
            if (!C0186f.m849D(context, 12451000)) {
                C0195o.m902a("Google Play Services is not available.");
                z10 = true;
            }
        }
        boolean z12 = false;
        boolean z13 = !(DynamiteModule.m45864a(context, ModuleDescriptor.MODULE_ID) <= DynamiteModule.m45865c(context, ModuleDescriptor.MODULE_ID));
        b40.m46816a(context);
        if (((Boolean) z50.f60807a.m53280e()).booleanValue()) {
            z11 = false;
        } else {
            boolean z14 = z10 | z13;
            if (((Boolean) z50.f60808b.m53280e()).booleanValue()) {
                z11 = true;
                z12 = true;
            } else {
                z12 = z14;
                z11 = false;
            }
        }
        if (z12) {
            objM93617e = m93617e();
            if (objM93617e == null && !z11) {
                objM93617e = m93618f();
            }
        } else {
            Object objM93618f = m93618f();
            if (objM93618f == null) {
                if (C19466x.m93629h().nextInt(((Long) o60.f53690a.m53280e()).intValue()) == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString(C11902a.f67838w, "dynamite_load");
                    bundle.putInt("is_missing", 1);
                    C19466x.m93622a().m871t(context, C19466x.m93628g().afmaVersion, "gmob-apps", bundle, true);
                }
            }
            objM93617e = objM93618f == null ? m93617e() : objM93618f;
        }
        return objM93617e == null ? mo93456a() : objM93617e;
    }

    /* JADX INFO: renamed from: e */
    public final Object m93617e() {
        InterfaceC19402m1 interfaceC19402m1 = f97902a;
        if (interfaceC19402m1 == null) {
            C0195o.m907f("ClientApi class cannot be loaded.");
            return null;
        }
        try {
            return mo93458c(interfaceC19402m1);
        } catch (RemoteException e10) {
            C0195o.m908g("Cannot invoke local loader using ClientApi class.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final Object m93618f() {
        try {
            return mo93457b();
        } catch (RemoteException e10) {
            C0195o.m908g("Cannot invoke remote loader.", e10);
            return null;
        }
    }
}
