package com.zijun.zrun.p266ui.sport;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1698e3;
import bo.InterfaceC2014e;
import co.C2524c;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.core.services.SportForegroundService;
import com.zijun.zrun.p266ui.sport.SportActivity;
import com.zijun.zrun.p266ui.view.CircleProgressView;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kn.C15438b1;
import kn.C15485z;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15506h0;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import ml.InterfaceC16197v2;
import nl.C16516o;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.AbstractC12931v;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p583qj.C17709h;
import p585ql.C17726d0;
import p585ql.C17762r;
import p610rk.C18163l;
import p610rk.InterfaceC18155d;
import p610rk.InterfaceC18156e;
import p610rk.InterfaceC18161j;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19620j0;
import p700wa.C19685a;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p763yl.C20697c;
import p763yl.C20698d;
import p765yn.C20771a0;
import p765yn.C20804s;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21294h1;
import p789zl.C21295i;
import pl.C17472a;

/* JADX INFO: loaded from: classes5.dex */
public final class SportActivity extends AbstractActivityC12349a<AbstractC1698e3> implements InterfaceC18161j {

    /* JADX INFO: renamed from: w */
    public static final C12818a f72265w = new C12818a(null);

    /* JADX INFO: renamed from: j */
    public boolean f72268j;

    /* JADX INFO: renamed from: k */
    public InterfaceC18155d f72269k;

    /* JADX INFO: renamed from: l */
    public boolean f72270l;

    /* JADX INFO: renamed from: m */
    public ValueAnimator f72271m;

    /* JADX INFO: renamed from: o */
    public boolean f72273o;

    /* JADX INFO: renamed from: p */
    public boolean f72274p;

    /* JADX INFO: renamed from: q */
    public ValueAnimator f72275q;

    /* JADX INFO: renamed from: r */
    public boolean f72276r;

    /* JADX INFO: renamed from: s */
    public List<C18163l> f72277s;

    /* JADX INFO: renamed from: t */
    public boolean f72278t;

    /* JADX INFO: renamed from: u */
    public boolean f72279u;

    /* JADX INFO: renamed from: v */
    public boolean f72280v;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f72266h = new C1066y0(C15512k0.m79893b(C12843c.class), new C12827j(this), new C12826i(this), new C12828k(null, this));

    /* JADX INFO: renamed from: i */
    public EnumC12842b f72267i = EnumC12842b.RUN;

    /* JADX INFO: renamed from: n */
    public final InterfaceC18156e f72272n = null;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$b */
    public static final /* synthetic */ class C12819b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f72281a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f72282b;

