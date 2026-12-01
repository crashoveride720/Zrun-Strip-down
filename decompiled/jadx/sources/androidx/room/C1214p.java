package androidx.room;

import android.content.Context;
import android.content.Intent;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15521p;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.C2030f;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p346g5.C13868r;
import p386i5.C14480b;
import p451l5.InterfaceC15633b;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: androidx.room.p */
/* JADX INFO: loaded from: classes.dex */
public class C1214p {

    /* JADX INFO: renamed from: o */
    public static final a f5623o = new a(null);

    /* JADX INFO: renamed from: a */
    public final AbstractC1189c0 f5624a;

    /* JADX INFO: renamed from: b */
    public final Map<String, String> f5625b;

    /* JADX INFO: renamed from: c */
    public final Map<String, Set<String>> f5626c;

    /* JADX INFO: renamed from: d */
    public final String[] f5627d;

    /* JADX INFO: renamed from: e */
    public final C1235z0 f5628e;

    /* JADX INFO: renamed from: f */
    public final Map<b, C1222t> f5629f;

    /* JADX INFO: renamed from: g */
    public final ReentrantLock f5630g;

    /* JADX INFO: renamed from: h */
    public C14480b f5631h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC16556a<C20221e0> f5632i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC16556a<C20221e0> f5633j;

    /* JADX INFO: renamed from: k */
    public final C1206l f5634k;

    /* JADX INFO: renamed from: l */
    public Intent f5635l;

    /* JADX INFO: renamed from: m */
    public C1216q f5636m;

    /* JADX INFO: renamed from: n */
    public final Object f5637n;

    /* JADX INFO: renamed from: androidx.room.p$b */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public final String[] f5638a;

        public b(String[] strArr) {
            strArr.getClass();
            this.f5638a = strArr;
        }

