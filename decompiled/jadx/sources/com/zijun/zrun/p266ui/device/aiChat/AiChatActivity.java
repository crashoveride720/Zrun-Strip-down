package com.zijun.zrun.p266ui.device.aiChat;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1750i;
import bm.AbstractC1789ka;
import bm.AbstractC1816ma;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.p057b.C3582i;
import com.kongzue.dialogx.dialogs.PopMenu;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.OnMenuItemClickListener;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.aiChat.AiChatActivity;
import fm.C13763q;
import fm.EnumC13764r;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import ml.InterfaceC16071g1;
import nl.C16509h;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p288dl.AbstractC13147a;
import p288dl.C13150d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p409j8.C14783e;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p585ql.C17719b;
import p585ql.C17726d0;
import p585ql.C17762r;
import p585ql.EnumC17729e0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20802q;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class AiChatActivity extends AbstractActivityC12349a<AbstractC1750i> {

    /* JADX INFO: renamed from: o */
    public static final C12375a f69773o = new C12375a(null);

    /* JADX INFO: renamed from: i */
    public int f69775i;

    /* JADX INFO: renamed from: k */
    public InterfaceC20820b2 f69777k;

    /* JADX INFO: renamed from: l */
    public boolean f69778l;

    /* JADX INFO: renamed from: m */
    public float f69779m;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f69774h = new C1066y0(C15512k0.m79893b(C12388a.class), new C12385k(this), new C12384j(this), new C12386l(null, this));

    /* JADX INFO: renamed from: j */
    public EnumC13764r f69776j = EnumC13764r.TEXT;

    /* JADX INFO: renamed from: n */
    public final InterfaceC20227i f69780n = C20228j.m95603a(new InterfaceC16556a() { // from class: fm.a
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return Float.valueOf(AiChatActivity.m67165P(this.f76643a));
        }
    });

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$init$2", m71961f = "AiChatActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12376b extends AbstractC13442m implements InterfaceC16571p<C20221e0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69781h;

        public C12376b(InterfaceC2014e<? super C12376b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiChatActivity.this.new C12376b(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f69781h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(AiChatActivity.this.getTAG()).mo80953a("收到关闭事件，关闭InterpretationActivity", new Object[0]);
            AiChatActivity.this.finish();
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C20221e0 c20221e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12376b) create(c20221e0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$init$3", m71961f = "AiChatActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12377c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69783h;

        public C12377c(InterfaceC2014e<? super C12377c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C12377c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12377c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f69783h == 0) {
                C20234p.m95621b(obj);
                return C20221e0.f100007a;
            }
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$init$5", m71961f = "AiChatActivity.kt", m71962l = {198}, m71963m = "invokeSuspend")
    public static final class C12378d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69784h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$init$5$1", m71961f = "AiChatActivity.kt", m71962l = {199}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69786h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AiChatActivity f69787i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$d$a$a, reason: collision with other inner class name */
            public static final class C21577a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AiChatActivity f69788a;

                public C21577a(AiChatActivity aiChatActivity) {
                    this.f69788a = aiChatActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(List<C16509h> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    C15836a.f84054a.m80962q(this.f69788a.getTAG()).mo80953a("收到消息列表更新，消息数量: " + list.size(), new Object[0]);
                    RecyclerView recyclerView = this.f69788a.getMBind().f8078F;
                    recyclerView.getClass();
                    C1571b.m8230o(recyclerView, list);
                    if (!list.isEmpty()) {
                        this.f69788a.getMBind().f8078F.scrollToPosition(0);
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiChatActivity aiChatActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69787i = aiChatActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69787i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69786h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2026d<List<C16509h>> interfaceC2026dM67217V = this.f69787i.m67188l0().m67217V();
                    C21577a c21577a = new C21577a(this.f69787i);
                    this.f69786h = 1;
                    if (interfaceC2026dM67217V.mo1397a(c21577a, this) == objM10689f) {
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

        public C12378d(InterfaceC2014e<? super C12378d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiChatActivity.this.new C12378d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12378d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69784h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AiChatActivity aiChatActivity = AiChatActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(aiChatActivity, null);
                this.f69784h = 1;
                if (C1030g0.m5278b(aiChatActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$observeAIChatEvents$1", m71961f = "AiChatActivity.kt", m71962l = {633}, m71963m = "invokeSuspend")
    public static final class C12379e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69789h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$e$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$observeAIChatEvents$1$1", m71961f = "AiChatActivity.kt", m71962l = {634}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69791h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AiChatActivity f69792i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$e$a$a, reason: collision with other inner class name */
            public static final class C21578a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AiChatActivity f69793a;

                public C21578a(AiChatActivity aiChatActivity) {
                    this.f69793a = aiChatActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC13147a abstractC13147a, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (abstractC13147a instanceof AbstractC13147a.k) {
                        WaitDialog.show(this.f69793a.getString(R.string.ai_thinking_prompt));
                        this.f69793a.m67198v0();
                    } else if (abstractC13147a instanceof AbstractC13147a.b) {
                        WaitDialog.dismiss();
                        this.f69793a.m67198v0();
                        AiChatActivity.m67180g0(this.f69793a, ((AbstractC13147a.b) abstractC13147a).m70587a(), null, 2, null);
                    } else if ((abstractC13147a instanceof AbstractC13147a.a) || (abstractC13147a instanceof AbstractC13147a.d)) {
                        WaitDialog.dismiss();
                        this.f69793a.m67185i0();
                    } else if (abstractC13147a instanceof AbstractC13147a.c) {
                        WaitDialog.dismiss();
                        this.f69793a.m67185i0();
                        PopTip.show(((AbstractC13147a.c) abstractC13147a).m70588a()).iconError();
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiChatActivity aiChatActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69792i = aiChatActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69792i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69791h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<AbstractC13147a> interfaceC2021a0M70626v = C13150d.f73859s.m70631a().m70626v();
                    C21578a c21578a = new C21578a(this.f69792i);
                    this.f69791h = 1;
                    if (interfaceC2021a0M70626v.mo1397a(c21578a, this) == objM10689f) {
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

        public C12379e(InterfaceC2014e<? super C12379e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiChatActivity.this.new C12379e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12379e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69789h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AiChatActivity aiChatActivity = AiChatActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(aiChatActivity, null);
                this.f69789h = 1;
                if (C1030g0.m5278b(aiChatActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$observeConversationState$1", m71961f = "AiChatActivity.kt", m71962l = {474}, m71963m = "invokeSuspend")
    public static final class C12380f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69794h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$observeConversationState$1$1", m71961f = "AiChatActivity.kt", m71962l = {475}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69796h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AiChatActivity f69797i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$f$a$a, reason: collision with other inner class name */
            public static final class C21579a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AiChatActivity f69798a;

                public C21579a(AiChatActivity aiChatActivity) {
                    this.f69798a = aiChatActivity;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67206a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f69798a.m67202z0(z10);
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67206a(((Boolean) obj).booleanValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiChatActivity aiChatActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69797i = aiChatActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69797i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69796h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Boolean> interfaceC2041k0M67220Y = this.f69797i.m67188l0().m67220Y();
                    C21579a c21579a = new C21579a(this.f69797i);
                    this.f69796h = 1;
                    if (interfaceC2041k0M67220Y.mo1397a(c21579a, this) == objM10689f) {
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

        public C12380f(InterfaceC2014e<? super C12380f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiChatActivity.this.new C12380f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12380f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69794h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AiChatActivity aiChatActivity = AiChatActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(aiChatActivity, null);
                this.f69794h = 1;
                if (C1030g0.m5278b(aiChatActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$observeConversationState$2", m71961f = "AiChatActivity.kt", m71962l = {482}, m71963m = "invokeSuspend")
    public static final class C12381g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69799h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$g$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$observeConversationState$2$1", m71961f = "AiChatActivity.kt", m71962l = {483}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69801h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AiChatActivity f69802i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$g$a$a, reason: collision with other inner class name */
            public static final class C21580a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AiChatActivity f69803a;

                public C21580a(AiChatActivity aiChatActivity) {
                    this.f69803a = aiChatActivity;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67207a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f69803a.m67181A0();
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67207a(((Boolean) obj).booleanValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiChatActivity aiChatActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69802i = aiChatActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69802i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69801h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Boolean> interfaceC2041k0M70628x = C13150d.f73859s.m70631a().m70628x();
                    C21580a c21580a = new C21580a(this.f69802i);
                    this.f69801h = 1;
                    if (interfaceC2041k0M70628x.mo1397a(c21580a, this) == objM10689f) {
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

        public C12381g(InterfaceC2014e<? super C12381g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiChatActivity.this.new C12381g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12381g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69799h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AiChatActivity aiChatActivity = AiChatActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(aiChatActivity, null);
                this.f69799h = 1;
                if (C1030g0.m5278b(aiChatActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$observeSendState$1", m71961f = "AiChatActivity.kt", m71962l = {496}, m71963m = "invokeSuspend")
    public static final class C12382h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69804h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$h$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$observeSendState$1$1", m71961f = "AiChatActivity.kt", m71962l = {497}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69806h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AiChatActivity f69807i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$h$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$observeSendState$1$1$1", m71961f = "AiChatActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21581a extends AbstractC13442m implements InterfaceC16571p<AbstractC12389b, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69808h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f69809i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ AiChatActivity f69810j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21581a(AiChatActivity aiChatActivity, InterfaceC2014e<? super C21581a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69810j = aiChatActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    C21581a c21581a = new C21581a(this.f69810j, interfaceC2014e);
                    c21581a.f69809i = obj;
                    return c21581a;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    AbstractC12389b abstractC12389b = (AbstractC12389b) this.f69809i;
                    C2524c.m10689f();
                    if (this.f69808h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    if (abstractC12389b instanceof AbstractC12389b.c) {
                        this.f69810j.getMBind().f8076D.setEnabled(false);
                        this.f69810j.getMBind().f8076D.setAlpha(0.5f);
                    } else if (abstractC12389b instanceof AbstractC12389b.a) {
                        PopTip.show(((AbstractC12389b.a) abstractC12389b).m67225a());
                        this.f69810j.getMBind().f8076D.setEnabled(true);
                        this.f69810j.getMBind().f8076D.setAlpha(1.0f);
                    } else {
                        this.f69810j.getMBind().f8076D.setEnabled(true);
                        this.f69810j.getMBind().f8076D.setAlpha(1.0f);
                    }
                    return C20221e0.f100007a;
                }

                @Override // no.InterfaceC16571p
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(AbstractC12389b abstractC12389b, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21581a) create(abstractC12389b, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiChatActivity aiChatActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69807i = aiChatActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69807i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69806h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<AbstractC12389b> interfaceC2041k0M67218W = this.f69807i.m67188l0().m67218W();
                    C21581a c21581a = new C21581a(this.f69807i, null);
                    this.f69806h = 1;
                    if (C2030f.m8702h(interfaceC2041k0M67218W, c21581a, this) == objM10689f) {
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

        public C12382h(InterfaceC2014e<? super C12382h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiChatActivity.this.new C12382h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12382h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69804h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AiChatActivity aiChatActivity = AiChatActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(aiChatActivity, null);
                this.f69804h = 1;
                if (C1030g0.m5278b(aiChatActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$setupDeleteLongClick$longClickListener$1$1$1", m71961f = "AiChatActivity.kt", m71962l = {727}, m71963m = "invokeSuspend")
    public static final class C12383i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69811h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C16509h f69812i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AiChatActivity f69813j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f69814k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12383i(C16509h c16509h, AiChatActivity aiChatActivity, int i10, InterfaceC2014e<? super C12383i> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f69812i = c16509h;
            this.f69813j = aiChatActivity;
            this.f69814k = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C12383i(this.f69812i, this.f69813j, this.f69814k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12383i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69811h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC16071g1 interfaceC16071g1Mo66938l = C17726d0.f90531a.m86442b().mo66938l();
                int iM82988h = this.f69812i.m82988h();
                String strM82984d = this.f69812i.m82984d();
                this.f69811h = 1;
                obj = interfaceC16071g1Mo66938l.mo81835b(iM82988h, strM82984d, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (((Number) obj).intValue() > 0) {
                RecyclerView recyclerView = this.f69813j.getMBind().f8078F;
                recyclerView.getClass();
                C1571b.m8223h(recyclerView).remove(this.f69814k);
                RecyclerView.AbstractC1126h adapter = this.f69813j.getMBind().f8078F.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemRemoved(this.f69814k);
                }
                C15836a.f84054a.m80962q(this.f69813j.getTAG()).mo80953a("删除消息成功", new Object[0]);
            } else {
                C15836a.f84054a.m80962q(this.f69813j.getTAG()).mo80953a("删除消息失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$j */
    public static final class C12384j extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f69815f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12384j(ActivityC12919j activityC12919j) {
            super(0);
            this.f69815f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f69815f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$k */
    public static final class C12385k extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f69816f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12385k(ActivityC12919j activityC12919j) {
            super(0);
            this.f69816f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f69816f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$l */
    public static final class C12386l extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f69817f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f69818g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12386l(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f69817f = interfaceC16556a;
            this.f69818g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f69817f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f69818g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$startAIResponseTimeout$1", m71961f = "AiChatActivity.kt", m71962l = {609, 612}, m71963m = "invokeSuspend")
    public static final class C12387m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69819h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$m$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.aiChat.AiChatActivity$startAIResponseTimeout$1$1", m71961f = "AiChatActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69821h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AiChatActivity f69822i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AiChatActivity aiChatActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69822i = aiChatActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69822i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f69821h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                WaitDialog.dismiss();
                PopTip.show("AI响应超时，请重试").iconError();
                this.f69822i.m67188l0().m67222a0();
                return C20221e0.f100007a;
            }
        }

        public C12387m(InterfaceC2014e<? super C12387m> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AiChatActivity.this.new C12387m(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12387m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
        
            if (p766yo.C20842g.m97842g(r6, r1, r5) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69819h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f69819h = 1;
                if (C20917x0.m98062a(60000L, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
            C15836a.f84054a.m80962q(AiChatActivity.this.getTAG()).mo80959n("AI响应超时，自动重置状态", new Object[0]);
            AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
            a aVar = new a(AiChatActivity.this, null);
            this.f69819h = 2;
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m67161K(C16509h c16509h, int i10) {
        c16509h.getClass();
        return c16509h.m82988h() == 0 ? R.layout.item_msg_left : R.layout.item_msg_right;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0018, code lost:
    
        if (r0 != 3) goto L13;
     */
    /* JADX INFO: renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m67162M(AiChatActivity aiChatActivity, final TextView textView, CardView cardView, View view, MotionEvent motionEvent) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
        ViewPropertyAnimator duration3;
        if (aiChatActivity.f69776j == EnumC13764r.VOICE) {
            int action = motionEvent.getAction();
            if (action == 0) {
                ViewParent parent = view.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                aiChatActivity.f69779m = motionEvent.getRawY();
                aiChatActivity.f69778l = true;
                aiChatActivity.m67197u0();
                return true;
            }
            if (action == 1) {
                ViewParent parent2 = view.getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                }
                if (aiChatActivity.f69779m - motionEvent.getRawY() > aiChatActivity.m67187k0()) {
                    C15836a.f84054a.m80962q(aiChatActivity.getTAG()).mo80953a("录音已取消", new Object[0]);
                } else {
                    C15836a.f84054a.m80962q(aiChatActivity.getTAG()).mo80953a("录音完成", new Object[0]);
                }
                aiChatActivity.f69778l = false;
                aiChatActivity.m67189m0();
                if (textView != null) {
                    textView.setVisibility(4);
                    textView.setAlpha(LlmConfig.TEMPERATURE_MIN);
                }
                if (cardView != null) {
                    cardView.setScaleX(1.0f);
                    cardView.setScaleY(1.0f);
                }
            } else if (action == 2) {
                if (aiChatActivity.f69779m - motionEvent.getRawY() > aiChatActivity.m67187k0()) {
                    if (textView != null) {
                        textView.setVisibility(0);
                        textView.setAlpha(1.0f);
                    }
                    if (cardView != null && (viewPropertyAnimatorAnimate3 = cardView.animate()) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorAnimate3.scaleX(0.9f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(0.9f)) != null && (duration3 = viewPropertyAnimatorScaleY2.setDuration(150L)) != null) {
                        duration3.start();
                        return true;
                    }
                } else {
                    if (textView != null && (viewPropertyAnimatorAnimate2 = textView.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(LlmConfig.TEMPERATURE_MIN)) != null && (duration2 = viewPropertyAnimatorAlpha.setDuration(150L)) != null && (viewPropertyAnimatorWithEndAction = duration2.withEndAction(new Runnable() { // from class: fm.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            AiChatActivity.m67170U(textView);
                        }
                    })) != null) {
                        viewPropertyAnimatorWithEndAction.start();
                    }
                    if (cardView != null && (viewPropertyAnimatorAnimate = cardView.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(150L)) != null) {
                        duration.start();
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m67163N(AiChatActivity aiChatActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C14783e.m76621a(((C16509h) aVar.m93082k()).m82989i());
        PopTip.show(aiChatActivity.getString(R.string.ai_copied)).iconSuccess();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m67164O(final AiChatActivity aiChatActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: fm.l
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AiChatActivity.m67161K((C16509h) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16509h.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16509h.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16509h.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: fm.m
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AiChatActivity.m67172W(this.f76658a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.copy_iv, new InterfaceC16571p() { // from class: fm.n
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AiChatActivity.m67163N(this.f76659a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static float m67165P(AiChatActivity aiChatActivity) {
        return 100 * aiChatActivity.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: Q */
    public static void m67166Q(AiChatActivity aiChatActivity, View view) {
        aiChatActivity.m67199w0();
    }

    /* JADX INFO: renamed from: R */
    public static void m67167R(View view, VoiceWaveView voiceWaveView) {
        view.setVisibility(8);
        if (voiceWaveView != null) {
            voiceWaveView.m67212d();
        }
        if (voiceWaveView != null) {
            voiceWaveView.m67210b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX INFO: renamed from: S */
    public static boolean m67168S(View view, AiChatActivity aiChatActivity, PopMenu popMenu, CharSequence charSequence, int i10) {
        int iIntValue;
        if (i10 == 0) {
            Context context = view.getContext();
            AiChatActivity aiChatActivity2 = context instanceof AiChatActivity ? (AiChatActivity) context : null;
            if (aiChatActivity2 == null) {
                iIntValue = -1;
            } else {
                RecyclerView.AbstractC1122d0 abstractC1122d0FindContainingViewHolder = aiChatActivity2.getMBind().f8078F.findContainingViewHolder(view);
                Integer numValueOf = abstractC1122d0FindContainingViewHolder != null ? Integer.valueOf(abstractC1122d0FindContainingViewHolder.getAdapterPosition()) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = -1;
                }
            }
            if (iIntValue != -1) {
                RecyclerView recyclerView = aiChatActivity.getMBind().f8078F;
                recyclerView.getClass();
                List<Object> listM8222g = C1571b.m8222g(recyclerView);
                listM8222g.getClass();
                Object obj = listM8222g.get(iIntValue);
                obj.getClass();
                C16509h c16509h = (C16509h) obj;
                C15836a.f84054a.m80962q(aiChatActivity.getTAG()).mo80953a("删除消息：" + c16509h, new Object[0]);
                C20852i.m97865d(C1049q.m5330a(aiChatActivity), null, null, new C12383i(c16509h, aiChatActivity, iIntValue, null), 3, null);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: T */
    public static void m67169T(AiChatActivity aiChatActivity, View view) {
        String string;
        String string2;
        if (aiChatActivity.m67188l0().m67220Y().getValue().booleanValue()) {
            aiChatActivity.m67188l0().m67222a0();
            WaitDialog.dismiss();
            aiChatActivity.m67185i0();
            return;
        }
        Editable text = aiChatActivity.getMBind().f8074B.getText();
        if (text == null || (string2 = text.toString()) == null || (string = C19614g0.m93920m1(string2).toString()) == null) {
            string = "";
        }
        if (string.length() <= 0) {
            PopTip.show(aiChatActivity.getString(R.string.ai_input_no_prompt));
            return;
        }
        if (!aiChatActivity.m67188l0().m67221Z(string)) {
            PopTip.show("消息发送失败，请稍后重试");
            return;
        }
        Editable text2 = aiChatActivity.getMBind().f8074B.getText();
        if (text2 != null) {
            text2.clear();
        }
        aiChatActivity.hideKeyboard();
        C20221e0 c20221e0 = C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    public static void m67170U(TextView textView) {
        textView.setVisibility(4);
    }

    /* JADX INFO: renamed from: V */
    public static void m67171V(AiChatActivity aiChatActivity, View view) {
        aiChatActivity.m67201y0();
    }

    /* JADX INFO: renamed from: W */
    public static C20221e0 m67172W(AiChatActivity aiChatActivity, C19275e.a aVar) throws IllegalAccessException, InvocationTargetException {
        AbstractC1816ma abstractC1816ma;
        AbstractC1789ka abstractC1789ka;
        aVar.getClass();
        int itemViewType = aVar.getItemViewType();
        if (itemViewType == R.layout.item_msg_left) {
            if (aVar.m93084m() == null) {
                Object objInvoke = AbstractC1789ka.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (objInvoke == null) {
                    C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemMsgLeftBinding");
                    return null;
                }
                abstractC1789ka = (AbstractC1789ka) objInvoke;
                aVar.m93086o(abstractC1789ka);
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                if (interfaceC18964aM93084m == null) {
                    C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemMsgLeftBinding");
                    return null;
                }
                abstractC1789ka = (AbstractC1789ka) interfaceC18964aM93084m;
            }
            abstractC1789ka.mo8432Q((C16509h) aVar.m93082k());
            View view = aVar.itemView;
            view.getClass();
            TextView textView = abstractC1789ka.f8294D;
            textView.getClass();
            ImageView imageView = abstractC1789ka.f8291A;
            imageView.getClass();
            aiChatActivity.m67194r0(view, textView, imageView);
        } else if (itemViewType == R.layout.item_msg_right) {
            if (aVar.m93084m() == null) {
                Object objInvoke2 = AbstractC1816ma.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (objInvoke2 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemMsgRightBinding");
                    return null;
                }
                abstractC1816ma = (AbstractC1816ma) objInvoke2;
                aVar.m93086o(abstractC1816ma);
            } else {
                InterfaceC18964a interfaceC18964aM93084m2 = aVar.m93084m();
                if (interfaceC18964aM93084m2 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemMsgRightBinding");
                    return null;
                }
                abstractC1816ma = (AbstractC1816ma) interfaceC18964aM93084m2;
            }
            abstractC1816ma.mo8450Q((C16509h) aVar.m93082k());
            View view2 = aVar.itemView;
            view2.getClass();
            TextView textView2 = abstractC1816ma.f8425B;
            textView2.getClass();
            aiChatActivity.m67194r0(view2, textView2);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: X */
    public static boolean m67173X(final AiChatActivity aiChatActivity, final View view) {
        PopMenu.show(view, new String[]{aiChatActivity.getString(R.string.common_delete)}).setOverlayBaseView(false).setWidth(300).setAlignGravity(80).setOnMenuItemClickListener(new OnMenuItemClickListener() { // from class: fm.d
            @Override // com.kongzue.dialogx.interfaces.OnMenuItemClickListener
            public final boolean onClick(Object obj, CharSequence charSequence, int i10) {
                return AiChatActivity.m67168S(view, aiChatActivity, (PopMenu) obj, charSequence, i10);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m67174Y(AiChatActivity aiChatActivity, TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return false;
        }
        aiChatActivity.getMBind().f8076D.performClick();
        return true;
    }

    /* JADX INFO: renamed from: g0 */
    public static /* synthetic */ void m67180g0(AiChatActivity aiChatActivity, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        aiChatActivity.m67183f0(str, str2);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m67181A0() {
        boolean zM70611F = C13150d.f73859s.m70631a().m70611F();
        getMBind().f8080H.f8958A.setVisibility(0);
        getMBind().f8080H.f8958A.setImageResource(zM70611F ? R.mipmap.ai_voice_on_icon : R.mipmap.ai_voice_off_icon);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m67182e0(String str, int i10, String str2) {
        C16509h c16509hM67186j0 = m67186j0(str, i10, str2);
        RecyclerView recyclerView = getMBind().f8078F;
        recyclerView.getClass();
        C1571b.m8217b(recyclerView, C20802q.m97718e(c16509hM67186j0), false, 0, 2, null);
        getMBind().f8078F.scrollToPosition(0);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m67183f0(String str, String str2) {
        m67184h0(str, 0, false, str2);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_ai_chat;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m67184h0(String str, int i10, boolean z10, String str2) {
        RecyclerView recyclerView = getMBind().f8078F;
        recyclerView.getClass();
        List<Object> listM8222g = C1571b.m8222g(recyclerView);
        if (listM8222g == null) {
            m67182e0(str, i10, str2);
            return;
        }
        Object objM97534Z = C20771a0.m97534Z(listM8222g);
        C16509h c16509hM73163a = C13763q.f76662a.m73163a(objM97534Z instanceof C16509h ? (C16509h) objM97534Z : null, str, i10, z10, str2);
        if (c16509hM73163a == null) {
            m67182e0(str, i10, str2);
            return;
        }
        List listM97517F0 = C20771a0.m97517F0(listM8222g);
        listM97517F0.set(0, c16509hM73163a);
        RecyclerView recyclerView2 = getMBind().f8078F;
        recyclerView2.getClass();
        C1571b.m8230o(recyclerView2, listM97517F0);
        RecyclerView.AbstractC1126h adapter = getMBind().f8078F.getAdapter();
        if (adapter != null) {
            adapter.notifyItemChanged(0);
        }
    }

    public final void hideKeyboard() {
        Object systemService = getSystemService("input_method");
        systemService.getClass();
        ((InputMethodManager) systemService).hideSoftInputFromWindow(getMBind().f8074B.getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m67185i0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f69777k;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f69777k = null;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    @SuppressLint({"ClickableViewAccessibility"})
    public void init() {
        String string;
        m67188l0().m67219X(this.f69775i);
        C13150d.f73859s.m70631a().m70616K(this.f69775i);
        int i10 = this.f69775i;
        if (i10 == 0) {
            string = "ChatGpt";
        } else if (i10 == 1) {
            string = "DeepSeek";
        } else if (i10 == 2) {
            string = getString(R.string.ai_doubao_title);
            string.getClass();
        } else if (i10 == 3) {
            string = "千问";
        } else if (i10 == 4) {
            string = getString(R.string.ai_qa_title);
            string.getClass();
        } else if (i10 != 5) {
            string = getString(R.string.ai_chat_title);
            string.getClass();
        } else {
            string = getString(R.string.spoken_language_title);
            string.getClass();
        }
        Toolbar toolbar = getMBind().f8080H.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        m67181A0();
        getMBind().f8080H.f8958A.setOnClickListener(new View.OnClickListener() { // from class: fm.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiChatActivity.m67171V(this.f76650a, view);
            }
        });
        C17719b.f90458u.m86435a().m86414R(EnumC17729e0.CHAT);
        BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 15, (byte) this.f69775i);
        C2030f.m8720z(C2030f.m8690D(C17762r.f90892k1.m86958a().m86954z1(), new C12376b(null)), C1049q.m5330a(this));
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12377c(null), 3, null);
        RecyclerView recyclerView = getMBind().f8078F;
        recyclerView.getClass();
        C1571b.m8231p(recyclerView, new InterfaceC16571p() { // from class: fm.g
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AiChatActivity.m67164O(this.f76651a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12378d(null), 3, null);
        m67195s0();
        m67192p0();
        m67191o0();
        getMBind().f8075C.setOnClickListener(new View.OnClickListener() { // from class: fm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiChatActivity.m67166Q(this.f76652a, view);
            }
        });
        m67196t0();
        m67190n0();
    }

    /* JADX INFO: renamed from: j0 */
    public final C16509h m67186j0(String str, int i10, String str2) {
        return new C16509h(0, str, i10, System.currentTimeMillis(), 0, null, null, str2, 0, 353, null);
    }

    /* JADX INFO: renamed from: k0 */
    public final float m67187k0() {
        return ((Number) this.f69780n.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: l0 */
    public final C12388a m67188l0() {
        return (C12388a) this.f69774h.getValue();
    }

    /* JADX INFO: renamed from: m0 */
    public final void m67189m0() {
        final View view = getMBind().f8082J;
        view.getClass();
        final VoiceWaveView voiceWaveView = (VoiceWaveView) view.findViewById(R.id.voice_wave_view);
        view.animate().alpha(LlmConfig.TEMPERATURE_MIN).setDuration(150L).withEndAction(new Runnable() { // from class: fm.e
            @Override // java.lang.Runnable
            public final void run() {
                AiChatActivity.m67167R(view, voiceWaveView);
            }
        }).start();
        BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 18, (byte) this.f69775i);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m67190n0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12379e(null), 3, null);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m67191o0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12380f(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12381g(null), 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WaitDialog.dismiss();
        m67185i0();
        BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 16, (byte) this.f69775i);
        C13150d.f73859s.m70631a().m70625u();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m67200x0();
    }

    /* JADX INFO: renamed from: p0 */
    public final void m67192p0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12382h(null), 3, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m67193q0(int i10) {
        this.f69775i = i10;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m67194r0(View... viewArr) {
        View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: fm.b
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return AiChatActivity.m67173X(this.f76644a, view);
            }
        };
        for (View view : viewArr) {
            view.setOnLongClickListener(onLongClickListener);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m67195s0() {
        getMBind().f8076D.setOnClickListener(new View.OnClickListener() { // from class: fm.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AiChatActivity.m67169T(this.f76653a, view);
            }
        });
        getMBind().f8074B.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: fm.j
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return AiChatActivity.m67174Y(this.f76654a, textView, i10, keyEvent);
            }
        });
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: t0 */
    public final void m67196t0() {
        View view = getMBind().f8082J;
        view.getClass();
        final TextView textView = (TextView) view.findViewById(R.id.cancel_hint_tv);
        final CardView cardView = (CardView) view.findViewById(R.id.recording_button_card);
        getMBind().f8083K.setOnTouchListener(new View.OnTouchListener() { // from class: fm.k
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return AiChatActivity.m67162M(this.f76655a, textView, cardView, view2, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: u0 */
    public final void m67197u0() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        View view = getMBind().f8082J;
        view.getClass();
        VoiceWaveView voiceWaveView = (VoiceWaveView) view.findViewById(R.id.voice_wave_view);
        CardView cardView = (CardView) view.findViewById(R.id.recording_button_card);
        view.setVisibility(0);
        view.setAlpha(LlmConfig.TEMPERATURE_MIN);
        if (cardView != null) {
            cardView.setTranslationY(100 * getResources().getDisplayMetrics().density);
        }
        view.animate().alpha(1.0f).setDuration(200L).start();
        if (cardView != null && (viewPropertyAnimatorAnimate = cardView.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(LlmConfig.TEMPERATURE_MIN)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) != null && (interpolator = duration.setInterpolator(new OvershootInterpolator())) != null) {
            interpolator.start();
        }
        if (voiceWaveView != null) {
            voiceWaveView.m67211c();
        }
        C13150d.f73859s.m70631a().m70625u();
        BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 17, (byte) this.f69775i);
    }

    /* JADX INFO: renamed from: v0 */
    public final void m67198v0() {
        m67185i0();
        this.f69777k = C20852i.m97865d(C1049q.m5330a(this), null, null, new C12387m(null), 3, null);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m67199w0() {
        EnumC13764r enumC13764r = this.f69776j;
        EnumC13764r enumC13764r2 = EnumC13764r.TEXT;
        if (enumC13764r == enumC13764r2) {
            this.f69776j = EnumC13764r.VOICE;
            getMBind().f8075C.setImageResource(R.mipmap.keyboard_icon);
            getMBind().f8074B.setVisibility(4);
            getMBind().f8083K.setVisibility(0);
            return;
        }
        this.f69776j = enumC13764r2;
        getMBind().f8075C.setImageResource(R.mipmap.msg_voice_icon);
        getMBind().f8074B.setVisibility(0);
        getMBind().f8083K.setVisibility(8);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m67200x0() {
        C13150d.a aVar = C13150d.f73859s;
        boolean zM70607B = aVar.m70631a().m70607B();
        if (aVar.m70631a().m70610E()) {
            WaitDialog.dismiss();
            m67198v0();
        } else if (zM70607B) {
            m67198v0();
        } else {
            WaitDialog.dismiss();
            m67185i0();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m67201y0() {
        C13150d.a aVar = C13150d.f73859s;
        aVar.m70631a().m70617L(!aVar.m70631a().m70611F());
    }

    /* JADX INFO: renamed from: z0 */
    public final void m67202z0(boolean z10) {
        getMBind().f8076D.setImageResource(z10 ? R.mipmap.msg_stop_icon : R.mipmap.msg_send_icon);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.aiChat.AiChatActivity$a */
    public static final class C12375a {
        public /* synthetic */ C12375a(C15509j c15509j) {
            this();
        }

        public C12375a() {
        }
    }
}
