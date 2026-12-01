package p555p8;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.math.C17283a;

/* JADX INFO: renamed from: p8.j */
/* JADX INFO: loaded from: classes3.dex */
public class C17425j implements InterfaceC17419d {

    /* JADX INFO: renamed from: k */
    public static final Bitmap.Config f88963k = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a */
    public final InterfaceC17426k f88964a;

    /* JADX INFO: renamed from: b */
    public final Set<Bitmap.Config> f88965b;

    /* JADX INFO: renamed from: c */
    public final long f88966c;

    /* JADX INFO: renamed from: d */
    public final a f88967d;

    /* JADX INFO: renamed from: e */
    public long f88968e;

    /* JADX INFO: renamed from: f */
    public long f88969f;

    /* JADX INFO: renamed from: g */
    public int f88970g;

    /* JADX INFO: renamed from: h */
    public int f88971h;

    /* JADX INFO: renamed from: i */
    public int f88972i;

    /* JADX INFO: renamed from: j */
    public int f88973j;

    /* JADX INFO: renamed from: p8.j$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo85226a(Bitmap bitmap);

        /* JADX INFO: renamed from: b */
        void mo85227b(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: p8.j$b */
    public static final class b implements a {
        @Override // p555p8.C17425j.a
        /* JADX INFO: renamed from: a */
        public void mo85226a(Bitmap bitmap) {
        }

        @Override // p555p8.C17425j.a
        /* JADX INFO: renamed from: b */
        public void mo85227b(Bitmap bitmap) {
        }
    }

    public C17425j(long j10, InterfaceC17426k interfaceC17426k, Set<Bitmap.Config> set) {
        this.f88966c = j10;
        this.f88968e = j10;
        this.f88964a = interfaceC17426k;
        this.f88965b = set;
        this.f88967d = new b();
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: f */
    public static void m85214f(Bitmap.Config config) {
        if (config != Bitmap.Config.HARDWARE) {
            return;
        }
        C17283a.m84787a("Cannot create a mutable Bitmap with config: ", config, ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    /* JADX INFO: renamed from: g */
    public static Bitmap m85215g(int i10, int i11, Bitmap.Config config) {
        if (config == null) {
            config = f88963k;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: k */
    public static Set<Bitmap.Config> m85216k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        return Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC17426k m85217l() {
        return new C17428m();
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: o */
    public static void m85218o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    /* JADX INFO: renamed from: p */
    public static void m85219p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        m85218o(bitmap);
    }

    @Override // p555p8.InterfaceC17419d
    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: a */
    public void mo85180a(int i10) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i10);
        }
        if (i10 >= 40 || i10 >= 20) {
            mo85181b();
        } else if (i10 >= 20 || i10 == 15) {
            m85225q(m85224n() / 2);
        }
    }

    @Override // p555p8.InterfaceC17419d
    /* JADX INFO: renamed from: b */
    public void mo85181b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        m85225q(0L);
    }

    @Override // p555p8.InterfaceC17419d
    /* JADX INFO: renamed from: c */
    public synchronized void mo85182c(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f88964a.mo85232e(bitmap) <= this.f88968e && this.f88965b.contains(bitmap.getConfig())) {
                int iMo85232e = this.f88964a.mo85232e(bitmap);
                this.f88964a.mo85230c(bitmap);
                this.f88967d.mo85227b(bitmap);
                this.f88972i++;
                this.f88969f += (long) iMo85232e;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f88964a.mo85228a(bitmap));
                }
                m85220h();
                m85222j();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f88964a.mo85228a(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f88965b.contains(bitmap.getConfig()));
            }
            bitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p555p8.InterfaceC17419d
    /* JADX INFO: renamed from: d */
    public Bitmap mo85183d(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapM85223m = m85223m(i10, i11, config);
        if (bitmapM85223m == null) {
            return m85215g(i10, i11, config);
        }
        bitmapM85223m.eraseColor(0);
        return bitmapM85223m;
    }

    @Override // p555p8.InterfaceC17419d
    /* JADX INFO: renamed from: e */
    public Bitmap mo85184e(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapM85223m = m85223m(i10, i11, config);
        return bitmapM85223m == null ? m85215g(i10, i11, config) : bitmapM85223m;
    }

    /* JADX INFO: renamed from: h */
    public final void m85220h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            m85221i();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m85221i() {
        Log.v("LruBitmapPool", "Hits=" + this.f88970g + ", misses=" + this.f88971h + ", puts=" + this.f88972i + ", evictions=" + this.f88973j + ", currentSize=" + this.f88969f + ", maxSize=" + this.f88968e + "\nStrategy=" + this.f88964a);
    }

    /* JADX INFO: renamed from: j */
    public final void m85222j() {
        m85225q(this.f88968e);
    }

    /* JADX INFO: renamed from: m */
    public final synchronized Bitmap m85223m(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapMo85231d;
        try {
            m85214f(config);
            bitmapMo85231d = this.f88964a.mo85231d(i10, i11, config != null ? config : f88963k);
            if (bitmapMo85231d == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Missing bitmap=" + this.f88964a.mo85229b(i10, i11, config));
                }
                this.f88971h++;
            } else {
                this.f88970g++;
                this.f88969f -= (long) this.f88964a.mo85232e(bitmapMo85231d);
                this.f88967d.mo85226a(bitmapMo85231d);
                m85219p(bitmapMo85231d);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                Log.v("LruBitmapPool", "Get bitmap=" + this.f88964a.mo85229b(i10, i11, config));
            }
            m85220h();
        } catch (Throwable th2) {
            throw th2;
        }
        return bitmapMo85231d;
    }

    /* JADX INFO: renamed from: n */
    public long m85224n() {
        return this.f88968e;
    }

    /* JADX INFO: renamed from: q */
    public final synchronized void m85225q(long j10) {
        while (this.f88969f > j10) {
            try {
                Bitmap bitmapRemoveLast = this.f88964a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        Log.w("LruBitmapPool", "Size mismatch, resetting");
                        m85221i();
                    }
                    this.f88969f = 0L;
                    return;
                }
                this.f88967d.mo85226a(bitmapRemoveLast);
                this.f88969f -= (long) this.f88964a.mo85232e(bitmapRemoveLast);
                this.f88973j++;
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    Log.d("LruBitmapPool", "Evicting bitmap=" + this.f88964a.mo85228a(bitmapRemoveLast));
                }
                m85220h();
                bitmapRemoveLast.recycle();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C17425j(long j10) {
        this(j10, m85217l(), m85216k());
    }
}
