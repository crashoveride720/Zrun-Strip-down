package com.zijun.zrun.p266ui.device.interpretation;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1677ca;
import bm.AbstractC1807m1;
import bo.InterfaceC2014e;
import cm.C2270k0;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p057b.C3582i;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.BottomDialog;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.interpretation.InterpretationActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p409j8.C14800v;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p583qj.C17709h;
import p585ql.C17719b;
import p585ql.C17762r;
import p585ql.EnumC17729e0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import pm.C17505o0;

/* JADX INFO: loaded from: classes5.dex */
public final class InterpretationActivity extends AbstractActivityC12349a<AbstractC1807m1> {

    /* JADX INFO: renamed from: m */
    public boolean f70781m;

    /* JADX INFO: renamed from: n */
    public int f70782n;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70776h = new C1066y0(C15512k0.m79893b(C17505o0.class), new C12546i(this), new C12545h(this), new C12547j(null, this));

    /* JADX INFO: renamed from: i */
    public final List<C12538a> f70777i = C20803r.m97728o(new C12538a("zh", R.string.local_zh_title), new C12538a("en", R.string.local_en_title), new C12538a("ja", R.string.local_ja_title), new C12538a("ko", R.string.local_ko_title), new C12538a("ru", R.string.local_ru_title), new C12538a("fr", R.string.local_fr_title), new C12538a("es", R.string.local_es_title), new C12538a("vi", R.string.local_vi_title));

    /* JADX INFO: renamed from: j */
    public String f70778j = "zh";

    /* JADX INFO: renamed from: k */
    public String f70779k = "en";

    /* JADX INFO: renamed from: l */
    public String f70780l = "";

    /* JADX INFO: renamed from: o */
    public final Handler f70783o = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: p */
    public final RunnableC12549l f70784p = new RunnableC12549l();

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$a */
    public static final class C12538a {

        /* JADX INFO: renamed from: a */
        public final String f70785a;

        /* JADX INFO: renamed from: b */
        public final int f70786b;

        public C12538a(String str, int i10) {
            str.getClass();
            this.f70785a = str;
            this.f70786b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final String m68044a() {
            return this.f70785a;
        }

        /* JADX INFO: renamed from: b */
        public final String m68045b() {
            String strM76699b = C14800v.m76699b(this.f70786b);
            strM76699b.getClass();
            return strM76699b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12538a)) {
                return false;
            }
            C12538a c12538a = (C12538a) obj;
            return C15526s.m79938b(this.f70785a, c12538a.f70785a) && this.f70786b == c12538a.f70786b;
        }

        public int hashCode() {
            return (this.f70785a.hashCode() * 31) + Integer.hashCode(this.f70786b);
        }

