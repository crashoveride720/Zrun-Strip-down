package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import no.InterfaceC16571p;
import p020ap.EnumC1304a;
import p035bp.C2025c0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2057v;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20797n0;
import p765yn.C20799o0;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: androidx.room.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1216q {

    /* JADX INFO: renamed from: a */
    public final String f5643a;

    /* JADX INFO: renamed from: b */
    public final C1214p f5644b;

    /* JADX INFO: renamed from: c */
    public final Context f5645c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20877n0 f5646d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f5647e;

    /* JADX INFO: renamed from: f */
    public int f5648f;

    /* JADX INFO: renamed from: g */
    public InterfaceC1204k f5649g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC2057v<Set<String>> f5650h;

    /* JADX INFO: renamed from: i */
    public final c f5651i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC1202j f5652j;

    /* JADX INFO: renamed from: k */
    public final ServiceConnection f5653k;

    /* JADX INFO: renamed from: androidx.room.q$a */
    public static final class a implements InterfaceC2026d<Set<? extends String>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f5654a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String[] f5655b;

        /* JADX INFO: renamed from: androidx.room.q$a$a, reason: collision with other inner class name */
        public static final class C21429a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2028e f5656a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String[] f5657b;

            /* JADX INFO: renamed from: androidx.room.q$a$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2", m71961f = "MultiInstanceInvalidationClient.android.kt", m71962l = {235}, m71963m = "emit")
            public static final class C21430a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public /* synthetic */ Object f5658h;

                /* JADX INFO: renamed from: i */
                public int f5659i;

                public C21430a(InterfaceC2014e interfaceC2014e) {
                    super(interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f5658h = obj;
                    this.f5659i |= Integer.MIN_VALUE;
                    return C21429a.this.emit(null, this);
                }
            }

            public C21429a(InterfaceC2028e interfaceC2028e, String[] strArr) {
                this.f5656a = interfaceC2028e;
                this.f5657b = strArr;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                C21430a c21430a;
                if (interfaceC2014e instanceof C21430a) {
                    c21430a = (C21430a) interfaceC2014e;
                    int i10 = c21430a.f5659i;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c21430a.f5659i = i10 - Integer.MIN_VALUE;
                    } else {
                        c21430a = new C21430a(interfaceC2014e);
                    }
                } else {
                    c21430a = new C21430a(interfaceC2014e);
                }
                Object obj2 = c21430a.f5658h;
                Object objM10689f = C2524c.m10689f();
                int i11 = c21430a.f5659i;
                if (i11 == 0) {
                    C20234p.m95621b(obj2);
                    InterfaceC2028e interfaceC2028e = this.f5656a;
                    Set set = (Set) obj;
                    Set setM97706b = C20797n0.m97706b();
                    for (String str : this.f5657b) {
                        Iterator<T> it = set.iterator();
                        while (it.hasNext()) {
                            if (C19606c0.m93815H(str, (String) it.next(), true)) {
                                setM97706b.add(str);
                            }
                        }
                    }
                    Set setM97705a = C20797n0.m97705a(setM97706b);
                    if (setM97705a.isEmpty()) {
                        setM97705a = null;
                    }
                    if (setM97705a != null) {
                        c21430a.f5659i = 1;
                        if (interfaceC2028e.emit(setM97705a, c21430a) == objM10689f) {
                            return objM10689f;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj2);
                }
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2026d interfaceC2026d, String[] strArr) {
            this.f5654a = interfaceC2026d;
            this.f5655b = strArr;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e<? super Set<? extends String>> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
            Object objMo1397a = this.f5654a.mo1397a(new C21429a(interfaceC2028e, this.f5655b), interfaceC2014e);
            return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.q$b */
    public static final class b extends InterfaceC1202j.a {

        /* JADX INFO: renamed from: androidx.room.q$b$a */
        @InterfaceC13435f(m71960c = "androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1", m71961f = "MultiInstanceInvalidationClient.android.kt", m71962l = {87}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f5662h;

            /* JADX INFO: renamed from: i */
            public int f5663i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String[] f5664j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C1216q f5665k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String[] strArr, C1216q c1216q, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f5664j = strArr;
                this.f5665k = c1216q;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f5664j, this.f5665k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Set<String> set;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f5663i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    String[] strArr = this.f5664j;
                    Set<String> setM97711f = C20799o0.m97711f(Arrays.copyOf(strArr, strArr.length));
                    InterfaceC2057v interfaceC2057v = this.f5665k.f5650h;
                    this.f5662h = setM97711f;
                    this.f5663i = 1;
                    if (interfaceC2057v.emit(setM97711f, this) == objM10689f) {
                        return objM10689f;
                    }
                    set = setM97711f;
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    set = (Set) this.f5662h;
                    C20234p.m95621b(obj);
                }
                this.f5665k.m6586i().m6562p(set);
                return C20221e0.f100007a;
            }
        }

        public b() {
        }

        @Override // androidx.room.InterfaceC1202j
        /* JADX INFO: renamed from: o1 */
        public void mo6518o1(String[] strArr) {
            strArr.getClass();
            C20852i.m97865d(C1216q.this.f5646d, null, null, new a(strArr, C1216q.this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: androidx.room.q$c */
    public static final class c extends C1214p.b {
        public c(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.C1214p.b
        /* JADX INFO: renamed from: b */
        public boolean mo6573b() {
            return true;
        }

        @Override // androidx.room.C1214p.b
        /* JADX INFO: renamed from: c */
        public void mo6574c(Set<String> set) {
            set.getClass();
            if (C1216q.this.f5647e.get()) {
                return;
            }
            try {
                InterfaceC1204k interfaceC1204k = C1216q.this.f5649g;
                if (interfaceC1204k != null) {
                    interfaceC1204k.mo6405t3(C1216q.this.f5648f, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.q$d */
    public static final class d implements ServiceConnection {
        public d() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            componentName.getClass();
            iBinder.getClass();
            C1216q.this.f5649g = InterfaceC1204k.a.m6520P(iBinder);
            C1216q.this.m6587j();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            componentName.getClass();
            C1216q.this.f5649g = null;
        }
    }

    public C1216q(Context context, String str, C1214p c1214p) {
        context.getClass();
        str.getClass();
        c1214p.getClass();
        this.f5643a = str;
        this.f5644b = c1214p;
        this.f5645c = context.getApplicationContext();
        this.f5646d = c1214p.m6557k().getCoroutineScope();
        this.f5647e = new AtomicBoolean(true);
        this.f5650h = C2025c0.m8675a(0, 0, EnumC1304a.SUSPEND);
        this.f5651i = new c(c1214p.m6558l());
        this.f5652j = new b();
        this.f5653k = new d();
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC2026d<Set<String>> m6585h(String[] strArr) {
        strArr.getClass();
        return new a(this.f5650h, strArr);
    }

    /* JADX INFO: renamed from: i */
    public final C1214p m6586i() {
        return this.f5644b;
    }

    /* JADX INFO: renamed from: j */
    public final void m6587j() {
        try {
            InterfaceC1204k interfaceC1204k = this.f5649g;
            if (interfaceC1204k != null) {
                this.f5648f = interfaceC1204k.mo6404n4(this.f5652j, this.f5643a);
            }
        } catch (RemoteException e10) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m6588k(Intent intent) {
        intent.getClass();
        if (this.f5647e.compareAndSet(true, false)) {
            this.f5645c.bindService(intent, this.f5653k, 1);
            this.f5644b.m6554h(this.f5651i);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m6589l() {
        if (this.f5647e.compareAndSet(false, true)) {
            this.f5644b.m6566t(this.f5651i);
            try {
                InterfaceC1204k interfaceC1204k = this.f5649g;
                if (interfaceC1204k != null) {
                    interfaceC1204k.mo6403S5(this.f5652j, this.f5648f);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e10);
            }
            this.f5645c.unbindService(this.f5653k);
        }
    }
}
