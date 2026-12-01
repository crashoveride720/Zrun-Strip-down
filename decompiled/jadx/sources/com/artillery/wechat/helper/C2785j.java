package com.artillery.wechat.helper;

import android.os.SystemClock;
import ao.C1301a;
import com.artillery.wechat.helper.C2785j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15521p;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20795m0;
import to.C18912h;

/* JADX INFO: renamed from: com.artillery.wechat.helper.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2785j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a f13389a;

    /* JADX INFO: renamed from: b */
    public final Object f13390b;

    /* JADX INFO: renamed from: c */
    public final Map f13391c;

    /* JADX INFO: renamed from: d */
    public final Map f13392d;

    /* JADX INFO: renamed from: e */
    public boolean f13393e;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.j$a */
    public /* synthetic */ class a extends C15521p implements InterfaceC16556a {

        /* JADX INFO: renamed from: a */
        public static final a f13394a = new a();

        public a() {
            super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.j$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final long f13401a;

        /* JADX INFO: renamed from: b */
        public final CountDownLatch f13402b = new CountDownLatch(1);

        public c(long j10) {
            this.f13401a = j10;
        }

        /* JADX INFO: renamed from: a */
        public final long m12289a() {
            return this.f13401a;
        }

        /* JADX INFO: renamed from: b */
        public final CountDownLatch m12290b() {
            return this.f13402b;
        }
    }

    public C2785j(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f13389a = interfaceC16556a;
        this.f13390b = new Object();
        this.f13391c = new LinkedHashMap();
        this.f13392d = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: b */
    public static final Comparable m12270b(C20232n c20232n) {
        c20232n.getClass();
        return (Comparable) c20232n.m95609d();
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0234 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0240 A[Catch: all -> 0x0249, TRY_LEAVE, TryCatch #2 {, blocks: (B:91:0x0234, B:93:0x0240), top: B:161:0x0234 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.artillery.wechat.helper.j$c] */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, com.artillery.wechat.helper.j$c] */
    /* JADX WARN: Type inference failed for: r0v43, types: [com.artillery.wechat.helper.j$c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public final void m12274a(Collection collection, InterfaceC16567l interfaceC16567l) throws InterruptedException {
        Object obj;
        String strM12261b;
        collection.getClass();
        interfaceC16567l.getClass();
        C15510j0 c15510j0 = new C15510j0();
        C15510j0 c15510j1 = new C15510j0();
        synchronized (this.f13390b) {
            try {
                if (this.f13393e) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : collection) {
                    if (!C19614g0.m93923o0((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                List listM97554t0 = C20771a0.m97554t0(C20771a0.m97526R(arrayList));
                ArrayList arrayList2 = new ArrayList();
                Iterator it = listM97554t0.iterator();
                while (true) {
                    C20232n c20232nM95628a = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    Map map = this.f13391c;
                    Object bVar = map.get(str);
                    if (bVar == null) {
                        bVar = new b();
                        map.put(str, bVar);
                    }
                    b bVar2 = (b) bVar;
                    if ((bVar2.m12277a() <= ((Number) this.f13389a.invoke()).longValue() || (C19606c0.m93814G(str, "@chatroom", false, 2, null) && bVar2.m12281b() <= ((Number) this.f13389a.invoke()).longValue())) && bVar2.m12285d() <= ((Number) this.f13389a.invoke()).longValue()) {
                        c20232nM95628a = C20238t.m95628a(str, Long.valueOf(bVar2.m12287e()));
                    }
                    if (c20232nM95628a != null) {
                        arrayList2.add(c20232nM95628a);
                    }
                }
                ?? M97653s = C20795m0.m97653s(arrayList2);
                c15510j0.f83335a = M97653s;
                if (((Map) M97653s).isEmpty()) {
                    return;
                }
                ?? cVar = (c) this.f13392d.get(c15510j0.f83335a);
                boolean z10 = cVar == 0;
                if (cVar == 0) {
                    cVar = new c(((Number) this.f13389a.invoke()).longValue() + 10000);
                    this.f13392d.put(c15510j0.f83335a, cVar);
                }
                c15510j1.f83335a = cVar;
                C20221e0 c20221e0 = C20221e0.f100007a;
                if (!z10) {
                    cVar.m12290b().await(C18912h.m91893e(((c) c15510j1.f83335a).m12289a() - ((Number) this.f13389a.invoke()).longValue(), 0L), TimeUnit.MILLISECONDS);
                    return;
                }
                long j10 = 5000;
                try {
                    try {
                        Map map2 = (Map) interfaceC16567l.invoke(C20771a0.m97515D0(((Map) c15510j0.f83335a).keySet()));
                        try {
                            synchronized (this.f13390b) {
                                try {
                                    if (this.f13393e) {
                                        C20221e0 c20221e1 = C20221e0.f100007a;
                                        obj = this.f13390b;
                                        synchronized (obj) {
                                            if (this.f13392d.get(c15510j0.f83335a) == c15510j1.f83335a) {
                                                this.f13392d.remove(c15510j0.f83335a);
                                            }
                                        }
                                    } else {
                                        for (Map.Entry entry : ((Map) c15510j0.f83335a).entrySet()) {
                                            String str2 = (String) entry.getKey();
                                            long jLongValue = ((Number) entry.getValue()).longValue();
                                            b bVar3 = (b) C20795m0.m97643i(this.f13391c, str2);
                                            if (bVar3.m12287e() == jLongValue) {
                                                C2783i c2783i = map2 != null ? (C2783i) map2.get(str2) : null;
                                                if (c2783i == null) {
                                                    bVar3.m12284c(((Number) this.f13389a.invoke()).longValue() + j10);
                                                } else {
                                                    long j11 = j10;
                                                    try {
                                                        if (!C19606c0.m93814G(str2, "@chatroom", false, 2, null) || bVar3.m12281b() <= ((Number) this.f13389a.invoke()).longValue()) {
                                                            strM12261b = c2783i.m12261b();
                                                            if (C19614g0.m93923o0(strM12261b)) {
                                                                strM12261b = bVar3.m12288f().m12253a();
                                                            }
                                                        } else {
                                                            strM12261b = bVar3.m12288f().m12253a();
                                                        }
                                                        bVar3.m12279a(new C2781h(strM12261b, c2783i.m12260a() ? c2783i.m12262c() : bVar3.m12288f().m12254b()));
                                                        bVar3.m12278a(((Number) this.f13389a.invoke()).longValue() + 600000);
                                                        if (!C19606c0.m93814G(str2, "@chatroom", false, 2, null)) {
                                                            bVar3.m12282b(bVar3.m12277a());
                                                        }
                                                        bVar3.m12284c(0L);
                                                        j10 = j11;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        throw th;
                                                    }
                                                }
                                            }
                                        }
                                        C20221e0 c20221e2 = C20221e0.f100007a;
                                        obj = this.f13390b;
                                        synchronized (obj) {
                                            if (this.f13392d.get(c15510j0.f83335a) == c15510j1.f83335a) {
                                                this.f13392d.remove(c15510j0.f83335a);
                                            }
                                        }
                                    }
                                    ((c) c15510j1.f83335a).m12290b().countDown();
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } catch (Exception e10) {
                            e = e10;
                            synchronized (this.f13390b) {
                                try {
                                    if (!this.f13393e) {
                                        for (Map.Entry entry2 : ((Map) c15510j0.f83335a).entrySet()) {
                                            String str3 = (String) entry2.getKey();
                                            long jLongValue2 = ((Number) entry2.getValue()).longValue();
                                            b bVar4 = (b) this.f13391c.get(str3);
                                            if (bVar4 != null) {
                                                if (bVar4.m12287e() != jLongValue2) {
                                                    bVar4 = null;
                                                }
                                                if (bVar4 != null) {
                                                    bVar4.m12284c(((Number) this.f13389a.invoke()).longValue() + 5000);
                                                }
                                            }
                                        }
                                    }
                                    C20221e0 c20221e3 = C20221e0.f100007a;
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                            }
                            if (e instanceof InterruptedException) {
                                Thread.currentThread().interrupt();
                            }
                            obj = this.f13390b;
                            synchronized (obj) {
                                if (this.f13392d.get(c15510j0.f83335a) == c15510j1.f83335a) {
                                    this.f13392d.remove(c15510j0.f83335a);
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        synchronized (this.f13390b) {
                            try {
                                if (this.f13392d.get(c15510j0.f83335a) == c15510j1.f83335a) {
                                    this.f13392d.remove(c15510j0.f83335a);
                                }
                                C20221e0 c20221e4 = C20221e0.f100007a;
                                ((c) c15510j1.f83335a).m12290b().countDown();
                                throw th5;
                            } catch (Throwable th6) {
                                throw th6;
                            }
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.j$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public C2781h f13395a = new C2781h(null, null, 3, null);

        /* JADX INFO: renamed from: b */
        public long f13396b;

        /* JADX INFO: renamed from: c */
        public long f13397c;

        /* JADX INFO: renamed from: d */
        public long f13398d;

        /* JADX INFO: renamed from: e */
        public long f13399e;

        /* JADX INFO: renamed from: f */
        public C20232n f13400f;

        /* JADX INFO: renamed from: a */
        public final void m12279a(C2781h c2781h) {
            c2781h.getClass();
            this.f13395a = c2781h;
        }

        /* JADX INFO: renamed from: b */
        public final long m12281b() {
            return this.f13397c;
        }

        /* JADX INFO: renamed from: c */
        public final void m12284c(long j10) {
            this.f13398d = j10;
        }

        /* JADX INFO: renamed from: d */
        public final long m12285d() {
            return this.f13398d;
        }

        /* JADX INFO: renamed from: e */
        public final long m12287e() {
            return this.f13399e;
        }

        /* JADX INFO: renamed from: f */
        public final C2781h m12288f() {
            return this.f13395a;
        }

        /* JADX INFO: renamed from: b */
        public final void m12282b(long j10) {
            this.f13397c = j10;
        }

        /* JADX INFO: renamed from: c */
        public final C20232n m12283c() {
            return this.f13400f;
        }

        /* JADX INFO: renamed from: d */
        public final void m12286d(long j10) {
            this.f13399e = j10;
        }

        /* JADX INFO: renamed from: a */
        public final long m12277a() {
            return this.f13396b;
        }

        /* JADX INFO: renamed from: a */
        public final void m12278a(long j10) {
            this.f13396b = j10;
        }

        /* JADX INFO: renamed from: a */
        public final void m12280a(C20232n c20232n) {
            this.f13400f = c20232n;
        }
    }

    public /* synthetic */ C2785j(InterfaceC16556a interfaceC16556a, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? a.f13394a : interfaceC16556a);
    }

    /* JADX INFO: renamed from: a */
    public final String m12272a(String str, String str2) {
        String strM12253a;
        str.getClass();
        str2.getClass();
        synchronized (this.f13390b) {
            try {
                if (this.f13393e) {
                    strM12253a = "";
                } else {
                    Map map = this.f13391c;
                    Object bVar = map.get(str);
                    if (bVar == null) {
                        bVar = new b();
                        map.put(str, bVar);
                    }
                    b bVar2 = (b) bVar;
                    if (bVar2.m12281b() <= ((Number) this.f13389a.invoke()).longValue() || C19614g0.m93923o0(bVar2.m12288f().m12253a())) {
                        if (!C19614g0.m93923o0(str2)) {
                            bVar2.m12279a(C2781h.m12251a(bVar2.m12288f(), str2, null, 2, null));
                        }
                        if (!C19614g0.m93923o0(str2) || bVar2.m12277a() > ((Number) this.f13389a.invoke()).longValue()) {
                            bVar2.m12282b(((Number) this.f13389a.invoke()).longValue() + 600000);
                        }
                        strM12253a = bVar2.m12288f().m12253a();
                    } else {
                        strM12253a = bVar2.m12288f().m12253a();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM12253a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:4:0x0006, B:7:0x000d, B:9:0x0019, B:12:0x0025, B:14:0x002e, B:16:0x0038, B:20:0x004e, B:22:0x0054, B:25:0x0072, B:27:0x0086, B:28:0x0089, B:30:0x008f, B:33:0x0096, B:36:0x009e, B:37:0x00ad, B:39:0x00b3, B:42:0x00ba, B:45:0x00c2, B:46:0x00d3), top: B:52:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:4:0x0006, B:7:0x000d, B:9:0x0019, B:12:0x0025, B:14:0x002e, B:16:0x0038, B:20:0x004e, B:22:0x0054, B:25:0x0072, B:27:0x0086, B:28:0x0089, B:30:0x008f, B:33:0x0096, B:36:0x009e, B:37:0x00ad, B:39:0x00b3, B:42:0x00ba, B:45:0x00c2, B:46:0x00d3), top: B:52:0x0006 }] */
    /* JADX INFO: renamed from: a */
    public final boolean m12275a(C2779g c2779g) {
        boolean z10;
        C20232n c20232nM95628a;
        long jLongValue;
        String strM12241c;
        String strM12241c2;
        c2779g.getClass();
        synchronized (this.f13390b) {
            try {
                z10 = false;
                if (!this.f13393e) {
                    Map map = this.f13391c;
                    String strM12243e = c2779g.m12243e();
                    Object bVar = map.get(strM12243e);
                    if (bVar == null) {
                        bVar = new b();
                        map.put(strM12243e, bVar);
                    }
                    b bVar2 = (b) bVar;
                    Long lM12239a = c2779g.m12239a();
                    if (lM12239a != null) {
                        long jLongValue2 = lM12239a.longValue();
                        Long lM12242d = c2779g.m12242d();
                        if (lM12242d != null) {
                            c20232nM95628a = C20238t.m95628a(Long.valueOf(jLongValue2), Long.valueOf(lM12242d.longValue()));
                        } else {
                            c20232nM95628a = null;
                        }
                    } else {
                        c20232nM95628a = null;
                    }
                    if (c20232nM95628a != null && bVar2.m12283c() != null) {
                        C20232n c20232nM12283c = bVar2.m12283c();
                        c20232nM12283c.getClass();
                        if (C1301a.m6937b(c20232nM95628a, c20232nM12283c, new InterfaceC16567l() { // from class: i8.v
                            @Override // no.InterfaceC16567l
                            public final Object invoke(Object obj) {
                                return C2785j.m12269a((C20232n) obj);
                            }
                        }, new InterfaceC16567l() { // from class: i8.w
                            @Override // no.InterfaceC16567l
                            public final Object invoke(Object obj) {
                                return C2785j.m12270b((C20232n) obj);
                            }
                        }) > 0) {
                            bVar2.m12286d(bVar2.m12287e() + 1);
                            jLongValue = 0;
                            bVar2.m12278a(0L);
                            bVar2.m12284c(0L);
                            if (c20232nM95628a != null) {
                                bVar2.m12280a(c20232nM95628a);
                            }
                            strM12241c = c2779g.m12241c();
                            if (strM12241c != null) {
                                bVar2.m12279a(C2781h.m12251a(bVar2.m12288f(), c2779g.m12241c(), null, 2, null));
                            }
                            strM12241c2 = c2779g.m12241c();
                            if (strM12241c2 != null) {
                                jLongValue = ((Number) this.f13389a.invoke()).longValue() + 600000;
                            }
                            bVar2.m12282b(jLongValue);
                            z10 = true;
                        }
                    } else {
                        bVar2.m12286d(bVar2.m12287e() + 1);
                        jLongValue = 0;
                        bVar2.m12278a(0L);
                        bVar2.m12284c(0L);
                        if (c20232nM95628a != null) {
                            bVar2.m12280a(c20232nM95628a);
                        }
                        strM12241c = c2779g.m12241c();
                        if (strM12241c != null && !C19614g0.m93923o0(strM12241c) && (!c2779g.m12240b() || c20232nM95628a != null)) {
                            bVar2.m12279a(C2781h.m12251a(bVar2.m12288f(), c2779g.m12241c(), null, 2, null));
                        }
                        strM12241c2 = c2779g.m12241c();
                        if (strM12241c2 != null && !C19614g0.m93923o0(strM12241c2) && (!c2779g.m12240b() || c20232nM95628a != null)) {
                            jLongValue = ((Number) this.f13389a.invoke()).longValue() + 600000;
                        }
                        bVar2.m12282b(jLongValue);
                        z10 = true;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static final Comparable m12269a(C20232n c20232n) {
        c20232n.getClass();
        return (Comparable) c20232n.m95608c();
    }

    /* JADX INFO: renamed from: a */
    public final C2781h m12271a(String str) {
        b bVar;
        C2781h c2781h;
        str.getClass();
        synchronized (this.f13390b) {
            try {
                if (this.f13393e || (bVar = (b) this.f13391c.get(str)) == null || (c2781h = bVar.m12288f()) == null) {
                    c2781h = new C2781h(null, null, 3, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2781h;
    }

    /* JADX INFO: renamed from: a */
    public final void m12273a() {
        synchronized (this.f13390b) {
            try {
                this.f13393e = true;
                this.f13391c.clear();
                Iterator it = this.f13392d.values().iterator();
                while (it.hasNext()) {
                    ((c) it.next()).m12290b().countDown();
                }
                this.f13392d.clear();
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