        /* JADX INFO: renamed from: a */
        public final String[] m6572a() {
            return this.f5638a;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo6573b() {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo6574c(Set<String> set);
    }

    /* JADX INFO: renamed from: androidx.room.p$c */
    public static final /* synthetic */ class c extends C15521p implements InterfaceC16567l<Set<? extends Integer>, C20221e0> {
        public c(Object obj) {
            super(1, obj, C1214p.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m6575i(Set<Integer> set) {
            set.getClass();
            ((C1214p) this.receiver).m6561o(set);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Set<? extends Integer> set) {
            m6575i(set);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.p$d */
    @InterfaceC13435f(m71960c = "androidx.room.InvalidationTracker$removeObserver$1", m71961f = "InvalidationTracker.android.kt", m71962l = {310}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f5639h;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C1214p.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f5639h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C1235z0 c1235z0 = C1214p.this.f5628e;
                this.f5639h = 1;
                if (c1235z0.m6648v(this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.p$e */
    public static final /* synthetic */ class e extends C15521p implements InterfaceC16556a<C20221e0> {
        public e(Object obj) {
            super(0, obj, C1214p.class, "onAutoCloseCallback", "onAutoCloseCallback()V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m6576i() {
            ((C1214p) this.receiver).m6563q();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m6576i();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.p$f */
    @InterfaceC13435f(m71960c = "androidx.room.InvalidationTracker$syncBlocking$1", m71961f = "InvalidationTracker.android.kt", m71962l = {152}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f5641h;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C1214p.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f5641h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C1214p c1214p = C1214p.this;
                this.f5641h = 1;
                if (c1214p.m6570x(this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    public C1214p(AbstractC1189c0 abstractC1189c0, Map<String, String> map, Map<String, Set<String>> map2, String... strArr) {
        abstractC1189c0.getClass();
        map.getClass();
        map2.getClass();
        strArr.getClass();
        this.f5624a = abstractC1189c0;
        this.f5625b = map;
        this.f5626c = map2;
        this.f5627d = strArr;
        C1235z0 c1235z0 = new C1235z0(abstractC1189c0, map, map2, strArr, abstractC1189c0.getUseTempTrackingTable$room_runtime(), new c(this));
        this.f5628e = c1235z0;
        this.f5629f = new LinkedHashMap();
        this.f5630g = new ReentrantLock();
        this.f5632i = new InterfaceC16556a() { // from class: androidx.room.m
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C1214p.m6549c(this.f5601a);
            }
        };
        this.f5633j = new InterfaceC16556a() { // from class: androidx.room.n
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C1214p.m6547a(this.f5610a);
            }
        };
        this.f5634k = new C1206l(abstractC1189c0);
        this.f5637n = new Object();
        c1235z0.m6645s(new InterfaceC16556a() { // from class: androidx.room.o
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return Boolean.valueOf(C1214p.m6548b(this.f5621a));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m6547a(C1214p c1214p) {
        C14480b c14480b = c1214p.f5631h;
        if (c14480b != null) {
            c14480b.m75772f();
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6548b(C1214p c1214p) {
        return !c1214p.f5624a.inCompatibilityMode() || c1214p.f5624a.isOpenInternal$room_runtime();
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m6549c(C1214p c1214p) {
        C14480b c14480b = c1214p.f5631h;
        if (c14480b != null) {
            c14480b.m75775i();
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m6553g(b bVar) {
        C20232n<String[], int[]> c20232nM6649w = this.f5628e.m6649w(bVar.m6572a());
        String[] strArrM95606a = c20232nM6649w.m95606a();
        int[] iArrM95607b = c20232nM6649w.m95607b();
        C1222t c1222t = new C1222t(bVar, iArrM95607b, strArrM95606a);
        ReentrantLock reentrantLock = this.f5630g;
        reentrantLock.lock();
        try {
            boolean zContainsKey = this.f5629f.containsKey(bVar);
            Map<b, C1222t> map = this.f5629f;
            C1222t c1222tPut = zContainsKey ? (C1222t) C20795m0.m97643i(map, bVar) : map.put(bVar, c1222t);
            reentrantLock.unlock();
            return c1222tPut == null && this.f5628e.m6640n(iArrM95607b);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m6554h(b bVar) {
        bVar.getClass();
        if (bVar.mo6573b()) {
            m6553g(bVar);
        } else {
            C18248r0.m88772a("isRemote was false of observer argument");
        }
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC2026d<Set<String>> m6555i(String[] strArr, boolean z10) {
        strArr.getClass();
        C20232n<String[], int[]> c20232nM6649w = this.f5628e.m6649w(strArr);
        String[] strArrM95606a = c20232nM6649w.m95606a();
        InterfaceC2026d<Set<String>> interfaceC2026dM6638l = this.f5628e.m6638l(strArrM95606a, c20232nM6649w.m95607b(), z10);
        C1216q c1216q = this.f5636m;
        InterfaceC2026d<Set<String>> interfaceC2026dM6585h = c1216q != null ? c1216q.m6585h(strArrM95606a) : null;
        return interfaceC2026dM6585h != null ? C2030f.m8689C(interfaceC2026dM6638l, interfaceC2026dM6585h) : interfaceC2026dM6638l;
    }

    /* JADX INFO: renamed from: j */
    public final List<b> m6556j() {
        ReentrantLock reentrantLock = this.f5630g;
        reentrantLock.lock();
        try {
            return C20771a0.m97515D0(this.f5629f.keySet());
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: k */
    public final AbstractC1189c0 m6557k() {
        return this.f5624a;
    }

    /* JADX INFO: renamed from: l */
    public final String[] m6558l() {
        return this.f5627d;
    }

    /* JADX INFO: renamed from: m */
    public final void m6559m(Context context, String str, Intent intent) {
        context.getClass();
        str.getClass();
        intent.getClass();
        this.f5635l = intent;
        this.f5636m = new C1216q(context, str, this);
    }

    /* JADX INFO: renamed from: n */
    public final void m6560n(InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        this.f5628e.m6637k(interfaceC15633b);
        synchronized (this.f5637n) {
            try {
                C1216q c1216q = this.f5636m;
                if (c1216q != null) {
                    Intent intent = this.f5635l;
                    if (intent == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    c1216q.m6588k(intent);
                    C20221e0 c20221e0 = C20221e0.f100007a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m6561o(Set<Integer> set) {
        ReentrantLock reentrantLock = this.f5630g;
        reentrantLock.lock();
        try {
            List listM97515D0 = C20771a0.m97515D0(this.f5629f.values());
            reentrantLock.unlock();
            Iterator it = listM97515D0.iterator();
            while (it.hasNext()) {
                ((C1222t) it.next()).m6609c(set);
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m6562p(Set<String> set) {
        set.getClass();
        ReentrantLock reentrantLock = this.f5630g;
        reentrantLock.lock();
        try {
            List<C1222t> listM97515D0 = C20771a0.m97515D0(this.f5629f.values());
            reentrantLock.unlock();
            for (C1222t c1222t : listM97515D0) {
                if (!c1222t.m6607a().mo6573b()) {
                    c1222t.m6610d(set);
                }
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m6563q() {
        synchronized (this.f5637n) {
            try {
                C1216q c1216q = this.f5636m;
                if (c1216q != null) {
                    List<b> listM6556j = m6556j();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listM6556j) {
                        if (!((b) obj).mo6573b()) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        c1216q.m6589l();
                    }
                }
                this.f5628e.m6643q();
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m6564r() {
        this.f5628e.m6642p(this.f5632i, this.f5633j);
    }

    /* JADX INFO: renamed from: s */
    public void m6565s() {
        this.f5628e.m6642p(this.f5632i, this.f5633j);
    }

    /* JADX INFO: renamed from: t */
    public void m6566t(b bVar) {
        bVar.getClass();
        if (m6567u(bVar)) {
            C13868r.m73603a(new d(null));
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m6567u(b bVar) {
        ReentrantLock reentrantLock = this.f5630g;
        reentrantLock.lock();
        try {
            C1222t c1222tRemove = this.f5629f.remove(bVar);
            reentrantLock.unlock();
            return c1222tRemove != null && this.f5628e.m6641o(c1222tRemove.m6608b());
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m6568v(C14480b c14480b) {
        c14480b.getClass();
        this.f5631h = c14480b;
        c14480b.m75779m(new e(this));
    }

    /* JADX INFO: renamed from: w */
    public final void m6569w() {
        C1216q c1216q = this.f5636m;
        if (c1216q != null) {
            c1216q.m6589l();
        }
    }

    /* JADX INFO: renamed from: x */
    public final Object m6570x(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        Object objM6648v = this.f5628e.m6648v(interfaceC2014e);
        return objM6648v == C2524c.m10689f() ? objM6648v : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: y */
    public final void m6571y() {
        C13868r.m73603a(new f(null));
    }

    /* JADX INFO: renamed from: androidx.room.p$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
