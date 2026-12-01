package com.zijun.zrun.p266ui.device.dial;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1705ea;
import bm.AbstractC1805m;
import bm.AbstractC1943w7;
import bo.InterfaceC2014e;
import cm.C2239a;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.jieli.jl_rcsp.constant.Command;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.dial.AiDialActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import nl.C16497a;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import om.C16987x;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p269d.ActivityC12919j;
import p288dl.AbstractC13153g;
import p300e7.C13291b;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21307o;

/* JADX INFO: loaded from: classes5.dex */
public final class AiDialActivity extends AbstractActivityC12349a<AbstractC1805m> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70264h = new C1066y0(C15512k0.m79893b(C16987x.class), new C12464f(this), new C12463e(this), new C12465g(null, this));

    /* JADX INFO: renamed from: i */
    public CustomDialog f70265i;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiDialActivity$init$1", m71961f = "AiDialActivity.kt", m71962l = {58}, m71963m = "invokeSuspend")
    public static final class C12459a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70266h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$a$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiDialActivity$init$1$1", m71961f = "AiDialActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<Integer, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70268h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ int f70269i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AiDialActivity f70270j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiDialActivity aiDialActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70270j = aiDialActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f70270j, interfaceC2014e);
                aVar.f70269i = ((Number) obj).intValue();
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return m67643j(num.intValue(), interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                int i10 = this.f70269i;
                C2524c.m10689f();
                if (this.f70268h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                if (i10 == 0) {
                    this.f70270j.finish();
                }
                return C20221e0.f100007a;
            }

            /* JADX INFO: renamed from: j */
            public final Object m67643j(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(Integer.valueOf(i10), interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }
        }

        public C12459a(InterfaceC2014e<? super C12459a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiDialActivity.this.new C12459a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12459a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70266h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<Integer> interfaceC2021a0M86763A1 = C17762r.f90892k1.m86958a().m86763A1();
                a aVar = new a(AiDialActivity.this, null);
                this.f70266h = 1;
                if (C2030f.m8702h(interfaceC2021a0M86763A1, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiDialActivity$init$2", m71961f = "AiDialActivity.kt", m71962l = {66}, m71963m = "invokeSuspend")
    public static final class C12460b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70271h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AiDialActivity f70273a;

            public a(AiDialActivity aiDialActivity) {
                this.f70273a = aiDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC13153g abstractC13153g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (!(abstractC13153g instanceof AbstractC13153g.a) && !(abstractC13153g instanceof AbstractC13153g.c) && !C15526s.m79938b(abstractC13153g, AbstractC13153g.e.f73963a)) {
                    if (C15526s.m79938b(abstractC13153g, AbstractC13153g.d.f73962a)) {
                        this.f70273a.m67642W();
                    } else if (!C15526s.m79938b(abstractC13153g, AbstractC13153g.b.f73960a)) {
                        C16666h.m83504a();
                        return null;
                    }
                }
                return C20221e0.f100007a;
            }
        }

        public C12460b(InterfaceC2014e<? super C12460b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiDialActivity.this.new C12460b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12460b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70271h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<AbstractC13153g> interfaceC2021a0M84395U = AiDialActivity.this.m67641V().m84395U();
                a aVar = new a(AiDialActivity.this);
                this.f70271h = 1;
                if (interfaceC2021a0M84395U.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiDialActivity$init$6", m71961f = "AiDialActivity.kt", m71962l = {143}, m71963m = "invokeSuspend")
    public static final class C12461c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70274h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AiDialActivity f70276a;

            public a(AiDialActivity aiDialActivity) {
                this.f70276a = aiDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16497a> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (!list.isEmpty()) {
                    RecyclerView recyclerView = this.f70276a.getMBind().f8354A;
                    recyclerView.getClass();
                    C1571b.m8229n(recyclerView, list, false, null, 6, null);
                    this.f70276a.getMBind().f8354A.scrollToPosition(0);
                }
                return C20221e0.f100007a;
            }
        }

        public C12461c(InterfaceC2014e<? super C12461c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiDialActivity.this.new C12461c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12461c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70274h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<List<C16497a>> interfaceC2026dM84394T = AiDialActivity.this.m67641V().m84394T();
                a aVar = new a(AiDialActivity.this);
                this.f70274h = 1;
                if (interfaceC2026dM84394T.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$d */
    public static final class C12462d extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.AiDialActivity$showProgress$1$onBind$1", m71961f = "AiDialActivity.kt", m71962l = {Command.CMD_HEALTH_SETTING}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70278h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AiDialActivity f70279i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProgressBar f70280j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TextView f70281k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ TextView f70282l;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$d$a$a, reason: collision with other inner class name */
            public static final class C21603a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AiDialActivity f70283a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ ProgressBar f70284b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ TextView f70285c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ TextView f70286d;

                public C21603a(AiDialActivity aiDialActivity, ProgressBar progressBar, TextView textView, TextView textView2) {
                    this.f70283a = aiDialActivity;
                    this.f70284b = progressBar;
                    this.f70285c = textView;
                    this.f70286d = textView2;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC13153g abstractC13153g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if ((abstractC13153g instanceof AbstractC13153g.b) || (abstractC13153g instanceof AbstractC13153g.a)) {
                        CustomDialog customDialog = this.f70283a.f70265i;
                        if (customDialog != null) {
                            customDialog.dismiss();
                        }
                    } else if (abstractC13153g instanceof AbstractC13153g.c) {
                        AbstractC13153g.c cVar = (AbstractC13153g.c) abstractC13153g;
                        this.f70284b.setProgress(cVar.m70653a());
                        this.f70285c.setText(cVar.m70653a() + "%");
                    } else if (C15526s.m79938b(abstractC13153g, AbstractC13153g.e.f73963a)) {
                        this.f70286d.setText("思考中");
                    } else {
                        if (!C15526s.m79938b(abstractC13153g, AbstractC13153g.d.f73962a)) {
                            C16666h.m83504a();
                            return null;
                        }
                        this.f70286d.setText("安装中");
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiDialActivity aiDialActivity, ProgressBar progressBar, TextView textView, TextView textView2, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70279i = aiDialActivity;
                this.f70280j = progressBar;
                this.f70281k = textView;
                this.f70282l = textView2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70279i, this.f70280j, this.f70281k, this.f70282l, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70278h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<AbstractC13153g> interfaceC2021a0M84395U = this.f70279i.m67641V().m84395U();
                    C21603a c21603a = new C21603a(this.f70279i, this.f70280j, this.f70281k, this.f70282l);
                    this.f70278h = 1;
                    if (interfaceC2021a0M84395U.mo1397a(c21603a, this) == objM10689f) {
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

        public C12462d(int i10) {
            super(i10);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progressBar);
            TextView textView = (TextView) view.findViewById(R.id.progress_tv);
            TextView textView2 = (TextView) view.findViewById(R.id.title_tv);
            progressBar.setProgress(0);
            textView.setText("0%");
            C20852i.m97865d(C1049q.m5330a(AiDialActivity.this), null, null, new a(AiDialActivity.this, progressBar, textView, textView2, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$e */
    public static final class C12463e extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70287f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12463e(ActivityC12919j activityC12919j) {
            super(0);
            this.f70287f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70287f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$f */
    public static final class C12464f extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70288f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12464f(ActivityC12919j activityC12919j) {
            super(0);
            this.f70288f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70288f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.AiDialActivity$g */
    public static final class C12465g extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70289f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70290g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12465g(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70289f = interfaceC16556a;
            this.f70290g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70289f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70290g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m67631K(C16497a c16497a, int i10) {
        c16497a.getClass();
        return R.layout.item_list_dial;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m67632M(C19275e c19275e, AiDialActivity aiDialActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        int iM93083l = aVar.m93083l();
        List<Object> listM93043E = c19275e.m93043E();
        listM93043E.getClass();
        int i11 = 0;
        for (Object obj : C15520o0.m79914c(listM93043E)) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C20803r.m97734u();
            }
            ((C2239a) obj).m9358e(i11 == iM93083l);
            i11 = i12;
        }
        aiDialActivity.m67641V().m84398X(((C2239a) aVar.m93082k()).m9356c());
        c19275e.notifyDataSetChanged();
        C15836a.f84054a.m80962q("AiDialActivity").mo80953a("选中了第" + iM93083l + "个AI表盘样式：" + ((C2239a) aVar.m93082k()).m9356c(), new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67633N(C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: om.s
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AiDialActivity.m67631K((C16497a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16497a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16497a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16497a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: om.t
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AiDialActivity.m67634O((C19275e.a) obj);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m67634O(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        AbstractC1705ea abstractC1705ea = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1705ea.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1705ea)) {
                    objInvoke = null;
                }
                AbstractC1705ea abstractC1705ea2 = (AbstractC1705ea) objInvoke;
                aVar.m93086o(abstractC1705ea2);
                abstractC1705ea = abstractC1705ea2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1705ea = (AbstractC1705ea) (interfaceC18964aM93084m instanceof AbstractC1705ea ? interfaceC18964aM93084m : null);
        }
        if (abstractC1705ea != null) {
            C16497a c16497a = (C16497a) aVar.m93082k();
            ImageView imageView = abstractC1705ea.f7823A;
            imageView.getClass();
            String strM82901c = c16497a.m82901c();
            InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
            C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(strM82901c), imageView);
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(10.0f)));
            interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m67635P(AiDialActivity aiDialActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C2239a c2239a = (C2239a) aVar.m93082k();
        AbstractC1943w7 abstractC1943w7 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1943w7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1943w7)) {
                    objInvoke = null;
                }
                AbstractC1943w7 abstractC1943w8 = (AbstractC1943w7) objInvoke;
                aVar.m93086o(abstractC1943w8);
                abstractC1943w7 = abstractC1943w8;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1943w7 = (AbstractC1943w7) (interfaceC18964aM93084m instanceof AbstractC1943w7 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1943w7 != null) {
            ImageView imageView = abstractC1943w7.f8993B;
            imageView.getClass();
            String strM9354a = c2239a.m9354a();
            InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
            C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(strM9354a), imageView);
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(10.0f)));
            interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
            abstractC1943w7.f8996E.setText(aiDialActivity.getString(c2239a.m9357d()));
            abstractC1943w7.f8995D.setVisibility(c2239a.m9355b() ? 0 : 8);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static int m67636Q(C2239a c2239a, int i10) {
        c2239a.getClass();
        return R.layout.item_ai_style;
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m67637R(final AiDialActivity aiDialActivity, final C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: om.u
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AiDialActivity.m67636Q((C2239a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2239a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2239a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2239a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: om.v
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AiDialActivity.m67635P(this.f87469a, (C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.ai_style_item}, new InterfaceC16571p() { // from class: om.w
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AiDialActivity.m67632M(c19275e, aiDialActivity, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: V */
    public final C16987x m67641V() {
        return (C16987x) this.f70264h.getValue();
    }

    /* JADX INFO: renamed from: W */
    public final void m67642W() {
        this.f70265i = CustomDialog.show(new C12462d(R.layout.progress_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_ai_dial;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Toolbar toolbar = getMBind().f8358E.f8961D;
        toolbar.getClass();
        m66921J("AI表盘", toolbar);
        m67641V().m84397W();
        m67641V().m84398X("205");
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12459a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12460b(null), 3, null);
        List<? extends Object> listM97517F0 = C20771a0.m97517F0(m67641V().m84393S());
        if (!listM97517F0.isEmpty()) {
            int i10 = 0;
            for (Object obj : listM97517F0) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                ((C2239a) obj).m9358e(i10 == 0);
                i10 = i11;
            }
        }
        RecyclerView recyclerView = getMBind().f8354A;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: om.q
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj2, Object obj3) {
                return AiDialActivity.m67633N((C19275e) obj2, (RecyclerView) obj3);
            }
        });
        RecyclerView recyclerView2 = getMBind().f8356C;
        recyclerView2.getClass();
        C1571b.m8231p(C1571b.m8225j(recyclerView2, 3, 0, false, false, 14, null), new InterfaceC16571p() { // from class: om.r
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj2, Object obj3) {
                return AiDialActivity.m67637R(this.f87459a, (C19275e) obj2, (RecyclerView) obj3);
            }
        }).m93064a0(listM97517F0);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12461c(null), 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m67641V().m84396V();
    }
}
