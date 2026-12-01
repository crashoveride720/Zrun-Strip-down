package p016an;

import android.view.View;
import androidx.fragment.app.C1004v0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.AbstractC1154b0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1811m5;
import bo.InterfaceC2014e;
import co.C2524c;
import com.kongzue.dialogx.dialogs.PopTip;
import com.zijun.zrun.R;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import nl.C16526y;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p034bl.AbstractC1636e;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p419jj.InterfaceC14925f;
import p448l2.AbstractC15623a;
import p461lj.InterfaceC15746e;
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: an.h1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0377h1 extends AbstractC1636e<AbstractC1811m5> {

    /* JADX INFO: renamed from: j */
    public static final a f1328j = new a(null);

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f1329i;

    /* JADX INFO: renamed from: an.h1$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeFragment$observe$1", m71961f = "HomeFragment.kt", m71962l = {33}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1330h;

        /* JADX INFO: renamed from: an.h1$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeFragment$observe$1$1", m71961f = "HomeFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f1332h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f1333i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C0377h1 f1334j;

            /* JADX INFO: renamed from: an.h1$b$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeFragment$observe$1$1$1", m71961f = "HomeFragment.kt", m71962l = {36}, m71963m = "invokeSuspend")
            public static final class C21390a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f1335h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C0377h1 f1336i;

                /* JADX INFO: renamed from: an.h1$b$a$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeFragment$observe$1$1$1$1", m71961f = "HomeFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
                public static final class C21391a extends AbstractC13442m implements InterfaceC16571p<C0389k1.v, InterfaceC2014e<? super C20221e0>, Object> {

                    /* JADX INFO: renamed from: h */
                    public int f1337h;

                    /* JADX INFO: renamed from: i */
                    public /* synthetic */ Object f1338i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ C0377h1 f1339j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21391a(C0377h1 c0377h1, InterfaceC2014e<? super C21391a> interfaceC2014e) {
                        super(2, interfaceC2014e);
                        this.f1339j = c0377h1;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                        C21391a c21391a = new C21391a(this.f1339j, interfaceC2014e);
                        c21391a.f1338i = obj;
                        return c21391a;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        C0389k1.v vVar = (C0389k1.v) this.f1338i;
                        C2524c.m10689f();
                        if (this.f1337h != 0) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        Object objM97534Z = C20771a0.m97534Z(vVar.m1519a());
                        C0434v2 c0434v2 = objM97534Z instanceof C0434v2 ? (C0434v2) objM97534Z : null;
                        C15836a.f84054a.m80962q(this.f1339j.m8332m()).mo80953a("homeUiState收到: cards=" + vVar.m1519a().size() + ", step=" + (c0434v2 != null ? C13431b.m71958e(c0434v2.m1623f()) : null), new Object[0]);
                        ((AbstractC1811m5) this.f1339j.m8331l()).f8399A.setVisibility(vVar.m1520b() ? 0 : 8);
                        RecyclerView recyclerView = ((AbstractC1811m5) this.f1339j.m8331l()).f8404F;
                        recyclerView.getClass();
                        C1571b.m8229n(recyclerView, vVar.m1519a(), false, null, 6, null);
                        return C20221e0.f100007a;
                    }

                    @Override // no.InterfaceC16571p
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(C0389k1.v vVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return ((C21391a) create(vVar, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21390a(C0377h1 c0377h1, InterfaceC2014e<? super C21390a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f1336i = c0377h1;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21390a(this.f1336i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21390a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f1335h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C0389k1.v> interfaceC2041k0M1432e0 = this.f1336i.m1412v().m1432e0();
                        C21391a c21391a = new C21391a(this.f1336i, null);
                        this.f1335h = 1;
                        if (C2030f.m8702h(interfaceC2041k0M1432e0, c21391a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: an.h1$b$a$b, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeFragment$observe$1$1$2", m71961f = "HomeFragment.kt", m71962l = {49}, m71963m = "invokeSuspend")
            public static final class C21392b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f1340h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C0377h1 f1341i;

                /* JADX INFO: renamed from: an.h1$b$a$b$a, reason: collision with other inner class name */
                public static final class C21393a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C0377h1 f1342a;

                    public C21393a(C0377h1 c0377h1) {
                        this.f1342a = c0377h1;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C16526y c16526y, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        C15836a.a aVar = C15836a.f84054a;
                        aVar.m80962q(this.f1342a.m8332m()).mo80953a("步数Room直接监听: step=" + (c16526y != null ? C13431b.m71958e(c16526y.m83115g()) : null) + ", dist=" + (c16526y != null ? C13431b.m71958e(c16526y.m83110b()) : null) + ", cal=" + (c16526y != null ? C13431b.m71958e(c16526y.m83109a()) : null), new Object[0]);
                        RecyclerView recyclerView = ((AbstractC1811m5) this.f1342a.m8331l()).f8404F;
                        recyclerView.getClass();
                        List<Object> listM8222g = C1571b.m8222g(recyclerView);
                        List listM97517F0 = listM8222g != null ? C20771a0.m97517F0(listM8222g) : null;
                        List list = listM97517F0;
                        if (list == null || list.isEmpty()) {
                            return C20221e0.f100007a;
                        }
                        Object obj = listM97517F0.get(0);
                        C0434v2 c0434v2 = obj instanceof C0434v2 ? (C0434v2) obj : null;
                        if (c0434v2 == null) {
                            return C20221e0.f100007a;
                        }
                        C0434v2 c0434v2M1618b = C0434v2.m1618b(c0434v2, c16526y != null ? c16526y.m83115g() : 0, c16526y != null ? c16526y.m83110b() : 0, c16526y != null ? c16526y.m83109a() : 0, 0, 0, 0, 56, null);
                        if (!C15526s.m79938b(c0434v2, c0434v2M1618b)) {
                            aVar.m80962q(this.f1342a.m8332m()).mo80953a("步数备用通道触发刷新: " + c0434v2.m1623f() + " -> " + c0434v2M1618b.m1623f(), new Object[0]);
                            listM97517F0.set(0, c0434v2M1618b);
                            RecyclerView recyclerView2 = ((AbstractC1811m5) this.f1342a.m8331l()).f8404F;
                            recyclerView2.getClass();
                            C1571b.m8229n(recyclerView2, listM97517F0, false, null, 6, null);
                        }
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21392b(C0377h1 c0377h1, InterfaceC2014e<? super C21392b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f1341i = c0377h1;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21392b(this.f1341i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21392b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f1340h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2026d interfaceC2026dM8707m = C2030f.m8707m(this.f1341i.m1412v().m1434g0());
                        C21393a c21393a = new C21393a(this.f1341i);
                        this.f1340h = 1;
                        if (interfaceC2026dM8707m.mo1397a(c21393a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: an.h1$b$a$c */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.HomeFragment$observe$1$1$3", m71961f = "HomeFragment.kt", m71962l = {67}, m71963m = "invokeSuspend")
            public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f1343h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C0377h1 f1344i;

                /* JADX INFO: renamed from: an.h1$b$a$c$a, reason: collision with other inner class name */
                public static final class C21394a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C0377h1 f1345a;

                    public C21394a(C0377h1 c0377h1) {
                        this.f1345a = c0377h1;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C0389k1.u uVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (uVar instanceof C0389k1.u.a) {
                            PopTip.show(this.f1345a.getString(((C0389k1.u.a) uVar).m1517a())).iconError();
                        } else {
                            if (!(uVar instanceof C0389k1.u.b)) {
                                C16666h.m83504a();
                                return null;
                            }
                            PopTip.show(((C0389k1.u.b) uVar).m1518a()).iconError();
                        }
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(C0377h1 c0377h1, InterfaceC2014e<? super c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f1344i = c0377h1;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new c(this.f1344i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f1343h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<C0389k1.u> uiEvents = this.f1344i.m1412v().getUiEvents();
                        C21394a c21394a = new C21394a(this.f1344i);
                        this.f1343h = 1;
                        if (uiEvents.mo1397a(c21394a, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        if (i10 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    C19620j0.m93943a();
                    return null;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0377h1 c0377h1, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f1334j = c0377h1;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f1334j, interfaceC2014e);
                aVar.f1333i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f1333i;
                C2524c.m10689f();
                if (this.f1332h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21390a(this.f1334j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21392b(this.f1334j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new c(this.f1334j, null), 3, null);
                return C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0377h1.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1330h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                LifecycleOwner viewLifecycleOwner = C0377h1.this.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(C0377h1.this, null);
                this.f1330h = 1;
                if (C1030g0.m5278b(viewLifecycleOwner, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: an.h1$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<Fragment> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f1346f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.f1346f = fragment;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f1346f;
        }
    }

    /* JADX INFO: renamed from: an.h1$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<InterfaceC1018b1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f1347f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC16556a interfaceC16556a) {
            super(0);
            this.f1347f = interfaceC16556a;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1018b1 invoke() {
            return (InterfaceC1018b1) this.f1347f.invoke();
        }
    }

    /* JADX INFO: renamed from: an.h1$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC20227i f1348f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f1348f = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return C1004v0.m5167c(this.f1348f).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: an.h1$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f1349f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f1350g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC16556a interfaceC16556a, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f1349f = interfaceC16556a;
            this.f1350g = interfaceC20227i;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f1349f;
            if (interfaceC16556a != null && (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) != null) {
                return abstractC15623a;
            }
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f1350g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return interfaceC1031h != null ? interfaceC1031h.getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
        }
    }

    /* JADX INFO: renamed from: an.h1$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f1351f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f1352g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f1351f = fragment;
            this.f1352g = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            C1068z0.c defaultViewModelProviderFactory;
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f1352g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return (interfaceC1031h == null || (defaultViewModelProviderFactory = interfaceC1031h.getDefaultViewModelProviderFactory()) == null) ? this.f1351f.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public C0377h1() {
        InterfaceC20227i interfaceC20227iM95604b = C20228j.m95604b(EnumC20229k.NONE, new d(new c(this)));
        this.f1329i = C1004v0.m5166b(this, C15512k0.m79893b(C0389k1.class), new e(interfaceC20227iM95604b), new f(null, interfaceC20227iM95604b), new g(this, interfaceC20227iM95604b));
    }

    /* JADX INFO: renamed from: s */
    public static void m1409s(C0377h1 c0377h1, View view) {
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", c0377h1.getResources().getInteger(R.integer.home_device_type)), null, null, 3, null);
    }

    /* JADX INFO: renamed from: t */
    public static void m1410t(C0377h1 c0377h1, InterfaceC14925f interfaceC14925f) {
        interfaceC14925f.getClass();
        c0377h1.m1412v().m1436i0();
        interfaceC14925f.mo63866c(1000);
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_home;
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            return;
        }
        m1412v().m1449v0();
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m1412v().m1448u0();
        m1412v().m1447t0();
        if (isHidden()) {
            return;
        }
        m1412v().m1449v0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        ((AbstractC1811m5) m8331l()).f8399A.setOnClickListener(new View.OnClickListener() { // from class: an.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0377h1.m1409s(this.f1196a, view);
            }
        });
        ((AbstractC1811m5) m8331l()).f8406H.m63882y(new InterfaceC15746e() { // from class: an.g1
            @Override // p461lj.InterfaceC15746e
            /* JADX INFO: renamed from: a */
            public final void mo1340a(InterfaceC14925f interfaceC14925f) {
                C0377h1.m1410t(this.f1200a, interfaceC14925f);
            }
        });
        RecyclerView.AbstractC1131m itemAnimator = ((AbstractC1811m5) m8331l()).f8404F.getItemAnimator();
        AbstractC1154b0 abstractC1154b0 = itemAnimator instanceof AbstractC1154b0 ? (AbstractC1154b0) itemAnimator : null;
        if (abstractC1154b0 != null) {
            abstractC1154b0.m6164R(false);
        }
        RecyclerView recyclerView = ((AbstractC1811m5) m8331l()).f8404F;
        recyclerView.getClass();
        C0365e1.m1302G(recyclerView);
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new b(null), 3, null);
    }

    /* JADX INFO: renamed from: v */
    public final C0389k1 m1412v() {
        return (C0389k1) this.f1329i.getValue();
    }

    /* JADX INFO: renamed from: an.h1$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
