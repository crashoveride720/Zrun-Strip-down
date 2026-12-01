package p516oe;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.C8646c;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8627e;
import com.google.android.gms.common.api.C8623a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC8678f;
import com.google.android.gms.common.internal.C8664a0;
import com.google.android.gms.common.internal.C8692l;
import com.google.android.gms.common.internal.C8694m;
import com.google.android.gms.common.internal.InterfaceC8696n;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p306ef.AbstractC13350i;
import p306ef.C13351j;
import p743y0.C20365c;
import se.C18470i;
import ye.HandlerC20663f;

/* JADX INFO: renamed from: oe.e */
/* JADX INFO: loaded from: classes3.dex */
public class C16786e implements Handler.Callback {

    /* JADX INFO: renamed from: r */
    public static final Status f87105r = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: s */
    public static final Status f87106s = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: t */
    public static final Object f87107t = new Object();

    /* JADX INFO: renamed from: u */
    public static C16786e f87108u;

    /* JADX INFO: renamed from: e */
    public TelemetryData f87113e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8696n f87114f;

    /* JADX INFO: renamed from: g */
    public final Context f87115g;

    /* JADX INFO: renamed from: h */
    public final C8646c f87116h;

    /* JADX INFO: renamed from: i */
    public final C8664a0 f87117i;

    /* JADX INFO: renamed from: p */
    public final Handler f87124p;

    /* JADX INFO: renamed from: q */
    public volatile boolean f87125q;

    /* JADX INFO: renamed from: a */
    public long f87109a = 5000;

    /* JADX INFO: renamed from: b */
    public long f87110b = 120000;

    /* JADX INFO: renamed from: c */
    public long f87111c = 10000;

    /* JADX INFO: renamed from: d */
    public boolean f87112d = false;

    /* JADX INFO: renamed from: j */
    public final AtomicInteger f87118j = new AtomicInteger(1);

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f87119k = new AtomicInteger(0);

    /* JADX INFO: renamed from: l */
    public final Map<C16777b<?>, C16775a0<?>> f87120l = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: m */
    public C16818r f87121m = null;

    /* JADX INFO: renamed from: n */
    public final Set<C16777b<?>> f87122n = new C20365c();

    /* JADX INFO: renamed from: o */
    public final Set<C16777b<?>> f87123o = new C20365c();

    public C16786e(Context context, Looper looper, C8646c c8646c) {
        this.f87125q = true;
        this.f87115g = context;
        HandlerC20663f handlerC20663f = new HandlerC20663f(looper, this);
        this.f87124p = handlerC20663f;
        this.f87116h = c8646c;
        this.f87117i = new C8664a0(c8646c);
        if (C18470i.m89637a(context)) {
            this.f87125q = false;
        }
        handlerC20663f.sendMessage(handlerC20663f.obtainMessage(6));
    }

