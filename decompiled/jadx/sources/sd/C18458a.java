package sd;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.baidu.nplatform.comapi.MapItem;
import com.google.android.gms.common.C8648d;
import com.google.android.gms.common.C8657e;
import com.google.android.gms.common.C8658f;
import com.google.android.gms.common.ServiceConnectionC8619a;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.stats.C8743b;
import com.google.android.gms.common.util.VisibleForTesting;
import com.umeng.analytics.pro.C11869f;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p704we.AbstractBinderC19708e;
import p704we.InterfaceC19709f;

/* JADX INFO: renamed from: sd.a */
/* JADX INFO: loaded from: classes3.dex */
public class C18458a {

    /* JADX INFO: renamed from: a */
    public ServiceConnectionC8619a f94147a;

    /* JADX INFO: renamed from: b */
    public InterfaceC19709f f94148b;

    /* JADX INFO: renamed from: c */
    public boolean f94149c;

    /* JADX INFO: renamed from: d */
    public final Object f94150d;

    /* JADX INFO: renamed from: e */
    public C18460c f94151e;

    /* JADX INFO: renamed from: f */
    public final Context f94152f;

    /* JADX INFO: renamed from: g */
    public final long f94153g;

    /* JADX INFO: renamed from: sd.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f94154a;

        /* JADX INFO: renamed from: b */
        public final boolean f94155b;

        @Deprecated
        public a(String str, boolean z10) {
            this.f94154a = str;
            this.f94155b = z10;
        }

        /* JADX INFO: renamed from: a */
        public String m89611a() {
            return this.f94154a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m89612b() {
            return this.f94155b;
        }

        public String toString() {
            String str = this.f94154a;
            boolean z10 = this.f94155b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(z10);
            return sb2.toString();
        }
    }

    @VisibleForTesting
    public C18458a(Context context, long j10, boolean z10, boolean z11) {
        Context applicationContext;
        this.f94150d = new Object();
        C8690k.m45797i(context);
        if (z10 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f94152f = context;
        this.f94149c = false;
        this.f94153g = j10;
    }

    /* JADX INFO: renamed from: a */
    public static a m89603a(Context context) throws IllegalStateException, C8657e, C8658f, IOException {
        C18458a c18458a = new C18458a(context, -1L, true, false);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c18458a.m89607e(false);
            a aVarM89609g = c18458a.m89609g(-1);
            c18458a.m89608f(aVarM89609g, true, LlmConfig.TEMPERATURE_MIN, SystemClock.elapsedRealtime() - jElapsedRealtime, "", null);
            c18458a.m89606d();
            return aVarM89609g;
        } catch (Throwable th2) {
            try {
                c18458a.m89608f(null, true, LlmConfig.TEMPERATURE_MIN, -1L, "", th2);
                throw th2;
            } catch (Throwable th3) {
                c18458a.m89606d();
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m89604b(Context context) throws C8657e, C8658f, IOException {
        boolean zMo94217j;
        C18458a c18458a = new C18458a(context, -1L, false, false);
        try {
            c18458a.m89607e(false);
            C8690k.m45796h("Calling this from your main thread can lead to deadlock");
            synchronized (c18458a) {
                try {
                    if (!c18458a.f94149c) {
                        synchronized (c18458a.f94150d) {
                            C18460c c18460c = c18458a.f94151e;
                            if (c18460c == null || !c18460c.f94160d) {
                                throw new IOException("AdvertisingIdClient is not connected.");
                            }
                        }
                        try {
                            c18458a.m89607e(false);
                            if (!c18458a.f94149c) {
                                throw new IOException("AdvertisingIdClient cannot reconnect.");
                            }
                        } catch (Exception e10) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                        }
                    }
                    C8690k.m45797i(c18458a.f94147a);
                    C8690k.m45797i(c18458a.f94148b);
                    try {
                        zMo94217j = c18458a.f94148b.mo94217j();
                    } catch (RemoteException e11) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e11);
                        throw new IOException("Remote exception");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c18458a.m89610h();
            c18458a.m89606d();
            return zMo94217j;
        } catch (Throwable th3) {
            c18458a.m89606d();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m89605c() throws IllegalStateException, C8657e, C8658f, IOException {
        m89607e(true);
    }

    /* JADX INFO: renamed from: d */
    public final void m89606d() {
        C8690k.m45796h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f94152f == null || this.f94147a == null) {
                    return;
                }
                try {
                    if (this.f94149c) {
                        C8743b.m45853b().m45858c(this.f94152f, this.f94147a);
                    }
                } catch (Throwable th2) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th2);
                }
                this.f94149c = false;
                this.f94148b = null;
                this.f94147a = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: e */
    public final void m89607e(boolean z10) throws IllegalStateException, C8657e, C8658f, IOException {
        C8690k.m45796h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f94149c) {
                    m89606d();
                }
                Context context = this.f94152f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iMo45649h = C8648d.m45663f().mo45649h(context, 12451000);
                    if (iMo45649h != 0 && iMo45649h != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC8619a serviceConnectionC8619a = new ServiceConnectionC8619a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!C8743b.m45853b().m45857a(context, intent, serviceConnectionC8619a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f94147a = serviceConnectionC8619a;
                        try {
                            this.f94148b = AbstractBinderC19708e.m94219P(serviceConnectionC8619a.m45589a(10000L, TimeUnit.MILLISECONDS));
                            this.f94149c = true;
                            if (z10) {
                                m89610h();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th2) {
                            throw new IOException(th2);
                        }
                    } catch (Throwable th3) {
                        throw new IOException(th3);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new C8657e(9);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: f */
    public final boolean m89608f(a aVar, boolean z10, float f10, long j10, String str, Throwable th2) {
        if (Math.random() > 0.0d) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", "1");
        if (aVar != null) {
            map.put("limit_ad_tracking", true != aVar.m89612b() ? "0" : "1");
            String strM89611a = aVar.m89611a();
            if (strM89611a != null) {
                map.put("ad_id_size", Integer.toString(strM89611a.length()));
            }
        }
        if (th2 != null) {
            map.put(C11869f.f67394U, th2.getClass().getName());
        }
        map.put(MapItem.KEY_CLICK_TAG, "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j10));
        new C18459b(this, map).start();
        return true;
    }

    public final void finalize() throws Throwable {
        m89606d();
        super.finalize();
    }

    /* JADX INFO: renamed from: g */
    public final a m89609g(int i10) throws IOException {
        a aVar;
        C8690k.m45796h("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f94149c) {
                    synchronized (this.f94150d) {
                        C18460c c18460c = this.f94151e;
                        if (c18460c == null || !c18460c.f94160d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        m89607e(false);
                        if (!this.f94149c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                C8690k.m45797i(this.f94147a);
                C8690k.m45797i(this.f94148b);
                try {
                    aVar = new a(this.f94148b.zzc(), this.f94148b.mo94218p1(true));
                } catch (RemoteException e11) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e11);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m89610h();
        return aVar;
    }

    /* JADX INFO: renamed from: h */
    public final void m89610h() {
        synchronized (this.f94150d) {
            C18460c c18460c = this.f94151e;
            if (c18460c != null) {
                c18460c.f94159c.countDown();
                try {
                    this.f94151e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j10 = this.f94153g;
            if (j10 > 0) {
                this.f94151e = new C18460c(this, j10);
            }
        }
    }

    public C18458a(Context context) {
        this(context, 30000L, false, false);
    }
}
