package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class x44 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ d54 f59543a;

    public /* synthetic */ x44(d54 d54Var, byte[] bArr) {
        Objects.requireNonNull(d54Var);
        this.f59543a = d54Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        d54 d54Var = this.f59543a;
        d54Var.m48088i().m48558a("LmdServiceConnectionManager.onServiceConnected(%s)", componentName);
        d54Var.m48087h(new Runnable() { // from class: com.google.android.gms.internal.ads.w44
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                g34 g34VarM49049a6 = f34.m49049a6(iBinder);
                x44 x44Var = this.f58907a;
                d54 d54Var2 = x44Var.f59543a;
                d54Var2.m48093n(g34VarM49049a6);
                d54Var2.m48088i().m48558a("linkToDeath", new Object[0]);
                try {
                    IInterface iInterfaceM48092m = d54Var2.m48092m();
                    if (iInterfaceM48092m == null) {
                        throw null;
                    }
                    iInterfaceM48092m.asBinder().linkToDeath(d54Var2.m48091l(), 0);
                    d54 d54Var3 = x44Var.f59543a;
                    d54Var3.m48090k(false);
                    synchronized (d54Var3.m48089j()) {
                        try {
                            Iterator it = d54Var3.m48089j().iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            d54Var3.m48089j().clear();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (RemoteException e10) {
                    x44Var.f59543a.m48088i().m48561d(e10, "linkToDeath failed", new Object[0]);
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        d54 d54Var = this.f59543a;
        d54Var.m48088i().m48558a("LmdServiceConnectionManager.onServiceDisconnected(%s)", componentName);
        d54Var.m48087h(new Runnable() { // from class: com.google.android.gms.internal.ads.v44
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                d54 d54Var2 = this.f58328a.f59543a;
                d54Var2.m48088i().m48558a("unlinkToDeath", new Object[0]);
                IInterface iInterfaceM48092m = d54Var2.m48092m();
                iInterfaceM48092m.getClass();
                iInterfaceM48092m.asBinder().unlinkToDeath(d54Var2.m48091l(), 0);
                d54Var2.m48093n(null);
                d54Var2.m48090k(false);
            }
        });
    }
}