    /* JADX INFO: renamed from: h */
    public static Status m84032h(C16777b<?> c16777b, ConnectionResult connectionResult) {
        String strM84005b = c16777b.m84005b();
        String strValueOf = String.valueOf(connectionResult);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM84005b).length() + 63 + strValueOf.length());
        sb2.append("API: ");
        sb2.append(strM84005b);
        sb2.append(" is not available on this device. Connection failed with: ");
        sb2.append(strValueOf);
        return new Status(connectionResult, sb2.toString());
    }

    /* JADX INFO: renamed from: x */
    public static C16786e m84042x(Context context) {
        C16786e c16786e;
        synchronized (f87107t) {
            try {
                if (f87108u == null) {
                    f87108u = new C16786e(context.getApplicationContext(), AbstractC8678f.m45771b().getLooper(), C8646c.m45644m());
                }
                c16786e = f87108u;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16786e;
    }

    /* JADX INFO: renamed from: D */
    public final <O extends C8623a.d, ResultT> void m84045D(AbstractC8627e<O> abstractC8627e, int i10, AbstractC16810n<C8623a.b, ResultT> abstractC16810n, C13351j<ResultT> c13351j, InterfaceC16808m interfaceC16808m) {
        m84057l(c13351j, abstractC16810n.m84104d(), abstractC8627e);
        C16827v0 c16827v0 = new C16827v0(i10, abstractC16810n, c13351j, interfaceC16808m);
        Handler handler = this.f87124p;
        handler.sendMessage(handler.obtainMessage(4, new C16807l0(c16827v0, this.f87119k.get(), abstractC8627e)));
    }

    /* JADX INFO: renamed from: E */
    public final void m84046E(MethodInvocation methodInvocation, int i10, long j10, int i11) {
        Handler handler = this.f87124p;
        handler.sendMessage(handler.obtainMessage(18, new C16805k0(methodInvocation, i10, j10, i11)));
    }

    /* JADX INFO: renamed from: F */
    public final void m84047F(ConnectionResult connectionResult, int i10) {
        if (m84053g(connectionResult, i10)) {
            return;
        }
        Handler handler = this.f87124p;
        handler.sendMessage(handler.obtainMessage(5, i10, 0, connectionResult));
    }

    /* JADX INFO: renamed from: a */
    public final void m84048a() {
        Handler handler = this.f87124p;
        handler.sendMessage(handler.obtainMessage(3));
    }

    /* JADX INFO: renamed from: b */
    public final void m84049b(AbstractC8627e<?> abstractC8627e) {
        Handler handler = this.f87124p;
        handler.sendMessage(handler.obtainMessage(7, abstractC8627e));
    }

    /* JADX INFO: renamed from: c */
    public final void m84050c(C16818r c16818r) {
        synchronized (f87107t) {
            try {
                if (this.f87121m != c16818r) {
                    this.f87121m = c16818r;
                    this.f87122n.clear();
                }
                this.f87122n.addAll(c16818r.m84124t());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m84051d(C16818r c16818r) {
        synchronized (f87107t) {
            try {
                if (this.f87121m == c16818r) {
                    this.f87121m = null;
                    this.f87122n.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m84052f() {
        if (this.f87112d) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationM45804a = C8692l.m45803b().m45804a();
        if (rootTelemetryConfigurationM45804a != null && !rootTelemetryConfigurationM45804a.getMethodInvocationTelemetryEnabled()) {
            return false;
        }
        int iM45684a = this.f87117i.m45684a(this.f87115g, 203400000);
        return iM45684a == -1 || iM45684a == 0;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m84053g(ConnectionResult connectionResult, int i10) {
        return this.f87116h.m45662w(this.f87115g, connectionResult, i10);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:66:0x0235  */
    /* JADX WARN: Code duplicated, block: B:67:0x0242  */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        C16775a0<?> c16775a0 = null;
        switch (i10) {
            case 1:
                this.f87111c = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f87124p.removeMessages(12);
                for (C16777b<?> c16777b : this.f87120l.keySet()) {
                    Handler handler = this.f87124p;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c16777b), this.f87111c);
                }
                return true;
            case 2:
                C16833y0 c16833y0 = (C16833y0) message.obj;
                for (C16777b<?> c16777b2 : c16833y0.m84134a()) {
                    C16775a0<?> c16775a1 = this.f87120l.get(c16777b2);
                    if (c16775a1 == null) {
                        c16833y0.m84135b(c16777b2, new ConnectionResult(13), null);
                        return true;
                    }
                    if (c16775a1.m83979L()) {
                        c16833y0.m84135b(c16777b2, ConnectionResult.RESULT_SUCCESS, c16775a1.m84000s().m45606a());
                    } else {
                        ConnectionResult connectionResultM83999q = c16775a1.m83999q();
                        if (connectionResultM83999q != null) {
                            c16833y0.m84135b(c16777b2, connectionResultM83999q, null);
                        } else {
                            c16775a1.m83975G(c16833y0);
                            c16775a1.m83970B();
                        }
                    }
                }
                return true;
            case 3:
                for (C16775a0<?> c16775a2 : this.f87120l.values()) {
                    c16775a2.m83969A();
                    c16775a2.m83970B();
                }
                return true;
            case 4:
            case 8:
            case 13:
                C16807l0 c16807l0 = (C16807l0) message.obj;
                C16775a0<?> c16775a0M84054i = this.f87120l.get(c16807l0.f87161c.m45622f());
                if (c16775a0M84054i == null) {
                    c16775a0M84054i = m84054i(c16807l0.f87161c);
                }
                if (!c16775a0M84054i.m83980M() || this.f87119k.get() == c16807l0.f87160b) {
                    c16775a0M84054i.m83971C(c16807l0.f87159a);
                } else {
                    c16807l0.f87159a.mo84128a(f87105r);
                    c16775a0M84054i.m83977I();
                }
                return true;
            case 5:
                int i11 = message.arg1;
                ConnectionResult connectionResult = (ConnectionResult) message.obj;
                for (C16775a0<?> c16775a3 : this.f87120l.values()) {
                    if (c16775a3.m83997o() == i11) {
                        c16775a0 = c16775a3;
                        if (c16775a0 != null) {
                            StringBuilder sb2 = new StringBuilder(76);
                            sb2.append("Could not find API instance ");
                            sb2.append(i11);
                            sb2.append(" while trying to fail enqueued calls.");
                            Log.wtf("GoogleApiManager", sb2.toString(), new Exception());
                        } else if (connectionResult.getErrorCode() == 13) {
                            String strMo45647e = this.f87116h.mo45647e(connectionResult.getErrorCode());
                            String errorMessage = connectionResult.getErrorMessage();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(strMo45647e).length() + 69 + String.valueOf(errorMessage).length());
                            sb3.append("Error resolution was canceled by the user, original error message: ");
                            sb3.append(strMo45647e);
                            sb3.append(": ");
                            sb3.append(errorMessage);
                            c16775a0.m83986d(new Status(17, sb3.toString()));
                        } else {
                            c16775a0.m83986d(m84032h(c16775a0.f87073c, connectionResult));
                        }
                        return true;
                    }
                }
                if (c16775a0 != null) {
                    StringBuilder sb4 = new StringBuilder(76);
                    sb4.append("Could not find API instance ");
                    sb4.append(i11);
                    sb4.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb4.toString(), new Exception());
                } else if (connectionResult.getErrorCode() == 13) {
                    String strMo45647e2 = this.f87116h.mo45647e(connectionResult.getErrorCode());
                    String errorMessage2 = connectionResult.getErrorMessage();
                    StringBuilder sb5 = new StringBuilder(String.valueOf(strMo45647e2).length() + 69 + String.valueOf(errorMessage2).length());
                    sb5.append("Error resolution was canceled by the user, original error message: ");
                    sb5.append(strMo45647e2);
                    sb5.append(": ");
                    sb5.append(errorMessage2);
                    c16775a0.m83986d(new Status(17, sb5.toString()));
                } else {
                    c16775a0.m83986d(m84032h(c16775a0.f87073c, connectionResult));
                }
                return true;
            case 6:
                if (this.f87115g.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C16780c.m84007c((Application) this.f87115g.getApplicationContext());
                    ComponentCallbacks2C16780c.m84006b().m84008a(new C16826v(this));
                    if (!ComponentCallbacks2C16780c.m84006b().m84010e(true)) {
                        this.f87111c = 300000L;
                    }
                }
                return true;
            case 7:
                m84054i((AbstractC8627e) message.obj);
                return true;
            case 9:
                if (this.f87120l.containsKey(message.obj)) {
                    this.f87120l.get(message.obj).m83976H();
                }
                return true;
            case 10:
                Iterator<C16777b<?>> it = this.f87123o.iterator();
                while (it.hasNext()) {
                    C16775a0<?> c16775a0Remove = this.f87120l.remove(it.next());
                    if (c16775a0Remove != null) {
                        c16775a0Remove.m83977I();
                    }
                }
                this.f87123o.clear();
                return true;
            case 11:
                if (this.f87120l.containsKey(message.obj)) {
                    this.f87120l.get(message.obj).m83978J();
                }
                return true;
            case 12:
                if (this.f87120l.containsKey(message.obj)) {
                    this.f87120l.get(message.obj).m83983a();
                }
                return true;
            case 14:
                C16820s c16820s = (C16820s) message.obj;
                C16777b<?> c16777bM84126a = c16820s.m84126a();
                if (this.f87120l.containsKey(c16777bM84126a)) {
                    c16820s.m84127b().m71778c(Boolean.valueOf(this.f87120l.get(c16777bM84126a).m83996n(false)));
                } else {
                    c16820s.m84127b().m71778c(Boolean.FALSE);
                }
                return true;
            case 15:
                C16781c0 c16781c0 = (C16781c0) message.obj;
                if (this.f87120l.containsKey(c16781c0.f87097a)) {
                    C16775a0.m83967y(this.f87120l.get(c16781c0.f87097a), c16781c0);
                }
                return true;
            case 16:
                C16781c0 c16781c1 = (C16781c0) message.obj;
                if (this.f87120l.containsKey(c16781c1.f87097a)) {
                    C16775a0.m83968z(this.f87120l.get(c16781c1.f87097a), c16781c1);
                }
                return true;
            case 17:
                m84056k();
                return true;
            case 18:
                C16805k0 c16805k0 = (C16805k0) message.obj;
                if (c16805k0.f87157c == 0) {
                    m84055j().mo45810a(new TelemetryData(c16805k0.f87156b, Arrays.asList(c16805k0.f87155a)));
                } else {
                    TelemetryData telemetryData = this.f87113e;
                    if (telemetryData != null) {
                        List<MethodInvocation> listZab = telemetryData.zab();
                        if (telemetryData.zaa() != c16805k0.f87156b || (listZab != null && listZab.size() >= c16805k0.f87158d)) {
                            this.f87124p.removeMessages(17);
                            m84056k();
                        } else {
                            this.f87113e.zac(c16805k0.f87155a);
                        }
                    }
                    if (this.f87113e == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c16805k0.f87155a);
                        this.f87113e = new TelemetryData(c16805k0.f87156b, arrayList);
                        Handler handler2 = this.f87124p;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), c16805k0.f87157c);
                    }
                }
                return true;
            case 19:
                this.f87112d = false;
                return true;
            default:
                StringBuilder sb6 = new StringBuilder(31);
                sb6.append("Unknown message id: ");
                sb6.append(i10);
                Log.w("GoogleApiManager", sb6.toString());
                return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public final C16775a0<?> m84054i(AbstractC8627e<?> abstractC8627e) {
        Object objM45622f = abstractC8627e.m45622f();
        C16775a0<?> c16775a0 = this.f87120l.get(objM45622f);
        if (c16775a0 == null) {
            c16775a0 = new C16775a0<>(this, abstractC8627e);
            this.f87120l.put((C16777b<?>) objM45622f, c16775a0);
        }
        if (c16775a0.m83980M()) {
            this.f87123o.add((C16777b<?>) objM45622f);
        }
        c16775a0.m83970B();
        return c16775a0;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC8696n m84055j() {
        if (this.f87114f == null) {
            this.f87114f = C8694m.m45806a(this.f87115g);
        }
        return this.f87114f;
    }

    /* JADX INFO: renamed from: k */
    public final void m84056k() {
        TelemetryData telemetryData = this.f87113e;
        if (telemetryData != null) {
            if (telemetryData.zaa() > 0 || m84052f()) {
                m84055j().mo45810a(telemetryData);
            }
            this.f87113e = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final <T> void m84057l(C13351j<T> c13351j, int i10, AbstractC8627e abstractC8627e) {
        C16802j0 c16802j0M84098b;
        if (i10 == 0 || (c16802j0M84098b = C16802j0.m84098b(this, i10, abstractC8627e.m45622f())) == null) {
            return;
        }
        AbstractC13350i<T> abstractC13350iM71776a = c13351j.m71776a();
        final Handler handler = this.f87124p;
        handler.getClass();
        abstractC13350iM71776a.mo71755c(new Executor() { // from class: oe.u
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, c16802j0M84098b);
    }

    /* JADX INFO: renamed from: m */
    public final int m84058m() {
        return this.f87118j.getAndIncrement();
    }

    /* JADX INFO: renamed from: w */
    public final C16775a0 m84059w(C16777b<?> c16777b) {
        return this.f87120l.get(c16777b);
    }
}
