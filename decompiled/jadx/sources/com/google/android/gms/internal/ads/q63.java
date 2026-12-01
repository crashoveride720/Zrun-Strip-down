package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzez;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReference;
import p629t0.C18570g;
import p657ud.C19070s;
import p680vd.AbstractBinderC19438s1;
import p680vd.InterfaceC19444t1;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class q63 {

    /* JADX INFO: renamed from: d */
    public static q63 f54844d;

    /* JADX INFO: renamed from: a */
    public final Context f54845a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19444t1 f54846b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f54847c = new AtomicReference();

    public q63(Context context, InterfaceC19444t1 interfaceC19444t1) {
        this.f54845a = context;
        this.f54846b = interfaceC19444t1;
    }

    /* JADX INFO: renamed from: a */
    public static q63 m54610a(Context context) {
        synchronized (q63.class) {
            try {
                q63 q63Var = f54844d;
                if (q63Var != null) {
                    return q63Var;
                }
                Context applicationContext = context.getApplicationContext();
                long jLongValue = ((Long) f60.f47373b.m53280e()).longValue();
                InterfaceC19444t1 interfaceC19444t1M54611f = null;
                if (jLongValue > 0 && jLongValue <= 263305000) {
                    interfaceC19444t1M54611f = m54611f(applicationContext);
                }
                q63 q63Var2 = new q63(applicationContext, interfaceC19444t1M54611f);
                f54844d = q63Var2;
                return q63Var2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC19444t1 m54611f(Context context) {
        try {
            return AbstractBinderC19438s1.asInterface((IBinder) context.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(Context.class).newInstance(context));
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Failed to retrieve lite SDK info.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final VersionInfoParcel m54612b(int i10, boolean z10, int i11) {
        zzez zzezVarM54616g;
        C19070s.m92441g();
        boolean zM98826h = C21148d2.m98826h(this.f54845a);
        VersionInfoParcel versionInfoParcel = new VersionInfoParcel(ModuleDescriptor.MODULE_VERSION, i11, true, zM98826h);
        return (((Boolean) f60.f47374c.m53280e()).booleanValue() && (zzezVarM54616g = m54616g()) != null) ? new VersionInfoParcel(ModuleDescriptor.MODULE_VERSION, zzezVarM54616g.zza(), true, zM98826h) : versionInfoParcel;
    }

    /* JADX INFO: renamed from: c */
    public final void m54613c(mg0 mg0Var) {
        mg0 adapterCreator;
        if (!((Boolean) f60.f47372a.m53280e()).booleanValue()) {
            C18570g.m89983a(this.f54847c, null, mg0Var);
            return;
        }
        InterfaceC19444t1 interfaceC19444t1 = this.f54846b;
        if (interfaceC19444t1 == null) {
            adapterCreator = null;
        } else {
            try {
                adapterCreator = interfaceC19444t1.getAdapterCreator();
            } catch (RemoteException unused) {
                adapterCreator = null;
            }
        }
        AtomicReference atomicReference = this.f54847c;
        if (adapterCreator != null) {
            mg0Var = adapterCreator;
        }
        C18570g.m89983a(atomicReference, null, mg0Var);
    }

    /* JADX INFO: renamed from: d */
    public final mg0 m54614d() {
        return (mg0) this.f54847c.get();
    }

    /* JADX INFO: renamed from: e */
    public final String m54615e() {
        zzez zzezVarM54616g = m54616g();
        if (zzezVarM54616g != null) {
            return zzezVarM54616g.zzb();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final zzez m54616g() {
        InterfaceC19444t1 interfaceC19444t1 = this.f54846b;
        if (interfaceC19444t1 != null) {
            try {
                return interfaceC19444t1.getLiteSdkVersion();
            } catch (RemoteException unused) {
            }
        }
        return null;
    }
}
