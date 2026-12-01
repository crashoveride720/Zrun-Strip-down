package p742y;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.impl.MetadataHolderService;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import p002a1.C0064c;
import p022b0.AbstractC1400o0;
import p022b0.C1361e2;
import p022b0.C1366f2;
import p022b0.C1370g2;
import p022b0.C1376i0;
import p022b0.C1384k0;
import p022b0.C1404p0;
import p022b0.InterfaceC1354d0;
import p022b0.InterfaceC1359e0;
import p022b0.InterfaceC1362e3;
import p038c0.C2071e;
import p293e0.C13238n;
import p483n.InterfaceC16370a;
import p518og.InterfaceFutureC16850n;
import p566q1.C17540j;
import p596r5.C17995a;
import p614rp.C18248r0;
import p630t1.C18595i;

/* JADX INFO: renamed from: y.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C20274a0 {

    /* JADX INFO: renamed from: o */
    public static final Object f100054o = new Object();

    /* JADX INFO: renamed from: p */
    public static final SparseArray<Integer> f100055p = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    public final C1384k0 f100056a;

    /* JADX INFO: renamed from: b */
    public final Object f100057b;

    /* JADX INFO: renamed from: c */
    public final C20278b0 f100058c;

    /* JADX INFO: renamed from: d */
    public final Executor f100059d;

    /* JADX INFO: renamed from: e */
    public final Handler f100060e;

    /* JADX INFO: renamed from: f */
    public final HandlerThread f100061f;

    /* JADX INFO: renamed from: g */
    public InterfaceC1359e0 f100062g;

    /* JADX INFO: renamed from: h */
    public InterfaceC1354d0 f100063h;

    /* JADX INFO: renamed from: i */
    public InterfaceC1362e3 f100064i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC20341s1 f100065j;

    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n<Void> f100066k;

    /* JADX INFO: renamed from: l */
    public a f100067l;

    /* JADX INFO: renamed from: m */
    public InterfaceFutureC16850n<Void> f100068m;

    /* JADX INFO: renamed from: n */
    public final Integer f100069n;

    /* JADX INFO: renamed from: y.a0$a */
    public enum a {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public C20274a0(Context context, C20278b0.b bVar, InterfaceC16370a<Context, C1361e2> interfaceC16370a) {
        this.f100056a = new C1384k0();
        this.f100057b = new Object();
        this.f100067l = a.UNINITIALIZED;
        this.f100068m = C13238n.m71009p(null);
        if (bVar != null) {
            this.f100058c = bVar.getCameraXConfig();
        } else {
            C20278b0.b bVarM95716g = m95716g(context);
            if (bVarM95716g == null) {
                C18248r0.m88772a("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                throw null;
            }
            this.f100058c = bVarM95716g.getCameraXConfig();
        }
        m95719p(context, this.f100058c.m95736e0(), interfaceC16370a);
        Executor executorM95731Z = this.f100058c.m95731Z(null);
        Handler handlerM95737f0 = this.f100058c.m95737f0(null);
        this.f100059d = executorM95731Z == null ? new ExecutorC20330p() : executorM95731Z;
        if (handlerM95737f0 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f100061f = handlerThread;
            handlerThread.start();
            this.f100060e = C17540j.m85579a(handlerThread.getLooper());
        } else {
            this.f100061f = null;
            this.f100060e = handlerM95737f0;
        }
        Integer num = (Integer) this.f100058c.mo7353h(C20278b0.f100087O, null);
        this.f100069n = num;
        m95717j(num);
        this.f100065j = new InterfaceC20341s1.a(this.f100058c.m95734c0()).m95973a();
        this.f100066k = m95726l(context);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:35:0x0103 A[Catch: all -> 0x015a, TryCatch #4 {all -> 0x015a, blocks: (B:3:0x001b, B:5:0x0023, B:7:0x0045, B:9:0x005f, B:11:0x0069, B:18:0x0078, B:20:0x0087, B:21:0x008a, B:24:0x0094, B:25:0x00a0, B:26:0x00a1, B:27:0x00ad, B:28:0x00ae, B:29:0x00ba, B:30:0x00bb, B:34:0x00d4, B:35:0x0103, B:36:0x0105, B:39:0x010b, B:41:0x0111, B:42:0x0118, B:44:0x011c, B:45:0x0143, B:47:0x0147, B:48:0x014b, B:53:0x0159, B:37:0x0106, B:38:0x010a), top: B:59:0x001b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0111 A[Catch: all -> 0x015a, TryCatch #4 {all -> 0x015a, blocks: (B:3:0x001b, B:5:0x0023, B:7:0x0045, B:9:0x005f, B:11:0x0069, B:18:0x0078, B:20:0x0087, B:21:0x008a, B:24:0x0094, B:25:0x00a0, B:26:0x00a1, B:27:0x00ad, B:28:0x00ae, B:29:0x00ba, B:30:0x00bb, B:34:0x00d4, B:35:0x0103, B:36:0x0105, B:39:0x010b, B:41:0x0111, B:42:0x0118, B:44:0x011c, B:45:0x0143, B:47:0x0147, B:48:0x014b, B:53:0x0159, B:37:0x0106, B:38:0x010a), top: B:59:0x001b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0118 A[Catch: all -> 0x015a, TryCatch #4 {all -> 0x015a, blocks: (B:3:0x001b, B:5:0x0023, B:7:0x0045, B:9:0x005f, B:11:0x0069, B:18:0x0078, B:20:0x0087, B:21:0x008a, B:24:0x0094, B:25:0x00a0, B:26:0x00a1, B:27:0x00ad, B:28:0x00ae, B:29:0x00ba, B:30:0x00bb, B:34:0x00d4, B:35:0x0103, B:36:0x0105, B:39:0x010b, B:41:0x0111, B:42:0x0118, B:44:0x011c, B:45:0x0143, B:47:0x0147, B:48:0x014b, B:53:0x0159, B:37:0x0106, B:38:0x010a), top: B:59:0x001b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x011c A[Catch: all -> 0x015a, TryCatch #4 {all -> 0x015a, blocks: (B:3:0x001b, B:5:0x0023, B:7:0x0045, B:9:0x005f, B:11:0x0069, B:18:0x0078, B:20:0x0087, B:21:0x008a, B:24:0x0094, B:25:0x00a0, B:26:0x00a1, B:27:0x00ad, B:28:0x00ae, B:29:0x00ba, B:30:0x00bb, B:34:0x00d4, B:35:0x0103, B:36:0x0105, B:39:0x010b, B:41:0x0111, B:42:0x0118, B:44:0x011c, B:45:0x0143, B:47:0x0147, B:48:0x014b, B:53:0x0159, B:37:0x0106, B:38:0x010a), top: B:59:0x001b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0143 A[Catch: all -> 0x015a, TryCatch #4 {all -> 0x015a, blocks: (B:3:0x001b, B:5:0x0023, B:7:0x0045, B:9:0x005f, B:11:0x0069, B:18:0x0078, B:20:0x0087, B:21:0x008a, B:24:0x0094, B:25:0x00a0, B:26:0x00a1, B:27:0x00ad, B:28:0x00ae, B:29:0x00ba, B:30:0x00bb, B:34:0x00d4, B:35:0x0103, B:36:0x0105, B:39:0x010b, B:41:0x0111, B:42:0x0118, B:44:0x011c, B:45:0x0143, B:47:0x0147, B:48:0x014b, B:53:0x0159, B:37:0x0106, B:38:0x010a), top: B:59:0x001b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0147 A[Catch: all -> 0x015a, TryCatch #4 {all -> 0x015a, blocks: (B:3:0x001b, B:5:0x0023, B:7:0x0045, B:9:0x005f, B:11:0x0069, B:18:0x0078, B:20:0x0087, B:21:0x008a, B:24:0x0094, B:25:0x00a0, B:26:0x00a1, B:27:0x00ad, B:28:0x00ae, B:29:0x00ba, B:30:0x00bb, B:34:0x00d4, B:35:0x0103, B:36:0x0105, B:39:0x010b, B:41:0x0111, B:42:0x0118, B:44:0x011c, B:45:0x0143, B:47:0x0147, B:48:0x014b, B:53:0x0159, B:37:0x0106, B:38:0x010a), top: B:59:0x001b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x014b A[Catch: all -> 0x015a, TRY_LEAVE, TryCatch #4 {all -> 0x015a, blocks: (B:3:0x001b, B:5:0x0023, B:7:0x0045, B:9:0x005f, B:11:0x0069, B:18:0x0078, B:20:0x0087, B:21:0x008a, B:24:0x0094, B:25:0x00a0, B:26:0x00a1, B:27:0x00ad, B:28:0x00ae, B:29:0x00ba, B:30:0x00bb, B:34:0x00d4, B:35:0x0103, B:36:0x0105, B:39:0x010b, B:41:0x0111, B:42:0x0118, B:44:0x011c, B:45:0x0143, B:47:0x0147, B:48:0x014b, B:53:0x0159, B:37:0x0106, B:38:0x010a), top: B:59:0x001b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x011c, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m95713a(final C20274a0 c20274a0, Context context, final Executor executor, final int i10, final C0064c.a aVar, final long j10) {
        InterfaceC20341s1.c cVarMo7369c;
        c20274a0.getClass();
        C17995a.m87751a("CX:initAndRetryRecursively");
        final Context contextM8849a = C2071e.m8849a(context);
        try {
            try {
                InterfaceC1359e0.a aVarM95732a0 = c20274a0.f100058c.m95732a0(null);
                if (aVarM95732a0 == null) {
                    throw new C20295f1(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                }
                AbstractC1400o0 abstractC1400o0M7489a = AbstractC1400o0.m7489a(c20274a0.f100059d, c20274a0.f100060e);
                C20345u c20345uM95730Y = c20274a0.f100058c.m95730Y(null);
                c20274a0.f100062g = aVarM95732a0.mo7266a(contextM8849a, abstractC1400o0M7489a, c20345uM95730Y, c20274a0.f100058c.m95733b0());
                InterfaceC1354d0.a aVarM95735d0 = c20274a0.f100058c.m95735d0(null);
                if (aVarM95735d0 == null) {
                    throw new C20295f1(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                }
                c20274a0.f100063h = aVarM95735d0.mo7247a(contextM8849a, c20274a0.f100062g.mo7264c(), c20274a0.f100062g.mo7263b());
                InterfaceC1362e3.c cVarM95738g0 = c20274a0.f100058c.m95738g0(null);
                if (cVarM95738g0 == null) {
                    throw new C20295f1(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                c20274a0.f100064i = cVarM95738g0.mo7275a(contextM8849a);
                if (executor instanceof ExecutorC20330p) {
                    ((ExecutorC20330p) executor).m95941c(c20274a0.f100062g);
                }
                c20274a0.f100056a.m7380b(c20274a0.f100062g);
                C1404p0.m7491a(contextM8849a, c20274a0.f100056a, c20345uM95730Y);
                if (i10 > 1) {
                    c20274a0.m95728n(null);
                }
                c20274a0.m95727m();
                aVar.m264c(null);
                C17995a.m87752b();
            } catch (Throwable th2) {
                C17995a.m87752b();
                throw th2;
            }
        } catch (C1404p0.b e10) {
            e = e10;
            C1376i0 c1376i0 = new C1376i0(j10, i10, e);
            cVarMo7369c = c20274a0.f100065j.mo7369c(c1376i0);
            c20274a0.m95728n(c1376i0);
            if (cVarMo7369c.m95977d() || i10 >= Integer.MAX_VALUE) {
                synchronized (c20274a0.f100057b) {
                    c20274a0.f100067l = a.INITIALIZING_ERROR;
                }
                if (cVarMo7369c.m95976c()) {
                    c20274a0.m95727m();
                    aVar.m264c(null);
                } else if (e instanceof C1404p0.b) {
                    String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((C1404p0.b) e).m7493a();
                    C20303h1.m95787d("CameraX", str, e);
                    aVar.m267f(new C20295f1(new C20351w(3, str)));
                } else if (e instanceof C20295f1) {
                    aVar.m267f(e);
                } else {
                    aVar.m267f(new C20295f1(e));
                }
            } else {
                C20303h1.m95796m("CameraX", "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e);
                C17540j.m85580b(c20274a0.f100060e, new Runnable() { // from class: y.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f100352a.m95725k(executor, j10, i10 + 1, contextM8849a, aVar);
                    }
                }, "retry_token", cVarMo7369c.m95975b());
            }
            C17995a.m87752b();
        } catch (RuntimeException e11) {
            e = e11;
            C1376i0 c1376i1 = new C1376i0(j10, i10, e);
            cVarMo7369c = c20274a0.f100065j.mo7369c(c1376i1);
            c20274a0.m95728n(c1376i1);
            if (cVarMo7369c.m95977d()) {
                synchronized (c20274a0.f100057b) {
                    c20274a0.f100067l = a.INITIALIZING_ERROR;
                    if (cVarMo7369c.m95976c()) {
                        c20274a0.m95727m();
                        aVar.m264c(null);
                    } else if (e instanceof C1404p0.b) {
                        String str2 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((C1404p0.b) e).m7493a();
                        C20303h1.m95787d("CameraX", str2, e);
                        aVar.m267f(new C20295f1(new C20351w(3, str2)));
                    } else if (e instanceof C20295f1) {
                        aVar.m267f(e);
                    } else {
                        aVar.m267f(new C20295f1(e));
                    }
                }
            } else {
                synchronized (c20274a0.f100057b) {
                    c20274a0.f100067l = a.INITIALIZING_ERROR;
                    if (cVarMo7369c.m95976c()) {
                        c20274a0.m95727m();
                        aVar.m264c(null);
                    } else if (e instanceof C1404p0.b) {
                        String str3 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((C1404p0.b) e).m7493a();
                        C20303h1.m95787d("CameraX", str3, e);
                        aVar.m267f(new C20295f1(new C20351w(3, str3)));
                    } else if (e instanceof C20295f1) {
                        aVar.m267f(e);
                    } else {
                        aVar.m267f(new C20295f1(e));
                    }
                }
            }
            C17995a.m87752b();
        } catch (C20295f1 e12) {
            e = e12;
            C1376i0 c1376i2 = new C1376i0(j10, i10, e);
            cVarMo7369c = c20274a0.f100065j.mo7369c(c1376i2);
            c20274a0.m95728n(c1376i2);
            if (cVarMo7369c.m95977d()) {
                synchronized (c20274a0.f100057b) {
                    c20274a0.f100067l = a.INITIALIZING_ERROR;
                    if (cVarMo7369c.m95976c()) {
                        c20274a0.m95727m();
                        aVar.m264c(null);
                    } else if (e instanceof C1404p0.b) {
                        String str4 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((C1404p0.b) e).m7493a();
                        C20303h1.m95787d("CameraX", str4, e);
                        aVar.m267f(new C20295f1(new C20351w(3, str4)));
                    } else if (e instanceof C20295f1) {
                        aVar.m267f(e);
                    } else {
                        aVar.m267f(new C20295f1(e));
                    }
                }
            } else {
                synchronized (c20274a0.f100057b) {
                    c20274a0.f100067l = a.INITIALIZING_ERROR;
                    if (cVarMo7369c.m95976c()) {
                        c20274a0.m95727m();
                        aVar.m264c(null);
                    } else if (e instanceof C1404p0.b) {
                        String str5 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((C1404p0.b) e).m7493a();
                        C20303h1.m95787d("CameraX", str5, e);
                        aVar.m267f(new C20295f1(new C20351w(3, str5)));
                    } else if (e instanceof C20295f1) {
                        aVar.m267f(e);
                    } else {
                        aVar.m267f(new C20295f1(e));
                    }
                }
            }
            C17995a.m87752b();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m95714b(C20274a0 c20274a0, Context context, C0064c.a aVar) {
        c20274a0.m95725k(c20274a0.f100059d, SystemClock.elapsedRealtime(), 1, context, aVar);
        return "CameraX initInternal";
    }

    /* JADX INFO: renamed from: g */
    public static C20278b0.b m95716g(Context context) {
        ComponentCallbacks2 componentCallbacks2M8850b = C2071e.m8850b(context);
        if (componentCallbacks2M8850b instanceof C20278b0.b) {
            return (C20278b0.b) componentCallbacks2M8850b;
        }
        try {
            Context contextM8849a = C2071e.m8849a(context);
            Bundle bundle = contextM8849a.getPackageManager().getServiceInfo(new ComponentName(contextM8849a, (Class<?>) MetadataHolderService.class), ScreenUtil.SCREEN_SIZE_Y_LARGE).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (C20278b0.b) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            }
            C20303h1.m95786c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            C20303h1.m95787d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (ClassNotFoundException e11) {
            e = e11;
            C20303h1.m95787d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (IllegalAccessException e12) {
            e = e12;
            C20303h1.m95787d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InstantiationException e13) {
            e = e13;
            C20303h1.m95787d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NoSuchMethodException e14) {
            e = e14;
            C20303h1.m95787d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NullPointerException e15) {
            e = e15;
            C20303h1.m95787d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InvocationTargetException e16) {
            e = e16;
            C20303h1.m95787d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m95717j(Integer num) {
        synchronized (f100054o) {
            try {
                if (num == null) {
                    return;
                }
                C18595i.m90003c(num.intValue(), 3, 6, "minLogLevel");
                SparseArray<Integer> sparseArray = f100055p;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + sparseArray.get(num.intValue()).intValue() : 1));
                m95718o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m95718o() {
        SparseArray<Integer> sparseArray = f100055p;
        if (sparseArray.size() == 0) {
            C20303h1.m95792i();
            return;
        }
        if (sparseArray.get(3) != null) {
            C20303h1.m95793j(3);
            return;
        }
        if (sparseArray.get(4) != null) {
            C20303h1.m95793j(4);
        } else if (sparseArray.get(5) != null) {
            C20303h1.m95793j(5);
        } else if (sparseArray.get(6) != null) {
            C20303h1.m95793j(6);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m95719p(Context context, C1361e2 c1361e2, InterfaceC16370a<Context, C1361e2> interfaceC16370a) {
        if (c1361e2 != null) {
            C20303h1.m95784a("CameraX", "QuirkSettings from CameraXConfig: " + c1361e2);
        } else {
            c1361e2 = interfaceC16370a.apply(context);
            C20303h1.m95784a("CameraX", "QuirkSettings from app metadata: " + c1361e2);
        }
        if (c1361e2 == null) {
            c1361e2 = C1366f2.f6306b;
            C20303h1.m95784a("CameraX", "QuirkSettings by default: " + c1361e2);
        }
        C1366f2.m7287b().m7290d(c1361e2);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC1354d0 m95720d() {
        InterfaceC1354d0 interfaceC1354d0 = this.f100063h;
        if (interfaceC1354d0 != null) {
            return interfaceC1354d0;
        }
        C18248r0.m88772a("CameraX not initialized yet.");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC1359e0 m95721e() {
        InterfaceC1359e0 interfaceC1359e0 = this.f100062g;
        if (interfaceC1359e0 != null) {
            return interfaceC1359e0;
        }
        C18248r0.m88772a("CameraX not initialized yet.");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public C1384k0 m95722f() {
        return this.f100056a;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC1362e3 m95723h() {
        InterfaceC1362e3 interfaceC1362e3 = this.f100064i;
        if (interfaceC1362e3 != null) {
            return interfaceC1362e3;
        }
        C18248r0.m88772a("CameraX not initialized yet.");
        return null;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceFutureC16850n<Void> m95724i() {
        return this.f100066k;
    }

    /* JADX INFO: renamed from: k */
    public final void m95725k(final Executor executor, final long j10, final int i10, final Context context, final C0064c.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: y.y
            @Override // java.lang.Runnable
            public final void run() {
                C20274a0.m95713a(this.f100346a, context, executor, i10, aVar, j10);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceFutureC16850n<Void> m95726l(final Context context) {
        InterfaceFutureC16850n<Void> interfaceFutureC16850nM261a;
        synchronized (this.f100057b) {
            C18595i.m90010j(this.f100067l == a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.f100067l = a.INITIALIZING;
            interfaceFutureC16850nM261a = C0064c.m261a(new C0064c.c() { // from class: y.x
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C20274a0.m95714b(this.f100343a, context, aVar);
                }
            });
        }
        return interfaceFutureC16850nM261a;
    }

    /* JADX INFO: renamed from: m */
    public final void m95727m() {
        synchronized (this.f100057b) {
            this.f100067l = a.INITIALIZED;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m95728n(InterfaceC20341s1.b bVar) {
        if (C17995a.m87754d()) {
            C17995a.m87756f("CX:CameraProvider-RetryStatus", bVar != null ? bVar.getStatus() : -1);
        }
    }

    public C20274a0(Context context, C20278b0.b bVar) {
        this(context, bVar, new C1370g2());
    }
}
