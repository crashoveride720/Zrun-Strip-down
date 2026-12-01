package com.artillery.wechat.helper;

import android.os.SystemClock;
import com.artillery.wechat.helper.C2791m;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p739xn.C20221e0;
import p765yn.C20799o0;
import p765yn.C20808w;
import to.C18912h;

/* JADX INFO: renamed from: com.artillery.wechat.helper.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2791m {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16556a f13417a;

    /* JADX INFO: renamed from: b */
    public final Object f13418b;

    /* JADX INFO: renamed from: c */
    public final Map f13419c;

    /* JADX INFO: renamed from: d */
    public long f13420d;

    /* JADX INFO: renamed from: e */
    public boolean f13421e;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.m$a */
    public /* synthetic */ class a extends C15521p implements InterfaceC16556a {

        /* JADX INFO: renamed from: a */
        public static final a f13422a = new a();

        public a() {
            super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.m$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final long f13429a;

        /* JADX INFO: renamed from: b */
        public final CountDownLatch f13430b = new CountDownLatch(1);

        public c(long j10) {
            this.f13429a = j10;
        }

        /* JADX INFO: renamed from: a */
        public final long m12340a() {
            return this.f13429a;
        }

        /* JADX INFO: renamed from: b */
        public final CountDownLatch m12341b() {
            return this.f13430b;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.m$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f13431a;

        /* JADX INFO: renamed from: b */
        public final long f13432b;

        public d(String str, long j10) {
            str.getClass();
            this.f13431a = str;
            this.f13432b = j10;
        }

        /* JADX INFO: renamed from: a */
        public final long m12342a() {
            return this.f13432b;
        }

        /* JADX INFO: renamed from: b */
        public final String m12343b() {
            return this.f13431a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return C15526s.m79938b(this.f13431a, dVar.f13431a) && this.f13432b == dVar.f13432b;
        }

        public int hashCode() {
            return (this.f13431a.hashCode() * 31) + Long.hashCode(this.f13432b);
        }

        public String toString() {
            return "HistoricalName(value=" + this.f13431a + ", receivedAt=" + this.f13432b + ")";
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.m$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final String f13433a;

        /* JADX INFO: renamed from: b */
        public final boolean f13434b;

        public e(String str, boolean z10) {
            str.getClass();
            this.f13433a = str;
            this.f13434b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m12344a() {
            return this.f13434b;
        }

        /* JADX INFO: renamed from: b */
        public final String m12345b() {
            return this.f13433a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return C15526s.m79938b(this.f13433a, eVar.f13433a) && this.f13434b == eVar.f13434b;
        }

        public int hashCode() {
            return (this.f13433a.hashCode() * 31) + Boolean.hashCode(this.f13434b);
        }

        public String toString() {
            return "Name(value=" + this.f13433a + ", fresh=" + this.f13434b + ")";
        }
    }

    public C2791m(InterfaceC16556a interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f13417a = interfaceC16556a;
        this.f13418b = new Object();
        this.f13419c = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v5, types: [T, com.artillery.wechat.helper.m$c] */
    /* JADX INFO: renamed from: a */
    public final void m12326a(String str, Set set, InterfaceC16556a interfaceC16556a) throws InterruptedException {
        Object obj;
        long j10;
        long jLongValue;
        str.getClass();
        set.getClass();
        interfaceC16556a.getClass();
        C15510j0 c15510j0 = new C15510j0();
        C15510j0 c15510j1 = new C15510j0();
        synchronized (this.f13418b) {
            try {
                if (this.f13421e) {
                    return;
                }
                Map map = this.f13419c;
                Object obj2 = map.get(str);
                T t10 = obj2;
                if (obj2 == null) {
                    b bVar = new b();
                    map.put(str, bVar);
                    t10 = bVar;
                }
                c15510j0.f83335a = t10;
                if (((b) t10).m12338e() <= ((Number) this.f13417a.invoke()).longValue()) {
                    if (((b) c15510j0.f83335a).m12334b() > ((Number) this.f13417a.invoke()).longValue()) {
                        if (set == null || !set.isEmpty()) {
                            Iterator it = set.iterator();
                            do {
                                if (it.hasNext()) {
                                }
                            } while (((b) c15510j0.f83335a).m12329a().contains((String) it.next()));
                        }
                    }
                    long j11 = this.f13420d;
                    boolean z10 = ((b) c15510j0.f83335a).m12336c() == null;
                    c cVarM12336c = ((b) c15510j0.f83335a).m12336c();
                    ?? r10 = cVarM12336c;
                    if (cVarM12336c == null) {
                        c cVar = new c(((Number) this.f13417a.invoke()).longValue() + 10000);
                        ((b) c15510j0.f83335a).m12331a(cVar);
                        r10 = cVar;
                    }
                    c15510j1.f83335a = r10;
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    if (!z10) {
                        r10.m12341b().await(C18912h.m91893e(((c) c15510j1.f83335a).m12340a() - ((Number) this.f13417a.invoke()).longValue(), 0L), TimeUnit.MILLISECONDS);
                        return;
                    }
                    try {
                        try {
                            C2795o c2795o = (C2795o) interfaceC16556a.invoke();
                            try {
                                synchronized (this.f13418b) {
                                    try {
                                        if (!this.f13421e && this.f13420d == j11) {
                                            if (c2795o != null) {
                                                C20808w.m97745F(((b) c15510j0.f83335a).m12337d().entrySet(), new InterfaceC16567l() { // from class: i8.z
                                                    @Override // no.InterfaceC16567l
                                                    public final Object invoke(Object obj3) {
                                                        return Boolean.valueOf(C2791m.m12322a(this.f79772a, (Map.Entry) obj3));
                                                    }
                                                });
                                                for (Map.Entry entry : c2795o.m12351a().entrySet()) {
                                                    try {
                                                        ((b) c15510j0.f83335a).m12337d().put((String) entry.getKey(), new d((String) entry.getValue(), ((Number) this.f13417a.invoke()).longValue()));
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        throw th;
                                                    }
                                                }
                                                j10 = 5000;
                                                ((b) c15510j0.f83335a).m12333a(c2795o.m12351a().keySet());
                                                ((b) c15510j0.f83335a).m12332a(c2795o.m12352b());
                                                ((b) c15510j0.f83335a).m12330a(((Number) this.f13417a.invoke()).longValue() + 60000);
                                            } else {
                                                j10 = 5000;
                                            }
                                            b bVar2 = (b) c15510j0.f83335a;
                                            if (c2795o == null) {
                                                jLongValue = ((Number) this.f13417a.invoke()).longValue() + j10;
                                            } else {
                                                if (set == null || !set.isEmpty()) {
                                                    Iterator it2 = set.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            if (!c2795o.m12351a().containsKey((String) it2.next())) {
                                                                jLongValue = ((Number) this.f13417a.invoke()).longValue() + j10;
                                                            }
                                                        }
                                                    }
                                                }
                                                jLongValue = 0;
                                            }
                                            bVar2.m12335b(jLongValue);
                                        }
                                        C20221e0 c20221e1 = C20221e0.f100007a;
                                        obj = this.f13418b;
                                        synchronized (obj) {
                                            if (((b) c15510j0.f83335a).m12336c() == c15510j1.f83335a) {
                                                ((b) c15510j0.f83335a).m12331a((c) null);
                                            }
                                            ((c) c15510j1.f83335a).m12341b().countDown();
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                            } catch (Exception e10) {
                                e = e10;
                                synchronized (this.f13418b) {
                                    try {
                                        if (!this.f13421e && this.f13420d == j11) {
                                            ((b) c15510j0.f83335a).m12335b(((Number) this.f13417a.invoke()).longValue() + 5000);
                                        }
                                        C20221e0 c20221e2 = C20221e0.f100007a;
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                                if (e instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                obj = this.f13418b;
                                synchronized (obj) {
                                    if (((b) c15510j0.f83335a).m12336c() == c15510j1.f83335a) {
                                        ((b) c15510j0.f83335a).m12331a((c) null);
                                    }
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                        }
                    } catch (Throwable th5) {
                        synchronized (this.f13418b) {
                            try {
                                if (((b) c15510j0.f83335a).m12336c() == c15510j1.f83335a) {
                                    ((b) c15510j0.f83335a).m12331a((c) null);
                                }
                                C20221e0 c20221e3 = C20221e0.f100007a;
                                ((c) c15510j1.f83335a).m12341b().countDown();
                                throw th5;
                            } catch (Throwable th6) {
                                throw th6;
                            }
                        }
                    }
                }
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12327b() {
        synchronized (this.f13418b) {
            m12325a();
            this.f13421e = true;
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.m$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public long f13423a;

        /* JADX INFO: renamed from: b */
        public long f13424b;

        /* JADX INFO: renamed from: c */
        public String f13425c = "";

        /* JADX INFO: renamed from: d */
        public Set f13426d = C20799o0.m97709d();

        /* JADX INFO: renamed from: e */
        public final Map f13427e = new LinkedHashMap();

        /* JADX INFO: renamed from: f */
        public c f13428f;

        /* JADX INFO: renamed from: a */
        public final void m12332a(String str) {
            str.getClass();
            this.f13425c = str;
        }

        /* JADX INFO: renamed from: b */
        public final long m12334b() {
            return this.f13423a;
        }

        /* JADX INFO: renamed from: c */
        public final c m12336c() {
            return this.f13428f;
        }

        /* JADX INFO: renamed from: d */
        public final Map m12337d() {
            return this.f13427e;
        }

        /* JADX INFO: renamed from: e */
        public final long m12338e() {
            return this.f13424b;
        }

        /* JADX INFO: renamed from: f */
        public final String m12339f() {
            return this.f13425c;
        }

        /* JADX INFO: renamed from: b */
        public final void m12335b(long j10) {
            this.f13424b = j10;
        }

        /* JADX INFO: renamed from: a */
        public final void m12330a(long j10) {
            this.f13423a = j10;
        }

        /* JADX INFO: renamed from: a */
        public final Set m12329a() {
            return this.f13426d;
        }

        /* JADX INFO: renamed from: a */
        public final void m12333a(Set set) {
            set.getClass();
            this.f13426d = set;
        }

        /* JADX INFO: renamed from: a */
        public final void m12331a(c cVar) {
            this.f13428f = cVar;
        }
    }

    public /* synthetic */ C2791m(InterfaceC16556a interfaceC16556a, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? a.f13422a : interfaceC16556a);
    }

    /* JADX INFO: renamed from: a */
    public final String m12324a(String str) {
        String strM12339f;
        str.getClass();
        synchronized (this.f13418b) {
            try {
                if (!this.f13421e) {
                    b bVar = (b) this.f13419c.get(str);
                    strM12339f = null;
                    if (bVar != null) {
                        if (bVar.m12334b() <= ((Number) this.f13417a.invoke()).longValue()) {
                            bVar = null;
                        }
                        if (bVar != null) {
                            strM12339f = bVar.m12339f();
                        }
                    }
                    if (strM12339f == null) {
                    }
                }
                strM12339f = "";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM12339f;
    }

    /* JADX INFO: renamed from: a */
    public final e m12323a(String str, String str2) {
        e eVar;
        b bVar;
        d dVar;
        str.getClass();
        str2.getClass();
        synchronized (this.f13418b) {
            try {
                eVar = null;
                if (!this.f13421e && (bVar = (b) this.f13419c.get(str)) != null && (dVar = (d) bVar.m12337d().get(str2)) != null) {
                    if (((Number) this.f13417a.invoke()).longValue() - dVar.m12342a() >= 86400000) {
                        dVar = null;
                    }
                    if (dVar != null) {
                        eVar = new e(dVar.m12343b(), bVar.m12334b() > ((Number) this.f13417a.invoke()).longValue() && bVar.m12329a().contains(str2));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m12322a(C2791m c2791m, Map.Entry entry) {
        entry.getClass();
        return ((Number) c2791m.f13417a.invoke()).longValue() - ((d) entry.getValue()).m12342a() >= 86400000;
    }

    /* JADX INFO: renamed from: a */
    public final void m12325a() {
        CountDownLatch countDownLatchM12341b;
        synchronized (this.f13418b) {
            try {
                this.f13420d++;
                Iterator it = this.f13419c.values().iterator();
                while (it.hasNext()) {
                    c cVarM12336c = ((b) it.next()).m12336c();
                    if (cVarM12336c != null && (countDownLatchM12341b = cVarM12336c.m12341b()) != null) {
                        countDownLatchM12341b.countDown();
                    }
                }
                this.f13419c.clear();
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
