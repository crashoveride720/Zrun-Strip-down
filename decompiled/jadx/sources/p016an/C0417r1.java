package p016an;

import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.zijun.zrun.MyApp;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2033g0;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13433d;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17761q0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p710wl.C19732c;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21295i;

/* JADX INFO: renamed from: an.r1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0417r1 extends C1637f {

    /* JADX INFO: renamed from: z */
    public static final a f1526z = new a(null);

    /* JADX INFO: renamed from: s */
    public final InterfaceC2041k0<Integer> f1527s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<C20232n<Integer, Integer>> f1528t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<Boolean> f1529u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<Boolean> f1530v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2041k0<Integer> f1531w;

    /* JADX INFO: renamed from: x */
    public final C17761q0 f1532x;

    /* JADX INFO: renamed from: y */
    public Boolean f1533y;

    /* JADX INFO: renamed from: an.r1$b */
    public static final class b implements InterfaceC2026d<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC2026d f1534a;

        /* JADX INFO: renamed from: an.r1$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC2028e f1535a;

            /* JADX INFO: renamed from: an.r1$b$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.MainViewModel$special$$inlined$map$1$2", m71961f = "MainViewModel.kt", m71962l = {50}, m71963m = "emit")
            public static final class C21397a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public /* synthetic */ Object f1536h;

                /* JADX INFO: renamed from: i */
                public int f1537i;

                /* JADX INFO: renamed from: j */
                public Object f1538j;

                /* JADX INFO: renamed from: l */
                public Object f1540l;

                /* JADX INFO: renamed from: m */
                public Object f1541m;

                /* JADX INFO: renamed from: n */
                public Object f1542n;

                /* JADX INFO: renamed from: o */
                public int f1543o;

                public C21397a(InterfaceC2014e interfaceC2014e) {
                    super(interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f1536h = obj;
                    this.f1537i |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC2028e interfaceC2028e) {
                this.f1535a = interfaceC2028e;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                C21397a c21397a;
                if (interfaceC2014e instanceof C21397a) {
                    c21397a = (C21397a) interfaceC2014e;
                    int i10 = c21397a.f1537i;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c21397a.f1537i = i10 - Integer.MIN_VALUE;
                    } else {
                        c21397a = new C21397a(interfaceC2014e);
                    }
                } else {
                    c21397a = new C21397a(interfaceC2014e);
                }
                Object obj2 = c21397a.f1536h;
                Object objM10689f = C2524c.m10689f();
                int i11 = c21397a.f1537i;
                if (i11 == 0) {
                    C20234p.m95621b(obj2);
                    InterfaceC2028e interfaceC2028e = this.f1535a;
                    Boolean boolM71954a = C13431b.m71954a(((Number) obj).intValue() == C17762r.f90892k1.m86960c() && C21275b0.f103086a.m99171i("device_serial_num", -1) == 1367);
                    c21397a.f1538j = C13441l.m71974a(obj);
                    c21397a.f1540l = C13441l.m71974a(c21397a);
                    c21397a.f1541m = C13441l.m71974a(obj);
                    c21397a.f1542n = C13441l.m71974a(interfaceC2028e);
                    c21397a.f1543o = 0;
                    c21397a.f1537i = 1;
                    if (interfaceC2028e.emit(boolM71954a, c21397a) == objM10689f) {
                        return objM10689f;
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

        public b(InterfaceC2026d interfaceC2026d) {
            this.f1534a = interfaceC2026d;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e<? super Boolean> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
            Object objMo1397a = this.f1534a.mo1397a(new a(interfaceC2028e), interfaceC2014e);
            return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
        }
    }

    public C0417r1() {
        C17762r.a aVar = C17762r.f90892k1;
        InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = aVar.m86958a().m86799K1();
        InterfaceC20877n0 interfaceC20877n0M5375a = C1064x0.m5375a(this);
        InterfaceC2033g0.a aVar2 = InterfaceC2033g0.f9327a;
        InterfaceC2041k0<Integer> interfaceC2041k0M8692F = C2030f.m8692F(interfaceC2041k0M86799K1, interfaceC20877n0M5375a, InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), Integer.valueOf(aVar.m86963f()));
        this.f1527s = interfaceC2041k0M8692F;
        this.f1528t = C2030f.m8692F(aVar.m86958a().m86908n2(), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), null);
        this.f1529u = C2030f.m8692F(new b(interfaceC2041k0M8692F), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), Boolean.FALSE);
        this.f1530v = C2045m0.m8759a(Boolean.valueOf(C21295i.f103124a.m99216b()));
        this.f1531w = C2030f.m8692F(aVar.m86958a().m86783F1(), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar2, 5000L, 0L, 2, null), 10);
        C17761q0 c17761q0 = new C17761q0(C1064x0.m5375a(this));
        this.f1532x = c17761q0;
        c17761q0.m86661d();
    }

    /* JADX INFO: renamed from: R */
    public final void m1526R() {
        MyApp myAppM66896a = MyApp.f69527f.m66896a();
        boolean zIsGrantedPermissions = XXPermissions.isGrantedPermissions(myAppM66896a, Permission.POST_NOTIFICATIONS);
        Boolean bool = this.f1533y;
        this.f1533y = Boolean.valueOf(zIsGrantedPermissions);
        if (bool == null || C15526s.m79938b(bool, Boolean.valueOf(zIsGrantedPermissions))) {
            return;
        }
        C15836a.f84054a.m80962q(m8338O()).mo80956h("通知权限变更: " + bool + " -> " + zIsGrantedPermissions + ", 触发蓝牙重连", new Object[0]);
        C19732c.m94240b(C19732c.f98433a, myAppM66896a, "MainViewModel.notificationPermissionChanged", null, 4, null);
        C21275b0 c21275b0 = C21275b0.f103086a;
        boolean zM99160b = C21275b0.m99160b(c21275b0, "device_bind_state", false, 2, null);
        String strM99166o = C21275b0.m99166o(c21275b0, "device_mac", null, 2, null);
        if (!zM99160b || strM99166o == null || strM99166o.length() == 0) {
            return;
        }
        C17762r.f90892k1.m86958a().m86891j1(strM99166o);
    }

    /* JADX INFO: renamed from: S */
    public final void m1527S() {
        C17762r.f90892k1.m86958a().m86887i1();
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC2041k0<Integer> m1528T() {
        return this.f1527s;
    }

    /* JADX INFO: renamed from: U */
    public final InterfaceC2041k0<Boolean> m1529U() {
        return this.f1529u;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2041k0<Boolean> m1530V() {
        return this.f1530v;
    }

    /* JADX INFO: renamed from: W */
    public final InterfaceC2041k0<C20232n<Integer, Integer>> m1531W() {
        return this.f1528t;
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        this.f1532x.m86660c();
    }

    /* JADX INFO: renamed from: an.r1$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
