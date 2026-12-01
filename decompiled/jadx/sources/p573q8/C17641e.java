package p573q8;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import p433k8.C15266a;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: q8.e */
/* JADX INFO: loaded from: classes3.dex */
public class C17641e implements InterfaceC17637a {

    /* JADX INFO: renamed from: b */
    public final File f90172b;

    /* JADX INFO: renamed from: c */
    public final long f90173c;

    /* JADX INFO: renamed from: e */
    public C15266a f90175e;

    /* JADX INFO: renamed from: d */
    public final C17639c f90174d = new C17639c();

    /* JADX INFO: renamed from: a */
    public final C17646j f90171a = new C17646j();

    @Deprecated
    public C17641e(File file, long j10) {
        this.f90172b = file;
        this.f90173c = j10;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC17637a m86145c(File file, long j10) {
        return new C17641e(file, j10);
    }

    @Override // p573q8.InterfaceC17637a
    /* JADX INFO: renamed from: a */
    public File mo86138a(InterfaceC15924f interfaceC15924f) {
        String strM86163b = this.f90171a.m86163b(interfaceC15924f);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strM86163b + " for for Key: " + interfaceC15924f);
        }
        try {
            C15266a.e eVarM78958e0 = m86146d().m78958e0(strM86163b);
            if (eVarM78958e0 != null) {
                return eVarM78958e0.m78987a(0);
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }

    @Override // p573q8.InterfaceC17637a
    /* JADX INFO: renamed from: b */
    public void mo86139b(InterfaceC15924f interfaceC15924f, InterfaceC17637a.b bVar) {
        String strM86163b = this.f90171a.m86163b(interfaceC15924f);
        this.f90174d.m86140a(strM86163b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strM86163b + " for for Key: " + interfaceC15924f);
            }
            try {
                C15266a c15266aM86146d = m86146d();
                if (c15266aM86146d.m78958e0(strM86163b) == null) {
                    C15266a.c cVarM78956Z = c15266aM86146d.m78956Z(strM86163b);
                    if (cVarM78956Z == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strM86163b);
                    }
                    try {
                        if (bVar.mo83585a(cVarM78956Z.m78972f(0))) {
                            cVarM78956Z.m78971e();
                        }
                        cVarM78956Z.m78970b();
                    } catch (Throwable th2) {
                        cVarM78956Z.m78970b();
                        throw th2;
                    }
                }
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
            this.f90174d.m86141b(strM86163b);
        } catch (Throwable th3) {
            this.f90174d.m86141b(strM86163b);
            throw th3;
        }
    }

    @Override // p573q8.InterfaceC17637a
    public synchronized void clear() {
        try {
            try {
                m86146d().m78955P();
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e10);
                }
            }
            m86147e();
        } catch (Throwable th2) {
            m86147e();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized C15266a m86146d() throws IOException {
        try {
            if (this.f90175e == null) {
                this.f90175e = C15266a.m78948h0(this.f90172b, 1, 1, this.f90173c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f90175e;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m86147e() {
        this.f90175e = null;
    }
}
