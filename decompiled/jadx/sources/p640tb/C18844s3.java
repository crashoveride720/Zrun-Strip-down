package p640tb;

import android.content.Context;
import android.net.wifi.WifiManager;
import com.efs.sdk.base.core.util.NetworkUtil;
import p456ld.C15710s;

/* JADX INFO: renamed from: tb.s3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18844s3 {

    /* JADX INFO: renamed from: a */
    public final WifiManager f95763a;

    /* JADX INFO: renamed from: b */
    public WifiManager.WifiLock f95764b;

    /* JADX INFO: renamed from: c */
    public boolean f95765c;

    /* JADX INFO: renamed from: d */
    public boolean f95766d;

    public C18844s3(Context context) {
        this.f95763a = (WifiManager) context.getApplicationContext().getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
    }

    /* JADX INFO: renamed from: a */
    public void m91587a(boolean z10) {
        if (z10 && this.f95764b == null) {
            WifiManager wifiManager = this.f95763a;
            if (wifiManager == null) {
                C15710s.m80717i("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f95764b = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.f95765c = z10;
        m91589c();
    }

    /* JADX INFO: renamed from: b */
    public void m91588b(boolean z10) {
        this.f95766d = z10;
        m91589c();
    }

    /* JADX INFO: renamed from: c */
    public final void m91589c() {
        WifiManager.WifiLock wifiLock = this.f95764b;
        if (wifiLock == null) {
            return;
        }
        if (this.f95765c && this.f95766d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }
}
