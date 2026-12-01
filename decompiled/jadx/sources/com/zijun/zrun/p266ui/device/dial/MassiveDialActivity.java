package com.zijun.zrun.p266ui.device.dial;

import android.view.View;
import android.widget.EditText;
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
import bm.AbstractC1868qa;
import bm.AbstractC1963y1;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p057b.C3582i;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.DialogLifecycleCallback;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.qix.library.bean.MassiveDialInfo;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.model.ClassifyClockDialResponse;
import com.zijun.zrun.p266ui.device.dial.MassiveDialActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import mp.C16272f;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import np.AbstractC16581b;
import om.C16935i1;
import om.C16989x1;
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
import p515od.C16754g;
import p583qj.C17709h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21307o;

/* JADX INFO: loaded from: classes5.dex */
public final class MassiveDialActivity extends AbstractActivityC12349a<AbstractC1963y1> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70387h = new C1066y0(C15512k0.m79893b(C16989x1.class), new C12505p(this), new C12504o(this), new C12506q(null, this));

    /* JADX INFO: renamed from: i */
    public CustomDialog f70388i;

    /* JADX INFO: renamed from: j */
    public Integer f70389j;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialActivity$init$1", m71961f = "MassiveDialActivity.kt", m71962l = {PoiResult.Contents.FAV_NUM_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12490a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70390h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MassiveDialActivity f70392a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$a$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialActivity$init$1$1", m71961f = "MassiveDialActivity.kt", m71962l = {90}, m71963m = "emit")
            public static final class C21611a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public int f70393h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f70394i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ a<T> f70395j;

                /* JADX INFO: renamed from: k */
                public int f70396k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C21611a(a<? super T> aVar, InterfaceC2014e<? super C21611a> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f70395j = aVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f70394i = obj;
                    this.f70396k |= Integer.MIN_VALUE;
                    return this.f70395j.m67741a(0, this);
                }
            }

            public a(MassiveDialActivity massiveDialActivity) {
                this.f70392a = massiveDialActivity;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: a */
            public final Object m67741a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                C21611a c21611a;
                if (interfaceC2014e instanceof C21611a) {
                    c21611a = (C21611a) interfaceC2014e;
                    int i11 = c21611a.f70396k;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c21611a.f70396k = i11 - Integer.MIN_VALUE;
                    } else {
                        c21611a = new C21611a(this, interfaceC2014e);
                    }
                } else {
                    c21611a = new C21611a(this, interfaceC2014e);
                }
                Object obj = c21611a.f70394i;
                Object objM10689f = C2524c.m10689f();
                int i12 = c21611a.f70396k;
                if (i12 == 0) {
                    C20234p.m95621b(obj);
                    if (i10 == 2) {
                        if (this.f70392a.m67732q0().m84451z0() != null) {
                            C21275b0.f103086a.m99175p("massive_dial_image_path", this.f70392a.m67732q0().m84451z0());
                        }
                        c21611a.f70393h = i10;
                        c21611a.f70396k = 1;
                        if (C20917x0.m98062a(2000L, c21611a) == objM10689f) {
                            return objM10689f;
                        }
                    } else if (i10 == 3) {
                        CustomDialog customDialog = this.f70392a.f70388i;
                        if (customDialog != null) {
                            customDialog.dismiss();
                        }
                        PopTip.show(this.f70392a.getString(R.string.dial_push_fail)).iconError();
                    } else if (i10 == 4) {
                        CustomDialog customDialog2 = this.f70392a.f70388i;
                        if (customDialog2 != null) {
                            customDialog2.dismiss();
                        }
                        PopTip.show(this.f70392a.getString(R.string.badge_error_send_timeout)).iconError();
                    } else if (i10 == 5) {
                        CustomDialog customDialog3 = this.f70392a.f70388i;
                        if (customDialog3 != null) {
                            customDialog3.dismiss();
                        }
                        PopTip.show(this.f70392a.getString(R.string.common_disconnected)).iconError();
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
                CustomDialog customDialog4 = this.f70392a.f70388i;
                if (customDialog4 != null) {
                    customDialog4.dismiss();
                }
                PopTip.show(this.f70392a.getString(R.string.dial_push_success)).iconSuccess();
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67741a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12490a(InterfaceC2014e<? super C12490a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MassiveDialActivity.this.new C12490a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12490a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70390h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M84433B0 = MassiveDialActivity.this.m67732q0().m84433B0();
                a aVar = new a(MassiveDialActivity.this);
                this.f70390h = 1;
                if (interfaceC2041k0M84433B0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialActivity$observeViewModel$1", m71961f = "MassiveDialActivity.kt", m71962l = {353}, m71963m = "invokeSuspend")
    public static final class C12491b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70397h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MassiveDialActivity f70399a;

            public a(MassiveDialActivity massiveDialActivity) {
                this.f70399a = massiveDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(ClassifyClockDialResponse classifyClockDialResponse, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f70399a.getMBind().f9081D;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, classifyClockDialResponse != null ? classifyClockDialResponse.m67077d() : null);
                return C20221e0.f100007a;
            }
        }

        public C12491b(InterfaceC2014e<? super C12491b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MassiveDialActivity.this.new C12491b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12491b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70397h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<ClassifyClockDialResponse> interfaceC2041k0M84449x0 = MassiveDialActivity.this.m67732q0().m84449x0();
                a aVar = new a(MassiveDialActivity.this);
                this.f70397h = 1;
                if (interfaceC2041k0M84449x0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialActivity$observeViewModel$2", m71961f = "MassiveDialActivity.kt", m71962l = {358}, m71963m = "invokeSuspend")
    public static final class C12492c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70400h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MassiveDialActivity f70402a;

            public a(MassiveDialActivity massiveDialActivity) {
                this.f70402a = massiveDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (massiveDialInfo != null && C16935i1.f87367a.m84335c()) {
                    RecyclerView recyclerView = this.f70402a.getMBind().f9081D;
                    recyclerView.getClass();
                    ClassifyClockDialResponse value = this.f70402a.m67732q0().m84449x0().getValue();
                    C1571b.m8230o(recyclerView, value != null ? value.m67077d() : null);
                    RecyclerView recyclerView2 = this.f70402a.getMBind().f9090M;
                    recyclerView2.getClass();
                    ClassifyClockDialResponse value2 = this.f70402a.m67732q0().m84434C0().getValue();
                    C1571b.m8230o(recyclerView2, value2 != null ? value2.m67077d() : null);
                }
                return C20221e0.f100007a;
            }
        }

        public C12492c(InterfaceC2014e<? super C12492c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MassiveDialActivity.this.new C12492c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12492c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70400h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<MassiveDialInfo> interfaceC2041k0M86852Z1 = C17762r.f90892k1.m86958a().m86852Z1();
                a aVar = new a(MassiveDialActivity.this);
                this.f70400h = 1;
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialActivity$observeViewModel$3", m71961f = "MassiveDialActivity.kt", m71962l = {368}, m71963m = "invokeSuspend")
    public static final class C12493d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70403h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MassiveDialActivity f70405a;

            public a(MassiveDialActivity massiveDialActivity) {
                this.f70405a = massiveDialActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67744a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70405a.m67728F0(z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67744a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12493d(InterfaceC2014e<? super C12493d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MassiveDialActivity.this.new C12493d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12493d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70403h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M84450y0 = MassiveDialActivity.this.m67732q0().m84450y0();
                a aVar = new a(MassiveDialActivity.this);
                this.f70403h = 1;
                if (interfaceC2041k0M84450y0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialActivity$observeViewModel$4", m71961f = "MassiveDialActivity.kt", m71962l = {377}, m71963m = "invokeSuspend")
    public static final class C12494e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70406h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MassiveDialActivity f70408a;

            public a(MassiveDialActivity massiveDialActivity) {
                this.f70408a = massiveDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(ClassifyClockDialResponse classifyClockDialResponse, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f70408a.getMBind().f9090M;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, classifyClockDialResponse != null ? classifyClockDialResponse.m67077d() : null);
                return C20221e0.f100007a;
            }
        }

        public C12494e(InterfaceC2014e<? super C12494e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MassiveDialActivity.this.new C12494e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12494e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70406h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<ClassifyClockDialResponse> interfaceC2041k0M84434C0 = MassiveDialActivity.this.m67732q0().m84434C0();
                a aVar = new a(MassiveDialActivity.this);
                this.f70406h = 1;
                if (interfaceC2041k0M84434C0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialActivity$observeViewModel$5", m71961f = "MassiveDialActivity.kt", m71962l = {386}, m71963m = "invokeSuspend")
    public static final class C12495f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70409h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MassiveDialActivity f70411a;

            public a(MassiveDialActivity massiveDialActivity) {
                this.f70411a = massiveDialActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67746a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (this.f70411a.m67732q0().m84450y0().getValue().booleanValue()) {
                    this.f70411a.m67727E0(i10);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67746a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12495f(InterfaceC2014e<? super C12495f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MassiveDialActivity.this.new C12495f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12495f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70409h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M84448w0 = MassiveDialActivity.this.m67732q0().m84448w0();
                a aVar = new a(MassiveDialActivity.this);
                this.f70409h = 1;
                if (interfaceC2041k0M84448w0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialActivity$observeViewModel$6", m71961f = "MassiveDialActivity.kt", m71962l = {395}, m71963m = "invokeSuspend")
    public static final class C12496g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70412h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MassiveDialActivity f70414a;

            public a(MassiveDialActivity massiveDialActivity) {
                this.f70414a = massiveDialActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67747a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (this.f70414a.m67732q0().m84450y0().getValue().booleanValue()) {
                    this.f70414a.m67729J0(z10);
                    if (z10) {
                        this.f70414a.m67732q0().m84445t0();
                    }
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67747a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12496g(InterfaceC2014e<? super C12496g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MassiveDialActivity.this.new C12496g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12496g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70412h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M84436E0 = MassiveDialActivity.this.m67732q0().m84436E0();
                a aVar = new a(MassiveDialActivity.this);
                this.f70412h = 1;
                if (interfaceC2041k0M84436E0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$h */
    public static final class C12497h extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f70415f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12497h(int i10) {
            super(2);
            this.f70415f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m67748b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f70415f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m67748b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$i */
    public static final class C12498i extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f70416f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12498i(int i10) {
            super(2);
            this.f70416f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m67749b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f70416f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m67749b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$j */
    public static final class C12499j extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f70417f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12499j(int i10) {
            super(2);
            this.f70417f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m67750b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f70417f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m67750b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$k */
    public static final class C12500k extends AbstractC15528u implements InterfaceC16571p<Object, Integer, Integer> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f70418f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12500k(int i10) {
            super(2);
            this.f70418f = i10;
        }

        /* JADX INFO: renamed from: b */
        public final Integer m67751b(Object obj, int i10) {
            obj.getClass();
            return Integer.valueOf(this.f70418f);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
            return m67751b(obj, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$l */
    public static final class C12501l extends OnBindView<CustomDialog> {
        public C12501l(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m67752a(EditText editText, MassiveDialActivity massiveDialActivity, CustomDialog customDialog, View view) {
            if (!C19606c0.m93815H(C19614g0.m93920m1(editText.getText().toString()).toString(), "VIP888", true)) {
                PopTip.show(massiveDialActivity.getString(R.string.code_error_tip)).iconError();
            } else {
                massiveDialActivity.m67732q0().m84440P0();
                customDialog.dismiss();
            }
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final EditText editText = (EditText) view.findViewById(R.id.code_et);
            TextView textView = (TextView) view.findViewById(R.id.confirm_btn);
            final MassiveDialActivity massiveDialActivity = MassiveDialActivity.this;
            textView.setOnClickListener(new View.OnClickListener() { // from class: om.h1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MassiveDialActivity.C12501l.m67752a(editText, massiveDialActivity, customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$m */
    public static final class C12502m extends DialogLifecycleCallback<CustomDialog> {
        public C12502m() {
        }

        @Override // com.kongzue.dialogx.interfaces.DialogLifecycleCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onDismiss(CustomDialog customDialog) {
            customDialog.getClass();
            MassiveDialActivity.this.m67736v0();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$n */
    public static final class C12503n extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f70422b;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$n$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialActivity$showProgress$1$onBind$1", m71961f = "MassiveDialActivity.kt", m71962l = {471}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70423h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ MassiveDialActivity f70424i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProgressBar f70425j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TextView f70426k;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$n$a$a, reason: collision with other inner class name */
            public static final class C21612a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ProgressBar f70427a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TextView f70428b;

                public C21612a(ProgressBar progressBar, TextView textView) {
                    this.f70427a = progressBar;
                    this.f70428b = textView;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67754a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f70427a.setProgress(i10);
                    this.f70428b.setText(i10 + "%");
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67754a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MassiveDialActivity massiveDialActivity, ProgressBar progressBar, TextView textView, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70424i = massiveDialActivity;
                this.f70425j = progressBar;
                this.f70426k = textView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70424i, this.f70425j, this.f70426k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70423h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M84432A0 = this.f70424i.m67732q0().m84432A0();
                    C21612a c21612a = new C21612a(this.f70425j, this.f70426k);
                    this.f70423h = 1;
                    if (interfaceC2041k0M84432A0.mo1397a(c21612a, this) == objM10689f) {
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
        public C12503n(String str, int i10) {
            super(i10);
            this.f70422b = str;
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progressBar);
            TextView textView = (TextView) view.findViewById(R.id.progress_tv);
            progressBar.setProgress(0);
            textView.setText("0%");
            MassiveDialActivity.this.m67732q0().m84442q0(this.f70422b);
            C20852i.m97865d(C1049q.m5330a(MassiveDialActivity.this), null, null, new a(MassiveDialActivity.this, progressBar, textView, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$o */
    public static final class C12504o extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70429f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12504o(ActivityC12919j activityC12919j) {
            super(0);
            this.f70429f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70429f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$p */
    public static final class C12505p extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70430f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12505p(ActivityC12919j activityC12919j) {
            super(0);
            this.f70430f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70430f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.MassiveDialActivity$q */
    public static final class C12506q extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70431f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70432g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12506q(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70431f = interfaceC16556a;
            this.f70432g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70431f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70432g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m67693K(MassiveDialActivity massiveDialActivity, View view) {
        if (massiveDialActivity.m67732q0().m84448w0().getValue().intValue() != 1) {
            massiveDialActivity.m67732q0().m84439O0(1);
        }
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m67694M(final MassiveDialActivity massiveDialActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        final ClassifyClockDialResponse.C12363b c12363b = (ClassifyClockDialResponse.C12363b) aVar.m93082k();
        AbstractC1868qa abstractC1868qa = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1868qa.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1868qa)) {
                    objInvoke = null;
                }
                AbstractC1868qa abstractC1868qa2 = (AbstractC1868qa) objInvoke;
                aVar.m93086o(abstractC1868qa2);
                abstractC1868qa = abstractC1868qa2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1868qa = (AbstractC1868qa) (interfaceC18964aM93084m instanceof AbstractC1868qa ? interfaceC18964aM93084m : null);
        }
        if (abstractC1868qa != null) {
            abstractC1868qa.f8649C.setText(c12363b.m67084d());
            RecyclerView recyclerView = abstractC1868qa.f8648B;
            recyclerView.getClass();
            C1571b.m8230o(recyclerView, c12363b.m67085e());
            abstractC1868qa.f8647A.setVisibility(0);
            abstractC1868qa.f8647A.setOnClickListener(new View.OnClickListener() { // from class: om.p0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MassiveDialActivity.m67698Q(this.f87418a, c12363b, view);
                }
            });
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67695N(final MassiveDialActivity massiveDialActivity, C19275e.a aVar, int i10) throws IllegalAccessException, InvocationTargetException {
        final AbstractC1868qa abstractC1868qa;
        aVar.getClass();
        if (aVar.m93084m() == null) {
            Object objInvoke = AbstractC1868qa.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
            if (objInvoke == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemNestedHorizontalRvBinding");
                return null;
            }
            abstractC1868qa = (AbstractC1868qa) objInvoke;
            aVar.m93086o(abstractC1868qa);
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (interfaceC18964aM93084m == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemNestedHorizontalRvBinding");
                return null;
            }
            abstractC1868qa = (AbstractC1868qa) interfaceC18964aM93084m;
        }
        RecyclerView recyclerView = abstractC1868qa.f8648B;
        recyclerView.getClass();
        C1571b.m8231p(recyclerView, new InterfaceC16571p() { // from class: om.r0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return MassiveDialActivity.m67708a0(this.f87460a, abstractC1868qa, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m67696O(final MassiveDialActivity massiveDialActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: om.g1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(MassiveDialActivity.m67699R((ClassifyClockDialResponse.C12363b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(ClassifyClockDialResponse.C12363b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(ClassifyClockDialResponse.C12363b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(ClassifyClockDialResponse.C12363b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93057S(new InterfaceC16571p() { // from class: om.l0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return MassiveDialActivity.m67695N(this.f87375a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93052N(new InterfaceC16567l() { // from class: om.m0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return MassiveDialActivity.m67711d0(this.f87379a, (C19275e.a) obj);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m67697P(MassiveDialActivity massiveDialActivity, AbstractC1868qa abstractC1868qa, C19275e.a aVar, int i10) {
        aVar.getClass();
        massiveDialActivity.m67735u0((ClassifyClockDialResponse.C12363b.c) aVar.m93082k(), 2, abstractC1868qa.f8649C.getText().toString());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static void m67698Q(MassiveDialActivity massiveDialActivity, ClassifyClockDialResponse.C12363b c12363b, View view) {
        massiveDialActivity.m67734t0(c12363b, 1);
    }

    /* JADX INFO: renamed from: R */
    public static int m67699R(ClassifyClockDialResponse.C12363b c12363b, int i10) {
        c12363b.getClass();
        return R.layout.item_nested_horizontal_rv;
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m67700S(MassiveDialActivity massiveDialActivity, AbstractC1868qa abstractC1868qa, C19275e.a aVar, int i10) {
        aVar.getClass();
        ClassifyClockDialResponse.C12363b.c cVar = (ClassifyClockDialResponse.C12363b.c) aVar.m93082k();
        C15836a.f84054a.m80962q(massiveDialActivity.getTAG()).mo80953a("表盘数据：" + cVar, new Object[0]);
        massiveDialActivity.m67735u0(cVar, 1, abstractC1868qa.f8649C.getText().toString());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: T */
    public static C20221e0 m67701T(final MassiveDialActivity massiveDialActivity, final AbstractC1868qa abstractC1868qa, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        int i10 = R.layout.item_list_dial;
        if (Modifier.isInterface(ClassifyClockDialResponse.C12363b.c.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(ClassifyClockDialResponse.C12363b.c.class), new C12497h(i10));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(ClassifyClockDialResponse.C12363b.c.class), new C12498i(i10));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: om.s0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return MassiveDialActivity.m67704W(this.f87463a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.dial_iv, new InterfaceC16571p() { // from class: om.t0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return MassiveDialActivity.m67700S(this.f87464a, abstractC1868qa, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    public static boolean m67702U(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: V */
    public static C20221e0 m67703V(final MassiveDialActivity massiveDialActivity, C19275e.a aVar, int i10) throws IllegalAccessException, InvocationTargetException {
        final AbstractC1868qa abstractC1868qa;
        aVar.getClass();
        if (aVar.m93084m() == null) {
            Object objInvoke = AbstractC1868qa.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
            if (objInvoke == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemNestedHorizontalRvBinding");
                return null;
            }
            abstractC1868qa = (AbstractC1868qa) objInvoke;
            aVar.m93086o(abstractC1868qa);
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (interfaceC18964aM93084m == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemNestedHorizontalRvBinding");
                return null;
            }
            abstractC1868qa = (AbstractC1868qa) interfaceC18964aM93084m;
        }
        RecyclerView recyclerView = abstractC1868qa.f8648B;
        recyclerView.getClass();
        C1571b.m8231p(recyclerView, new InterfaceC16571p() { // from class: om.q0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return MassiveDialActivity.m67701T(this.f87424a, abstractC1868qa, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: W */
    public static C20221e0 m67704W(MassiveDialActivity massiveDialActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        ClassifyClockDialResponse.C12363b.c cVar = (ClassifyClockDialResponse.C12363b.c) aVar.m93082k();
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
            ImageView imageView = abstractC1705ea.f7823A;
            imageView.getClass();
            String strM67091c = cVar.m67091c();
            InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
            C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(strM67091c), imageView);
            C1527h.m8089b(aVarM8114r, true);
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
            interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
            massiveDialActivity.m67731p0(abstractC1705ea, cVar, 1);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: X */
    public static boolean m67705X(MassiveDialActivity massiveDialActivity, String str, MessageDialog messageDialog, View view) {
        massiveDialActivity.m67726D0(str);
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public static C20221e0 m67706Y(MassiveDialActivity massiveDialActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        ClassifyClockDialResponse.C12363b.c cVar = (ClassifyClockDialResponse.C12363b.c) aVar.m93082k();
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
            ImageView imageView = abstractC1705ea.f7823A;
            imageView.getClass();
            String strM67091c = cVar.m67091c();
            InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
            C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(strM67091c), imageView);
            C1527h.m8089b(aVarM8114r, true);
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
            interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
            massiveDialActivity.m67731p0(abstractC1705ea, cVar, 2);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Z */
    public static void m67707Z(MassiveDialActivity massiveDialActivity, InterfaceC14925f interfaceC14925f) {
        interfaceC14925f.getClass();
        massiveDialActivity.m67732q0().m84445t0();
        interfaceC14925f.mo63864a();
    }

    /* JADX INFO: renamed from: a0 */
    public static C20221e0 m67708a0(final MassiveDialActivity massiveDialActivity, final AbstractC1868qa abstractC1868qa, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        int i10 = R.layout.item_list_dial;
        if (Modifier.isInterface(ClassifyClockDialResponse.C12363b.c.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(ClassifyClockDialResponse.C12363b.c.class), new C12499j(i10));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(ClassifyClockDialResponse.C12363b.c.class), new C12500k(i10));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: om.u0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return MassiveDialActivity.m67706Y(this.f87467a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.dial_iv, new InterfaceC16571p() { // from class: om.w0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return MassiveDialActivity.m67697P(this.f87474a, abstractC1868qa, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b0 */
    public static void m67709b0(MassiveDialActivity massiveDialActivity, ClassifyClockDialResponse.C12363b c12363b, View view) {
        massiveDialActivity.m67734t0(c12363b, 2);
    }

    /* JADX INFO: renamed from: c0 */
    public static void m67710c0(MassiveDialActivity massiveDialActivity, InterfaceC14925f interfaceC14925f) {
        interfaceC14925f.getClass();
        int iM99171i = C21275b0.f103086a.m99171i("dial_type", -1);
        if (iM99171i != -1) {
            massiveDialActivity.m67732q0().m84443r0(iM99171i);
        }
        interfaceC14925f.mo63864a();
    }

    /* JADX INFO: renamed from: d0 */
    public static C20221e0 m67711d0(final MassiveDialActivity massiveDialActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        final ClassifyClockDialResponse.C12363b c12363b = (ClassifyClockDialResponse.C12363b) aVar.m93082k();
        AbstractC1868qa abstractC1868qa = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1868qa.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1868qa)) {
                    objInvoke = null;
                }
                AbstractC1868qa abstractC1868qa2 = (AbstractC1868qa) objInvoke;
                aVar.m93086o(abstractC1868qa2);
                abstractC1868qa = abstractC1868qa2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1868qa = (AbstractC1868qa) (interfaceC18964aM93084m instanceof AbstractC1868qa ? interfaceC18964aM93084m : null);
        }
        if (abstractC1868qa != null) {
            abstractC1868qa.f8649C.setText(c12363b.m67084d());
            RecyclerView recyclerView = abstractC1868qa.f8648B;
            recyclerView.getClass();
            C1571b.m8230o(recyclerView, c12363b.m67085e());
            abstractC1868qa.f8647A.setVisibility(c12363b.m67085e().size() > 6 ? 0 : 8);
            abstractC1868qa.f8647A.setOnClickListener(new View.OnClickListener() { // from class: om.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MassiveDialActivity.m67709b0(this.f87387a, c12363b, view);
                }
            });
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: e0 */
    public static C20221e0 m67712e0(final MassiveDialActivity massiveDialActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: om.d1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(MassiveDialActivity.m67713f0((ClassifyClockDialResponse.C12363b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(ClassifyClockDialResponse.C12363b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(ClassifyClockDialResponse.C12363b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(ClassifyClockDialResponse.C12363b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93057S(new InterfaceC16571p() { // from class: om.e1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return MassiveDialActivity.m67703V(this.f87350a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93052N(new InterfaceC16567l() { // from class: om.f1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return MassiveDialActivity.m67694M(this.f87354a, (C19275e.a) obj);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: f0 */
    public static int m67713f0(ClassifyClockDialResponse.C12363b c12363b, int i10) {
        c12363b.getClass();
        return R.layout.item_nested_horizontal_rv;
    }

    /* JADX INFO: renamed from: g0 */
    public static void m67714g0(MassiveDialActivity massiveDialActivity, View view) {
        if (massiveDialActivity.m67732q0().m84448w0().getValue().intValue() != 0) {
            massiveDialActivity.m67732q0().m84439O0(0);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static void m67715h0(MassiveDialActivity massiveDialActivity, View view) {
        massiveDialActivity.m67725C0();
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12491b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12492c(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12493d(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12494e(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12495f(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12496g(null), 3, null);
    }

    /* JADX INFO: renamed from: s0 */
    private final void m67722s0() {
        if (!C19614g0.m93891Y("zrun", "google", true)) {
            getMBind().f9078A.setVisibility(8);
            return;
        }
        C16754g c16754gM83885k = new C16754g.a().m83885k();
        c16754gM83885k.getClass();
        getMBind().f9078A.m83911b(c16754gM83885k);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m67723A0() {
        getMBind().f9089L.m63882y(new InterfaceC15746e() { // from class: om.v0
            @Override // p461lj.InterfaceC15746e
            /* JADX INFO: renamed from: a */
            public final void mo1340a(InterfaceC14925f interfaceC14925f) {
                MassiveDialActivity.m67707Z(this.f87470a, interfaceC14925f);
            }
        }).mo63864a();
    }

    /* JADX INFO: renamed from: B0 */
    public final void m67724B0(final String str) {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.dial_setting)).setMessage(getString(R.string.dial_push_tip));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: om.x0
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return MassiveDialActivity.m67705X(this.f87484a, str, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: om.y0
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return MassiveDialActivity.m67702U((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: C0 */
    public final void m67725C0() {
        m67730o0();
        CustomDialog.show(new C12501l(R.layout.vip_pwd_dialog_layout)).setDialogLifecycleCallback(new C12502m()).setCancelable(true);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m67726D0(String str) {
        this.f70388i = CustomDialog.show(new C12503n(str, R.layout.progress_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m67727E0(int i10) {
        if (i10 == 0) {
            getMBind().f9084G.setSelected(true);
            getMBind().f9085H.setSelected(false);
            getMBind().f9082E.setVisibility(0);
            getMBind().f9087J.setVisibility(8);
            return;
        }
        if (i10 != 1) {
            return;
        }
        getMBind().f9084G.setSelected(false);
        getMBind().f9085H.setSelected(true);
        getMBind().f9082E.setVisibility(8);
        getMBind().f9087J.setVisibility(0);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m67728F0(boolean z10) {
        if (!z10) {
            getMBind().f9083F.setVisibility(8);
        } else {
            getMBind().f9083F.setVisibility(0);
            m67739y0();
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final void m67729J0(boolean z10) {
        if (z10) {
            getMBind().f9088K.setVisibility(8);
            getMBind().f9089L.setVisibility(0);
        } else {
            getMBind().f9088K.setVisibility(0);
            getMBind().f9089L.setVisibility(8);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_massive_dial;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.dial_gallery_title);
        string.getClass();
        Toolbar toolbar = getMBind().f9086I.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getWindow().addFlags(128);
        m67737w0();
        m67738x0();
        m67740z0();
        m67723A0();
        m67728F0(m67732q0().m84441o0());
        observeViewModel();
        m67722s0();
        m67732q0().m84444s0();
        C17762r.f90892k1.m86958a().m86864c2();
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12490a(null), 3, null);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m67730o0() {
        if (this.f70389j == null) {
            this.f70389j = Integer.valueOf(getWindow().getAttributes().softInputMode);
        }
        getWindow().setSoftInputMode(48);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        m67736v0();
        super.onDestroy();
    }

    /* JADX INFO: renamed from: p0 */
    public final void m67731p0(AbstractC1705ea abstractC1705ea, ClassifyClockDialResponse.C12363b.c cVar, int i10) {
        C16935i1 c16935i1 = C16935i1.f87367a;
        if (!c16935i1.m84335c()) {
            abstractC1705ea.f7824B.setVisibility(8);
            return;
        }
        boolean zM84334b = c16935i1.m84334b(c16935i1.m84336d(cVar.m67089a()), i10);
        abstractC1705ea.f7824B.setVisibility(0);
        abstractC1705ea.f7824B.setText(getString(zM84334b ? R.string.dial_installed : R.string.dial_not_install));
        abstractC1705ea.f7824B.setTextColor(getColor(zM84334b ? R.color.theme_color : R.color.black));
    }

    /* JADX INFO: renamed from: q0 */
    public final C16989x1 m67732q0() {
        return (C16989x1) this.f70387h.getValue();
    }

    /* JADX INFO: renamed from: r0 */
    public final void m67733r0() {
        getMBind().f9079B.setOnClickListener(new View.OnClickListener() { // from class: om.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MassiveDialActivity.m67715h0(this.f87382a, view);
            }
        });
    }

    /* JADX INFO: renamed from: t0 */
    public final void m67734t0(ClassifyClockDialResponse.C12363b c12363b, int i10) {
        C19531e c19531eM93738z = C17709h.m86336c("/app/MassiveDialMoreActivity").m93738z("categoryName", c12363b.m67084d());
        AbstractC16581b.a aVar = AbstractC16581b.f86297d;
        List<ClassifyClockDialResponse.C12363b.c> listM67085e = c12363b.m67085e();
        aVar.m83166d();
        C19531e.m93722s(c19531eM93738z.m93738z("dataListJson", aVar.m83164b(new C16272f(ClassifyClockDialResponse.C12363b.c.Companion.serializer()), listM67085e)).m93735w("platform", i10), null, null, 3, null);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m67735u0(ClassifyClockDialResponse.C12363b.c cVar, int i10, String str) {
        C16935i1 c16935i1 = C16935i1.f87367a;
        if (c16935i1.m84335c()) {
            String strM93900c1 = i10 == 2 ? C19614g0.m93900c1(c16935i1.m84336d(cVar.m67089a()), JNISearchConst.LAYER_ID_DIVIDER, null, 2, null) : c16935i1.m84336d(cVar.m67089a());
            C19531e.m93722s(C17709h.m86336c("/app/DialDetailActivity").m93738z("img", cVar.m67091c()).m93738z("bin", cVar.m67089a()).m93735w("binSize", cVar.m67090b()).m93738z("dialId", strM93900c1).m93735w("platform", i10).m93738z("categoryName", str).m93733u("installed", c16935i1.m84334b(strM93900c1, i10)), null, null, 3, null);
        } else {
            m67724B0(cVar.m67089a());
            m67732q0().m84438J0(cVar.m67091c());
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m67736v0() {
        Integer num = this.f70389j;
        if (num != null) {
            getWindow().setSoftInputMode(num.intValue());
            this.f70389j = null;
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m67737w0() {
        RecyclerView recyclerView = getMBind().f9081D;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: om.c1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return MassiveDialActivity.m67712e0(this.f87343a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    public final void m67738x0() {
        getMBind().f9082E.m63882y(new InterfaceC15746e() { // from class: om.k0
            @Override // p461lj.InterfaceC15746e
            /* JADX INFO: renamed from: a */
            public final void mo1340a(InterfaceC14925f interfaceC14925f) {
                MassiveDialActivity.m67710c0(this.f87372a, interfaceC14925f);
            }
        }).mo63864a();
    }

    /* JADX INFO: renamed from: y0 */
    public final void m67739y0() {
        getMBind().f9084G.setSelected(true);
        getMBind().f9085H.setSelected(false);
        getMBind().f9084G.setOnClickListener(new View.OnClickListener() { // from class: om.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MassiveDialActivity.m67714g0(this.f87309a, view);
            }
        });
        getMBind().f9085H.setOnClickListener(new View.OnClickListener() { // from class: om.b1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MassiveDialActivity.m67693K(this.f87312a, view);
            }
        });
    }

    /* JADX INFO: renamed from: z0 */
    public final void m67740z0() {
        RecyclerView recyclerView = getMBind().f9090M;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: om.z0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return MassiveDialActivity.m67696O(this.f87552a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        m67733r0();
    }
}
