package p657ud;

import ae.C0186f;
import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.C8979fs;
import com.google.android.gms.internal.ads.C9458sn;
import com.google.android.gms.internal.ads.C9496tn;
import com.google.android.gms.internal.ads.C9537ur;
import com.google.android.gms.internal.ads.C9686yr;
import com.google.android.gms.internal.ads.InterfaceC8831bs;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.jf4;
import com.google.android.gms.internal.ads.jl3;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.tj3;
import com.google.android.gms.internal.ads.tk3;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: renamed from: ud.k */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC19062k implements Runnable, InterfaceC8831bs {

    /* JADX INFO: renamed from: p */
    public static final long f96668p = System.currentTimeMillis();

    /* JADX INFO: renamed from: d */
    public boolean f96672d;

    /* JADX INFO: renamed from: e */
    public final boolean f96673e;

    /* JADX INFO: renamed from: f */
    public final boolean f96674f;

    /* JADX INFO: renamed from: g */
    public final Executor f96675g;

    /* JADX INFO: renamed from: h */
    public final tj3 f96676h;

    /* JADX INFO: renamed from: i */
    public Context f96677i;

    /* JADX INFO: renamed from: j */
    public final Context f96678j;

    /* JADX INFO: renamed from: k */
    public VersionInfoParcel f96679k;

    /* JADX INFO: renamed from: l */
    public final VersionInfoParcel f96680l;

    /* JADX INFO: renamed from: m */
    public final boolean f96681m;

    /* JADX INFO: renamed from: o */
    public int f96683o;

    /* JADX INFO: renamed from: a */
    public final List f96669a = new Vector();

    /* JADX INFO: renamed from: b */
    public final AtomicReference f96670b = new AtomicReference();

    /* JADX INFO: renamed from: c */
    public final AtomicReference f96671c = new AtomicReference();

    /* JADX INFO: renamed from: n */
    public final CountDownLatch f96682n = new CountDownLatch(1);

    public RunnableC19062k(Context context, VersionInfoParcel versionInfoParcel) {
        this.f96677i = context;
        this.f96678j = context;
        this.f96679k = versionInfoParcel;
        this.f96680l = versionInfoParcel;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.f96675g = executorServiceNewCachedThreadPool;
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f44173v3)).booleanValue();
        this.f96681m = zBooleanValue;
        this.f96676h = tj3.m56153a(context, executorServiceNewCachedThreadPool, zBooleanValue);
        this.f96673e = ((Boolean) C19327a0.m93451c().m58502d(b40.f44119s3)).booleanValue();
        this.f96674f = ((Boolean) C19327a0.m93451c().m58502d(b40.f44191w3)).booleanValue();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44155u3)).booleanValue()) {
            this.f96683o = 2;
        } else {
            this.f96683o = 1;
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43406D4)).booleanValue()) {
            this.f96672d = m92412m();
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44228y4)).booleanValue()) {
            kq0.f51517a.execute(this);
            return;
        }
        C19466x.m93622a();
        if (C0186f.m851b()) {
            kq0.f51517a.execute(this);
        } else {
            run();
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m92406r(boolean z10) {
        String str = this.f96679k.afmaVersion;
        Context contextM92407t = m92407t(this.f96677i);
        C9458sn c9458snM56193j0 = C9496tn.m56193j0();
        c9458snM56193j0.m55746B(z10);
        c9458snM56193j0.m55745A(str);
        this.f96670b.set(C8979fs.m49433x(contextM92407t, (C9496tn) c9458snM56193j0.m48133v()));
    }

    /* JADX INFO: renamed from: t */
    public static final Context m92407t(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    /* JADX INFO: renamed from: u */
    public static final C9686yr m92408u(Context context, VersionInfoParcel versionInfoParcel, boolean z10, boolean z11) {
        C9458sn c9458snM56193j0 = C9496tn.m56193j0();
        c9458snM56193j0.m55746B(z10);
        c9458snM56193j0.m55745A(versionInfoParcel.afmaVersion);
        return C9686yr.m58347j(m92407t(context), (C9496tn) c9458snM56193j0.m48133v(), z11);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: a */
    public final void mo47241a(int i10, int i11, int i12) {
        InterfaceC8831bs interfaceC8831bsM92417s = m92417s();
        if (interfaceC8831bsM92417s == null) {
            this.f96669a.add(new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            return;
        }
        m92416q();
        try {
            interfaceC8831bsM92417s.mo47241a(i10, i11, i12);
        } catch (NullPointerException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: b */
    public final String mo47242b(final Context context) {
        try {
            return (String) jf4.m51321d(new Callable() { // from class: ud.j
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.f96666a.m92410k(context, null);
                }
            }, this.f96675g).get(((Integer) C19327a0.m93451c().m58502d(b40.f43507J3)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException unused) {
            return Integer.toString(17);
        } catch (TimeoutException unused2) {
            return C9537ur.m56675a(context, this.f96680l.afmaVersion, f96668p, true);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: c */
    public final String mo47243c(Context context) {
        return m92410k(context, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: d */
    public final String mo47244d(Context context, String str, View view) {
        return mo47246f(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: e */
    public final void mo47245e(MotionEvent motionEvent) {
        InterfaceC8831bs interfaceC8831bsM92417s = m92417s();
        if (interfaceC8831bsM92417s == null) {
            this.f96669a.add(new Object[]{motionEvent});
            return;
        }
        m92416q();
        try {
            interfaceC8831bsM92417s.mo47245e(motionEvent);
        } catch (NullPointerException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: f */
    public final String mo47246f(Context context, String str, View view, Activity activity) {
        if (!m92409j()) {
            return "";
        }
        InterfaceC8831bs interfaceC8831bsM92417s = m92417s();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44182vc)).booleanValue()) {
            C19070s.m92441g();
            C21148d2.m98835m(view, 4, null);
        }
        if (interfaceC8831bsM92417s == null) {
            return "";
        }
        m92416q();
        try {
            return interfaceC8831bsM92417s.mo47246f(m92407t(context), str, view, activity);
        } catch (NullPointerException unused) {
            return "";
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: g */
    public final void mo47247g(StackTraceElement[] stackTraceElementArr) {
        InterfaceC8831bs interfaceC8831bsM92417s;
        InterfaceC8831bs interfaceC8831bsM92417s2;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43626Q3)).booleanValue()) {
            if (this.f96682n.getCount() != 0 || (interfaceC8831bsM92417s2 = m92417s()) == null) {
                return;
            }
            try {
                interfaceC8831bsM92417s2.mo47247g(stackTraceElementArr);
                return;
            } catch (NullPointerException unused) {
                return;
            }
        }
        if (!m92409j() || (interfaceC8831bsM92417s = m92417s()) == null) {
            return;
        }
        try {
            interfaceC8831bsM92417s.mo47247g(stackTraceElementArr);
        } catch (NullPointerException unused2) {
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: h */
    public final void mo47248h(View view) {
        InterfaceC8831bs interfaceC8831bsM92417s = m92417s();
        if (interfaceC8831bsM92417s != null) {
            try {
                interfaceC8831bsM92417s.mo47248h(view);
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: i */
    public final String mo47249i(Context context, View view, Activity activity) {
        try {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44164uc)).booleanValue()) {
                InterfaceC8831bs interfaceC8831bsM92417s = m92417s();
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44182vc)).booleanValue()) {
                    C19070s.m92441g();
                    C21148d2.m98835m(view, 2, null);
                }
                return interfaceC8831bsM92417s != null ? interfaceC8831bsM92417s.mo47249i(context, view, activity) : "";
            }
            if (!m92409j()) {
                return "";
            }
            InterfaceC8831bs interfaceC8831bsM92417s2 = m92417s();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44182vc)).booleanValue()) {
                C19070s.m92441g();
                C21148d2.m98835m(view, 2, null);
            }
            return interfaceC8831bsM92417s2 != null ? interfaceC8831bsM92417s2.mo47249i(context, view, activity) : "";
        } catch (NullPointerException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m92409j() {
        try {
            this.f96682n.await();
            return true;
        } catch (InterruptedException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Interrupted during GADSignals creation.", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public final String m92410k(Context context, byte[] bArr) {
        InterfaceC8831bs interfaceC8831bsM92417s;
        if (!m92409j() || (interfaceC8831bsM92417s = m92417s()) == null) {
            return "";
        }
        m92416q();
        try {
            return interfaceC8831bsM92417s.mo47243c(m92407t(context));
        } catch (NullPointerException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: l */
    public final String m92411l() {
        int i10 = this.f96683o;
        int i11 = i10 - 1;
        if (i10 != 0) {
            return i11 != 0 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1";
        }
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m92412m() {
        Context context = this.f96677i;
        C19059h c19059h = new C19059h(this);
        tj3 tj3Var = this.f96676h;
        return new jl3(this.f96677i, tk3.m56166b(context, tj3Var), c19059h, ((Boolean) C19327a0.m93451c().m58502d(b40.f44137t3)).booleanValue()).m51396d(1);
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m92413n(boolean z10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            m92408u(this.f96678j, this.f96680l, z10, this.f96681m).m58351m();
        } catch (NullPointerException e10) {
            this.f96676h.mo56156c(2027, System.currentTimeMillis() - jCurrentTimeMillis, e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ tj3 m92414o() {
        return this.f96676h;
    }

    /* JADX INFO: renamed from: p */
    public final int m92415p() {
        if (!this.f96673e || this.f96672d) {
            return this.f96683o;
        }
        return 1;
    }

    /* JADX INFO: renamed from: q */
    public final void m92416q() {
        List<Object[]> list = this.f96669a;
        InterfaceC8831bs interfaceC8831bsM92417s = m92417s();
        if (list.isEmpty() || interfaceC8831bsM92417s == null) {
            return;
        }
        for (Object[] objArr : list) {
            try {
                int length = objArr.length;
                if (length == 1) {
                    interfaceC8831bsM92417s.mo47245e((MotionEvent) objArr[0]);
                } else if (length == 3) {
                    interfaceC8831bsM92417s.mo47241a(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
                }
            } catch (NullPointerException unused) {
            }
        }
        this.f96669a.clear();
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43406D4)).booleanValue()) {
                this.f96672d = m92412m();
            }
            boolean z10 = this.f96679k.isClientJar;
            final boolean z11 = false;
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43624Q1)).booleanValue() && z10) {
                z11 = true;
            }
            if (m92415p() == 1) {
                m92406r(z11);
                if (this.f96683o == 2) {
                    this.f96675g.execute(new Runnable() { // from class: ud.i
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f96664a.m92413n(z11);
                        }
                    });
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    C9686yr c9686yrM92408u = m92408u(this.f96677i, this.f96679k, z11, this.f96681m);
                    this.f96671c.set(c9686yrM92408u);
                    if (this.f96674f && !c9686yrM92408u.m58349k()) {
                        this.f96683o = 1;
                        m92406r(z11);
                    }
                } catch (NullPointerException e10) {
                    this.f96683o = 1;
                    m92406r(z11);
                    this.f96676h.mo56156c(2031, System.currentTimeMillis() - jCurrentTimeMillis, e10);
                }
            }
            this.f96682n.countDown();
            this.f96677i = null;
            this.f96679k = null;
        } catch (Throwable th2) {
            this.f96682n.countDown();
            this.f96677i = null;
            this.f96679k = null;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC8831bs m92417s() {
        return m92415p() == 2 ? (InterfaceC8831bs) this.f96671c.get() : (InterfaceC8831bs) this.f96670b.get();
    }
}
