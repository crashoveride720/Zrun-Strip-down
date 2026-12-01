package p031b9;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p365h9.C14191f;
import p365h9.C14197l;

/* JADX INFO: renamed from: b9.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C1568r {

    /* JADX INFO: renamed from: d */
    public static volatile C1568r f7188d;

    /* JADX INFO: renamed from: a */
    public final c f7189a;

    /* JADX INFO: renamed from: b */
    public final Set<InterfaceC1552b.a> f7190b = new HashSet();

    /* JADX INFO: renamed from: c */
    public boolean f7191c;

    /* JADX INFO: renamed from: b9.r$a */
    public class a implements C14191f.b<ConnectivityManager> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f7192a;

        public a(Context context) {
            this.f7192a = context;
        }

        @Override // p365h9.C14191f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f7192a.getSystemService("connectivity");
        }
    }

    /* JADX INFO: renamed from: b9.r$b */
    public class b implements InterfaceC1552b.a {
        public b() {
        }

        @Override // p031b9.InterfaceC1552b.a
        /* JADX INFO: renamed from: a */
        public void mo8172a(boolean z10) {
            ArrayList arrayList;
            C14197l.m74659b();
            synchronized (C1568r.this) {
                arrayList = new ArrayList(C1568r.this.f7190b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC1552b.a) it.next()).mo8172a(z10);
            }
        }
    }

    /* JADX INFO: renamed from: b9.r$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo8203a();

        /* JADX INFO: renamed from: b */
        boolean mo8204b();
    }

    /* JADX INFO: renamed from: b9.r$d */
    public static final class d implements c {

        /* JADX INFO: renamed from: a */
        public boolean f7195a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC1552b.a f7196b;

        /* JADX INFO: renamed from: c */
        public final C14191f.b<ConnectivityManager> f7197c;

        /* JADX INFO: renamed from: d */
        public final ConnectivityManager.NetworkCallback f7198d = new a();

        /* JADX INFO: renamed from: b9.r$d$a */
        public class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: b9.r$d$a$a, reason: collision with other inner class name */
            public class RunnableC21439a implements Runnable {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f7200a;

                public RunnableC21439a(boolean z10) {
                    this.f7200a = z10;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.m8205a(this.f7200a);
                }
            }

            public a() {
            }

            /* JADX INFO: renamed from: a */
            public void m8205a(boolean z10) {
                C14197l.m74659b();
                d dVar = d.this;
                boolean z11 = dVar.f7195a;
                dVar.f7195a = z10;
                if (z11 != z10) {
                    dVar.f7196b.mo8172a(z10);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m8206b(boolean z10) {
                C14197l.m74680w(new RunnableC21439a(z10));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                m8206b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                m8206b(false);
            }
        }

        public d(C14191f.b<ConnectivityManager> bVar, InterfaceC1552b.a aVar) {
            this.f7197c = bVar;
            this.f7196b = aVar;
        }

        @Override // p031b9.C1568r.c
        /* JADX INFO: renamed from: a */
        public void mo8203a() {
            this.f7197c.get().unregisterNetworkCallback(this.f7198d);
        }

        @Override // p031b9.C1568r.c
        @SuppressLint({"MissingPermission"})
        /* JADX INFO: renamed from: b */
        public boolean mo8204b() {
            this.f7195a = this.f7197c.get().getActiveNetwork() != null;
            try {
                this.f7197c.get().registerDefaultNetworkCallback(this.f7198d);
                return true;
            } catch (RuntimeException e10) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e10);
                }
                return false;
            }
        }
    }

    public C1568r(Context context) {
        this.f7189a = new d(C14191f.m74638a(new a(context)), new b());
    }

    /* JADX INFO: renamed from: a */
    public static C1568r m8197a(Context context) {
        if (f7188d == null) {
            synchronized (C1568r.class) {
                try {
                    if (f7188d == null) {
                        f7188d = new C1568r(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f7188d;
    }

    /* JADX INFO: renamed from: b */
    public final void m8198b() {
        if (this.f7191c || this.f7190b.isEmpty()) {
            return;
        }
        this.f7191c = this.f7189a.mo8204b();
    }

    /* JADX INFO: renamed from: c */
    public final void m8199c() {
        if (this.f7191c && this.f7190b.isEmpty()) {
            this.f7189a.mo8203a();
            this.f7191c = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m8200d(InterfaceC1552b.a aVar) {
        this.f7190b.add(aVar);
        m8198b();
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m8201e(InterfaceC1552b.a aVar) {
        this.f7190b.remove(aVar);
        m8199c();
    }
}
