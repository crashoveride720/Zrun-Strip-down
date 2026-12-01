package p631t2;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: t2.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18601b0 {

    /* JADX INFO: renamed from: f */
    public static C18601b0 f94421f;

    /* JADX INFO: renamed from: a */
    public final Executor f94422a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<d> f94423b;

    /* JADX INFO: renamed from: c */
    public final Object f94424c;

    /* JADX INFO: renamed from: d */
    public int f94425d;

    /* JADX INFO: renamed from: e */
    public boolean f94426e;

    /* JADX INFO: renamed from: t2.b0$b */
    public static final class b {

        /* JADX INFO: renamed from: t2.b0$b$a */
        public static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a */
            public final C18601b0 f94427a;

            public a(C18601b0 c18601b0) {
                this.f94427a = c18601b0;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f94427a.m90035m(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m90036a(Context context, C18601b0 c18601b0) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) C18598a.m90016e((TelephonyManager) context.getSystemService("phone"));
                a aVar = new a(c18601b0);
                telephonyManager.registerTelephonyCallback(c18601b0.f94422a, aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                c18601b0.m90035m(5);
            }
        }
    }

    /* JADX INFO: renamed from: t2.b0$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo75719a(int i10);
    }

    /* JADX INFO: renamed from: t2.b0$d */
    public final class d {

        /* JADX INFO: renamed from: a */
        public final WeakReference<c> f94428a;

        /* JADX INFO: renamed from: b */
        public final Executor f94429b;

        public d(c cVar, Executor executor) {
            this.f94428a = new WeakReference<>(cVar);
            this.f94429b = executor;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m90037a(d dVar) {
            c cVar = dVar.f94428a.get();
            if (cVar != null) {
                cVar.mo75719a(C18601b0.this.m90030g());
            }
        }

        /* JADX INFO: renamed from: b */
        public void m90038b() {
            this.f94429b.execute(new Runnable() { // from class: t2.f0
                @Override // java.lang.Runnable
                public final void run() {
                    C18601b0.d.m90037a(this.f94444a);
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public boolean m90039c() {
            return this.f94428a.get() == null;
        }
    }

    /* JADX INFO: renamed from: t2.b0$e */
    public final class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            C18601b0.this.f94422a.execute(new Runnable() { // from class: t2.g0
                @Override // java.lang.Runnable
                public final void run() {
                    C18601b0.this.m90031i(context);
                }
            });
        }
    }

    public C18601b0(final Context context) {
        Executor executorM90022a = C18600b.m90022a();
        this.f94422a = executorM90022a;
        this.f94423b = new CopyOnWriteArrayList<>();
        this.f94424c = new Object();
        this.f94425d = 0;
        executorM90022a.execute(new Runnable() { // from class: t2.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f94418a.m90032j(context);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static synchronized C18601b0 m90027e(Context context) {
        try {
            if (f94421f == null) {
                f94421f = new C18601b0(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f94421f;
    }

    /* JADX INFO: renamed from: f */
    public static int m90028f(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return Build.VERSION.SDK_INT >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m90029h(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i10 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i10 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return m90028f(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public int m90030g() {
        int i10;
        synchronized (this.f94424c) {
            i10 = this.f94425d;
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public final void m90031i(Context context) {
        int iM90029h = m90029h(context);
        if (Build.VERSION.SDK_INT < 31 || iM90029h != 5) {
            m90035m(iM90029h);
        } else {
            b.m90036a(context, this);
        }
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: j */
    public final void m90032j(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new e(), intentFilter);
    }

    /* JADX INFO: renamed from: k */
    public void m90033k(c cVar, Executor executor) {
        boolean z10;
        m90034l();
        d dVar = new d(cVar, executor);
        synchronized (this.f94424c) {
            this.f94423b.add(dVar);
            z10 = this.f94426e;
        }
        if (z10) {
            dVar.m90038b();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m90034l() {
        for (d dVar : this.f94423b) {
            if (dVar.m90039c()) {
                this.f94423b.remove(dVar);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m90035m(int i10) {
        m90034l();
        synchronized (this.f94424c) {
            try {
                if (this.f94426e && this.f94425d == i10) {
                    return;
                }
                this.f94426e = true;
                this.f94425d = i10;
                Iterator<d> it = this.f94423b.iterator();
                while (it.hasNext()) {
                    it.next().m90038b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