        static {
            int[] iArr = new int[C12841a.b.values().length];
            try {
                iArr[C12841a.b.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C12841a.b.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f72281a = iArr;
            int[] iArr2 = new int[EnumC12842b.values().length];
            try {
                iArr2[EnumC12842b.RIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            f72282b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$beginTracking$1", m71961f = "SportActivity.kt", m71962l = {345, 348}, m71963m = "invokeSuspend")
    public static final class C12820c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72283h;

        /* JADX INFO: renamed from: i */
        public int f72284i;

        public C12820c(InterfaceC2014e<? super C12820c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportActivity.this.new C12820c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12820c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10;
            int iIntValue;
            int i11;
            Object objM10689f = C2524c.m10689f();
            int i12 = this.f72284i;
            if (i12 == 0) {
                C20234p.m95621b(obj);
                C12843c c12843cM69245A0 = SportActivity.this.m69245A0();
                this.f72284i = 1;
                obj = c12843cM69245A0.m69394S(this);
                if (obj != objM10689f) {
                }
                return objM10689f;
            }
            if (i12 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i12 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i11 = this.f72283h;
                C20234p.m95621b(obj);
            }
            iIntValue = ((Number) obj).intValue();
            i10 = i11;
            C12841a c12841a = C12841a.f72396a;
            SportActivity sportActivity = SportActivity.this;
            c12841a.m69361O(sportActivity, sportActivity.f72267i, i10, SportActivity.this.f72268j, iIntValue);
            SportForegroundService.f69716e.m67069a(SportActivity.this);
            C17762r c17762rM86958a = C17762r.f90892k1.m86958a();
            String string = SportActivity.this.getString(R.string.sport_status_exercising);
            string.getClass();
            c17762rM86958a.m86798J3(string);
            SportActivity.this.m69253Q0();
            return C20221e0.f100007a;
            int iIntValue2 = ((Number) obj).intValue();
            if (SportActivity.this.f72268j) {
                C12843c c12843cM69245A1 = SportActivity.this.m69245A0();
                this.f72283h = iIntValue2;
                this.f72284i = 2;
                Object objM69393R = c12843cM69245A1.m69393R(this);
                if (objM69393R != objM10689f) {
                    i11 = iIntValue2;
                    obj = objM69393R;
                    iIntValue = ((Number) obj).intValue();
                    i10 = i11;
                }
                return objM10689f;
            }
            i10 = iIntValue2;
            iIntValue = 0;
            C12841a c12841a2 = C12841a.f72396a;
            SportActivity sportActivity2 = SportActivity.this;
            c12841a2.m69361O(sportActivity2, sportActivity2.f72267i, i10, SportActivity.this.f72268j, iIntValue);
            SportForegroundService.f69716e.m67069a(SportActivity.this);
            C17762r c17762rM86958a2 = C17762r.f90892k1.m86958a();
            String string2 = SportActivity.this.getString(R.string.sport_status_exercising);
            string2.getClass();
            c17762rM86958a2.m86798J3(string2);
            SportActivity.this.m69253Q0();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$doFinish$1", m71961f = "SportActivity.kt", m71962l = {774}, m71963m = "invokeSuspend")
    public static final class C12821d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72286h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C12841a.a f72288j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12821d(C12841a.a aVar, InterfaceC2014e<? super C12821d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72288j = aVar;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportActivity.this.new C12821d(this.f72288j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12821d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72286h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C12843c c12843cM69245A0 = SportActivity.this.m69245A0();
                    C12841a.a aVar = this.f72288j;
                    this.f72286h = 1;
                    obj = c12843cM69245A0.m69395T(aVar, this);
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
                int iIntValue = ((Number) obj).intValue();
                C15836a.f84054a.m80962q(SportActivity.this.getTAG()).mo80953a("记录已入库 id=" + iIntValue + "，跳转详情页", new Object[0]);
                PopTip.show(R.string.sport_saved).iconSuccess();
                C19531e.m93722s(C17709h.m86336c("/app/SportRecordDetailsActivity").m93735w("extra_sport_record_id", iIntValue), null, null, 3, null);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(SportActivity.this.getTAG()).mo80955c(e10, "运动记录入库失败", new Object[0]);
                PopTip.show("保存失败");
            }
            SportActivity.this.finish();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$e */
    public static final class C12822e extends AbstractC12931v {
        public C12822e() {
            super(true);
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: d */
        public void mo4911d() {
            PopTip.show(R.string.sport_back_blocked);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1", m71961f = "SportActivity.kt", m71962l = {629}, m71963m = "invokeSuspend")
    public static final class C12824g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72294h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1$1", m71961f = "SportActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72296h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f72297i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ SportActivity f72298j;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1$1$1", m71961f = "SportActivity.kt", m71962l = {632}, m71963m = "invokeSuspend")
            public static final class C21673a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72299h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SportActivity f72300i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$a$a, reason: collision with other inner class name */
                public static final class C21674a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ SportActivity f72301a;

                    public C21674a(SportActivity sportActivity) {
                        this.f72301a = sportActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C12841a.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f72301a.m69261Z0(bVar);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21673a(SportActivity sportActivity, InterfaceC2014e<? super C21673a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72300i = sportActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21673a(this.f72300i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21673a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72299h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C12841a.b> interfaceC2041k0M69352F = C12841a.f72396a.m69352F();
                        C21674a c21674a = new C21674a(this.f72300i);
                        this.f72299h = 1;
                        if (interfaceC2041k0M69352F.mo1397a(c21674a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1$1$2", m71961f = "SportActivity.kt", m71962l = {636}, m71963m = "invokeSuspend")
            public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72302h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SportActivity f72303i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$b$a, reason: collision with other inner class name */
                public static final class C21675a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ SportActivity f72304a;

                    public C21675a(SportActivity sportActivity) {
                        this.f72304a = sportActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m69270a(double d10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        C15518n0 c15518n0 = C15518n0.f83341a;
                        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{C13431b.m71956c(d10 / 1000.0d)}, 1));
                        this.f72304a.getMBind().f7752Y.setText(str);
                        this.f72304a.getMBind().f7756c0.setText(str);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m69270a(((Number) obj).doubleValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(SportActivity sportActivity, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72303i = sportActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new b(this.f72303i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72302h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Double> interfaceC2041k0M69373w = C12841a.f72396a.m69373w();
                        C21675a c21675a = new C21675a(this.f72303i);
                        this.f72302h = 1;
                        if (interfaceC2041k0M69373w.mo1397a(c21675a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$c */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1$1$3", m71961f = "SportActivity.kt", m71962l = {644}, m71963m = "invokeSuspend")
            public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72305h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SportActivity f72306i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$c$a, reason: collision with other inner class name */
                public static final class C21676a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ SportActivity f72307a;

                    public C21676a(SportActivity sportActivity) {
                        this.f72307a = sportActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m69271a(long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        String strM69268a = SportActivity.f72265w.m69268a(j10);
                        this.f72307a.getMBind().f7753Z.setText(strM69268a);
                        this.f72307a.getMBind().f7761h0.setText(strM69268a);
                        this.f72307a.getMBind().f7757d0.setText(strM69268a);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m69271a(((Number) obj).longValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(SportActivity sportActivity, InterfaceC2014e<? super c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72306i = sportActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new c(this.f72306i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72305h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Long> interfaceC2041k0M69374x = C12841a.f72396a.m69374x();
                        C21676a c21676a = new C21676a(this.f72306i);
                        this.f72305h = 1;
                        if (interfaceC2041k0M69374x.mo1397a(c21676a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$d */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1$1$4", m71961f = "SportActivity.kt", m71962l = {653}, m71963m = "invokeSuspend")
            public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72308h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SportActivity f72309i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$d$a, reason: collision with other inner class name */
                public static final class C21677a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ SportActivity f72310a;

                    public C21677a(SportActivity sportActivity) {
                        this.f72310a = sportActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m69272a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f72310a.getMBind().f7750W.setText(String.valueOf(i10));
                        this.f72310a.getMBind().f7760g0.setText(String.valueOf(i10));
                        this.f72310a.getMBind().f7755b0.setText(String.valueOf(i10));
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m69272a(((Number) obj).intValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(SportActivity sportActivity, InterfaceC2014e<? super d> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72309i = sportActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new d(this.f72309i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72308h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Integer> interfaceC2041k0M69371u = C12841a.f72396a.m69371u();
                        C21677a c21677a = new C21677a(this.f72309i);
                        this.f72308h = 1;
                        if (interfaceC2041k0M69371u.mo1397a(c21677a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$e */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1$1$5", m71961f = "SportActivity.kt", m71962l = {661}, m71963m = "invokeSuspend")
            public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72311h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SportActivity f72312i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$e$a, reason: collision with other inner class name */
                public static final class C21678a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ SportActivity f72313a;

                    public C21678a(SportActivity sportActivity) {
                        this.f72313a = sportActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f72313a.getMBind().f7763j0.setText(str);
                        this.f72313a.getMBind().f7762i0.setText(str);
                        this.f72313a.getMBind().f7758e0.setText(str);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(SportActivity sportActivity, InterfaceC2014e<? super e> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72312i = sportActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new e(this.f72312i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72311h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<String> interfaceC2041k0M69350D = C12841a.f72396a.m69350D();
                        C21678a c21678a = new C21678a(this.f72312i);
                        this.f72311h = 1;
                        if (interfaceC2041k0M69350D.mo1397a(c21678a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$f */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1$1$6", m71961f = "SportActivity.kt", m71962l = {669}, m71963m = "invokeSuspend")
            public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72314h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SportActivity f72315i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$f$a, reason: collision with other inner class name */
                public static final class C21679a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ SportActivity f72316a;

                    public C21679a(SportActivity sportActivity) {
                        this.f72316a = sportActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m69274a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f72316a.getMBind().f7765l0.setBackgroundColor(i10 >= 1 ? -1 : 1442840575);
                        this.f72316a.getMBind().f7766m0.setBackgroundColor(i10 >= 2 ? -1 : 1442840575);
                        this.f72316a.getMBind().f7767n0.setBackgroundColor(i10 < 3 ? 1442840575 : -1);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m69274a(((Number) obj).intValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(SportActivity sportActivity, InterfaceC2014e<? super f> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72315i = sportActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new f(this.f72315i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72314h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Integer> interfaceC2041k0M69375y = C12841a.f72396a.m69375y();
                        C21679a c21679a = new C21679a(this.f72315i);
                        this.f72314h = 1;
                        if (interfaceC2041k0M69375y.mo1397a(c21679a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$g */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1$1$7", m71961f = "SportActivity.kt", m71962l = {680}, m71963m = "invokeSuspend")
            public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72317h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SportActivity f72318i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$g$a, reason: collision with other inner class name */
                public static final class C21680a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ SportActivity f72319a;

                    public C21680a(SportActivity sportActivity) {
                        this.f72319a = sportActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C18163l c18163l, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        InterfaceC18155d interfaceC18155d;
                        if (this.f72319a.f72270l && this.f72319a.getMBind().f7740M.getVisibility() == 0 && (interfaceC18155d = this.f72319a.f72269k) != null) {
                            interfaceC18155d.mo82886f(c18163l);
                        }
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public g(SportActivity sportActivity, InterfaceC2014e<? super g> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72318i = sportActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new g(this.f72318i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72317h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<C18163l> interfaceC2021a0M69349C = C12841a.f72396a.m69349C();
                        C21680a c21680a = new C21680a(this.f72318i);
                        this.f72317h = 1;
                        if (interfaceC2021a0M69349C.mo1397a(c21680a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$h */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1$1$8", m71961f = "SportActivity.kt", m71962l = {688}, m71963m = "invokeSuspend")
            public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72320h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SportActivity f72321i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$h$a, reason: collision with other inner class name */
                public static final class C21681a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ SportActivity f72322a;

                    public C21681a(SportActivity sportActivity) {
                        this.f72322a = sportActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C18163l c18163l, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (c18163l != null && this.f72322a.f72270l && this.f72322a.getMBind().f7740M.getVisibility() == 0) {
                            if (this.f72322a.f72280v) {
                                this.f72322a.f72280v = false;
                                C15836a.f84054a.m80962q(this.f72322a.getTAG()).mo80953a("轨迹跟随：收到新定位，解除起点锚定", new Object[0]);
                            }
                            InterfaceC18155d interfaceC18155d = this.f72322a.f72269k;
                            if (interfaceC18155d != null) {
                                interfaceC18155d.mo82883c(c18163l);
                            }
                        }
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public h(SportActivity sportActivity, InterfaceC2014e<? super h> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f72321i = sportActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new h(this.f72321i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72320h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C18163l> interfaceC2041k0M69347A = C12841a.f72396a.m69347A();
                        C21681a c21681a = new C21681a(this.f72321i);
                        this.f72320h = 1;
                        if (interfaceC2041k0M69347A.mo1397a(c21681a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$i */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$observeTracking$1$1$9", m71961f = "SportActivity.kt", m71962l = {701}, m71963m = "invokeSuspend")
            public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f72323h;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$g$a$i$a, reason: collision with other inner class name */
                public static final class C21682a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public static final C21682a<T> f72324a = new C21682a<>();

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        PopTip.show(str);
                        return C20221e0.f100007a;
                    }
                }

                public i(InterfaceC2014e<? super i> interfaceC2014e) {
                    super(2, interfaceC2014e);
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new i(interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f72323h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<String> interfaceC2021a0M69348B = C12841a.f72396a.m69348B();
                        InterfaceC2028e<? super String> interfaceC2028e = C21682a.f72324a;
                        this.f72323h = 1;
                        if (interfaceC2021a0M69348B.mo1397a(interfaceC2028e, this) == objM10689f) {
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
            public a(SportActivity sportActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72298j = sportActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f72298j, interfaceC2014e);
                aVar.f72297i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f72297i;
                C2524c.m10689f();
                if (this.f72296h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21673a(this.f72298j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new b(this.f72298j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new c(this.f72298j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new d(this.f72298j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new e(this.f72298j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new f(this.f72298j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new g(this.f72298j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new h(this.f72298j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new i(null), 3, null);
                return C20221e0.f100007a;
            }
        }

        public C12824g(InterfaceC2014e<? super C12824g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportActivity.this.new C12824g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12824g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72294h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                SportActivity sportActivity = SportActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(sportActivity, null);
                this.f72294h = 1;
                if (C1030g0.m5278b(sportActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$h */
    public static final class C12825h extends OnBindView<CustomDialog> {
        public C12825h(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m69278a(CustomDialog customDialog, SportActivity sportActivity, View view) {
            customDialog.dismiss();
            sportActivity.m69267z0(false);
        }

        /* JADX INFO: renamed from: b */
        public static void m69279b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ((TextView) view.findViewById(R.id.title_tv)).setVisibility(8);
            ((TextView) view.findViewById(R.id.content_tv)).setText(SportActivity.this.getString(R.string.sport_too_short_message));
            View viewFindViewById = view.findViewById(R.id.cancel_btn);
            SportActivity sportActivity = SportActivity.this;
            TextView textView = (TextView) viewFindViewById;
            textView.setText(sportActivity.getString(R.string.sport_too_short_continue));
            textView.setTextColor(sportActivity.getColor(R.color.theme_color));
            textView.setOnClickListener(new View.OnClickListener() { // from class: kn.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SportActivity.C12825h.m69279b(customDialog, view2);
                }
            });
            View viewFindViewById2 = view.findViewById(R.id.sure_btn);
            final SportActivity sportActivity2 = SportActivity.this;
            TextView textView2 = (TextView) viewFindViewById2;
            textView2.setText(sportActivity2.getString(R.string.sport_too_short_end));
            textView2.setOnClickListener(new View.OnClickListener() { // from class: kn.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SportActivity.C12825h.m69278a(customDialog, sportActivity2, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$i */
    public static final class C12826i extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72326f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12826i(ActivityC12919j activityC12919j) {
            super(0);
            this.f72326f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f72326f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$j */
    public static final class C12827j extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72327f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12827j(ActivityC12919j activityC12919j) {
            super(0);
            this.f72327f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f72327f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$k */
    public static final class C12828k extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f72328f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f72329g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12828k(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f72328f = interfaceC16556a;
            this.f72329g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f72328f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f72329g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$startCountdown$1", m71961f = "SportActivity.kt", m71962l = {312, 317}, m71963m = "invokeSuspend")
    public static final class C12829l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72330h;

        /* JADX INFO: renamed from: i */
        public int f72331i;

        public C12829l(InterfaceC2014e<? super C12829l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportActivity.this.new C12829l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12829l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0038  */
        /* JADX WARN: Code duplicated, block: B:17:0x0052  */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
        
            if (p766yo.C20917x0.m98062a(1000, r7) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
        
            if (p766yo.C20917x0.m98062a(1000, r7) == r0) goto L19;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004c -> B:16:0x004f). Please report as a decompilation issue!!! */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i10;
            SportActivity sportActivity;
            Object objM10689f = C2524c.m10689f();
            int i11 = this.f72331i;
            if (i11 == 0) {
                C20234p.m95621b(obj);
                SportActivity.this.getMBind().f7737J.setVisibility(0);
                i10 = 3;
                sportActivity = SportActivity.this;
                if (i10 > 0) {
                    sportActivity.m69254S0(String.valueOf(i10));
                    C15438b1.f83249a.m79834f(i10);
                    this.f72330h = i10;
                    this.f72331i = 1;
                } else {
                    String string = sportActivity.getString(R.string.sport_countdown_go);
                    string.getClass();
                    sportActivity.m69254S0(string);
                    C15438b1.f83249a.m79837i();
                    this.f72331i = 2;
                }
                return objM10689f;
            }
            if (i11 == 1) {
                i10 = this.f72330h;
                C20234p.m95621b(obj);
                i10--;
                sportActivity = SportActivity.this;
                if (i10 > 0) {
                    sportActivity.m69254S0(String.valueOf(i10));
                    C15438b1.f83249a.m79834f(i10);
                    this.f72330h = i10;
                    this.f72331i = 1;
                } else {
                    String string2 = sportActivity.getString(R.string.sport_countdown_go);
                    string2.getClass();
                    sportActivity.m69254S0(string2);
                    C15438b1.f83249a.m79837i();
                    this.f72331i = 2;
                }
                return objM10689f;
            }
            if (i11 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            SportActivity.this.getMBind().f7737J.setVisibility(8);
            SportActivity.this.m69264v0();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$m */
    public static final class C12830m extends AnimatorListenerAdapter {
        public C12830m() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.getClass();
            C15836a.f84054a.m80962q(SportActivity.this.getTAG()).mo80953a("stopAnim onAnimationCancel", new Object[0]);
            SportActivity.this.f72274p = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.getClass();
            C15836a.f84054a.m80962q(SportActivity.this.getTAG()).mo80953a("stopAnim onAnimationEnd cancelled=" + SportActivity.this.f72274p, new Object[0]);
            if (SportActivity.this.f72274p) {
                return;
            }
            SportActivity.this.m69252N0();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$n */
    public static final class C12831n extends AnimatorListenerAdapter {
        public C12831n() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.getClass();
            SportActivity.this.f72276r = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            animator.getClass();
            if (SportActivity.this.f72276r) {
                return;
            }
            SportActivity.this.m69262a1();
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m69208K(SportActivity sportActivity, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        CircleProgressView circleProgressView = sportActivity.getMBind().f7748U;
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        circleProgressView.setProgress(((Integer) animatedValue).intValue());
    }

    /* JADX INFO: renamed from: M */
    public static void m69209M(SportActivity sportActivity, View view) {
        C12841a c12841a = C12841a.f72396a;
        int i10 = C12819b.f72281a[c12841a.m69352F().getValue().ordinal()];
        if (i10 == 1) {
            c12841a.m69354H();
            C15438b1.f83249a.m79835g();
            C17762r c17762rM86958a = C17762r.f90892k1.m86958a();
            String string = sportActivity.getString(R.string.sport_status_paused);
            string.getClass();
            c17762rM86958a.m86798J3(string);
            return;
        }
        if (i10 != 2) {
            return;
        }
        c12841a.m69358L();
        C15438b1.f83249a.m79836h();
        C17762r c17762rM86958a2 = C17762r.f90892k1.m86958a();
        String string2 = sportActivity.getString(R.string.sport_status_exercising);
        string2.getClass();
        c17762rM86958a2.m86798J3(string2);
    }

    /* JADX INFO: renamed from: N */
    public static void m69210N(final SportActivity sportActivity, List list, boolean z10) {
        list.getClass();
        if (z10) {
            sportActivity.m69247C0();
            C15485z.f83298a.m79851d(sportActivity, new InterfaceC16556a() { // from class: kn.d
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return SportActivity.m69221X(this.f83255a);
                }
            }, new InterfaceC16556a() { // from class: kn.e
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return SportActivity.m69216S(this.f83257a);
                }
            });
        } else {
            PopTip.show(R.string.sport_permission_denied);
            sportActivity.finish();
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m69211O(SportActivity sportActivity, View view) {
        InterfaceC18155d interfaceC18155d = sportActivity.f72269k;
        if (interfaceC18155d != null) {
            interfaceC18155d.mo82888h();
        }
    }

    /* JADX INFO: renamed from: P */
    public static void m69212P(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/SportSettingActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: Q */
    public static void m69213Q(SportActivity sportActivity, View view) {
        ValueAnimator valueAnimator = sportActivity.f72275q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        sportActivity.f72275q = null;
        sportActivity.getMBind().f7749V.setProgress(0);
        sportActivity.getMBind().f7749V.setVisibility(8);
        sportActivity.getMBind().f7738K.setVisibility(0);
        sportActivity.getMBind().f7742O.setVisibility(8);
    }

    /* JADX INFO: renamed from: R */
    public static boolean m69214R(SportActivity sportActivity, View view, MotionEvent motionEvent) {
        C15836a.f84054a.m80962q(sportActivity.getTAG()).mo80953a("btnStop onTouch action=" + MotionEvent.actionToString(motionEvent.getAction()), new Object[0]);
        int action = motionEvent.getAction();
        if (action == 0) {
            sportActivity.m69258W0();
            return true;
        }
        if (action != 1 && action != 3) {
            return true;
        }
        sportActivity.m69265w0();
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: R0 */
    private final void m69215R0() {
        getMBind().f7733F.setOnClickListener(new View.OnClickListener() { // from class: kn.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportActivity.m69212P(view);
            }
        });
        getMBind().f7732E.setOnClickListener(new View.OnClickListener() { // from class: kn.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportActivity.m69209M(this.f83263a, view);
            }
        });
        getMBind().f7734G.setOnTouchListener(new View.OnTouchListener() { // from class: kn.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SportActivity.m69214R(this.f83265a, view, motionEvent);
            }
        });
        getMBind().f7730C.setOnClickListener(new View.OnClickListener() { // from class: kn.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportActivity.m69213Q(this.f83266a, view);
            }
        });
        getMBind().f7735H.setOnTouchListener(new View.OnTouchListener() { // from class: kn.k
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SportActivity.m69220W(this.f83268a, view, motionEvent);
            }
        });
        getMBind().f7731D.setOnClickListener(new View.OnClickListener() { // from class: kn.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportActivity.m69219V(this.f83269a, view);
            }
        });
        getMBind().f7728A.setOnClickListener(new View.OnClickListener() { // from class: kn.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportActivity.m69222Y(this.f83271a, view);
            }
        });
        getMBind().f7729B.setOnClickListener(new View.OnClickListener() { // from class: kn.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportActivity.m69211O(this.f83273a, view);
            }
        });
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m69216S(SportActivity sportActivity) {
        sportActivity.m69256U0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: T */
    public static void m69217T(SportActivity sportActivity, List list, boolean z10) {
        list.getClass();
        if (z10) {
            sportActivity.m69256U0();
        } else {
            PopTip.show(R.string.sport_permission_activity_recognition);
            sportActivity.finish();
        }
    }

    /* JADX INFO: renamed from: U */
    public static void m69218U(SportActivity sportActivity, long j10, long j11) {
        C15836a.b bVarM80962q = C15836a.f84054a.m80962q(sportActivity.getTAG());
        long jUptimeMillis = SystemClock.uptimeMillis() - j10;
        boolean z10 = sportActivity.getMBind().f7748U.getVisibility() == 8;
        boolean z11 = sportActivity.getMBind().f7746S.getVisibility() == 8;
        bVarM80962q.mo80953a("cancel 后下一帧延迟 " + jUptimeMillis + "ms pbGone=" + z10 + " hintGone=" + z11 + " pbShown=" + sportActivity.getMBind().f7748U.isShown() + " hintShown=" + sportActivity.getMBind().f7746S.isShown(), new Object[0]);
    }

    /* JADX INFO: renamed from: V */
    public static void m69219V(SportActivity sportActivity, View view) {
        sportActivity.m69255T0();
    }

    /* JADX INFO: renamed from: W */
    public static boolean m69220W(SportActivity sportActivity, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            sportActivity.m69259X0();
            return true;
        }
        if (action != 1 && action != 3) {
            return true;
        }
        sportActivity.m69266x0();
        return true;
    }

    /* JADX INFO: renamed from: X */
    public static C20221e0 m69221X(SportActivity sportActivity) {
        sportActivity.f72278t = true;
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Y */
    public static void m69222Y(SportActivity sportActivity, View view) {
        sportActivity.m69246B0();
    }

    /* JADX INFO: renamed from: Z */
    public static void m69223Z(SportActivity sportActivity, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        CircleProgressView circleProgressView = sportActivity.getMBind().f7749V;
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        circleProgressView.setProgress(((Integer) animatedValue).intValue());
    }

    /* JADX INFO: renamed from: y0 */
    private final void m69244y0() {
        if (this.f72268j) {
            if (XXPermissions.isGrantedPermissions(this, Permission.ACTIVITY_RECOGNITION)) {
                m69256U0();
                return;
            } else {
                XXPermissions.with(this).permission(Permission.ACTIVITY_RECOGNITION).request(new OnPermissionCallback() { // from class: kn.o
                    @Override // com.hjq.permissions.OnPermissionCallback
                    public final void onGranted(List list, boolean z10) {
                        SportActivity.m69217T(this.f83274a, list, z10);
                    }
                });
                return;
            }
        }
        if (!XXPermissions.isGrantedPermissions(this, Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION)) {
            XXPermissions.with(this).permission(Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION).request(new OnPermissionCallback() { // from class: kn.b
                @Override // com.hjq.permissions.OnPermissionCallback
                public final void onGranted(List list, boolean z10) {
                    SportActivity.m69210N(this.f83247a, list, z10);
                }
            });
        } else {
            m69247C0();
            m69256U0();
        }
    }

    /* JADX INFO: renamed from: A0 */
    public final C12843c m69245A0() {
        return (C12843c) this.f72266h.getValue();
    }

    /* JADX INFO: renamed from: B0 */
    public final void m69246B0() {
        getMBind().f7740M.setVisibility(8);
        InterfaceC18156e interfaceC18156e = this.f72272n;
        if (interfaceC18156e != null) {
            interfaceC18156e.mo70800e(0.2f);
        }
        InterfaceC18156e interfaceC18156e2 = this.f72272n;
        if (interfaceC18156e2 != null) {
            interfaceC18156e2.mo70801f(0.06666667f);
        }
        InterfaceC18156e interfaceC18156e3 = this.f72272n;
        if (interfaceC18156e3 != null) {
            interfaceC18156e3.mo70798c(0.85714287f);
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m69247C0() {
        try {
            Object systemService = getSystemService("location");
            systemService.getClass();
            if (((LocationManager) systemService).isProviderEnabled("gps")) {
                return;
            }
            PopTip.show(R.string.sport_gps_off_hint);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "检查 GPS 开关失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m69248D0() {
        InterfaceC18155d interfaceC18155dM85425b = C17472a.f89091a.m85425b();
        this.f72269k = interfaceC18155dM85425b;
        if (interfaceC18155dM85425b == null || this.f72268j) {
            getMBind().f7731D.setVisibility(8);
            C15836a.f84054a.m80962q(getTAG()).mo80959n("地图实现不可用或室内模式，隐藏地图入口 (indoor=" + this.f72268j + ")", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m69249E0() {
        C15506h0 c15506h0 = new C15506h0();
        int intExtra = getIntent().getIntExtra("extra_sport_track_id", -1);
        c15506h0.f83332a = intExtra;
        if (intExtra <= 0) {
            c15506h0.f83332a = C12841a.f72396a.m69351E();
        }
        int i10 = c15506h0.f83332a;
        if (i10 <= 0) {
            return;
        }
        C12841a.f72396a.m69360N(i10);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12823f(c15506h0, null), 3, null);
    }

    /* JADX INFO: renamed from: F0 */
    public final int m69250F0(EnumC12842b enumC12842b) {
        return C12819b.f72282b[enumC12842b.ordinal()] == 1 ? 3 : 0;
    }

    /* JADX INFO: renamed from: J0 */
    public final void m69251J0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12824g(null), 3, null);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m69252N0() {
        String str;
        m69265w0();
        C12841a.a aVarM69355I = C12841a.f72396a.m69355I();
        C15836a.b bVarM80962q = C15836a.f84054a.m80962q(getTAG());
        if (aVarM69355I != null) {
            str = "dist=" + aVarM69355I.m69378b() + "m dur=" + aVarM69355I.m69379c() + "s";
        } else {
            str = null;
        }
        bVarM80962q.mo80953a("onLongPressEnd peek=" + str, new Object[0]);
        if (aVarM69355I == null) {
            finish();
        } else if (aVarM69355I.m69378b() < 200 || aVarM69355I.m69379c() < 60) {
            CustomDialog.show(new C12825h(R.layout.login_out_dialog_layout)).setCancelable(false);
        } else {
            m69267z0(true);
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m69253Q0() {
        if (this.f72273o) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("rearmScreenCast naviType=%d", Integer.valueOf(m69250F0(this.f72267i)));
            if (getMBind().f7740M.getVisibility() != 0) {
                InterfaceC18156e interfaceC18156e = this.f72272n;
                if (interfaceC18156e != null) {
                    interfaceC18156e.mo70800e(0.2f);
                }
                InterfaceC18156e interfaceC18156e2 = this.f72272n;
                if (interfaceC18156e2 != null) {
                    interfaceC18156e2.mo70801f(0.06666667f);
                }
                InterfaceC18156e interfaceC18156e3 = this.f72272n;
                if (interfaceC18156e3 != null) {
                    interfaceC18156e3.mo70798c(0.85714287f);
                }
            }
            InterfaceC18156e interfaceC18156e4 = this.f72272n;
            if (interfaceC18156e4 != null) {
                interfaceC18156e4.mo70796a(m69250F0(this.f72267i));
            }
            InterfaceC18156e interfaceC18156e5 = this.f72272n;
            if (interfaceC18156e5 != null) {
                interfaceC18156e5.mo70797b(this, this);
            }
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final void m69254S0(String str) {
        getMBind().f7751X.setText(str);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.6f, 1.0f, 0.6f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(500L);
        scaleAnimation.setFillAfter(true);
        getMBind().f7751X.startAnimation(scaleAnimation);
    }

    /* JADX INFO: renamed from: T0 */
    public final void m69255T0() {
        C18163l value;
        InterfaceC18155d interfaceC18155d = this.f72269k;
        if (interfaceC18155d == null) {
            return;
        }
        if (!this.f72270l) {
            this.f72270l = true;
            FrameLayout frameLayout = getMBind().f7739L;
            frameLayout.getClass();
            interfaceC18155d.mo82881a(frameLayout, getColor(R.color.theme_color));
        }
        getMBind().f7740M.setVisibility(0);
        InterfaceC18156e interfaceC18156e = this.f72272n;
        if (interfaceC18156e != null) {
            interfaceC18156e.mo70800e(0.5f);
        }
        InterfaceC18156e interfaceC18156e2 = this.f72272n;
        if (interfaceC18156e2 != null) {
            interfaceC18156e2.mo70801f(LlmConfig.TEMPERATURE_MIN);
        }
        InterfaceC18156e interfaceC18156e3 = this.f72272n;
        if (interfaceC18156e3 != null) {
            interfaceC18156e3.mo70798c(1.0f);
        }
        List<C18163l> list = this.f72277s;
        if (list != null) {
            interfaceC18155d.mo82882b(list);
        }
        C12841a c12841a = C12841a.f72396a;
        interfaceC18155d.mo82884d(c12841a.m69369s());
        if (m69263u0(interfaceC18155d) || (value = c12841a.m69347A().getValue()) == null) {
            return;
        }
        interfaceC18155d.mo82883c(value);
    }

    /* JADX INFO: renamed from: U0 */
    public final void m69256U0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12829l(null), 3, null);
    }

    /* JADX INFO: renamed from: V0 */
    public final void m69257V0() {
        if (this.f72273o) {
            return;
        }
        this.f72273o = true;
        C15836a.f84054a.m80962q(getTAG()).mo80953a("startScreenCast naviType=%d", Integer.valueOf(m69250F0(this.f72267i)));
        InterfaceC18156e interfaceC18156e = this.f72272n;
        if (interfaceC18156e != null) {
            interfaceC18156e.mo70796a(m69250F0(this.f72267i));
        }
        InterfaceC18156e interfaceC18156e2 = this.f72272n;
        if (interfaceC18156e2 != null) {
            interfaceC18156e2.mo70797b(this, this);
        }
    }

    /* JADX INFO: renamed from: W0 */
    public final void m69258W0() {
        C15836a.f84054a.m80962q(getTAG()).mo80953a("startStopProgress", new Object[0]);
        getMBind().f7748U.setVisibility(0);
        getMBind().f7746S.setVisibility(0);
        this.f72274p = false;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
        valueAnimatorOfInt.setDuration(1500L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kn.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SportActivity.m69208K(this.f83260a, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new C12830m());
        valueAnimatorOfInt.start();
        this.f72271m = valueAnimatorOfInt;
    }

    /* JADX INFO: renamed from: X0 */
    public final void m69259X0() {
        getMBind().f7749V.setVisibility(0);
        this.f72276r = false;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
        valueAnimatorOfInt.setDuration(1500L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: kn.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SportActivity.m69223Z(this.f83253a, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new C12831n());
        valueAnimatorOfInt.start();
        this.f72275q = valueAnimatorOfInt;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m69260Y0() {
        if (this.f72273o) {
            this.f72273o = false;
            C15836a.f84054a.m80962q(getTAG()).mo80953a("stopScreenCast", new Object[0]);
            InterfaceC18156e interfaceC18156e = this.f72272n;
            if (interfaceC18156e != null) {
                interfaceC18156e.mo70799d();
            }
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m69261Z0(C12841a.b bVar) {
        int i10 = C12819b.f72281a[bVar.ordinal()];
        if (i10 == 1) {
            getMBind().f7732E.setImageResource(R.drawable.ic_sport_start);
            getMBind().f7741N.setVisibility(8);
        } else {
            if (i10 != 2) {
                return;
            }
            getMBind().f7732E.setImageResource(R.drawable.ic_sport_pause);
            getMBind().f7741N.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final void m69262a1() {
        this.f72275q = null;
        getMBind().f7749V.setProgress(0);
        getMBind().f7749V.setVisibility(8);
        getMBind().f7738K.setVisibility(8);
        getMBind().f7742O.setVisibility(0);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_sport;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        if (!C21295i.f103124a.m99216b()) {
            finish();
            return;
        }
        getMBind().m4557s().setKeepScreenOn(true);
        this.f72267i = EnumC12842b.f72442f.m69392a(getIntent().getIntExtra("extra_sport_type", 0));
        C12841a c12841a = C12841a.f72396a;
        this.f72268j = c12841a.m69353G() ? c12841a.m69376z() : getIntent().getBooleanExtra("extra_sport_indoor", false);
        C21275b0 c21275b0 = C21275b0.f103086a;
        c21275b0.m99175p("kv_main_return_tab", 1);
        c21275b0.m99175p("kv_main_return_tab_at", Long.valueOf(System.currentTimeMillis()));
        getMBind().f7748U.setStrokeWidth(4.0f);
        getMBind().f7748U.m69598b(872415231, -50384, -50384);
        getOnBackPressedDispatcher().m69800h(this, new C12822e());
        m69215R0();
        m69251J0();
        m69248D0();
        m69249E0();
        C15438b1.f83249a.m79830b(this);
        boolean zM69353G = c12841a.m69353G();
        InterfaceC18156e interfaceC18156e = this.f72272n;
        if (interfaceC18156e != null) {
            interfaceC18156e.mo70800e(zM69353G ? 0.2f : 0.5f);
        }
        InterfaceC18156e interfaceC18156e2 = this.f72272n;
        if (interfaceC18156e2 != null) {
            interfaceC18156e2.mo70801f(zM69353G ? 0.06666667f : LlmConfig.TEMPERATURE_MIN);
        }
        InterfaceC18156e interfaceC18156e3 = this.f72272n;
        if (interfaceC18156e3 != null) {
            interfaceC18156e3.mo70798c(zM69353G ? 0.85714287f : 1.0f);
        }
        m69257V0();
        if (!zM69353G) {
            getMBind().f7764k0.setText(this.f72267i.m69390f());
            m69244y0();
        } else {
            this.f72267i = c12841a.m69372v();
            getMBind().f7764k0.setText(this.f72267i.m69390f());
            getMBind().f7737J.setVisibility(8);
            m69261Z0(c12841a.m69352F().getValue());
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, InvocationTargetException {
        super.onCreate(bundle);
        C19685a.m94162a(this, false);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        InterfaceC18155d interfaceC18155d;
        m69265w0();
        m69260Y0();
        if (this.f72270l && (interfaceC18155d = this.f72269k) != null) {
            interfaceC18155d.onDestroy();
        }
        super.onDestroy();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        InterfaceC18155d interfaceC18155d;
        super.onPause();
        if (!this.f72270l || (interfaceC18155d = this.f72269k) == null) {
            return;
        }
        interfaceC18155d.onPause();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        InterfaceC18155d interfaceC18155d;
        InterfaceC18155d interfaceC18155d2;
        super.onResume();
        if (this.f72270l && (interfaceC18155d2 = this.f72269k) != null) {
            interfaceC18155d2.onResume();
        }
        if (this.f72270l && getMBind().f7740M.getVisibility() == 0) {
            C12841a c12841a = C12841a.f72396a;
            List<C18163l> listM69369s = c12841a.m69369s();
            if (listM69369s.isEmpty()) {
                C18163l value = c12841a.m69347A().getValue();
                if (value != null && (interfaceC18155d = this.f72269k) != null) {
                    interfaceC18155d.mo82883c(value);
                }
            } else {
                InterfaceC18155d interfaceC18155d3 = this.f72269k;
                if (interfaceC18155d3 != null) {
                    interfaceC18155d3.mo82884d(listM69369s);
                }
            }
        }
        if (this.f72278t) {
            this.f72278t = false;
            if (C12841a.f72396a.m69353G()) {
                return;
            }
            m69256U0();
        }
    }

    @Override // p610rk.InterfaceC18161j
    public void takeSnapshot(InterfaceC16567l<? super Bitmap, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        C21294h1.f103123a.m99209d(getWindow(), interfaceC16567l);
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m69263u0(InterfaceC18155d interfaceC18155d) {
        List<C18163l> list;
        C18163l c18163l;
        if (this.f72279u || (list = this.f72277s) == null || (c18163l = (C18163l) C20771a0.m97534Z(list)) == null) {
            return false;
        }
        this.f72279u = true;
        this.f72280v = true;
        interfaceC18155d.mo82885e(c18163l);
        C15836a.f84054a.m80962q(getTAG()).mo80953a("轨迹跟随：初始定位锚定到轨迹起点 lat=%f lon=%f", Double.valueOf(c18163l.m88476a()), Double.valueOf(c18163l.m88477b()));
        return true;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m69264v0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12820c(null), 3, null);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m69265w0() {
        C15836a.f84054a.m80962q(getTAG()).mo80953a("cancelStopProgress", new Object[0]);
        ValueAnimator valueAnimator = this.f72271m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f72271m = null;
        getMBind().f7748U.setProgress(0);
        getMBind().f7748U.setVisibility(8);
        getMBind().f7746S.setVisibility(8);
        final long jUptimeMillis = SystemClock.uptimeMillis();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: kn.a
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                SportActivity.m69218U(this.f83244a, jUptimeMillis, j10);
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    public final void m69266x0() {
        if (this.f72275q != null) {
            PopTip.show(R.string.sport_long_press_unlock);
        }
        ValueAnimator valueAnimator = this.f72275q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f72275q = null;
        getMBind().f7749V.setProgress(0);
        getMBind().f7749V.setVisibility(8);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m69267z0(boolean z10) {
        C15836a.f84054a.m80962q(getTAG()).mo80953a("doFinish saveRecord=" + z10, new Object[0]);
        C12841a.a aVarM69370t = C12841a.f72396a.m69370t();
        C15438b1.f83249a.m79838j();
        SportForegroundService.f69716e.m67070b(this);
        C17762r c17762rM86958a = C17762r.f90892k1.m86958a();
        String string = getString(R.string.sport_status_finished);
        string.getClass();
        c17762rM86958a.m86798J3(string);
        if (!z10 || aVarM69370t == null) {
            finish();
        } else {
            C20852i.m97865d(C1049q.m5330a(this), null, null, new C12821d(aVarM69370t, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$a */
    public static final class C12818a {
        public /* synthetic */ C12818a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m69268a(long j10) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            long j11 = 3600;
            long j12 = 60;
            return String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j10 / j11), Long.valueOf((j10 % j11) / j12), Long.valueOf(j10 % j12)}, 3));
        }

        public C12818a() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$loadReferenceTrack$1", m71961f = "SportActivity.kt", m71962l = {567}, m71963m = "invokeSuspend")
    public static final class C12823f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72289h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C15506h0 f72291j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12823f(C15506h0 c15506h0, InterfaceC2014e<? super C12823f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72291j = c15506h0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportActivity.this.new C12823f(this.f72291j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12823f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC18155d interfaceC18155d;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72289h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(this.f72291j, null);
                this.f72289h = 1;
                obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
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
            List<C18163l> list = (List) obj;
            List<C18163l> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                C15836a.f84054a.m80962q(SportActivity.this.getTAG()).mo80959n("参考轨迹加载失败或为空 trackId=" + this.f72291j.f83332a, new Object[0]);
                return C20221e0.f100007a;
            }
            C15836a.f84054a.m80962q(SportActivity.this.getTAG()).mo80953a("参考轨迹已加载 trackId=" + this.f72291j.f83332a + " 点数=" + list.size(), new Object[0]);
            SportActivity.this.f72277s = list;
            if (SportActivity.this.f72270l && SportActivity.this.getMBind().f7740M.getVisibility() == 0 && (interfaceC18155d = SportActivity.this.f72269k) != null) {
                SportActivity sportActivity = SportActivity.this;
                interfaceC18155d.mo82882b(list);
                sportActivity.m69263u0(interfaceC18155d);
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.sport.SportActivity$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.sport.SportActivity$loadReferenceTrack$1$points$1", m71961f = "SportActivity.kt", m71962l = {568}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super List<? extends C18163l>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72292h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C15506h0 f72293i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C15506h0 c15506h0, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72293i = c15506h0;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72293i, interfaceC2014e);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super List<C18163l>> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72292h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16197v2 interfaceC16197v2Mo66945s = C17726d0.f90531a.m86442b().mo66945s();
                    int i11 = this.f72293i.f83332a;
                    this.f72292h = 1;
                    obj = interfaceC16197v2Mo66945s.mo81695d(i11, this);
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
                C16516o c16516o = (C16516o) obj;
                if (c16516o == null) {
                    return null;
                }
                List<C20698d> listM97311a = C20697c.f101610a.m97311a(c16516o.m83039e());
                ArrayList arrayList = new ArrayList(C20804s.m97735v(listM97311a, 10));
                for (C20698d c20698d : listM97311a) {
                    arrayList.add(new C18163l(c20698d.m97313a(), c20698d.m97314b(), 0L));
                }
                return arrayList;
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super List<? extends C18163l>> interfaceC2014e) {
                return invoke2(interfaceC20877n0, (InterfaceC2014e<? super List<C18163l>>) interfaceC2014e);
            }
        }
    }
}
