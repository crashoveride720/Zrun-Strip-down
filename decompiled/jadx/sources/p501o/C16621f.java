package p501o;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import p037c.InterfaceC2065a;
import p037c.InterfaceC2066b;

/* JADX INFO: renamed from: o.f */
/* JADX INFO: loaded from: classes.dex */
public final class C16621f {

    /* JADX INFO: renamed from: a */
    public final Object f86423a = new Object();

    /* JADX INFO: renamed from: b */
    public final InterfaceC2066b f86424b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2065a f86425c;

    /* JADX INFO: renamed from: d */
    public final ComponentName f86426d;

    /* JADX INFO: renamed from: e */
    public final PendingIntent f86427e;

    public C16621f(InterfaceC2066b interfaceC2066b, InterfaceC2065a interfaceC2065a, ComponentName componentName, PendingIntent pendingIntent) {
        this.f86424b = interfaceC2066b;
        this.f86425c = interfaceC2065a;
        this.f86426d = componentName;
        this.f86427e = pendingIntent;
    }

    /* JADX INFO: renamed from: a */
    public final void m83295a(Bundle bundle) {
        PendingIntent pendingIntent = this.f86427e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m83296b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        m83295a(bundle2);
        return bundle2;
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m83297c(Uri uri) {
        Bundle bundle = new Bundle();
        if (uri != null) {
            bundle.putParcelable("target_origin", uri);
        }
        if (this.f86427e != null) {
            m83295a(bundle);
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public IBinder m83298d() {
        return this.f86425c.asBinder();
    }

    /* JADX INFO: renamed from: e */
    public ComponentName m83299e() {
        return this.f86426d;
    }

    /* JADX INFO: renamed from: f */
    public PendingIntent m83300f() {
        return this.f86427e;
    }

    /* JADX INFO: renamed from: g */
    public int m83301g(String str, Bundle bundle) {
        int iMo8827k3;
        Bundle bundleM83296b = m83296b(bundle);
        synchronized (this.f86423a) {
            try {
                try {
                    iMo8827k3 = this.f86424b.mo8827k3(this.f86425c, str, bundleM83296b);
                } catch (RemoteException unused) {
                    return -2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iMo8827k3;
    }

    /* JADX INFO: renamed from: h */
    public boolean m83302h(Uri uri) {
        return m83303i(uri, null, new Bundle());
    }

    /* JADX INFO: renamed from: i */
    public boolean m83303i(Uri uri, Uri uri2, Bundle bundle) {
        try {
            Bundle bundleM83297c = m83297c(uri2);
            if (bundleM83297c == null) {
                return this.f86424b.mo8825H4(this.f86425c, uri);
            }
            bundle.putAll(bundleM83297c);
            return this.f86424b.mo8826P5(this.f86425c, uri, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
