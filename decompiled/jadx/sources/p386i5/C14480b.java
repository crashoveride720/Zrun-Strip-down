package p386i5;

import android.os.SystemClock;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.location.BDLocation;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15908d;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: i5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C14480b {

    /* JADX INFO: renamed from: l */
    public static final a f79587l = new a(null);

    /* JADX INFO: renamed from: a */
    public final b f79588a;

    /* JADX INFO: renamed from: b */
    public InterfaceC15908d f79589b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20877n0 f79590c;

    /* JADX INFO: renamed from: d */
    public InterfaceC16556a<C20221e0> f79591d;

    /* JADX INFO: renamed from: e */
    public final Object f79592e;

    /* JADX INFO: renamed from: f */
    public final long f79593f;

    /* JADX INFO: renamed from: g */
    public final AtomicInteger f79594g;

    /* JADX INFO: renamed from: h */
    public AtomicLong f79595h;

    /* JADX INFO: renamed from: i */
    public InterfaceC15907c f79596i;

    /* JADX INFO: renamed from: j */
    public boolean f79597j;

    /* JADX INFO: renamed from: k */
    public InterfaceC20820b2 f79598k;

    /* JADX INFO: renamed from: i5.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        long mo75766a();
    }

    /* JADX INFO: renamed from: i5.b$c */
    @InterfaceC13435f(m71960c = "androidx.room.support.AutoCloser$decrementCountAndScheduleClose$2", m71961f = "AutoCloser.android.kt", m71962l = {BDLocation.TypeServerError}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f79599h;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C14480b.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f79599h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                long j10 = C14480b.this.f79593f;
                this.f79599h = 1;
                if (C20917x0.m98062a(j10, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C14480b.this.m75770d();
            return C20221e0.f100007a;
        }
    }

    public C14480b(long j10, TimeUnit timeUnit, b bVar) {
        timeUnit.getClass();
        bVar.getClass();
        this.f79588a = bVar;
        this.f79592e = new Object();
        this.f79593f = timeUnit.toMillis(j10);
        this.f79594g = new AtomicInteger(0);
        this.f79595h = new AtomicLong(bVar.mo75766a());
    }

    /* JADX INFO: renamed from: a */
    public static long m75767a() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: d */
    public final void m75770d() {
        synchronized (this.f79592e) {
            try {
                if (this.f79588a.mo75766a() - this.f79595h.get() < this.f79593f) {
                    return;
                }
                if (this.f79594g.get() != 0) {
                    return;
                }
                InterfaceC16556a<C20221e0> interfaceC16556a = this.f79591d;
                if (interfaceC16556a == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                interfaceC16556a.invoke();
                InterfaceC15907c interfaceC15907c = this.f79596i;
                if (interfaceC15907c != null && interfaceC15907c.isOpen()) {
                    interfaceC15907c.close();
                }
                this.f79596i = null;
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m75771e() {
        synchronized (this.f79592e) {
            try {
                this.f79597j = true;
                InterfaceC20820b2 interfaceC20820b2 = this.f79598k;
                if (interfaceC20820b2 != null) {
                    InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
                }
                this.f79598k = null;
                InterfaceC15907c interfaceC15907c = this.f79596i;
                if (interfaceC15907c != null) {
                    interfaceC15907c.close();
                }
                this.f79596i = null;
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m75772f() {
        InterfaceC20877n0 interfaceC20877n0;
        int iDecrementAndGet = this.f79594g.decrementAndGet();
        if (iDecrementAndGet < 0) {
            C18248r0.m88772a("Unbalanced reference count.");
            return;
        }
        this.f79595h.set(this.f79588a.mo75766a());
        if (iDecrementAndGet == 0) {
            InterfaceC20877n0 interfaceC20877n1 = this.f79590c;
            if (interfaceC20877n1 == null) {
                C15526s.m79949m("coroutineScope");
                interfaceC20877n0 = null;
            } else {
                interfaceC20877n0 = interfaceC20877n1;
            }
            this.f79598k = C20852i.m97865d(interfaceC20877n0, null, null, new c(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public final <V> V m75773g(InterfaceC16567l<? super InterfaceC15907c, ? extends V> interfaceC16567l) {
        interfaceC16567l.getClass();
        try {
            return interfaceC16567l.invoke(m75775i());
        } finally {
            m75772f();
        }
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC15907c m75774h() {
        return this.f79596i;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC15907c m75775i() {
        InterfaceC20820b2 interfaceC20820b2 = this.f79598k;
        InterfaceC15908d interfaceC15908d = null;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f79598k = null;
        this.f79594g.incrementAndGet();
        if (this.f79597j) {
            C18248r0.m88772a("Attempting to open already closed database.");
            return null;
        }
        synchronized (this.f79592e) {
            InterfaceC15907c interfaceC15907c = this.f79596i;
            if (interfaceC15907c != null && interfaceC15907c.isOpen()) {
                return interfaceC15907c;
            }
            InterfaceC15908d interfaceC15908d2 = this.f79589b;
            if (interfaceC15908d2 == null) {
                C15526s.m79949m("delegateOpenHelper");
            } else {
                interfaceC15908d = interfaceC15908d2;
            }
            InterfaceC15907c interfaceC15907cMo75780V0 = interfaceC15908d.mo75780V0();
            this.f79596i = interfaceC15907cMo75780V0;
            return interfaceC15907cMo75780V0;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m75776j(InterfaceC20877n0 interfaceC20877n0) {
        interfaceC20877n0.getClass();
        this.f79590c = interfaceC20877n0;
    }

    /* JADX INFO: renamed from: k */
    public final void m75777k(InterfaceC15908d interfaceC15908d) {
        interfaceC15908d.getClass();
        if (interfaceC15908d instanceof C14484f) {
            C16412h0.m82600a("Failed requirement.");
        } else {
            this.f79589b = interfaceC15908d;
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m75778l() {
        return !this.f79597j;
    }

    /* JADX INFO: renamed from: m */
    public final void m75779m(InterfaceC16556a<C20221e0> interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f79591d = interfaceC16556a;
    }

    /* JADX INFO: renamed from: i5.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ C14480b(long j10, TimeUnit timeUnit, b bVar, int i10, C15509j c15509j) {
        this(j10, timeUnit, (i10 & 4) != 0 ? new b() { // from class: i5.a
            @Override // p386i5.C14480b.b
            /* JADX INFO: renamed from: a */
            public final long mo75766a() {
                return C14480b.m75767a();
            }
        } : bVar);
    }
}
