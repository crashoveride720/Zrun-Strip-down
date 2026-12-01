package p372hg;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import bf.C1598j;
import bf.InterfaceC1595g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: hg.i0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C14333i0 implements InterfaceC14362x {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1595g f78981a;

    /* JADX INFO: renamed from: b */
    public final Context f78982b;

    /* JADX INFO: renamed from: c */
    public final String f78983c;

    /* JADX INFO: renamed from: f */
    public boolean f78986f;

    /* JADX INFO: renamed from: g */
    public final Intent f78987g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC14358v f78988h;

    /* JADX INFO: renamed from: j */
    public ServiceConnection f78990j;

    /* JADX INFO: renamed from: k */
    public IInterface f78991k;

    /* JADX INFO: renamed from: d */
    public final List f78984d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final List f78985e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i */
    public final IBinder.DeathRecipient f78989i = new IBinder.DeathRecipient() { // from class: hg.d0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C14333i0.m75101j(this.f78970a);
        }
    };

    public C14333i0(Context context, final String str, Intent intent, InterfaceC14358v interfaceC14358v) {
        this.f78982b = context;
        this.f78983c = str;
        this.f78987g = intent;
        this.f78988h = interfaceC14358v;
        this.f78981a = C1598j.m8289a(new InterfaceC1595g() { // from class: hg.c0
            @Override // bf.InterfaceC1595g
            /* JADX INFO: renamed from: k */
            public final Object mo8288k() {
                HandlerThread handlerThread = new HandlerThread(str, 10);
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m75099g(C14333i0 c14333i0) {
        if (c14333i0.f78991k != null) {
            if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                Log.i("ServiceConnMgrImpl", "Unbind from service.");
            }
            Context context = c14333i0.f78982b;
            ServiceConnection serviceConnection = c14333i0.f78990j;
            serviceConnection.getClass();
            context.unbindService(serviceConnection);
            c14333i0.f78986f = false;
            c14333i0.f78991k = null;
            c14333i0.f78990j = null;
            List list = c14333i0.f78984d;
            synchronized (list) {
                list.clear();
            }
            Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in unbind()");
            c14333i0.m75113s();
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m75100h(C14333i0 c14333i0) {
        if (c14333i0.f78991k != null) {
            c14333i0.f78991k = null;
            Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in reportBinderDeath()");
            c14333i0.m75113s();
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m75101j(final C14333i0 c14333i0) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "Binder has died: ".concat(c14333i0.f78983c));
        }
        List list = c14333i0.f78984d;
        synchronized (list) {
            list.clear();
        }
        c14333i0.m75114t(new Runnable() { // from class: hg.z
            @Override // java.lang.Runnable
            public final void run() {
                C14333i0.m75100h(this.f79046a);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m75102l(C14333i0 c14333i0, Runnable runnable) {
        if (c14333i0.f78991k != null || c14333i0.f78986f) {
            if (!c14333i0.f78986f) {
                runnable.run();
                return;
            }
            if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                Log.i("ServiceConnMgrImpl", "Waiting to bind to the service.");
            }
            List list = c14333i0.f78984d;
            synchronized (list) {
                list.add(runnable);
            }
            return;
        }
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "Initiate binding to the service.");
        }
        List list2 = c14333i0.f78984d;
        synchronized (list2) {
            list2.add(runnable);
        }
        ServiceConnectionC14329g0 serviceConnectionC14329g0 = new ServiceConnectionC14329g0(c14333i0, null);
        c14333i0.f78990j = serviceConnectionC14329g0;
        c14333i0.f78986f = true;
        if (c14333i0.f78982b.bindService(c14333i0.f78987g, serviceConnectionC14329g0, 65)) {
            return;
        }
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "Failed to bind to the service.");
        }
        c14333i0.f78986f = false;
        List list3 = c14333i0.f78984d;
        synchronized (list3) {
            list3.clear();
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* bridge */ /* synthetic */ void m75105o(C14333i0 c14333i0) {
        Iterator it = c14333i0.f78985e.iterator();
        while (it.hasNext()) {
            ((InterfaceC14360w) it.next()).mo61612N0();
        }
    }

    @Override // p372hg.InterfaceC14362x
    /* JADX INFO: renamed from: a */
    public final void mo75108a(InterfaceC14360w interfaceC14360w) {
        this.f78985e.add(interfaceC14360w);
    }

    @Override // p372hg.InterfaceC14362x
    /* JADX INFO: renamed from: b */
    public final void mo75109b(final Runnable runnable) {
        m75114t(new Runnable() { // from class: hg.a0
            @Override // java.lang.Runnable
            public final void run() {
                C14333i0.m75102l(this.f78962a, runnable);
            }
        });
    }

    @Override // p372hg.InterfaceC14362x
    /* JADX INFO: renamed from: i */
    public final void mo75110i() {
        m75114t(new Runnable() { // from class: hg.y
            @Override // java.lang.Runnable
            public final void run() {
                C14333i0.m75099g(this.f79044a);
            }
        });
    }

    @Override // p372hg.InterfaceC14362x
    /* JADX INFO: renamed from: k */
    public final Handler mo75111k() {
        return (Handler) this.f78981a.mo8288k();
    }

    @Override // p372hg.InterfaceC14362x
    /* JADX INFO: renamed from: p */
    public final IInterface mo75112p() {
        return this.f78991k;
    }

    /* JADX INFO: renamed from: s */
    public final void m75113s() {
        Iterator it = this.f78985e.iterator();
        while (it.hasNext()) {
            ((InterfaceC14360w) it.next()).mo61617l();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m75114t(final Runnable runnable) {
        mo75111k().post(new Runnable() { // from class: hg.b0
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } catch (RuntimeException e10) {
                    Log.e("ServiceConnMgrImpl", "error caused by ", e10);
                }
            }
        });
    }
}
