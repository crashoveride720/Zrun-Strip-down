package p352gj;

import android.os.Handler;
import android.os.Looper;
import p490n6.C16412h0;

/* JADX INFO: renamed from: gj.q */
/* JADX INFO: loaded from: classes2.dex */
public class C14022q {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14009d f77540a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14007b0 f77541b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14013h f77542c;

    /* JADX INFO: renamed from: d */
    public final C14030y f77543d;

    /* JADX INFO: renamed from: f */
    public int f77545f;

    /* JADX INFO: renamed from: g */
    public InterfaceC14007b0.a f77546g;

    /* JADX INFO: renamed from: h */
    public InterfaceC14007b0.a f77547h;

    /* JADX INFO: renamed from: i */
    public InterfaceC14007b0.a f77548i;

    /* JADX INFO: renamed from: e */
    public e f77544e = e.IDLE;

    /* JADX INFO: renamed from: j */
    public final Runnable f77549j = new a();

    /* JADX INFO: renamed from: k */
    public final Runnable f77550k = new b();

    /* JADX INFO: renamed from: l */
    public final Runnable f77551l = new c();

    /* JADX INFO: renamed from: gj.q$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C14022q.this) {
                try {
                    C14022q.this.f77546g = null;
                    if (!C14022q.this.f77540a.mo73941a()) {
                        C14010e.m73944a("[LegacyReconnectManager]", "直达尝试触发时绑定已解除，burst 自停");
                        C14022q.this.f77545f = 0;
                        if (C14022q.this.f77544e == e.RECONNECTING) {
                            C14022q c14022q = C14022q.this;
                            c14022q.f77544e = c14022q.f77547h != null ? e.FALLBACK : e.IDLE;
                        }
                        return;
                    }
                    if (!C14022q.this.f77540a.mo73942b() && !C14022q.this.m73976s()) {
                        C14022q.this.f77545f++;
                        C14010e.m73944a("[LegacyReconnectManager]", "直达重连第 " + C14022q.this.f77545f + " 次（" + C14022q.this.f77543d.m74009c() + "ms 窗口）");
                        C14022q.this.f77542c.connect(C14022q.this.f77540a.mo73943c(), C14022q.this.f77543d.m74009c());
                        return;
                    }
                    C14010e.m73944a("[LegacyReconnectManager]", "直达尝试触发时闸不通过（OTA/mac 空），本次跳过");
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: gj.q$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C14022q.this) {
                try {
                    if (!C14022q.this.f77540a.mo73941a()) {
                        C14010e.m73944a("[LegacyReconnectManager]", "兜底触发时绑定已解除，兜底自停");
                        C14022q.this.m73973p();
                        if (C14022q.this.f77544e == e.FALLBACK) {
                            C14022q.this.f77544e = e.IDLE;
                        }
                        return;
                    }
                    if (!C14022q.this.f77540a.mo73942b() && !C14022q.this.m73976s()) {
                        C14010e.m73944a("[LegacyReconnectManager]", "兜底周期重连（" + C14022q.this.f77543d.m74011e() + "ms 窗口）");
                        C14022q.this.f77542c.connect(C14022q.this.f77540a.mo73943c(), C14022q.this.f77543d.m74011e());
                        return;
                    }
                    C14010e.m73944a("[LegacyReconnectManager]", "兜底触发复查闸不通过（OTA/mac 空），跳过本次");
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: gj.q$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C14022q.this) {
                try {
                    C14022q.this.f77548i = null;
                    if (C14022q.this.m73975r("btOnTask")) {
                        C14010e.m73944a("[LegacyReconnectManager]", "蓝牙恢复，发起 " + C14022q.this.f77543d.m74008b() + "ms 窗口重连");
                        C14022q.this.f77542c.connect(C14022q.this.f77540a.mo73943c(), C14022q.this.f77543d.m74008b());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: gj.q$d */
    public static final class d implements InterfaceC14007b0 {

        /* JADX INFO: renamed from: a */
        public final Handler f77555a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: gj.q$d$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Runnable f77556a;

            public a(Runnable runnable) {
                this.f77556a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f77556a.run();
            }
        }

        /* JADX INFO: renamed from: gj.q$d$b */
        public class b implements InterfaceC14007b0.a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Runnable[] f77558a;

            public b(Runnable[] runnableArr) {
                this.f77558a = runnableArr;
            }

