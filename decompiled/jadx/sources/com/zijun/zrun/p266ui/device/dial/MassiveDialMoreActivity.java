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
import bm.AbstractC1641a2;
import bm.AbstractC1733ga;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.qix.library.bean.MassiveDialInfo;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.model.ClassifyClockDialResponse;
import com.zijun.zrun.p266ui.device.dial.MassiveDialMoreActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import mp.C16272f;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import np.AbstractC16581b;
import okhttp3.HttpUrl;
import om.C16935i1;
import om.C16967q1;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p300e7.C13291b;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p419jj.InterfaceC14925f;
import p448l2.AbstractC15623a;
import p461lj.InterfaceC15746e;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p583qj.C17709h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21307o;

/* JADX INFO: loaded from: classes5.dex */
public final class MassiveDialMoreActivity extends AbstractActivityC12349a<AbstractC1641a2> {

    /* JADX INFO: renamed from: m */
    public static final C12507a f70433m = new C12507a(null);

    /* JADX INFO: renamed from: i */
    public CustomDialog f70435i;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70434h = new C1066y0(C15512k0.m79893b(C16967q1.class), new C12514h(this), new C12513g(this), new C12515i(null, this));

    /* JADX INFO: renamed from: j */
    public int f70436j = 1;

    /* JADX INFO: renamed from: k */
    public String f70437k = "";

    /* JADX INFO: renamed from: l */
    public List<ClassifyClockDialResponse.C12363b.c> f70438l = C20803r.m97725l();

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$init$1", m71961f = "MassiveDialMoreActivity.kt", m71962l = {94}, m71963m = "invokeSuspend")
    public static final class C12508b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70439h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MassiveDialMoreActivity f70441a;

