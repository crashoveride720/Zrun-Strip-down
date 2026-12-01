package p745y2;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;
import com.efs.sdk.base.core.util.NetworkUtil;
import p631t2.C18642w;
import p631t2.InterfaceC18614i;
import p631t2.InterfaceC18634s;

/* JADX INFO: renamed from: y2.s4 */
/* JADX INFO: loaded from: classes.dex */
public final class C20493s4 {

    /* JADX INFO: renamed from: a */
    public final a f100968a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18634s f100969b;

    /* JADX INFO: renamed from: c */
    public boolean f100970c;

    /* JADX INFO: renamed from: d */
    public boolean f100971d;

    /* JADX INFO: renamed from: y2.s4$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f100972a;

        /* JADX INFO: renamed from: b */
        public WifiManager.WifiLock f100973b;

        public a(Context context) {
            this.f100972a = context;
        }

        /* JADX INFO: renamed from: a */
        public void m96632a(boolean z10, boolean z11) {
            if (z10 && this.f100973b == null) {
                WifiManager wifiManager = (WifiManager) this.f100972a.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
                if (wifiManager == null) {
                    C18642w.m90344i("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                    return;
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                    this.f100973b = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
            }
            WifiManager.WifiLock wifiLock = this.f100973b;
            if (wifiLock == null) {
                return;
            }
            if (z10 && z11) {
                wifiLock.acquire();
            } else {
                wifiLock.release();
            }
        }
    }

    public C20493s4(Context context, Looper looper, InterfaceC18614i interfaceC18614i) {
        this.f100968a = new a(context.getApplicationContext());
        this.f100969b = interfaceC18614i.mo90080d(looper, null);
    }

    /* JADX INFO: renamed from: c */
    public void m96630c(final boolean z10) {
        if (this.f100970c == z10) {
            return;
        }
        this.f100970c = z10;
        final boolean z11 = this.f100971d;
        this.f100969b.mo90197g(new Runnable() { // from class: y2.q4
            @Override // java.lang.Runnable
            public final void run() {
                this.f100910a.f100968a.m96632a(z10, z11);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public void m96631d(final boolean z10) {
        if (this.f100971d == z10) {
            return;
        }
        this.f100971d = z10;
        if (this.f100970c) {
            this.f100969b.mo90197g(new Runnable() { // from class: y2.r4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f100939a.f100968a.m96632a(true, z10);
                }
            });
        }
    }
}
