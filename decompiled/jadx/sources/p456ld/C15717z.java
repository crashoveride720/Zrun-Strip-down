package p456ld;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: ld.z */
/* JADX INFO: loaded from: classes3.dex */
public final class C15717z {

    /* JADX INFO: renamed from: e */
    public static C15717z f83912e;

    /* JADX INFO: renamed from: a */
    public final Handler f83913a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<WeakReference<c>> f83914b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c */
    public final Object f83915c = new Object();

    /* JADX INFO: renamed from: d */
    public int f83916d = 0;

    /* JADX INFO: renamed from: ld.z$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static volatile boolean f83917a;
    }

    /* JADX INFO: renamed from: ld.z$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo79240a(int i10);
    }

    /* JADX INFO: renamed from: ld.z$d */
    public final class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int iM80767g = C15717z.m80767g(context);
            int i10 = C15703m0.f83822a;
            if (i10 >= 29 && !b.f83917a && iM80767g == 5) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) C15678a.m80393e((TelephonyManager) context.getSystemService("phone"));
                    e eVar = new e();
                    if (i10 < 31) {
                        telephonyManager.listen(eVar, 1);
                    } else {
                        telephonyManager.listen(eVar, 1048576);
                    }
                    telephonyManager.listen(eVar, 0);
                    return;
                } catch (RuntimeException unused) {
                }
            }
            C15717z.this.m80771j(iM80767g);
        }
    }

    /* JADX INFO: renamed from: ld.z$e */
    public class e extends PhoneStateListener {
        public e() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
            C15717z.this.m80771j(overrideNetworkType == 3 || overrideNetworkType == 4 ? 10 : 5);
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) {
            String string = serviceState == null ? "" : serviceState.toString();
            C15717z.this.m80771j(string.contains("nrState=CONNECTED") || string.contains("nrState=NOT_RESTRICTED") ? 10 : 5);
        }
    }

    public C15717z(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new d(), intentFilter);
    }

    /* JADX INFO: renamed from: d */
    public static synchronized C15717z m80765d(Context context) {
        try {
            if (f83912e == null) {
                f83912e = new C15717z(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f83912e;
    }

    /* JADX INFO: renamed from: e */
    public static int m80766e(NetworkInfo networkInfo) {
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
                return C15703m0.f83822a >= 29 ? 9 : 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m80767g(Context context) {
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
                return m80766e(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i10;
    }

    /* JADX INFO: renamed from: f */
    public int m80768f() {
        int i10;
        synchronized (this.f83915c) {
            i10 = this.f83916d;
        }
        return i10;
    }

    /* JADX INFO: renamed from: h */
    public void m80769h(final c cVar) {
        m80770i();
        this.f83914b.add(new WeakReference<>(cVar));
        this.f83913a.post(new Runnable() { // from class: ld.y
            @Override // java.lang.Runnable
            public final void run() {
                cVar.mo79240a(this.f83910a.m80768f());
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final void m80770i() {
        for (WeakReference<c> weakReference : this.f83914b) {
            if (weakReference.get() == null) {
                this.f83914b.remove(weakReference);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m80771j(int i10) {
        synchronized (this.f83915c) {
            try {
                if (this.f83916d == i10) {
                    return;
                }
                this.f83916d = i10;
                for (WeakReference<c> weakReference : this.f83914b) {
                    c cVar = weakReference.get();
                    if (cVar != null) {
                        cVar.mo79240a(i10);
                    } else {
                        this.f83914b.remove(weakReference);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