            public a(MassiveDialMoreActivity massiveDialMoreActivity) {
                this.f70441a = massiveDialMoreActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (massiveDialInfo != null && C16935i1.f87367a.m84335c()) {
                    RecyclerView recyclerView = this.f70441a.getMBind().f7408B;
                    recyclerView.getClass();
                    C1571b.m8230o(recyclerView, this.f70441a.f70438l);
                }
                return C20221e0.f100007a;
            }
        }

        public C12508b(InterfaceC2014e<? super C12508b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MassiveDialMoreActivity.this.new C12508b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12508b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70439h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<MassiveDialInfo> interfaceC2041k0M86852Z1 = C17762r.f90892k1.m86958a().m86852Z1();
                a aVar = new a(MassiveDialMoreActivity.this);
                this.f70439h = 1;
                if (interfaceC2041k0M86852Z1.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$observePushState$1", m71961f = "MassiveDialMoreActivity.kt", m71962l = {182}, m71963m = "invokeSuspend")
    public static final class C12509c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70442h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MassiveDialMoreActivity f70444a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$c$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$observePushState$1$1", m71961f = "MassiveDialMoreActivity.kt", m71962l = {190}, m71963m = "emit")
            public static final class C21613a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public int f70445h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f70446i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ a<T> f70447j;

                /* JADX INFO: renamed from: k */
                public int f70448k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C21613a(a<? super T> aVar, InterfaceC2014e<? super C21613a> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f70447j = aVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f70446i = obj;
                    this.f70448k |= Integer.MIN_VALUE;
                    return this.f70447j.m67773a(0, this);
                }
            }

            public a(MassiveDialMoreActivity massiveDialMoreActivity) {
                this.f70444a = massiveDialMoreActivity;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: a */
            public final Object m67773a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                C21613a c21613a;
                if (interfaceC2014e instanceof C21613a) {
                    c21613a = (C21613a) interfaceC2014e;
                    int i11 = c21613a.f70448k;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c21613a.f70448k = i11 - Integer.MIN_VALUE;
                    } else {
                        c21613a = new C21613a(this, interfaceC2014e);
                    }
                } else {
                    c21613a = new C21613a(this, interfaceC2014e);
                }
                Object obj = c21613a.f70446i;
                Object objM10689f = C2524c.m10689f();
                int i12 = c21613a.f70448k;
                if (i12 == 0) {
                    C20234p.m95621b(obj);
                    if (i10 == 2) {
                        if (this.f70444a.m67769V().m84387f0() != null) {
                            C21275b0.f103086a.m99175p("massive_dial_image_path", this.f70444a.m67769V().m84387f0());
                        }
                        c21613a.f70445h = i10;
                        c21613a.f70448k = 1;
                        if (C20917x0.m98062a(2000L, c21613a) == objM10689f) {
                            return objM10689f;
                        }
                    } else if (i10 == 3) {
                        CustomDialog customDialog = this.f70444a.f70435i;
                        if (customDialog != null) {
                            customDialog.dismiss();
                        }
                        PopTip.show(this.f70444a.getString(R.string.dial_push_fail)).iconError();
                    } else if (i10 == 4) {
                        CustomDialog customDialog2 = this.f70444a.f70435i;
                        if (customDialog2 != null) {
                            customDialog2.dismiss();
                        }
                        PopTip.show(this.f70444a.getString(R.string.badge_error_send_timeout)).iconError();
                    } else if (i10 == 5) {
                        CustomDialog customDialog3 = this.f70444a.f70435i;
                        if (customDialog3 != null) {
                            customDialog3.dismiss();
                        }
                        PopTip.show(this.f70444a.getString(R.string.common_disconnected)).iconError();
                    }
                    return C20221e0.f100007a;
                }
                if (i12 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C17762r.f90892k1.m86958a().m86876f2();
                BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                BTCommandManager.getInstance().command_a2d_getThemeData();
                CustomDialog customDialog4 = this.f70444a.f70435i;
                if (customDialog4 != null) {
                    customDialog4.dismiss();
                }
                PopTip.show(this.f70444a.getString(R.string.dial_push_success)).iconSuccess();
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67773a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12509c(InterfaceC2014e<? super C12509c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MassiveDialMoreActivity.this.new C12509c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12509c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70442h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M84389h0 = MassiveDialMoreActivity.this.m67769V().m84389h0();
                a aVar = new a(MassiveDialMoreActivity.this);
                this.f70442h = 1;
                if (interfaceC2041k0M84389h0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$d */
    public static final class C12510d extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f70449f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12510d(int i10) {
            super(2);
            this.f70449f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m67774b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f70449f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m67774b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$e */
    public static final class C12511e extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f70450f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12511e(int i10) {
            super(2);
            this.f70450f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m67775b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f70450f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m67775b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$f */
    public static final class C12512f extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f70452b;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$showProgress$1$onBind$1", m71961f = "MassiveDialMoreActivity.kt", m71962l = {245}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70453h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ MassiveDialMoreActivity f70454i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProgressBar f70455j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TextView f70456k;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$f$a$a, reason: collision with other inner class name */
            public static final class C21614a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ProgressBar f70457a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TextView f70458b;

                public C21614a(ProgressBar progressBar, TextView textView) {
                    this.f70457a = progressBar;
                    this.f70458b = textView;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67776a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f70457a.setProgress(i10);
                    this.f70458b.setText(i10 + "%");
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67776a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MassiveDialMoreActivity massiveDialMoreActivity, ProgressBar progressBar, TextView textView, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70454i = massiveDialMoreActivity;
                this.f70455j = progressBar;
                this.f70456k = textView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70454i, this.f70455j, this.f70456k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70453h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M84388g0 = this.f70454i.m67769V().m84388g0();
                    C21614a c21614a = new C21614a(this.f70455j, this.f70456k);
                    this.f70453h = 1;
                    if (interfaceC2041k0M84388g0.mo1397a(c21614a, this) == objM10689f) {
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
        public C12512f(String str, int i10) {
            super(i10);
            this.f70452b = str;
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progressBar);
            TextView textView = (TextView) view.findViewById(R.id.progress_tv);
            progressBar.setProgress(0);
            textView.setText("0%");
            MassiveDialMoreActivity.this.m67769V().m84386e0(this.f70452b);
            C20852i.m97865d(C1049q.m5330a(MassiveDialMoreActivity.this), null, null, new a(MassiveDialMoreActivity.this, progressBar, textView, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$g */
    public static final class C12513g extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70459f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12513g(ActivityC12919j activityC12919j) {
            super(0);
            this.f70459f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70459f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$h */
    public static final class C12514h extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70460f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12514h(ActivityC12919j activityC12919j) {
            super(0);
            this.f70460f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70460f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$i */
    public static final class C12515i extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70461f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70462g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12515i(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70461f = interfaceC16556a;
            this.f70462g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70461f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70462g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static boolean m67755K(MassiveDialMoreActivity massiveDialMoreActivity, String str, MessageDialog messageDialog, View view) {
        massiveDialMoreActivity.m67767b0(str);
        return false;
    }

    /* JADX INFO: renamed from: M */
    public static void m67756M(InterfaceC14925f interfaceC14925f) {
        interfaceC14925f.getClass();
        interfaceC14925f.mo63864a();
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67757N(MassiveDialMoreActivity massiveDialMoreActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        ClassifyClockDialResponse.C12363b.c cVar = (ClassifyClockDialResponse.C12363b.c) aVar.m93082k();
        C15836a.f84054a.m80962q(massiveDialMoreActivity.getTAG()).mo80953a("表盘数据：" + cVar, new Object[0]);
        massiveDialMoreActivity.m67770X(cVar);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m67758O(MassiveDialMoreActivity massiveDialMoreActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        ClassifyClockDialResponse.C12363b.c cVar = (ClassifyClockDialResponse.C12363b.c) aVar.m93082k();
        AbstractC1733ga abstractC1733ga = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1733ga.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1733ga)) {
                    objInvoke = null;
                }
                AbstractC1733ga abstractC1733ga2 = (AbstractC1733ga) objInvoke;
                aVar.m93086o(abstractC1733ga2);
                abstractC1733ga = abstractC1733ga2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1733ga = (AbstractC1733ga) (interfaceC18964aM93084m instanceof AbstractC1733ga ? interfaceC18964aM93084m : null);
        }
        if (abstractC1733ga != null) {
            ImageView imageView = abstractC1733ga.f7996A;
            imageView.getClass();
            String strM67091c = cVar.m67091c();
            InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
            C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(strM67091c), imageView);
            C1527h.m8089b(aVarM8114r, true);
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(8.0f)));
            interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
            massiveDialMoreActivity.m67768U(abstractC1733ga, cVar);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m67759P(final MassiveDialMoreActivity massiveDialMoreActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        int i10 = R.layout.item_list_dial_grid;
        if (Modifier.isInterface(ClassifyClockDialResponse.C12363b.c.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(ClassifyClockDialResponse.C12363b.c.class), new C12510d(i10));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(ClassifyClockDialResponse.C12363b.c.class), new C12511e(i10));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: om.l1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return MassiveDialMoreActivity.m67758O(this.f87376a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.dial_iv, new InterfaceC16571p() { // from class: om.m1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return MassiveDialMoreActivity.m67757N(this.f87380a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m67760Q(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: W */
    private final void m67764W() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12509c(null), 3, null);
    }

    /* JADX INFO: renamed from: Z */
    private final void m67765Z() {
        getMBind().f7407A.m63882y(new InterfaceC15746e() { // from class: om.k1
            @Override // p461lj.InterfaceC15746e
            /* JADX INFO: renamed from: a */
            public final void mo1340a(InterfaceC14925f interfaceC14925f) {
                MassiveDialMoreActivity.m67756M(interfaceC14925f);
            }
        }).mo63864a();
    }

    /* JADX INFO: renamed from: a0 */
    private final void m67766a0(final String str) {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.dial_setting)).setMessage(getString(R.string.dial_push_tip));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: om.n1
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return MassiveDialMoreActivity.m67755K(this.f87383a, str, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: om.o1
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return MassiveDialMoreActivity.m67760Q((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: b0 */
    private final void m67767b0(String str) {
        this.f70435i = CustomDialog.show(new C12512f(str, R.layout.progress_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: U */
    public final void m67768U(AbstractC1733ga abstractC1733ga, ClassifyClockDialResponse.C12363b.c cVar) {
        C16935i1 c16935i1 = C16935i1.f87367a;
        if (!c16935i1.m84335c()) {
            abstractC1733ga.f7997B.setVisibility(8);
            return;
        }
        boolean zM84334b = c16935i1.m84334b(c16935i1.m84336d(cVar.m67089a()), this.f70436j);
        abstractC1733ga.f7997B.setVisibility(0);
        abstractC1733ga.f7997B.setText(getString(zM84334b ? R.string.dial_installed : R.string.dial_not_install));
        abstractC1733ga.f7997B.setTextColor(getColor(zM84334b ? R.color.theme_color : R.color.black));
    }

    /* JADX INFO: renamed from: V */
    public final C16967q1 m67769V() {
        return (C16967q1) this.f70434h.getValue();
    }

    /* JADX INFO: renamed from: X */
    public final void m67770X(ClassifyClockDialResponse.C12363b.c cVar) {
        C16935i1 c16935i1 = C16935i1.f87367a;
        if (c16935i1.m84335c()) {
            String strM93900c1 = this.f70436j == 2 ? C19614g0.m93900c1(c16935i1.m84336d(cVar.m67089a()), JNISearchConst.LAYER_ID_DIVIDER, null, 2, null) : c16935i1.m84336d(cVar.m67089a());
            C19531e.m93722s(C17709h.m86336c("/app/DialDetailActivity").m93738z("img", cVar.m67091c()).m93738z("bin", cVar.m67089a()).m93735w("binSize", cVar.m67090b()).m93738z("dialId", strM93900c1).m93735w("platform", this.f70436j).m93738z("categoryName", this.f70437k).m93733u("installed", c16935i1.m84334b(strM93900c1, this.f70436j)), null, null, 3, null);
        } else {
            m67766a0(cVar.m67089a());
            m67769V().m84390l0(cVar.m67091c());
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m67771Y(List<ClassifyClockDialResponse.C12363b.c> list) {
        RecyclerView recyclerView = getMBind().f7408B;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8225j(recyclerView, 3, 0, false, false, 14, null), new InterfaceC16571p() { // from class: om.j1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return MassiveDialMoreActivity.m67759P(this.f87370a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        RecyclerView recyclerView2 = getMBind().f7408B;
        recyclerView2.getClass();
        C1571b.m8230o(recyclerView2, list);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_massive_dial_more;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        List<ClassifyClockDialResponse.C12363b.c> listM97725l;
        String stringExtra = getIntent().getStringExtra("categoryName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f70437k = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("dataListJson");
        if (stringExtra2 == null) {
            stringExtra2 = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        this.f70436j = getIntent().getIntExtra("platform", 1);
        try {
            AbstractC16581b.a aVar = AbstractC16581b.f86297d;
            aVar.m83166d();
            listM97725l = (List) aVar.m83163a(new C16272f(ClassifyClockDialResponse.C12363b.c.Companion.serializer()), stringExtra2);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "解析表盘数据失败", new Object[0]);
            listM97725l = C20803r.m97725l();
        }
        this.f70438l = listM97725l;
        if (listM97725l.isEmpty()) {
            PopTip.show(getString(R.string.common_no_data)).iconError();
            finish();
            return;
        }
        String str = this.f70437k;
        Toolbar toolbar = getMBind().f7409C.f8961D;
        toolbar.getClass();
        m66921J(str, toolbar);
        getWindow().addFlags(128);
        m67771Y(this.f70438l);
        m67765Z();
        m67764W();
        C17762r.f90892k1.m86958a().m86864c2();
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12508b(null), 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        CustomDialog customDialog = this.f70435i;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f70435i = null;
        super.onDestroy();
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialMoreActivity$a */
    public static final class C12507a {
        public /* synthetic */ C12507a(C15509j c15509j) {
            this();
        }

        public C12507a() {
        }
    }
}
