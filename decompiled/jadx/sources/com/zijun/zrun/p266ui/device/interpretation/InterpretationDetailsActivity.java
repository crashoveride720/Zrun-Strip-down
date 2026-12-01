package com.zijun.zrun.p266ui.device.interpretation;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1817mb;
import bm.AbstractC1833o1;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.interpretation.InterpretationDetailsActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import nl.C16517p;
import nl.C16518q;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import pm.C17515y;

/* JADX INFO: loaded from: classes5.dex */
public final class InterpretationDetailsActivity extends AbstractActivityC12349a<AbstractC1833o1> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70830h = new C1066y0(C15512k0.m79893b(C17515y.class), new C12558i(this), new C12557h(this), new C12559j(null, this));

    /* JADX INFO: renamed from: i */
    public C19275e f70831i;

    /* JADX INFO: renamed from: j */
    public long f70832j;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$observeViewModel$1", m71961f = "InterpretationDetailsActivity.kt", m71962l = {95}, m71963m = "invokeSuspend")
    public static final class C12550a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70833h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterpretationDetailsActivity f70835a;

            public a(InterpretationDetailsActivity interpretationDetailsActivity) {
                this.f70835a = interpretationDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16517p c16517p, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (c16517p != null) {
                    InterpretationDetailsActivity interpretationDetailsActivity = this.f70835a;
                    interpretationDetailsActivity.getMBind().f8493G.setText(c16517p.m83047g());
                    C15836a.f84054a.m80962q(interpretationDetailsActivity.getTAG()).mo80953a("更新标题: " + c16517p.m83047g(), new Object[0]);
                }
                return C20221e0.f100007a;
            }
        }

        public C12550a(InterfaceC2014e<? super C12550a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationDetailsActivity.this.new C12550a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12550a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70833h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C16517p> interfaceC2041k0M85509g0 = InterpretationDetailsActivity.this.m68065T().m85509g0();
                a aVar = new a(InterpretationDetailsActivity.this);
                this.f70833h = 1;
                if (interfaceC2041k0M85509g0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$observeViewModel$2", m71961f = "InterpretationDetailsActivity.kt", m71962l = {105}, m71963m = "invokeSuspend")
    public static final class C12551b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70836h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterpretationDetailsActivity f70838a;

            public a(InterpretationDetailsActivity interpretationDetailsActivity) {
                this.f70838a = interpretationDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (str.length() > 0) {
                    this.f70838a.getMBind().f8492F.setText(str);
                    C15836a.f84054a.m80962q(this.f70838a.getTAG()).mo80953a("更新时间: " + str, new Object[0]);
                }
                return C20221e0.f100007a;
            }
        }

        public C12551b(InterfaceC2014e<? super C12551b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationDetailsActivity.this.new C12551b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12551b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70836h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M85507e0 = InterpretationDetailsActivity.this.m68065T().m85507e0();
                a aVar = new a(InterpretationDetailsActivity.this);
                this.f70836h = 1;
                if (interfaceC2041k0M85507e0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$observeViewModel$3", m71961f = "InterpretationDetailsActivity.kt", m71962l = {115}, m71963m = "invokeSuspend")
    public static final class C12552c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70839h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterpretationDetailsActivity f70841a;

            public a(InterpretationDetailsActivity interpretationDetailsActivity) {
                this.f70841a = interpretationDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16518q> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C19275e c19275e = this.f70841a.f70831i;
                if (c19275e == null) {
                    C15526s.m79949m("adapter");
                    c19275e = null;
                }
                c19275e.m93064a0(list);
                C15836a.f84054a.m80962q(this.f70841a.getTAG()).mo80953a("更新字幕列表: " + list.size() + "条", new Object[0]);
                return C20221e0.f100007a;
            }
        }

        public C12552c(InterfaceC2014e<? super C12552c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationDetailsActivity.this.new C12552c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12552c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70839h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16518q>> interfaceC2041k0M85511i0 = InterpretationDetailsActivity.this.m68065T().m85511i0();
                a aVar = new a(InterpretationDetailsActivity.this);
                this.f70839h = 1;
                if (interfaceC2041k0M85511i0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$setupAudioPlayer$2", m71961f = "InterpretationDetailsActivity.kt", m71962l = {134}, m71963m = "invokeSuspend")
    public static final class C12553d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70842h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterpretationDetailsActivity f70844a;

            public a(InterpretationDetailsActivity interpretationDetailsActivity) {
                this.f70844a = interpretationDetailsActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68073a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70844a.m68069X(z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68073a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12553d(InterfaceC2014e<? super C12553d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationDetailsActivity.this.new C12553d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12553d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70842h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M85514l0 = InterpretationDetailsActivity.this.m68065T().m85514l0();
                a aVar = new a(InterpretationDetailsActivity.this);
                this.f70842h = 1;
                if (interfaceC2041k0M85514l0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$setupAudioPlayer$3", m71961f = "InterpretationDetailsActivity.kt", m71962l = {141}, m71963m = "invokeSuspend")
    public static final class C12554e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70845h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterpretationDetailsActivity f70847a;

            public a(InterpretationDetailsActivity interpretationDetailsActivity) {
                this.f70847a = interpretationDetailsActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68074a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70847a.getMBind().f8488B.setProgress(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68074a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12554e(InterfaceC2014e<? super C12554e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationDetailsActivity.this.new C12554e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12554e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70845h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M85510h0 = InterpretationDetailsActivity.this.m68065T().m85510h0();
                a aVar = new a(InterpretationDetailsActivity.this);
                this.f70845h = 1;
                if (interfaceC2041k0M85510h0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$setupAudioPlayer$4", m71961f = "InterpretationDetailsActivity.kt", m71962l = {148}, m71963m = "invokeSuspend")
    public static final class C12555f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70848h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterpretationDetailsActivity f70850a;

            public a(InterpretationDetailsActivity interpretationDetailsActivity) {
                this.f70850a = interpretationDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70850a.getMBind().f8495I.setText(str);
                return C20221e0.f100007a;
            }
        }

        public C12555f(InterfaceC2014e<? super C12555f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationDetailsActivity.this.new C12555f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12555f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70848h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M85508f0 = InterpretationDetailsActivity.this.m68065T().m85508f0();
                a aVar = new a(InterpretationDetailsActivity.this);
                this.f70848h = 1;
                if (interfaceC2041k0M85508f0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$setupAudioPlayer$5", m71961f = "InterpretationDetailsActivity.kt", m71962l = {155}, m71963m = "invokeSuspend")
    public static final class C12556g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70851h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterpretationDetailsActivity f70853a;

            public a(InterpretationDetailsActivity interpretationDetailsActivity) {
                this.f70853a = interpretationDetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70853a.getMBind().f8496J.setText(str);
                return C20221e0.f100007a;
            }
        }

        public C12556g(InterfaceC2014e<? super C12556g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationDetailsActivity.this.new C12556g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12556g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70851h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M85512j0 = InterpretationDetailsActivity.this.m68065T().m85512j0();
                a aVar = new a(InterpretationDetailsActivity.this);
                this.f70851h = 1;
                if (interfaceC2041k0M85512j0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$h */
    public static final class C12557h extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70854f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12557h(ActivityC12919j activityC12919j) {
            super(0);
            this.f70854f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70854f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$i */
    public static final class C12558i extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70855f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12558i(ActivityC12919j activityC12919j) {
            super(0);
            this.f70855f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70855f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationDetailsActivity$j */
    public static final class C12559j extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70856f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70857g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12559j(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70856f = interfaceC16556a;
            this.f70857g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70856f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70857g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m68057K(C16518q c16518q, int i10) {
        c16518q.getClass();
        return R.layout.item_subtitle;
    }

    /* JADX INFO: renamed from: M */
    public static void m68058M(InterpretationDetailsActivity interpretationDetailsActivity, View view) {
        interpretationDetailsActivity.finish();
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m68059N(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        AbstractC1817mb abstractC1817mb = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1817mb.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1817mb)) {
                    objInvoke = null;
                }
                AbstractC1817mb abstractC1817mb2 = (AbstractC1817mb) objInvoke;
                aVar.m93086o(abstractC1817mb2);
                abstractC1817mb = abstractC1817mb2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1817mb = (AbstractC1817mb) (interfaceC18964aM93084m instanceof AbstractC1817mb ? interfaceC18964aM93084m : null);
        }
        if (abstractC1817mb != null) {
            C16518q c16518q = (C16518q) aVar.m93082k();
            abstractC1817mb.f8428B.setText(c16518q.m83051d());
            abstractC1817mb.f8430D.setText(c16518q.m83053f());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static void m68060O(InterpretationDetailsActivity interpretationDetailsActivity, View view) {
        interpretationDetailsActivity.m68065T().m85518p0();
        C15836a.f84054a.m80962q(interpretationDetailsActivity.getTAG()).mo80953a("点击播放按钮", new Object[0]);
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m68061P(C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: pm.w
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(InterpretationDetailsActivity.m68057K((C16518q) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16518q.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16518q.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16518q.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: pm.x
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return InterpretationDetailsActivity.m68059N((C19275e.a) obj);
            }
        });
        return C20221e0.f100007a;
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12550a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12551b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12552c(null), 3, null);
    }

    /* JADX INFO: renamed from: T */
    public final C17515y m68065T() {
        return (C17515y) this.f70830h.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final void m68066U() {
        RecyclerView recyclerView = getMBind().f8491E;
        recyclerView.getClass();
        this.f70831i = C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: pm.v
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return InterpretationDetailsActivity.m68061P((C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: V */
    public final void m68067V(long j10) {
        this.f70832j = j10;
    }

    /* JADX INFO: renamed from: W */
    public final void m68068W() {
        getMBind().f8489C.setOnClickListener(new View.OnClickListener() { // from class: pm.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterpretationDetailsActivity.m68060O(this.f89282a, view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12553d(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12554e(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12555f(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12556g(null), 3, null);
    }

    /* JADX INFO: renamed from: X */
    public final void m68069X(boolean z10) {
        if (z10) {
            getMBind().f8489C.setImageResource(R.mipmap.stop_play_icon);
        } else {
            getMBind().f8489C.setImageResource(R.mipmap.start_play_icon);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_interpretation_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Toolbar toolbar = getMBind().f8494H.f8961D;
        toolbar.getClass();
        m66921J("", toolbar);
        getMBind().f8494H.f8958A.setVisibility(0);
        getMBind().f8494H.f8958A.setImageResource(R.mipmap.historical_icon);
        getMBind().f8494H.f8958A.setOnClickListener(new View.OnClickListener() { // from class: pm.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterpretationDetailsActivity.m68058M(this.f89281a, view);
            }
        });
        m68065T().m85513k0(this);
        m68066U();
        observeViewModel();
        m68068W();
        m68065T().m85515m0(this.f70832j);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("初始化完成，historyId=" + this.f70832j, new Object[0]);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m68065T().m85516n0();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("Activity销毁，停止播放", new Object[0]);
    }
}