        public String toString() {
            return "LanguageItem(code=" + this.f70785a + ", displayNameResId=" + this.f70786b + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeCloseEvent$1", m71961f = "InterpretationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12539b extends AbstractC13442m implements InterfaceC16571p<C20221e0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70787h;

        public C12539b(InterfaceC2014e<? super C12539b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationActivity.this.new C12539b(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f70787h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(InterpretationActivity.this.getTAG()).mo80953a("收到关闭事件，关闭InterpretationActivity", new Object[0]);
            InterpretationActivity.this.finish();
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C20221e0 c20221e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12539b) create(c20221e0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeCloseEvent$2", m71961f = "InterpretationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12540c extends AbstractC13442m implements InterfaceC16571p<Boolean, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70789h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ boolean f70790i;

        public C12540c(InterfaceC2014e<? super C12540c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C12540c c12540c = InterpretationActivity.this.new C12540c(interfaceC2014e);
            c12540c.f70790i = ((Boolean) obj).booleanValue();
            return c12540c;
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return m68047j(bool.booleanValue(), interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean z10 = this.f70790i;
            C2524c.m10689f();
            if (this.f70789h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (z10) {
                C15836a.f84054a.m80962q(InterpretationActivity.this.getTAG()).mo80953a("收到同声传译开始事件", new Object[0]);
                if (!InterpretationActivity.this.f70781m) {
                    InterpretationActivity.this.m68033S0();
                }
            } else {
                C15836a.f84054a.m80962q(InterpretationActivity.this.getTAG()).mo80953a("收到同声传译停止事件", new Object[0]);
                if (InterpretationActivity.this.f70781m) {
                    InterpretationActivity.this.m68035U0();
                }
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: j */
        public final Object m68047j(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12540c) create(Boolean.valueOf(z10), interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeViewModel$1", m71961f = "InterpretationActivity.kt", m71962l = {228}, m71963m = "invokeSuspend")
    public static final class C12541d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70792h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeViewModel$1$1", m71961f = "InterpretationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70794h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f70795i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterpretationActivity f70796j;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$d$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeViewModel$1$1$1", m71961f = "InterpretationActivity.kt", m71962l = {231}, m71963m = "invokeSuspend")
            public static final class C21622a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70797h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterpretationActivity f70798i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$d$a$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeViewModel$1$1$1$1", m71961f = "InterpretationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
                public static final class C21623a extends AbstractC13442m implements InterfaceC16571p<String, InterfaceC2014e<? super C20221e0>, Object> {

                    /* JADX INFO: renamed from: h */
                    public int f70799h;

                    /* JADX INFO: renamed from: i */
                    public /* synthetic */ Object f70800i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ InterpretationActivity f70801j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21623a(InterpretationActivity interpretationActivity, InterfaceC2014e<? super C21623a> interfaceC2014e) {
                        super(2, interfaceC2014e);
                        this.f70801j = interpretationActivity;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                        C21623a c21623a = new C21623a(this.f70801j, interfaceC2014e);
                        c21623a.f70800i = obj;
                        return c21623a;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        String str = (String) this.f70800i;
                        C2524c.m10689f();
                        if (this.f70799h != 0) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        this.f70801j.m68039v0(str);
                        return C20221e0.f100007a;
                    }

                    @Override // no.InterfaceC16571p
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return ((C21623a) create(str, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21622a(InterpretationActivity interpretationActivity, InterfaceC2014e<? super C21622a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f70798i = interpretationActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21622a(this.f70798i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21622a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f70797h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<String> interfaceC2021a0M85456j0 = this.f70798i.m68023A0().m85456j0();
                        C21623a c21623a = new C21623a(this.f70798i, null);
                        this.f70797h = 1;
                        if (C2030f.m8702h(interfaceC2021a0M85456j0, c21623a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$d$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeViewModel$1$1$2", m71961f = "InterpretationActivity.kt", m71962l = {239}, m71963m = "invokeSuspend")
            public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70802h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterpretationActivity f70803i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$d$a$b$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeViewModel$1$1$2$1", m71961f = "InterpretationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
                public static final class C21624a extends AbstractC13442m implements InterfaceC16571p<String, InterfaceC2014e<? super C20221e0>, Object> {

                    /* JADX INFO: renamed from: h */
                    public int f70804h;

                    /* JADX INFO: renamed from: i */
                    public /* synthetic */ Object f70805i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ InterpretationActivity f70806j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21624a(InterpretationActivity interpretationActivity, InterfaceC2014e<? super C21624a> interfaceC2014e) {
                        super(2, interfaceC2014e);
                        this.f70806j = interpretationActivity;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                        C21624a c21624a = new C21624a(this.f70806j, interfaceC2014e);
                        c21624a.f70805i = obj;
                        return c21624a;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        String str = (String) this.f70805i;
                        C2524c.m10689f();
                        if (this.f70804h != 0) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        this.f70806j.m68040w0(str);
                        return C20221e0.f100007a;
                    }

                    @Override // no.InterfaceC16571p
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return ((C21624a) create(str, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(InterpretationActivity interpretationActivity, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f70803i = interpretationActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new b(this.f70803i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f70802h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<String> interfaceC2021a0M85457k0 = this.f70803i.m68023A0().m85457k0();
                        C21624a c21624a = new C21624a(this.f70803i, null);
                        this.f70802h = 1;
                        if (C2030f.m8702h(interfaceC2021a0M85457k0, c21624a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$d$a$c */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeViewModel$1$1$3", m71961f = "InterpretationActivity.kt", m71962l = {247}, m71963m = "invokeSuspend")
            public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70807h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterpretationActivity f70808i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$d$a$c$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeViewModel$1$1$3$1", m71961f = "InterpretationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
                public static final class C21625a extends AbstractC13442m implements InterfaceC16571p<String, InterfaceC2014e<? super C20221e0>, Object> {

                    /* JADX INFO: renamed from: h */
                    public int f70809h;

                    /* JADX INFO: renamed from: i */
                    public /* synthetic */ Object f70810i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ InterpretationActivity f70811j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21625a(InterpretationActivity interpretationActivity, InterfaceC2014e<? super C21625a> interfaceC2014e) {
                        super(2, interfaceC2014e);
                        this.f70811j = interpretationActivity;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                        C21625a c21625a = new C21625a(this.f70811j, interfaceC2014e);
                        c21625a.f70810i = obj;
                        return c21625a;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        String str = (String) this.f70810i;
                        C2524c.m10689f();
                        if (this.f70809h != 0) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        MessageDialog.show(this.f70811j.getString(R.string.interpretation_translation_error), str);
                        return C20221e0.f100007a;
                    }

                    @Override // no.InterfaceC16571p
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return ((C21625a) create(str, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(InterpretationActivity interpretationActivity, InterfaceC2014e<? super c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f70808i = interpretationActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new c(this.f70808i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f70807h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<String> interfaceC2021a0M85455i0 = this.f70808i.m68023A0().m85455i0();
                        C21625a c21625a = new C21625a(this.f70808i, null);
                        this.f70807h = 1;
                        if (C2030f.m8702h(interfaceC2021a0M85455i0, c21625a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$d$a$d */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeViewModel$1$1$4", m71961f = "InterpretationActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED}, m71963m = "invokeSuspend")
            public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f70812h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterpretationActivity f70813i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$d$a$d$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$observeViewModel$1$1$4$1", m71961f = "InterpretationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
                public static final class C21626a extends AbstractC13442m implements InterfaceC16571p<Boolean, InterfaceC2014e<? super C20221e0>, Object> {

                    /* JADX INFO: renamed from: h */
                    public int f70814h;

                    /* JADX INFO: renamed from: i */
                    public /* synthetic */ boolean f70815i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ InterpretationActivity f70816j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21626a(InterpretationActivity interpretationActivity, InterfaceC2014e<? super C21626a> interfaceC2014e) {
                        super(2, interfaceC2014e);
                        this.f70816j = interpretationActivity;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                        C21626a c21626a = new C21626a(this.f70816j, interfaceC2014e);
                        c21626a.f70815i = ((Boolean) obj).booleanValue();
                        return c21626a;
                    }

                    @Override // no.InterfaceC16571p
                    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return m68051j(bool.booleanValue(), interfaceC2014e);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        boolean z10 = this.f70815i;
                        C2524c.m10689f();
                        if (this.f70814h != 0) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        this.f70816j.m68038X0(z10);
                        return C20221e0.f100007a;
                    }

                    /* JADX INFO: renamed from: j */
                    public final Object m68051j(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return ((C21626a) create(Boolean.valueOf(z10), interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(InterpretationActivity interpretationActivity, InterfaceC2014e<? super d> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f70813i = interpretationActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new d(this.f70813i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f70812h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Boolean> interfaceC2041k0M85461o0 = this.f70813i.m68023A0().m85461o0();
                        C21626a c21626a = new C21626a(this.f70813i, null);
                        this.f70812h = 1;
                        if (C2030f.m8702h(interfaceC2041k0M85461o0, c21626a, this) == objM10689f) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterpretationActivity interpretationActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70796j = interpretationActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f70796j, interfaceC2014e);
                aVar.f70795i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f70795i;
                C2524c.m10689f();
                if (this.f70794h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21622a(this.f70796j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new b(this.f70796j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new c(this.f70796j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new d(this.f70796j, null), 3, null);
                return C20221e0.f100007a;
            }
        }

        public C12541d(InterfaceC2014e<? super C12541d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationActivity.this.new C12541d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12541d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70792h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterpretationActivity interpretationActivity = InterpretationActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(interpretationActivity, null);
                this.f70792h = 1;
                if (C1030g0.m5278b(interpretationActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$onPause$1", m71961f = "InterpretationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12542e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70817h;

        public C12542e(InterfaceC2014e<? super C12542e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationActivity.this.new C12542e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12542e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f70817h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                InterpretationActivity.this.m68035U0();
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(InterpretationActivity.this.getTAG()).mo80955c(e10, "onPause停止翻译失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$f */
    public static final class C12543f extends OnBindView<BottomDialog> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f70819a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterpretationActivity f70820b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f70821c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12543f(boolean z10, InterpretationActivity interpretationActivity, String str, int i10) {
            super(i10);
            this.f70819a = z10;
            this.f70820b = interpretationActivity;
            this.f70821c = str;
        }

        /* JADX INFO: renamed from: a */
        public static void m68052a(BottomDialog bottomDialog, View view) {
            if (bottomDialog != null) {
                bottomDialog.dismiss();
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m68053b(boolean z10, InterpretationActivity interpretationActivity, BottomDialog bottomDialog, View view) {
            String strM68045b;
            String strM68045b2;
            Object obj = null;
            if (z10) {
                interpretationActivity.f70778j = interpretationActivity.f70780l;
                TextView textView = interpretationActivity.getMBind().f8374B;
                for (Object obj2 : interpretationActivity.f70777i) {
                    if (C15526s.m79938b(((C12538a) obj2).m68044a(), interpretationActivity.f70780l)) {
                        obj = obj2;
                        break;
                    }
                }
                C12538a c12538a = (C12538a) obj;
                if (c12538a == null || (strM68045b2 = c12538a.m68045b()) == null) {
                    strM68045b2 = interpretationActivity.f70780l;
                }
                textView.setText(strM68045b2);
            } else {
                interpretationActivity.f70779k = interpretationActivity.f70780l;
                TextView textView2 = interpretationActivity.getMBind().f8383K;
                for (Object obj3 : interpretationActivity.f70777i) {
                    if (C15526s.m79938b(((C12538a) obj3).m68044a(), interpretationActivity.f70780l)) {
                        obj = obj3;
                        break;
                    }
                }
                C12538a c12538a2 = (C12538a) obj;
                if (c12538a2 == null || (strM68045b = c12538a2.m68045b()) == null) {
                    strM68045b = interpretationActivity.f70780l;
                }
                textView2.setText(strM68045b);
            }
            interpretationActivity.m68026D0();
            if (bottomDialog != null) {
                bottomDialog.dismiss();
            }
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onBind(final BottomDialog bottomDialog, View view) {
            view.getClass();
            if (bottomDialog != null) {
                bottomDialog.setCancelable(false);
            }
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            TextView textView2 = (TextView) view.findViewById(R.id.confirm_btn);
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.language_rv);
            boolean z10 = this.f70819a;
            InterpretationActivity interpretationActivity = this.f70820b;
            String str = z10 ? interpretationActivity.f70779k : interpretationActivity.f70778j;
            List<C12538a> list = this.f70820b.f70777i;
            String str2 = this.f70821c;
            boolean z11 = this.f70819a;
            InterpretationActivity interpretationActivity2 = this.f70820b;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
            for (C12538a c12538a : list) {
                boolean zM79938b = C15526s.m79938b(c12538a.m68044a(), str);
                arrayList.add(new C2270k0(c12538a.m68045b(), C15526s.m79938b(c12538a.m68044a(), str2), zM79938b, zM79938b ? z11 ? interpretationActivity2.getString(R.string.interpretation_language_as_target) : interpretationActivity2.getString(R.string.interpretation_language_as_source) : null, c12538a.m68044a()));
            }
            InterpretationActivity interpretationActivity3 = this.f70820b;
            recyclerView.getClass();
            interpretationActivity3.m68029J0(recyclerView, arrayList);
            textView.setOnClickListener(new View.OnClickListener() { // from class: pm.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterpretationActivity.C12543f.m68052a(bottomDialog, view2);
                }
            });
            final boolean z12 = this.f70819a;
            final InterpretationActivity interpretationActivity4 = this.f70820b;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: pm.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterpretationActivity.C12543f.m68053b(z12, interpretationActivity4, bottomDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$g */
    public static final class C12544g extends OnBindView<CustomDialog> {
        public C12544g(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68055a(InterpretationActivity interpretationActivity, CustomDialog customDialog, View view) {
            interpretationActivity.m68035U0();
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68056b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            TextView textView2 = (TextView) view.findViewById(R.id.sure_btn);
            ((TextView) view.findViewById(R.id.title_tv)).setText(C14800v.m76699b(R.string.common_tip));
            ((TextView) view.findViewById(R.id.content_tv)).setText(InterpretationActivity.this.getString(R.string.interpretation_exit_confirm));
            textView.setOnClickListener(new View.OnClickListener() { // from class: pm.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterpretationActivity.C12544g.m68056b(customDialog, view2);
                }
            });
            final InterpretationActivity interpretationActivity = InterpretationActivity.this;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: pm.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterpretationActivity.C12544g.m68055a(interpretationActivity, customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$h */
    public static final class C12545h extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70823f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12545h(ActivityC12919j activityC12919j) {
            super(0);
            this.f70823f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70823f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$i */
    public static final class C12546i extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70824f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12546i(ActivityC12919j activityC12919j) {
            super(0);
            this.f70824f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70824f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$j */
    public static final class C12547j extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70825f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70826g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12547j(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70825f = interfaceC16556a;
            this.f70826g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70825f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70826g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationActivity$stopTranslation$1", m71961f = "InterpretationActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12548k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70827h;

        public C12548k(InterfaceC2014e<? super C12548k> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return InterpretationActivity.this.new C12548k(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12548k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f70827h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17719b.f90458u.m86435a().m86422a0();
            BTCommandManager.getInstance().command_a2d_switch_interpretation(false);
            InterpretationActivity.this.f70781m = false;
            InterpretationActivity.this.m68027E0(true);
            InterpretationActivity.this.m68034T0();
            InterpretationActivity.this.getMBind().f8386N.setVisibility(8);
            InterpretationActivity.this.getMBind().f8373A.setVisibility(0);
            InterpretationActivity.this.getMBind().f8381I.setVisibility(0);
            InterpretationActivity.this.f70782n = 0;
            InterpretationActivity.this.m68023A0().m85462p0();
            InterpretationActivity.this.m68023A0().m85465s0(true);
            InterpretationActivity.this.getMBind().f8380H.setText("");
            InterpretationActivity.this.getMBind().f8389Q.setText("");
            C15836a.f84054a.m80962q(InterpretationActivity.this.getTAG()).mo80953a("UI已重置，准备下次翻译", new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.interpretation.InterpretationActivity$l */
    public static final class RunnableC12549l implements Runnable {
        public RunnableC12549l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            InterpretationActivity.this.f70782n++;
            InterpretationActivity.this.m68037W0();
            InterpretationActivity.this.f70783o.postDelayed(this, 1000L);
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m67987K(List list, InterpretationActivity interpretationActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2270k0 c2270k0 = (C2270k0) aVar.m93082k();
        if (c2270k0.m9485d()) {
            return C20221e0.f100007a;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C2270k0) it.next()).m9487f(false);
        }
        c2270k0.m9487f(true);
        String strM9483b = c2270k0.m9483b();
        if (strM9483b == null) {
            strM9483b = c2270k0.m9484c();
        }
        interpretationActivity.f70780l = strM9483b;
        aVar.m93081j().notifyDataSetChanged();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static void m67988M(InterpretationActivity interpretationActivity) {
        interpretationActivity.getMBind().f8388P.fullScroll(130);
    }

    /* JADX INFO: renamed from: N */
    public static void m67989N(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/InterpretationHistoryActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: O */
    public static int m67990O(C2270k0 c2270k0, int i10) {
        c2270k0.getClass();
        return R.layout.item_interpretation_language;
    }

    /* JADX INFO: renamed from: P */
    public static void m67991P(InterpretationActivity interpretationActivity, View view) {
        if (interpretationActivity.f70781m) {
            boolean zM85467u0 = interpretationActivity.m68023A0().m85467u0();
            interpretationActivity.m68038X0(zM85467u0);
            C15836a.f84054a.m80962q(interpretationActivity.getTAG()).mo80953a("音频播放已".concat(zM85467u0 ? "开启" : "关闭"), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m67992Q(InterpretationActivity interpretationActivity, View view) {
        interpretationActivity.m68031Q0();
    }

    /* JADX INFO: renamed from: R */
    public static void m67993R(InterpretationActivity interpretationActivity, View view) {
        if (interpretationActivity.f70781m) {
            return;
        }
        interpretationActivity.m68030N0(false);
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m67994S(final List list, final InterpretationActivity interpretationActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: pm.c
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(InterpretationActivity.m67990O((C2270k0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2270k0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2270k0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2270k0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: pm.d
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return InterpretationActivity.m67999X((C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.item}, new InterfaceC16571p() { // from class: pm.e
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return InterpretationActivity.m67987K(list, interpretationActivity, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: T */
    public static void m67995T(InterpretationActivity interpretationActivity, View view) {
        interpretationActivity.m68041x0();
    }

    /* JADX INFO: renamed from: U */
    public static void m67996U(InterpretationActivity interpretationActivity, View view) {
        if (interpretationActivity.f70781m) {
            return;
        }
        interpretationActivity.m68036V0();
    }

    /* JADX INFO: renamed from: V */
    public static void m67997V(InterpretationActivity interpretationActivity) {
        interpretationActivity.getMBind().f8379G.fullScroll(130);
    }

    /* JADX INFO: renamed from: W */
    public static void m67998W(InterpretationActivity interpretationActivity, View view) {
        if (interpretationActivity.f70781m) {
            return;
        }
        interpretationActivity.m68030N0(true);
    }

    /* JADX INFO: renamed from: X */
    public static C20221e0 m67999X(C19275e.a aVar) throws IllegalAccessException, InvocationTargetException {
        AbstractC1677ca abstractC1677ca;
        aVar.getClass();
        C2270k0 c2270k0 = (C2270k0) aVar.m93082k();
        if (aVar.m93084m() == null) {
            Object objInvoke = AbstractC1677ca.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
            if (objInvoke == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemInterpretationLanguageBinding");
                return null;
            }
            abstractC1677ca = (AbstractC1677ca) objInvoke;
            aVar.m93086o(abstractC1677ca);
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (interfaceC18964aM93084m == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemInterpretationLanguageBinding");
                return null;
            }
            abstractC1677ca = (AbstractC1677ca) interfaceC18964aM93084m;
        }
        abstractC1677ca.f7635D.setText(c2270k0.m9484c());
        boolean zM9485d = c2270k0.m9485d();
        TextView textView = abstractC1677ca.f7635D;
        if (zM9485d) {
            textView.setAlpha(0.5f);
            abstractC1677ca.f7632A.setAlpha(0.5f);
            abstractC1677ca.f7633B.setVisibility(0);
            abstractC1677ca.f7633B.setText(c2270k0.m9482a());
            abstractC1677ca.m4557s().setClickable(false);
        } else {
            textView.setAlpha(1.0f);
            abstractC1677ca.f7632A.setAlpha(1.0f);
            abstractC1677ca.f7633B.setVisibility(8);
            abstractC1677ca.m4557s().setClickable(true);
        }
        abstractC1677ca.f7632A.setImageResource(c2270k0.m9486e() ? R.mipmap.check_box_checked_img : R.mipmap.check_box_img);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Y */
    public static void m68000Y(InterpretationActivity interpretationActivity, List list, boolean z10) {
        list.getClass();
        if (z10) {
            C15836a.f84054a.m80962q(interpretationActivity.getTAG()).mo80953a("录音权限已授予，开始翻译", new Object[0]);
            interpretationActivity.m68033S0();
        } else {
            C15836a.f84054a.m80962q(interpretationActivity.getTAG()).mo80959n("录音权限被拒绝: " + list, new Object[0]);
        }
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12541d(null), 3, null);
    }

    /* JADX INFO: renamed from: A0 */
    public final C17505o0 m68023A0() {
        return (C17505o0) this.f70776h.getValue();
    }

    /* JADX INFO: renamed from: B0 */
    public final void m68024B0() {
        C17762r.a aVar = C17762r.f90892k1;
        C2030f.m8720z(C2030f.m8690D(aVar.m86958a().m86832U1(), new C12539b(null)), C1049q.m5330a(this));
        C2030f.m8720z(C2030f.m8690D(aVar.m86958a().m86836V1(), new C12540c(null)), C1049q.m5330a(this));
    }

    /* JADX INFO: renamed from: C0 */
    public final void m68025C0() {
        Object obj;
        Object next;
        String strM68045b;
        String strM68045b2;
        C21275b0 c21275b0 = C21275b0.f103086a;
        String strM99174n = c21275b0.m99174n("interpretation_default_source_lang", "zh-CN");
        String strM99174n2 = c21275b0.m99174n("interpretation_default_target_lang", "en-US");
        this.f70778j = m68043z0(strM99174n);
        this.f70779k = m68043z0(strM99174n2);
        TextView textView = getMBind().f8374B;
        Iterator<T> it = this.f70777i.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(((C12538a) next).m68044a(), this.f70778j));
        C12538a c12538a = (C12538a) next;
        if (c12538a == null || (strM68045b = c12538a.m68045b()) == null) {
            strM68045b = this.f70778j;
        }
        textView.setText(strM68045b);
        TextView textView2 = getMBind().f8383K;
        for (Object obj2 : this.f70777i) {
            if (C15526s.m79938b(((C12538a) obj2).m68044a(), this.f70779k)) {
                obj = obj2;
                break;
            }
        }
        C12538a c12538a2 = (C12538a) obj;
        if (c12538a2 == null || (strM68045b2 = c12538a2.m68045b()) == null) {
            strM68045b2 = this.f70779k;
        }
        textView2.setText(strM68045b2);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("恢复语言选择: 源语言=" + this.f70778j + ", 目标语言=" + this.f70779k, new Object[0]);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m68026D0() {
        String strM68042y0 = m68042y0(this.f70778j);
        String strM68042y1 = m68042y0(this.f70779k);
        C21275b0 c21275b0 = C21275b0.f103086a;
        c21275b0.m99175p("interpretation_default_source_lang", strM68042y0);
        c21275b0.m99175p("interpretation_default_target_lang", strM68042y1);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("保存语言选择: 源语言=" + strM68042y0 + ", 目标语言=" + strM68042y1, new Object[0]);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m68027E0(boolean z10) {
        getMBind().f8374B.setEnabled(z10);
        getMBind().f8383K.setEnabled(z10);
        getMBind().f8382J.setEnabled(z10);
        float f10 = z10 ? 1.0f : 0.5f;
        getMBind().f8374B.setAlpha(f10);
        getMBind().f8383K.setAlpha(f10);
        getMBind().f8382J.setAlpha(f10);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m68028F0() {
        getMBind().f8374B.setOnClickListener(new View.OnClickListener() { // from class: pm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterpretationActivity.m67998W(this.f89112a, view);
            }
        });
        getMBind().f8383K.setOnClickListener(new View.OnClickListener() { // from class: pm.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterpretationActivity.m67993R(this.f89114a, view);
            }
        });
        getMBind().f8382J.setOnClickListener(new View.OnClickListener() { // from class: pm.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterpretationActivity.m67996U(this.f89118a, view);
            }
        });
        getMBind().f8381I.setOnClickListener(new View.OnClickListener() { // from class: pm.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterpretationActivity.m67995T(this.f89120a, view);
            }
        });
        getMBind().f8376D.setOnClickListener(new View.OnClickListener() { // from class: pm.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterpretationActivity.m67992Q(this.f89125a, view);
            }
        });
        getMBind().f8390R.setOnClickListener(new View.OnClickListener() { // from class: pm.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterpretationActivity.m67991P(this.f89127a, view);
            }
        });
    }

    /* JADX INFO: renamed from: J0 */
    public final void m68029J0(RecyclerView recyclerView, final List<C2270k0> list) {
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: pm.b
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return InterpretationActivity.m67994S(list, this, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(list);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m68030N0(boolean z10) {
        String str = z10 ? this.f70778j : this.f70779k;
        this.f70780l = str;
        BottomDialog.show(new C12543f(z10, this, str, R.layout.layout_bottom_dialog_language_selector)).setBackgroundColor(getColor(R.color.white));
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m68031Q0() {
        CustomDialog.show(new C12544g(R.layout.login_out_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    /* JADX INFO: renamed from: R0 */
    public final void m68032R0() {
        this.f70782n = 0;
        this.f70783o.post(this.f70784p);
    }

    /* JADX INFO: renamed from: S0 */
    public final void m68033S0() {
        BTCommandManager.getInstance().command_a2d_switch_interpretation(true);
        this.f70781m = true;
        m68027E0(false);
        getMBind().f8373A.setVisibility(8);
        getMBind().f8381I.setVisibility(8);
        getMBind().f8386N.setVisibility(0);
        m68032R0();
        String strM68042y0 = m68042y0(this.f70778j);
        String strM68042y1 = m68042y0(this.f70779k);
        m68023A0().m85459m0(strM68042y0, strM68042y1);
        boolean zM99167a = C21275b0.f103086a.m99167a("interpretation_save_audio_enabled", true);
        C17719b.m86382V(C17719b.f90458u.m86435a(), strM68042y0, strM68042y1, null, zM99167a, 4, null);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("设置同声传译语言: " + strM68042y0 + " -> " + strM68042y1 + ", 音频保存: " + zM99167a, new Object[0]);
    }

    /* JADX INFO: renamed from: T0 */
    public final void m68034T0() {
        this.f70783o.removeCallbacks(this.f70784p);
    }

    /* JADX INFO: renamed from: U0 */
    public final void m68035U0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12548k(null), 3, null);
    }

    /* JADX INFO: renamed from: V0 */
    public final void m68036V0() {
        Object obj;
        Object next;
        String strM68045b;
        String strM68045b2;
        String str = this.f70778j;
        this.f70778j = this.f70779k;
        this.f70779k = str;
        TextView textView = getMBind().f8374B;
        Iterator<T> it = this.f70777i.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C15526s.m79938b(((C12538a) next).m68044a(), this.f70778j));
        C12538a c12538a = (C12538a) next;
        if (c12538a == null || (strM68045b = c12538a.m68045b()) == null) {
            strM68045b = this.f70778j;
        }
        textView.setText(strM68045b);
        TextView textView2 = getMBind().f8383K;
        for (Object obj2 : this.f70777i) {
            if (C15526s.m79938b(((C12538a) obj2).m68044a(), this.f70779k)) {
                obj = obj2;
                break;
            }
        }
        C12538a c12538a2 = (C12538a) obj;
        if (c12538a2 == null || (strM68045b2 = c12538a2.m68045b()) == null) {
            strM68045b2 = this.f70779k;
        }
        textView2.setText(strM68045b2);
        m68026D0();
    }

    /* JADX INFO: renamed from: W0 */
    public final void m68037W0() {
        int i10 = this.f70782n;
        TextView textView = getMBind().f8384L;
        C15518n0 c15518n0 = C15518n0.f83341a;
        textView.setText(String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i10 / 60), Integer.valueOf(i10 % 60)}, 2)));
    }

    /* JADX INFO: renamed from: X0 */
    public final void m68038X0(boolean z10) {
        getMBind().f8390R.setImageResource(z10 ? R.mipmap.vol_on : R.mipmap.vol_off);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("音量图标已更新: ".concat(z10 ? "vol_on" : "vol_off"), new Object[0]);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_interpretation;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.interpretation_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8385M.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8385M.f8958A.setVisibility(0);
        getMBind().f8385M.f8958A.setImageResource(R.mipmap.historical_icon);
        getMBind().f8385M.f8958A.setOnClickListener(new View.OnClickListener() { // from class: pm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterpretationActivity.m67989N(view);
            }
        });
        setVolumeControlStream(0);
        C17719b.f90458u.m86435a().m86414R(EnumC17729e0.INTERPRETATION);
        BTCommandManager.getInstance().command_a2d_into_interpretation(true);
        m68025C0();
        m68023A0().m85460n0(this);
        observeViewModel();
        m68028F0();
        m68024B0();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m68034T0();
        if (this.f70781m) {
            C15836a.f84054a.m80962q(getTAG()).mo80959n("onDestroy: 翻译还在进行中，强制清理资源", new Object[0]);
            m68023A0().m85453g0();
            this.f70781m = false;
        }
        BTCommandManager.getInstance().command_a2d_into_interpretation(false);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("InterpretationActivity 已销毁", new Object[0]);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f70781m && isFinishing()) {
            C15836a.f84054a.m80962q(getTAG()).mo80959n("Activity正在销毁且翻译进行中，自动停止翻译", new Object[0]);
            C20852i.m97865d(C1049q.m5330a(this), null, null, new C12542e(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m68039v0(String str) {
        if (C19614g0.m93923o0(str)) {
            return;
        }
        getMBind().f8380H.append(str);
        getMBind().f8380H.append("\n");
        getMBind().f8379G.post(new Runnable() { // from class: pm.f
            @Override // java.lang.Runnable
            public final void run() {
                InterpretationActivity.m67997V(this.f89108a);
            }
        });
    }

    /* JADX INFO: renamed from: w0 */
    public final void m68040w0(String str) {
        if (C19614g0.m93923o0(str)) {
            return;
        }
        getMBind().f8389Q.append(str);
        getMBind().f8389Q.append("\n");
        getMBind().f8388P.post(new Runnable() { // from class: pm.g
            @Override // java.lang.Runnable
            public final void run() {
                InterpretationActivity.m67988M(this.f89110a);
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    public final void m68041x0() {
        XXPermissions.with(this).permission(Permission.RECORD_AUDIO).request(new OnPermissionCallback() { // from class: pm.n
            @Override // com.hjq.permissions.OnPermissionCallback
            public final void onGranted(List list, boolean z10) {
                InterpretationActivity.m68000Y(this.f89130a, list, z10);
            }
        });
    }

    /* JADX INFO: renamed from: y0 */
    public final String m68042y0(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3241) {
            if (iHashCode != 3246) {
                if (iHashCode != 3276) {
                    if (iHashCode != 3383) {
                        if (iHashCode != 3428) {
                            if (iHashCode != 3651) {
                                if (iHashCode != 3763) {
                                    if (iHashCode == 3886 && str.equals("zh")) {
                                        return "zh-CN";
                                    }
                                } else if (str.equals("vi")) {
                                    return "vi-VN";
                                }
                            } else if (str.equals("ru")) {
                                return "ru-RU";
                            }
                        } else if (str.equals("ko")) {
                            return "ko-KR";
                        }
                    } else if (str.equals("ja")) {
                        return "ja-JP";
                    }
                } else if (str.equals("fr")) {
                    return "fr-FR";
                }
            } else if (str.equals("es")) {
                return "es-ES";
            }
        } else if (str.equals("en")) {
            return "en-US";
        }
        return str;
    }

    /* JADX INFO: renamed from: z0 */
    public final String m68043z0(String str) {
        if (str == null || C19606c0.m93828U(str, "zh", false, 2, null)) {
            return "zh";
        }
        if (C19606c0.m93828U(str, "en", false, 2, null)) {
            return "en";
        }
        if (C19606c0.m93828U(str, "ja", false, 2, null)) {
            return "ja";
        }
        if (C19606c0.m93828U(str, "ko", false, 2, null)) {
            return "ko";
        }
        if (C19606c0.m93828U(str, "ru", false, 2, null)) {
            return "ru";
        }
        if (C19606c0.m93828U(str, "fr", false, 2, null)) {
            return "fr";
        }
        if (C19606c0.m93828U(str, "es", false, 2, null)) {
            return "es";
        }
        return C19606c0.m93828U(str, "vi", false, 2, null) ? "vi" : "zh";
    }
}
