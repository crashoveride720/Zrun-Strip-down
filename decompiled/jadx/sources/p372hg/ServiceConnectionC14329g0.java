package p372hg;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: hg.g0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC14329g0 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C14333i0 f78979a;

    public /* synthetic */ ServiceConnectionC14329g0(C14333i0 c14333i0, C14331h0 c14331h0) {
        Objects.requireNonNull(c14333i0);
        this.f78979a = c14333i0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "onServiceConnected: ".concat(String.valueOf(componentName)));
        }
        this.f78979a.m75114t(new Runnable() { // from class: hg.e0
            @Override // java.lang.Runnable
            public final void run() {
                ServiceConnectionC14329g0 serviceConnectionC14329g0 = this.f78973a;
                C14333i0 c14333i0 = serviceConnectionC14329g0.f78979a;
                c14333i0.f78991k = (IInterface) c14333i0.f78988h.mo75115a(iBinder);
                Log.i("ServiceConnMgrImpl", "notifyOnConnected");
                C14333i0.m75105o(c14333i0);
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "linkToDeath");
                }
                try {
                    IInterface iInterface = c14333i0.f78991k;
                    if (iInterface == null) {
                        throw null;
                    }
                    iInterface.asBinder().linkToDeath(c14333i0.f78989i, 0);
                    C14333i0 c14333i1 = serviceConnectionC14329g0.f78979a;
                    c14333i1.f78986f = false;
                    synchronized (c14333i1.f78984d) {
                        try {
                            Iterator it = c14333i1.f78984d.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            c14333i1.f78984d.clear();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (RemoteException e10) {
                    Log.e("ServiceConnMgrImpl", "linkToDeath failed", e10);
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "onServiceDisconnected: ".concat(String.valueOf(componentName)));
        }
        this.f78979a.m75114t(new Runnable() { // from class: hg.f0
            @Override // java.lang.Runnable
            public final void run() {
                C14333i0 c14333i0 = this.f78977a.f78979a;
                if (c14333i0.f78991k != null) {
                    if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                        Log.i("ServiceConnMgrImpl", "unlinkToDeath");
                    }
                    IInterface iInterface = c14333i0.f78991k;
                    iInterface.getClass();
                    iInterface.asBinder().unlinkToDeath(c14333i0.f78989i, 0);
                    c14333i0.f78991k = null;
                    Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in onServiceDisconnected()");
                    c14333i0.m75113s();
                }
                c14333i0.f78986f = false;
            }
        });
    }
}