            @Override // p352gj.InterfaceC14007b0.a
            public void cancel() {
                d.this.f77555a.removeCallbacks(this.f77558a[0]);
            }
        }

        /* JADX INFO: renamed from: gj.q$d$c */
        public class c implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C21711d f77560a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Runnable f77561b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ long f77562c;

            public c(C21711d c21711d, Runnable runnable, long j10) {
                this.f77560a = c21711d;
                this.f77561b = runnable;
                this.f77562c = j10;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f77560a.f77564a) {
                    return;
                }
                this.f77561b.run();
                if (this.f77560a.f77564a) {
                    return;
                }
                d.this.f77555a.postDelayed(this, this.f77562c);
            }
        }

        /* JADX INFO: renamed from: gj.q$d$d, reason: collision with other inner class name */
        public final class C21711d implements InterfaceC14007b0.a {

            /* JADX INFO: renamed from: a */
            public volatile boolean f77564a;

            /* JADX INFO: renamed from: b */
            public Runnable f77565b;

            public C21711d() {
            }

            @Override // p352gj.InterfaceC14007b0.a
            public void cancel() {
                this.f77564a = true;
                if (this.f77565b != null) {
                    d.this.f77555a.removeCallbacks(this.f77565b);
                }
            }
        }

        @Override // p352gj.InterfaceC14007b0
        /* JADX INFO: renamed from: a */
        public InterfaceC14007b0.a mo73937a(Runnable runnable, long j10) {
            Runnable[] runnableArr = {new a(runnable)};
            this.f77555a.postDelayed(runnableArr[0], j10);
            return new b(runnableArr);
        }

        @Override // p352gj.InterfaceC14007b0
        /* JADX INFO: renamed from: b */
        public InterfaceC14007b0.a mo73938b(Runnable runnable, long j10) {
            C21711d c21711d = new C21711d();
            c cVar = new c(c21711d, runnable, j10);
            c21711d.f77565b = cVar;
            this.f77555a.postDelayed(cVar, j10);
            return c21711d;
        }
    }

    /* JADX INFO: renamed from: gj.q$e */
    public enum e {
        IDLE,
        RECONNECTING,
        FALLBACK
    }

    public C14022q(InterfaceC14009d interfaceC14009d, InterfaceC14007b0 interfaceC14007b0, InterfaceC14013h interfaceC14013h, C14030y c14030y) {
        if (interfaceC14009d == null || interfaceC14007b0 == null || interfaceC14013h == null || c14030y == null) {
            C16412h0.m82600a("store/scheduler/connector/config 均不得为 null");
            throw null;
        }
        this.f77540a = interfaceC14009d;
        this.f77541b = interfaceC14007b0;
        this.f77542c = interfaceC14013h;
        this.f77543d = c14030y;
    }

    /* JADX INFO: renamed from: n */
    public final void m73971n() {
        InterfaceC14007b0.a aVar = this.f77546g;
        if (aVar != null) {
            aVar.cancel();
            this.f77546g = null;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m73972o() {
        InterfaceC14007b0.a aVar = this.f77548i;
        if (aVar != null) {
            aVar.cancel();
            this.f77548i = null;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m73973p() {
        InterfaceC14007b0.a aVar = this.f77547h;
        if (aVar != null) {
            aVar.cancel();
            this.f77547h = null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m73974q() {
        C14010e.m73944a("[LegacyReconnectManager]", "直达 " + this.f77543d.m74012f() + " 次耗尽，转兜底周期");
        this.f77545f = 0;
        this.f77544e = e.FALLBACK;
        m73981x();
    }

    /* JADX INFO: renamed from: r */
    public final boolean m73975r(String str) {
        if (!this.f77540a.mo73941a()) {
            C14010e.m73944a("[LegacyReconnectManager]", str + ": 未绑定，不重连");
            return false;
        }
        if (this.f77540a.mo73942b()) {
            C14010e.m73944a("[LegacyReconnectManager]", str + ": OTA 升级中，不重连");
            return false;
        }
        if (!m73976s()) {
            return true;
        }
        C14010e.m73944a("[LegacyReconnectManager]", str + ": 绑定 MAC 为空，不重连");
        return false;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m73976s() {
        String strMo73943c = this.f77540a.mo73943c();
        return strMo73943c == null || strMo73943c.isEmpty();
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m73977t() {
        if (this.f77548i != null) {
            C14010e.m73944a("[LegacyReconnectManager]", "onBluetoothStateOn: 已有挂起恢复任务，幂等忽略");
        } else {
            this.f77548i = this.f77541b.mo73937a(this.f77551l, this.f77543d.m74007a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0001, B:7:0x000b, B:14:0x001a, B:16:0x001e, B:19:0x0028, B:21:0x0032, B:22:0x0036, B:23:0x003a), top: B:28:0x0001 }] */
    /* JADX INFO: renamed from: u */
    public synchronized void m73978u() {
        try {
            if (m73975r("onDisconnected")) {
                int iOrdinal = this.f77544e.ordinal();
                if (iOrdinal == 0) {
                    this.f77544e = e.RECONNECTING;
                    this.f77545f = 0;
                    m73979v();
                } else if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        this.f77544e = e.RECONNECTING;
                        this.f77545f = 0;
                        m73979v();
                    }
                } else if (this.f77546g != null) {
                    C14010e.m73944a("[LegacyReconnectManager]", "onDisconnected: 已有挂起直达尝试，幂等忽略");
                } else if (this.f77545f < this.f77543d.m74012f()) {
                    m73979v();
                } else {
                    m73974q();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m73979v() {
        this.f77546g = this.f77541b.mo73937a(this.f77549j, this.f77543d.m74013g());
    }

    /* JADX INFO: renamed from: w */
    public synchronized void m73980w() {
        if (this.f77547h != null) {
            C14010e.m73944a("[LegacyReconnectManager]", "startFallback: 兜底已运行，幂等忽略");
        } else {
            if (!this.f77540a.mo73941a()) {
                C14010e.m73944a("[LegacyReconnectManager]", "startFallback: 未绑定，不启动兜底");
                return;
            }
            m73981x();
            if (this.f77544e == e.IDLE) {
                this.f77544e = e.FALLBACK;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m73981x() {
        if (this.f77547h != null) {
            return;
        }
        this.f77547h = this.f77541b.mo73938b(this.f77550k, this.f77543d.m74010d());
    }

    /* JADX INFO: renamed from: y */
    public synchronized void m73982y() {
        m73971n();
        m73973p();
        m73972o();
        this.f77544e = e.IDLE;
        this.f77545f = 0;
        C14010e.m73944a("[LegacyReconnectManager]", "stop: 全部调度已撤销，状态复位");
    }
}
