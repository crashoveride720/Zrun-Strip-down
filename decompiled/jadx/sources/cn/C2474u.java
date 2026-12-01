package cn;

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
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1731g8;
import bm.AbstractC1966y4;
import bo.InterfaceC2014e;
import cm.EnumC2246c0;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.kongzue.dialogx.dialogs.PopTip;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.main.badge.C12756a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p034bl.AbstractC1636e;
import p035bp.C2030f;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p583qj.C17709h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: cn.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C2474u extends AbstractC1636e<AbstractC1966y4> {

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f11622i;

    /* JADX INFO: renamed from: cn.u$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11623a;

        static {
            int[] iArr = new int[EnumC2246c0.values().length];
            try {
                iArr[EnumC2246c0.NOTIFICATION_PUSH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2246c0.SMART_TAKE_PHOTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2246c0.ELECTRONIC_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2246c0.INTERPRETATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC2246c0.AI_RECORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC2246c0.CHATGPT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC2246c0.DEEPSEEK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC2246c0.DOUBAO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC2246c0.AI_QA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC2246c0.SPOKEN_LANGUAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f11623a = iArr;
        }
    }

    /* JADX INFO: renamed from: cn.u$b */
    public static final class b extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f11624f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10) {
            super(2);
            this.f11624f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m10567b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f11624f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m10567b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: cn.u$c */
    public static final class c extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f11625f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i10) {
            super(2);
            this.f11625f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m10568b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f11625f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m10568b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: cn.u$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFunctionFragment$observe$1", m71961f = "BadgeFunctionFragment.kt", m71962l = {30}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11626h;

        /* JADX INFO: renamed from: cn.u$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFunctionFragment$observe$1$1", m71961f = "BadgeFunctionFragment.kt", m71962l = {31}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11628h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2474u f11629i;

            /* JADX INFO: renamed from: cn.u$d$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFunctionFragment$observe$1$1$1", m71961f = "BadgeFunctionFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21491a extends AbstractC13442m implements InterfaceC16571p<List<? extends C2482v>, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11630h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f11631i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C2474u f11632j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21491a(C2474u c2474u, InterfaceC2014e<? super C21491a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11632j = c2474u;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21491a c21491a = new C21491a(this.f11632j, interfaceC2014e);
                    c21491a.f11631i = obj;
                    return c21491a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    List list = (List) this.f11631i;
                    C2524c.m10689f();
                    if (this.f11630h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    RecyclerView recyclerView = ((AbstractC1966y4) this.f11632j.m8331l()).f9100B;
                    recyclerView.getClass();
                    C1571b.m8230o(recyclerView, list);
                    return C20221e0.f100007a;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(List<C2482v> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21491a) create(list, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2474u c2474u, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f11629i = c2474u;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11629i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11628h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<List<C2482v>> interfaceC2041k0M68994S = this.f11629i.m10565w().m68994S();
                    C21491a c21491a = new C21491a(this.f11629i, null);
                    this.f11628h = 1;
                    if (C2030f.m8702h(interfaceC2041k0M68994S, c21491a, this) == objM10689f) {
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

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2474u.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11626h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                LifecycleOwner viewLifecycleOwner = C2474u.this.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(C2474u.this, null);
                this.f11626h = 1;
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

    /* JADX INFO: renamed from: cn.u$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<Fragment> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f11633f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Fragment fragment) {
            super(0);
            this.f11633f = fragment;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f11633f;
        }
    }

    /* JADX INFO: renamed from: cn.u$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<InterfaceC1018b1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f11634f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC16556a interfaceC16556a) {
            super(0);
            this.f11634f = interfaceC16556a;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1018b1 invoke() {
            return (InterfaceC1018b1) this.f11634f.invoke();
        }
    }

    /* JADX INFO: renamed from: cn.u$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC20227i f11635f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11635f = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return C1004v0.m5167c(this.f11635f).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: cn.u$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f11636f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f11637g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC16556a interfaceC16556a, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11636f = interfaceC16556a;
            this.f11637g = interfaceC20227i;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f11636f;
            if (interfaceC16556a != null && (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) != null) {
                return abstractC15623a;
            }
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f11637g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return interfaceC1031h != null ? interfaceC1031h.getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
        }
    }

    /* JADX INFO: renamed from: cn.u$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f11638f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f11639g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Fragment fragment, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11638f = fragment;
            this.f11639g = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            C1068z0.c defaultViewModelProviderFactory;
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f11639g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return (interfaceC1031h == null || (defaultViewModelProviderFactory = interfaceC1031h.getDefaultViewModelProviderFactory()) == null) ? this.f11638f.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public C2474u() {
        InterfaceC20227i interfaceC20227iM95604b = C20228j.m95604b(EnumC20229k.NONE, new f(new e(this)));
        this.f11622i = C1004v0.m5166b(this, C15512k0.m79893b(C12756a.class), new g(interfaceC20227iM95604b), new h(null, interfaceC20227iM95604b), new i(this, interfaceC20227iM95604b));
    }

    /* JADX INFO: renamed from: s */
    public static C20221e0 m10561s(C2474u c2474u, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C2482v c2482v = (C2482v) aVar.m93082k();
        AbstractC1731g8 abstractC1731g8 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1731g8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1731g8)) {
                    objInvoke = null;
                }
                AbstractC1731g8 abstractC1731g9 = (AbstractC1731g8) objInvoke;
                aVar.m93086o(abstractC1731g9);
                abstractC1731g8 = abstractC1731g9;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1731g8 = (AbstractC1731g8) (interfaceC18964aM93084m instanceof AbstractC1731g8 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1731g8 != null) {
            abstractC1731g8.f7983A.setImageResource(c2482v.m10573b());
            abstractC1731g8.f7986D.setText(c2474u.getString(c2482v.m10574c()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: t */
    public static C20221e0 m10562t(C2474u c2474u, C19275e.a aVar, int i10) {
        aVar.getClass();
        if (C17762r.f90892k1.m86958a().m86784F2()) {
            c2474u.m10566x((C2482v) aVar.m93082k());
            return C20221e0.f100007a;
        }
        PopTip.show(c2474u.getString(R.string.device_not_connected)).iconError();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: u */
    public static C20221e0 m10563u(final C2474u c2474u, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        int i10 = R.layout.item_badge_function;
        if (Modifier.isInterface(C2482v.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2482v.class), new b(i10));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2482v.class), new c(i10));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: cn.s
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2474u.m10561s(this.f11502a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.item, new InterfaceC16571p() { // from class: cn.t
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2474u.m10562t(this.f11516a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_badge_function;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        RecyclerView recyclerView = ((AbstractC1966y4) m8331l()).f9100B;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: cn.r
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2474u.m10563u(this.f11492a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new d(null), 3, null);
    }

    /* JADX INFO: renamed from: w */
    public final C12756a m10565w() {
        return (C12756a) this.f11622i.getValue();
    }

    /* JADX INFO: renamed from: x */
    public final void m10566x(C2482v c2482v) {
        switch (a.f11623a[c2482v.m10575d().ordinal()]) {
            case 1:
                C19531e.m93722s(C17709h.m86336c("/app/NotificationActivity"), null, null, 3, null);
                break;
            case 2:
                C19531e.m93722s(C17709h.m86336c(C17762r.f90892k1.m86958a().m86871e1()), null, null, 3, null);
                break;
            case 3:
                C19531e.m93722s(C17709h.m86336c("/app/CardListActivity"), null, null, 3, null);
                break;
            case 4:
                C19531e.m93722s(C17709h.m86336c("/app/InterpretationActivity"), null, null, 3, null);
                break;
            case 5:
                C19531e.m93722s(C17709h.m86336c("/app/RecordListActivity"), null, null, 3, null);
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                C19531e.m93722s(C17709h.m86336c("/app/AiChatActivity").m93735w("type", c2482v.m10572a()), null, null, 3, null);
                break;
        }
    }
}
