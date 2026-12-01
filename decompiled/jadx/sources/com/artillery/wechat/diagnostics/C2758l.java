package com.artillery.wechat.diagnostics;

import com.artillery.wechat.diagnostics.C2758l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15521p;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16583c;
import np.C16584c0;
import np.C16590f0;
import np.C16601l;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20803r;
import p765yn.C20804s;
import to.C18912h;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2758l implements AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a f13107a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16567l f13108b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16567l f13109c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC16556a f13110d;

    /* JADX INFO: renamed from: e */
    public final AtomicLong f13111e;

    /* JADX INFO: renamed from: f */
    public final AtomicLong f13112f;

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f13113g;

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean f13114h;

    /* JADX INFO: renamed from: i */
    public final ThreadPoolExecutor f13115i;

    /* JADX INFO: renamed from: j */
    public final ScheduledThreadPoolExecutor f13116j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC20227i f13117k;

    /* JADX INFO: renamed from: l */
    public final LinkedHashMap f13118l;

    /* JADX INFO: renamed from: com.artillery.wechat.diagnostics.l$a */
    public /* synthetic */ class a extends C15521p implements InterfaceC16556a {

        /* JADX INFO: renamed from: a */
        public static final a f13119a = new a();

        public a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.diagnostics.l$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13120a;

        static {
            int[] iArr = new int[EnumC2747a.values().length];
            try {
                iArr[EnumC2747a.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2747a.REJECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13120a = iArr;
        }
    }

    public C2758l(InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16556a interfaceC16556a2) {
        interfaceC16556a.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16556a2.getClass();
        this.f13107a = interfaceC16556a;
        this.f13108b = interfaceC16567l;
        this.f13109c = interfaceC16567l2;
        this.f13110d = interfaceC16556a2;
        this.f13111e = new AtomicLong();
        this.f13112f = new AtomicLong();
        this.f13113g = new AtomicBoolean();
        this.f13114h = new AtomicBoolean();
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(32);
        ThreadFactory threadFactory = new ThreadFactory() { // from class: g8.k
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C2758l.m11935b(runnable);
            }
        };
        ThreadPoolExecutor.AbortPolicy abortPolicy = new ThreadPoolExecutor.AbortPolicy();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, timeUnit, arrayBlockingQueue, threadFactory, abortPolicy);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f13115i = threadPoolExecutor;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: g8.l
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C2758l.m11931a(runnable);
            }
        });
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        this.f13116j = scheduledThreadPoolExecutor;
        this.f13117k = C20228j.m95603a(interfaceC16556a);
        this.f13118l = new LinkedHashMap();
        scheduledThreadPoolExecutor.scheduleWithFixedDelay(new Runnable() { // from class: g8.m
            @Override // java.lang.Runnable
            public final void run() {
                C2758l.m11933a(this.f77229a);
            }
        }, 30L, 30L, timeUnit);
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m11932a(C2754h c2754h, C2758l c2758l) {
        AbstractC16596i0 abstractC16596i0M83230c;
        String string;
        C16590f0 c16590f0M11910e = c2754h.m11910e();
        List listM97728o = C20803r.m97728o(Boolean.valueOf(c2754h.m11909d()), c16590f0M11910e.get("operation"), c16590f0M11910e.get("stage"), c16590f0M11910e.get("category"), c16590f0M11910e.get("businessCode"), c16590f0M11910e.get("httpStatus"), c2754h.m11906a().m11869b(), c2754h.m11906a().m11868a(), c2754h.m11907b().m11894b(), c2754h.m11907b().m11893a());
        ArrayList arrayList = new ArrayList(C20804s.m97735v(listM97728o, 10));
        for (Object obj : listM97728o) {
            if (obj == null || (string = obj.toString()) == null || (abstractC16596i0M83230c = C16601l.m83230c(string)) == null) {
                abstractC16596i0M83230c = C16584c0.INSTANCE;
            }
            arrayList.add(abstractC16596i0M83230c);
        }
        String string2 = new C16583c(arrayList).toString();
        long jLongValue = ((Number) c2758l.f13110d.invoke()).longValue();
        Long l10 = (Long) c2758l.f13118l.get(string2);
        if (l10 != null) {
            long jLongValue2 = jLongValue - l10.longValue();
            if (0 <= jLongValue2 && jLongValue2 < 300000) {
                c2758l.f13111e.incrementAndGet();
                return C20221e0.f100007a;
            }
        }
        c2758l.m11942b().m11916a(new C2757k(C16601l.m83240m((AbstractC16597j) C20795m0.m97643i(c16590f0M11910e, "eventId")).mo83174e(), c2754h.m11909d(), c2754h.m11908c(), C2752f.f13090a.m11899a(c2754h, (C16590f0) c2758l.f13108b.invoke(c2754h)), 0, 0L, 48, null), jLongValue);
        c2758l.f13118l.put(string2, Long.valueOf(jLongValue));
        while (c2758l.f13118l.size() > 128) {
            LinkedHashMap linkedHashMap = c2758l.f13118l;
            Set setKeySet = linkedHashMap.keySet();
            setKeySet.getClass();
            linkedHashMap.remove(C20771a0.m97531W(setKeySet));
        }
        c2758l.m11943c();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static final Thread m11935b(Runnable runnable) {
        Thread thread = new Thread(runnable, "wechat-diagnostic-store");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: d */
    public static final C20221e0 m11938d(C2758l c2758l) {
        c2758l.m11939a();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public final void m11943c() {
        try {
            if (this.f13113g.get() || !this.f13114h.compareAndSet(false, true)) {
                return;
            }
            this.f13116j.execute(new Runnable() { // from class: g8.i
                @Override // java.lang.Runnable
                public final void run() {
                    C2758l.m11937c(this.f77227a);
                }
            });
        } catch (Throwable unused) {
            this.f13114h.set(false);
            this.f13112f.incrementAndGet();
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f13113g.set(true);
        this.f13115i.shutdownNow();
        this.f13116j.shutdownNow();
    }

    /* JADX INFO: renamed from: b */
    public final C2755i m11942b() {
        return (C2755i) this.f13117k.getValue();
    }

    /* JADX INFO: renamed from: b */
    public static final C20221e0 m11936b(C2758l c2758l) {
        c2758l.m11939a();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static final void m11937c(final C2758l c2758l) {
        try {
            c2758l.m11941a(new InterfaceC16556a() { // from class: g8.g
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C2758l.m11938d(this.f77224a);
                }
            });
        } finally {
            c2758l.f13114h.set(false);
        }
    }

    public /* synthetic */ C2758l(InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16556a interfaceC16556a2, int i10, C15509j c15509j) {
        this(interfaceC16556a, interfaceC16567l, interfaceC16567l2, (i10 & 8) != 0 ? a.f13119a : interfaceC16556a2);
    }

    /* JADX INFO: renamed from: a */
    public static final void m11933a(final C2758l c2758l) {
        c2758l.m11941a(new InterfaceC16556a() { // from class: g8.j
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2758l.m11936b(this.f77228a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m11940a(final C2754h c2754h) {
        c2754h.getClass();
        try {
            if (this.f13113g.get()) {
                this.f13111e.incrementAndGet();
            } else {
                this.f13115i.execute(new Runnable() { // from class: g8.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        C2758l.m11934a(this.f77230a, c2754h);
                    }
                });
            }
        } catch (Throwable unused) {
            this.f13111e.incrementAndGet();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m11934a(final C2758l c2758l, final C2754h c2754h) {
        c2758l.m11941a(new InterfaceC16556a() { // from class: g8.h
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2758l.m11932a(c2754h, c2758l);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static final Thread m11931a(Runnable runnable) {
        Thread thread = new Thread(runnable, "wechat-diagnostic-upload");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: a */
    public final void m11939a() {
        C2757k c2757kM11915a;
        EnumC2747a enumC2747a;
        if (this.f13113g.get() || (c2757kM11915a = m11942b().m11915a(((Number) this.f13110d.invoke()).longValue())) == null) {
            return;
        }
        try {
            enumC2747a = (EnumC2747a) this.f13109c.invoke(c2757kM11915a);
        } catch (Throwable unused) {
            enumC2747a = EnumC2747a.RETRY;
        }
        int i10 = b.f13120a[enumC2747a.ordinal()];
        if (i10 != 1 && i10 != 2) {
            int iM11924a = c2757kM11915a.m11924a();
            int i11 = iM11924a + 1;
            if (i11 >= 10) {
                m11942b().m11917a(c2757kM11915a.m11928d());
                return;
            } else {
                long jM91897i = enumC2747a != EnumC2747a.AUTH_REQUIRED ? C18912h.m91897i((1 << C18912h.m91896h(iM11924a, 7)) * 30000, 3600000L) : 3600000L;
                m11942b().m11916a(C2757k.m11923a(c2757kM11915a, null, false, 0L, null, i11, ((Number) this.f13110d.invoke()).longValue() + jM91897i + ThreadLocalRandom.current().nextLong((jM91897i / ((long) 5)) + 1), 15, null), ((Number) this.f13110d.invoke()).longValue());
                return;
            }
        }
        m11942b().m11917a(c2757kM11915a.m11928d());
    }

    /* JADX INFO: renamed from: a */
    public final void m11941a(InterfaceC16556a interfaceC16556a) {
        try {
            interfaceC16556a.invoke();
        } catch (Throwable unused) {
            this.f13112f.incrementAndGet();
        }
    }
}
