package cn;

import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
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
import androidx.viewpager2.widget.ViewPager2;
import ba.C1571b;
import bm.AbstractC1787k8;
import bm.AbstractC1940w4;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.hjq.permissions.Permission;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16036c2;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p016an.AbstractC0359d;
import p034bl.AbstractC1636e;
import p035bp.C2030f;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p317f.AbstractC13451b;
import p317f.InterfaceC13450a;
import p340g.C13803e;
import p340g.C13804f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20230l;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import pk.EnumC17471d;
import za.C21124d;

/* JADX INFO: renamed from: cn.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C2434p extends AbstractC1636e<AbstractC1940w4> {

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f11417i;

    /* JADX INFO: renamed from: j */
    public C2442q f11418j;

    /* JADX INFO: renamed from: k */
    public CustomDialog f11419k;

    /* JADX INFO: renamed from: l */
    public boolean f11420l;

    /* JADX INFO: renamed from: m */
    public boolean f11421m;

    /* JADX INFO: renamed from: n */
    public int f11422n;

    /* JADX INFO: renamed from: o */
    public final AbstractC13451b<String[]> f11423o;

    /* JADX INFO: renamed from: p */
    public final AbstractC13451b<Intent> f11424p;

    /* JADX INFO: renamed from: cn.p$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11425a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f11426b;

        static {
            int[] iArr = new int[C2427o0.i.values().length];
            try {
                iArr[C2427o0.i.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2427o0.i.DANMAKU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2427o0.i.SINGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2427o0.i.MULTI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C2427o0.i.GIF.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f11425a = iArr;
            int[] iArr2 = new int[C2427o0.g.values().length];
            try {
                iArr2[C2427o0.g.PUSHING.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[C2427o0.g.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[C2427o0.g.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[C2427o0.g.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            f11426b = iArr2;
        }
    }

    /* JADX INFO: renamed from: cn.p$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1", m71961f = "BadgeFragment.kt", m71962l = {221}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11427h;

        /* JADX INFO: renamed from: cn.p$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1$1", m71961f = "BadgeFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11429h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f11430i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C2434p f11431j;

            /* JADX INFO: renamed from: cn.p$b$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1$1$1", m71961f = "BadgeFragment.kt", m71962l = {224}, m71963m = "invokeSuspend")
            public static final class C21474a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11432h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2434p f11433i;

                /* JADX INFO: renamed from: cn.p$b$a$a$a, reason: collision with other inner class name */
                public static final class C21475a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C2434p f11434a;

                    public C21475a(C2434p c2434p) {
                        this.f11434a = c2434p;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C2427o0.i iVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f11434a.m10443e0(iVar);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21474a(C2434p c2434p, InterfaceC2014e<? super C21474a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11433i = c2434p;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21474a(this.f11433i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21474a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11432h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C2427o0.i> interfaceC2041k0M10257q0 = this.f11433i.m10432Q().m10257q0();
                        C21475a c21475a = new C21475a(this.f11433i);
                        this.f11432h = 1;
                        if (interfaceC2041k0M10257q0.mo1397a(c21475a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: cn.p$b$a$b, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1$1$2", m71961f = "BadgeFragment.kt", m71962l = {231}, m71963m = "invokeSuspend")
            public static final class C21476b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11435h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2434p f11436i;

                /* JADX INFO: renamed from: cn.p$b$a$b$a, reason: collision with other inner class name */
                public static final class C21477a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C2434p f11437a;

                    public C21477a(C2434p c2434p) {
                        this.f11437a = c2434p;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m10445a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f11437a.m10432Q().m10260t0(i10);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m10445a(((Number) obj).intValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21476b(C2434p c2434p, InterfaceC2014e<? super C21476b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11436i = c2434p;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21476b(this.f11436i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21476b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11435h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Integer> interfaceC2041k0M10253m0 = this.f11436i.m10432Q().m10253m0();
                        C21477a c21477a = new C21477a(this.f11436i);
                        this.f11435h = 1;
                        if (interfaceC2041k0M10253m0.mo1397a(c21477a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: cn.p$b$a$c */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1$1$3", m71961f = "BadgeFragment.kt", m71962l = {238}, m71963m = "invokeSuspend")
            public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11438h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2434p f11439i;

                /* JADX INFO: renamed from: cn.p$b$a$c$a, reason: collision with other inner class name */
                public static final class C21478a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C2434p f11440a;

                    public C21478a(C2434p c2434p) {
                        this.f11440a = c2434p;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m10446a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        ((AbstractC1940w4) this.f11440a.m8331l()).f8965C.setImageResource(z10 ? R.mipmap.badge_connect_icon : R.mipmap.badge_disconnect_icon);
                        ((AbstractC1940w4) this.f11440a.m8331l()).f8964B.setText(this.f11440a.getString(z10 ? R.string.common_connected : R.string.common_disconnected));
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m10446a(((Boolean) obj).booleanValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(C2434p c2434p, InterfaceC2014e<? super c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11439i = c2434p;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new c(this.f11439i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11438h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Boolean> interfaceC2041k0M10259s0 = this.f11439i.m10432Q().m10259s0();
                        C21478a c21478a = new C21478a(this.f11439i);
                        this.f11438h = 1;
                        if (interfaceC2041k0M10259s0.mo1397a(c21478a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: cn.p$b$a$d */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1$1$4", m71961f = "BadgeFragment.kt", m71962l = {248}, m71963m = "invokeSuspend")
            public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11441h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2434p f11442i;

                /* JADX INFO: renamed from: cn.p$b$a$d$a, reason: collision with other inner class name */
                public static final class C21479a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C2434p f11443a;

                    public C21479a(C2434p c2434p) {
                        this.f11443a = c2434p;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m10447a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (z10) {
                            this.f11443a.m10432Q().m10261u0();
                        }
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m10447a(((Boolean) obj).booleanValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(C2434p c2434p, InterfaceC2014e<? super d> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11442i = c2434p;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new d(this.f11442i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11441h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Boolean> interfaceC2041k0M86840W1 = C17762r.f90892k1.m86958a().m86840W1();
                        C21479a c21479a = new C21479a(this.f11442i);
                        this.f11441h = 1;
                        if (interfaceC2041k0M86840W1.mo1397a(c21479a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: cn.p$b$a$e */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1$1$5", m71961f = "BadgeFragment.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED}, m71963m = "invokeSuspend")
            public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11444h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2434p f11445i;

                /* JADX INFO: renamed from: cn.p$b$a$e$a, reason: collision with other inner class name */
                public static final class C21480a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C2434p f11446a;

                    public C21480a(C2434p c2434p) {
                        this.f11446a = c2434p;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C2427o0.g gVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f11446a.m10442d0(gVar);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(C2434p c2434p, InterfaceC2014e<? super e> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11445i = c2434p;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new e(this.f11445i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11444h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C2427o0.g> interfaceC2041k0M10256p0 = this.f11445i.m10432Q().m10256p0();
                        C21480a c21480a = new C21480a(this.f11445i);
                        this.f11444h = 1;
                        if (interfaceC2041k0M10256p0.mo1397a(c21480a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: cn.p$b$a$f */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1$1$6", m71961f = "BadgeFragment.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER}, m71963m = "invokeSuspend")
            public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11447h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2434p f11448i;

                /* JADX INFO: renamed from: cn.p$b$a$f$a, reason: collision with other inner class name */
                public static final class C21481a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public static final C21481a<T> f11449a = new C21481a<>();

                    /* JADX INFO: renamed from: a */
                    public final Object m10449a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m10449a(((Number) obj).intValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(C2434p c2434p, InterfaceC2014e<? super f> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11448i = c2434p;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new f(this.f11448i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11447h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Integer> interfaceC2041k0M10255o0 = this.f11448i.m10432Q().m10255o0();
                        InterfaceC2028e<? super Integer> interfaceC2028e = C21481a.f11449a;
                        this.f11447h = 1;
                        if (interfaceC2041k0M10255o0.mo1397a(interfaceC2028e, this) == objM10689f) {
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

            /* JADX INFO: renamed from: cn.p$b$a$g */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1$1$7", m71961f = "BadgeFragment.kt", m71962l = {271}, m71963m = "invokeSuspend")
            public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11450h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2434p f11451i;

                /* JADX INFO: renamed from: cn.p$b$a$g$a, reason: collision with other inner class name */
                public static final class C21482a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C2434p f11452a;

                    public C21482a(C2434p c2434p) {
                        this.f11452a = c2434p;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C2427o0.j jVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f11452a.m10433R(jVar);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public g(C2434p c2434p, InterfaceC2014e<? super g> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11451i = c2434p;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new g(this.f11451i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11450h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<C2427o0.j> uiEvents = this.f11451i.m10432Q().getUiEvents();
                        C21482a c21482a = new C21482a(this.f11451i);
                        this.f11450h = 1;
                        if (uiEvents.mo1397a(c21482a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: cn.p$b$a$h */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1$1$8", m71961f = "BadgeFragment.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_SPEC_LAYER}, m71963m = "invokeSuspend")
            public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f11453h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C2434p f11454i;

                /* JADX INFO: renamed from: cn.p$b$a$h$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$observeViewModel$1$1$8$1", m71961f = "BadgeFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
                public static final class C21483a extends AbstractC13442m implements InterfaceC16571p<AbstractC0359d, InterfaceC2014e<? super C20221e0>, Object> {

                    /* JADX INFO: renamed from: h */
                    public int f11455h;

                    /* JADX INFO: renamed from: i */
                    public /* synthetic */ Object f11456i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ C2434p f11457j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21483a(C2434p c2434p, InterfaceC2014e<? super C21483a> interfaceC2014e) {
                        super(2, interfaceC2014e);
                        this.f11457j = c2434p;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                        C21483a c21483a = new C21483a(this.f11457j, interfaceC2014e);
                        c21483a.f11456i = obj;
                        return c21483a;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        AbstractC0359d abstractC0359d = (AbstractC0359d) this.f11456i;
                        C2524c.m10689f();
                        if (this.f11455h != 0) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        if (abstractC0359d instanceof AbstractC0359d.a) {
                            C15836a.f84054a.m80962q(this.f11457j.m8332m()).mo80953a("设备已连接，Fragment使用正常同步功能", new Object[0]);
                            this.f11457j.m10435U(((AbstractC0359d.a) abstractC0359d).m1288d());
                        } else if (abstractC0359d instanceof AbstractC0359d.b) {
                            C15836a.f84054a.m80962q(this.f11457j.m8332m()).mo80953a("设备已断开连接，Fragment切换到添加设备模式", new Object[0]);
                            this.f11457j.f11420l = true;
                        } else {
                            if (!(abstractC0359d instanceof AbstractC0359d.c)) {
                                C16666h.m83504a();
                                return null;
                            }
                            C15836a.f84054a.m80962q(this.f11457j.m8332m()).mo80953a("设备未绑定，Fragment切换到添加设备模式", new Object[0]);
                            this.f11457j.f11420l = true;
                        }
                        return C20221e0.f100007a;
                    }

                    @Override // no.InterfaceC16571p
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(AbstractC0359d abstractC0359d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return ((C21483a) create(abstractC0359d, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public h(C2434p c2434p, InterfaceC2014e<? super h> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f11454i = c2434p;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new h(this.f11454i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f11453h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<AbstractC0359d> interfaceC2041k0M10254n0 = this.f11454i.m10432Q().m10254n0();
                        C21483a c21483a = new C21483a(this.f11454i, null);
                        this.f11453h = 1;
                        if (C2030f.m8702h(interfaceC2041k0M10254n0, c21483a, this) == objM10689f) {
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
            public a(C2434p c2434p, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f11431j = c2434p;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f11431j, interfaceC2014e);
                aVar.f11430i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f11430i;
                C2524c.m10689f();
                if (this.f11429h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21474a(this.f11431j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21476b(this.f11431j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new c(this.f11431j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new d(this.f11431j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new e(this.f11431j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new f(this.f11431j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new g(this.f11431j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new h(this.f11431j, null), 3, null);
                return C20221e0.f100007a;
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2434p.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11427h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                LifecycleOwner viewLifecycleOwner = C2434p.this.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(C2434p.this, null);
                this.f11427h = 1;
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

    /* JADX INFO: renamed from: cn.p$c */
    public static final class c extends RecyclerView.AbstractC1139u {
        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            recyclerView.getClass();
            super.onScrolled(recyclerView, i10, i11);
        }
    }

    /* JADX INFO: renamed from: cn.p$d */
    public static final class d extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: cn.p$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$showProgress$1$onBind$1", m71961f = "BadgeFragment.kt", m71962l = {526}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f11459h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C2434p f11460i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProgressBar f11461j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TextView f11462k;

            /* JADX INFO: renamed from: cn.p$d$a$a, reason: collision with other inner class name */
            public static final class C21484a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ProgressBar f11463a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TextView f11464b;

                public C21484a(ProgressBar progressBar, TextView textView) {
                    this.f11463a = progressBar;
                    this.f11464b = textView;
                }

                /* JADX INFO: renamed from: a */
                public final Object m10452a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f11463a.setProgress(i10);
                    this.f11464b.setText(i10 + "%");
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m10452a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2434p c2434p, ProgressBar progressBar, TextView textView, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f11460i = c2434p;
                this.f11461j = progressBar;
                this.f11462k = textView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f11460i, this.f11461j, this.f11462k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f11459h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M10255o0 = this.f11460i.m10432Q().m10255o0();
                    C21484a c21484a = new C21484a(this.f11461j, this.f11462k);
                    this.f11459h = 1;
                    if (interfaceC2041k0M10255o0.mo1397a(c21484a, this) == objM10689f) {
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

        public d(int i10) {
            super(i10);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progressBar);
            TextView textView = (TextView) view.findViewById(R.id.progress_tv);
            progressBar.setProgress(0);
            textView.setText("0%");
            LifecycleOwner viewLifecycleOwner = C2434p.this.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new a(C2434p.this, progressBar, textView, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: cn.p$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeFragment$showUnbindDeviceDialog$2$1", m71961f = "BadgeFragment.kt", m71962l = {554, 563}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11465h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2434p.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0087, code lost:
        
            if (p766yo.C20917x0.m98062a(200, r7) == r0) goto L20;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11465h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(C2434p.this.m8332m()).mo80953a("=== 开始解绑设备 ===", new Object[0]);
                    InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                    int iM85422c = EnumC17471d.BAJI.m85422c();
                    this.f11465h = 1;
                    if (interfaceC16036c2Mo66942p.mo81756b(iM85422c, this) == objM10689f) {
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
                C2434p.this.m10431P();
                C15836a.f84054a.m80962q(C2434p.this.m8332m()).mo80953a("=== 解绑设备完成 ===", new Object[0]);
                return C20221e0.f100007a;
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(C2434p.this.m8332m()).mo80953a("数据库设备记录删除完成", new Object[0]);
                C17762r.m86744q1(C17762r.f90892k1.m86958a(), false, 1, null);
                aVar.m80962q(C2434p.this.m8332m()).mo80953a("BLE断开连接和状态清理完成", new Object[0]);
                this.f11465h = 2;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C2434p.this.m8332m()).mo80955c(e10, "解绑设备时发生异常", new Object[0]);
                C2434p c2434p = C2434p.this;
                int i11 = R.string.badge_error_unbind_failed_with_reason;
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                PopTip.show(c2434p.getString(i11, message)).iconError();
                try {
                    C2434p.this.m10431P();
                } catch (Exception e11) {
                    C15836a.f84054a.m80962q(C2434p.this.m8332m()).mo80955c(e11, "清理退出失败", new Object[0]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: cn.p$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<Fragment> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f11467f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment) {
            super(0);
            this.f11467f = fragment;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f11467f;
        }
    }

    /* JADX INFO: renamed from: cn.p$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<InterfaceC1018b1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f11468f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC16556a interfaceC16556a) {
            super(0);
            this.f11468f = interfaceC16556a;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1018b1 invoke() {
            return (InterfaceC1018b1) this.f11468f.invoke();
        }
    }

    /* JADX INFO: renamed from: cn.p$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC20227i f11469f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11469f = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return C1004v0.m5167c(this.f11469f).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: cn.p$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f11470f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f11471g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC16556a interfaceC16556a, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11470f = interfaceC16556a;
            this.f11471g = interfaceC20227i;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f11470f;
            if (interfaceC16556a != null && (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) != null) {
                return abstractC15623a;
            }
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f11471g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return interfaceC1031h != null ? interfaceC1031h.getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
        }
    }

    /* JADX INFO: renamed from: cn.p$j */
    public static final class j extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f11472f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f11473g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Fragment fragment, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11472f = fragment;
            this.f11473g = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            C1068z0.c defaultViewModelProviderFactory;
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f11473g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return (interfaceC1031h == null || (defaultViewModelProviderFactory = interfaceC1031h.getDefaultViewModelProviderFactory()) == null) ? this.f11472f.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public C2434p() {
        InterfaceC20227i interfaceC20227iM95604b = C20228j.m95604b(EnumC20229k.NONE, new g(new f(this)));
        this.f11417i = C1004v0.m5166b(this, C15512k0.m79893b(C2427o0.class), new h(interfaceC20227iM95604b), new i(null, interfaceC20227iM95604b), new j(this, interfaceC20227iM95604b));
        this.f11420l = true;
        AbstractC13451b<String[]> abstractC13451bRegisterForActivityResult = registerForActivityResult(new C13803e(), new InterfaceC13450a() { // from class: cn.g
            @Override // p317f.InterfaceC13450a
            /* JADX INFO: renamed from: a */
            public final void mo4908a(Object obj) {
                C2434p.m10411F((Map) obj);
            }
        });
        abstractC13451bRegisterForActivityResult.getClass();
        this.f11423o = abstractC13451bRegisterForActivityResult;
        AbstractC13451b<Intent> abstractC13451bRegisterForActivityResult2 = registerForActivityResult(new C13804f(), new InterfaceC13450a() { // from class: cn.h
            @Override // p317f.InterfaceC13450a
            /* JADX INFO: renamed from: a */
            public final void mo4908a(Object obj) {
                C2434p.m10409D(this.f10928a, (ActivityResult) obj);
            }
        });
        abstractC13451bRegisterForActivityResult2.getClass();
        this.f11424p = abstractC13451bRegisterForActivityResult2;
    }

    /* JADX INFO: renamed from: A */
    public static void m10406A(C2434p c2434p) {
        int i10 = a.f11425a[c2434p.m10432Q().m10257q0().getValue().ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                i11 = 4;
                if (i10 != 4) {
                    if (i10 != 5) {
                        C16666h.m83504a();
                        return;
                    }
                    i11 = 2;
                }
            }
        }
        c2434p.f11422n = i11;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m10407B(C2434p c2434p, MessageDialog messageDialog, View view) {
        LifecycleOwner viewLifecycleOwner = c2434p.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, c2434p.new e(null), 3, null);
        return false;
    }

    /* JADX INFO: renamed from: C */
    public static void m10408C(C2434p c2434p, View view) {
        AbstractC0359d value = c2434p.m10432Q().m10254n0().getValue();
        if ((value instanceof AbstractC0359d.c) || (value instanceof AbstractC0359d.b)) {
            c2434p.m10431P();
        } else {
            c2434p.m10440b0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D */
    public static void m10409D(final C2434p c2434p, ActivityResult activityResult) {
        activityResult.getClass();
        C21124d.m98653a().m98658f(c2434p, 0, activityResult.getResultCode(), activityResult.getData());
        ((AbstractC1940w4) c2434p.m8331l()).m4557s().post(new Runnable() { // from class: cn.b
            @Override // java.lang.Runnable
            public final void run() {
                C2434p.m10422s(this.f10481a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public static C20221e0 m10410E(C2434p c2434p, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2403l0 c2403l0 = (C2403l0) aVar.m93082k();
        if (!c2403l0.m10120c()) {
            c2434p.m10432Q().m10266z0(c2403l0.m10119b());
            int i11 = a.f11425a[c2403l0.m10119b().ordinal()];
            int i12 = 1;
            if (i11 == 1) {
                i12 = 0;
            } else if (i11 != 2) {
                i12 = 3;
                if (i11 != 3) {
                    i12 = 4;
                    if (i11 != 4) {
                        if (i11 != 5) {
                            C16666h.m83504a();
                            return null;
                        }
                        i12 = 2;
                    }
                }
            }
            ((AbstractC1940w4) c2434p.m8331l()).f8968F.setCurrentItem(i12);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: F */
    public static void m10411F(Map map) {
        map.getClass();
        Collection collectionValues = map.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    return;
                }
            }
        }
        MyApp.f69527f.m66896a().m66891v();
    }

    /* JADX INFO: renamed from: G */
    public static void m10412G() {
    }

    /* JADX INFO: renamed from: T */
    private final void m10419T() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new b(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X */
    private final void m10420X() {
        C2427o0.i iVar = C2427o0.i.VIDEO;
        String string = getString(R.string.badge_video_title);
        string.getClass();
        C2403l0 c2403l0 = new C2403l0(iVar, string, false, 4, null);
        C2427o0.i iVar2 = C2427o0.i.DANMAKU;
        String string2 = getString(R.string.badge_danmaku_title);
        string2.getClass();
        C2403l0 c2403l1 = new C2403l0(iVar2, string2, false, 4, null);
        C2427o0.i iVar3 = C2427o0.i.GIF;
        String string3 = getString(R.string.badge_gif_title);
        string3.getClass();
        C2403l0 c2403l2 = new C2403l0(iVar3, string3, false, 4, null);
        C2427o0.i iVar4 = C2427o0.i.SINGLE;
        String string4 = getString(R.string.badge_single_image_title);
        string4.getClass();
        C2403l0 c2403l3 = new C2403l0(iVar4, string4, false, 4, null);
        C2427o0.i iVar5 = C2427o0.i.MULTI;
        String string5 = getString(R.string.badge_mutil_image_title);
        string5.getClass();
        List<? extends Object> listM97730q = C20803r.m97730q(c2403l0, c2403l1, c2403l2, c2403l3, new C2403l0(iVar5, string5, false, 4, null));
        RecyclerView recyclerView = ((AbstractC1940w4) m8331l()).f8967E;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: cn.i
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2434p.m10427x(this.f10939a, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(listM97730q);
        ((AbstractC1940w4) m8331l()).f8967E.post(new Runnable() { // from class: cn.j
            @Override // java.lang.Runnable
            public final void run() {
                C2434p.m10406A(this.f10974a);
            }
        });
        ((AbstractC1940w4) m8331l()).f8967E.addOnScrollListener(new c());
        ((AbstractC1940w4) m8331l()).f8966D.setOnClickListener(new View.OnClickListener() { // from class: cn.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2434p.m10408C(this.f10984a, view);
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    private final void m10421a0() {
        this.f11419k = CustomDialog.show(new d(R.layout.progress_layout)).setMaskColor(Color.parseColor("#4D000000")).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public static void m10422s(final C2434p c2434p) {
        ((AbstractC1940w4) c2434p.m8331l()).m4557s().postDelayed(new Runnable() { // from class: cn.f
            @Override // java.lang.Runnable
            public final void run() {
                C2434p.m10429z(this.f10736a);
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: t */
    public static void m10423t(C2427o0.i iVar, C2434p c2434p) {
        int i10 = a.f11425a[iVar.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                i11 = 4;
                if (i10 != 4) {
                    if (i10 != 5) {
                        C16666h.m83504a();
                        return;
                    }
                    i11 = 2;
                }
            }
        }
        c2434p.f11422n = i11;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m10424u(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: v */
    public static int m10425v(C2403l0 c2403l0, int i10) {
        c2403l0.getClass();
        return R.layout.item_badge_tab;
    }

    /* JADX INFO: renamed from: w */
    public static void m10426w(C2434p c2434p) {
        c2434p.m10441c0();
    }

    /* JADX INFO: renamed from: x */
    public static C20221e0 m10427x(final C2434p c2434p, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: cn.m
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2434p.m10425v((C2403l0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2403l0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2403l0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2403l0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: cn.n
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2434p.m10428y((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.tab_item, new InterfaceC16571p() { // from class: cn.o
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2434p.m10410E(this.f11183a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: y */
    public static C20221e0 m10428y(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C2403l0 c2403l0 = (C2403l0) aVar.m93082k();
        AbstractC1787k8 abstractC1787k8 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1787k8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1787k8)) {
                    objInvoke = null;
                }
                AbstractC1787k8 abstractC1787k9 = (AbstractC1787k8) objInvoke;
                aVar.m93086o(abstractC1787k9);
                abstractC1787k8 = abstractC1787k9;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1787k8 = (AbstractC1787k8) (interfaceC18964aM93084m instanceof AbstractC1787k8 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1787k8 != null) {
            abstractC1787k8.mo8427Q(Boolean.valueOf(c2403l0.m10120c()));
            abstractC1787k8.f8286B.setText(c2403l0.m10118a());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: z */
    public static void m10429z(C2434p c2434p) {
        c2434p.m10441c0();
    }

    /* JADX INFO: renamed from: O */
    public final void m10430O() {
        this.f11423o.m71989a(new String[]{Permission.POST_NOTIFICATIONS, Permission.BLUETOOTH_SCAN, Permission.BLUETOOTH_CONNECT});
    }

    /* JADX INFO: renamed from: P */
    public final void m10431P() {
        try {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(m8332m()).mo80953a("=== 开始清理UI状态并退出 ===", new Object[0]);
            CustomDialog customDialog = this.f11419k;
            if (customDialog != null) {
                customDialog.dismiss();
            }
            this.f11419k = null;
            aVar.m80962q(m8332m()).mo80953a("自定义对话框已清理", new Object[0]);
            aVar.m80962q(m8332m()).mo80953a("🔍 验证清理结果:", new Object[0]);
            C15836a.b bVarM80962q = aVar.m80962q(m8332m());
            C21275b0 c21275b0 = C21275b0.f103086a;
            bVarM80962q.mo80953a("  ├─ DEVICE_BIND_STATE: " + C21275b0.m99160b(c21275b0, "device_bind_state", false, 2, null), new Object[0]);
            aVar.m80962q(m8332m()).mo80953a("  ├─ DEVICE_MAC: " + c21275b0.m99174n("device_mac", "已清除"), new Object[0]);
            aVar.m80962q(m8332m()).mo80953a("  └─ FUNCTION_BYTES size: " + c21275b0.m99168c("function_bytes", new byte[0]).length, new Object[0]);
            C19531e.m93722s(C17709h.m86336c("/app/DeviceListActivity").m93734v(268435456), null, null, 3, null);
            aVar.m80962q(m8332m()).mo80953a("✅ 已触发页面跳转", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "清理UI状态时发生异常", new Object[0]);
            try {
                if (isAdded()) {
                    requireActivity().finish();
                }
            } catch (Exception e11) {
                C15836a.f84054a.m80962q(m8332m()).mo80955c(e11, "紧急退出时发生异常", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public final C2427o0 m10432Q() {
        return (C2427o0) this.f11417i.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final void m10433R(C2427o0.j jVar) {
        if (jVar instanceof C2427o0.j.C21469j) {
            PopTip.show(((C2427o0.j.C21469j) jVar).m10283a()).iconSuccess();
            return;
        }
        if (jVar instanceof C2427o0.j.f) {
            PopTip.show(((C2427o0.j.f) jVar).m10279a()).iconError();
            return;
        }
        if (jVar instanceof C2427o0.j.i) {
            PopTip.show(((C2427o0.j.i) jVar).m10282a()).iconError();
            return;
        }
        if (jVar instanceof C2427o0.j.g) {
            m10439Z(((C2427o0.j.g) jVar).m10280a(), false);
            return;
        }
        if (jVar instanceof C2427o0.j.h) {
            m10439Z(((C2427o0.j.h) jVar).m10281a(), true);
            return;
        }
        if (C15526s.m79938b(jVar, C2427o0.j.d.f11252a) || C15526s.m79938b(jVar, C2427o0.j.b.f11250a) || C15526s.m79938b(jVar, C2427o0.j.c.f11251a)) {
            return;
        }
        if (C15526s.m79938b(jVar, C2427o0.j.e.f11253a)) {
            PopTip.show(getString(R.string.badge_error_send_timeout)).iconError();
        } else {
            if (C15526s.m79938b(jVar, C2427o0.j.a.f11249a)) {
                return;
            }
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m10434S() {
        if (this.f11420l) {
            this.f11420l = false;
            m10430O();
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m10435U(boolean z10) {
        if (z10) {
            this.f11420l = true;
            m10434S();
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m10436V() {
        int i10 = a.f11426b[m10432Q().m10256p0().getValue().ordinal()];
        if (i10 == 1) {
            CustomDialog customDialog = this.f11419k;
            if (customDialog == null || customDialog == null || !customDialog.isShow()) {
                C15836a.f84054a.m80962q(m8332m()).mo80953a("检测到正在推送，恢复进度弹窗", new Object[0]);
                m10421a0();
                return;
            }
            return;
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4) {
                return;
            }
            C16666h.m83504a();
            return;
        }
        CustomDialog customDialog2 = this.f11419k;
        if (customDialog2 == null || !customDialog2.isShow()) {
            return;
        }
        C15836a.f84054a.m80962q(m8332m()).mo80953a("检测到推送已完成，关闭遗留的进度弹窗", new Object[0]);
        CustomDialog customDialog3 = this.f11419k;
        if (customDialog3 != null) {
            customDialog3.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: W */
    public final void m10437W() {
        ((AbstractC1940w4) m8331l()).mo8520O(m10432Q());
        ((AbstractC1940w4) m8331l()).mo4547H(getViewLifecycleOwner());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005e A[PHI: r4
      0x005e: PHI (r4v4 int) = (r4v1 int), (r4v5 int) binds: [B:8:0x004e, B:10:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Y */
    public final void m10438Y() {
        this.f11418j = new C2442q(this);
        ViewPager2 viewPager2 = ((AbstractC1940w4) m8331l()).f8968F;
        C2442q c2442q = this.f11418j;
        if (c2442q == null) {
            C15526s.m79949m("fragmentAdapter");
            c2442q = null;
        }
        viewPager2.setAdapter(c2442q);
        ((AbstractC1940w4) m8331l()).f8968F.setUserInputEnabled(false);
        int i10 = 4;
        ((AbstractC1940w4) m8331l()).f8968F.setOffscreenPageLimit(4);
        C2427o0.i value = m10432Q().m10257q0().getValue();
        int i11 = a.f11425a[value.ordinal()];
        int i12 = 1;
        if (i11 == 1) {
            i10 = 0;
        } else if (i11 != 2) {
            i12 = 3;
            if (i11 == 3) {
                i10 = i12;
            } else if (i11 != 4) {
                if (i11 != 5) {
                    C16666h.m83504a();
                    return;
                }
                i10 = 2;
            }
        } else {
            i10 = i12;
        }
        ((AbstractC1940w4) m8331l()).f8968F.setCurrentItem(i10);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("ViewPager初始化完成，初始Tab=" + value + "，初始位置=" + i10, new Object[0]);
    }

    /* JADX INFO: renamed from: Z */
    public final void m10439Z(String str, boolean z10) {
        if (z10) {
            PopTip.show(str).iconWarning();
        } else {
            PopTip.show(str).iconError();
        }
        C15836a.f84054a.m80962q(m8332m()).mo80953a("fetch badge info failed popup shown by BadgeFragment", new Object[0]);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m10440b0() {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.device_unbind)).setMessage(getString(R.string.device_unbind_confirm));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(requireContext().getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: cn.d
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C2434p.m10407B(this.f10715a, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: cn.e
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C2434p.m10424u((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c0 */
    public final void m10441c0() {
        if (this.f7346e == 0 || ((AbstractC1940w4) m8331l()).f8968F.getAdapter() == null) {
            C15836a.f84054a.m80962q(m8332m()).mo80959n("ViewPager还未准备好，跳过状态同步", new Object[0]);
            return;
        }
        try {
            C2427o0.i value = m10432Q().m10257q0().getValue();
            int i10 = a.f11425a[value.ordinal()];
            int i11 = 1;
            if (i10 == 1) {
                i11 = 0;
            } else if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 4;
                    if (i10 != 4) {
                        if (i10 != 5) {
                            throw new C20230l();
                        }
                        i11 = 2;
                    }
                }
            }
            if (((AbstractC1940w4) m8331l()).f8968F.getCurrentItem() != i11) {
                C15836a.f84054a.m80962q(m8332m()).mo80953a("ViewPager状态异常，当前位置=" + ((AbstractC1940w4) m8331l()).f8968F.getCurrentItem() + "，目标位置=" + i11 + "，强制同步", new Object[0]);
                ((AbstractC1940w4) m8331l()).f8968F.m6730j(i11, false);
                m10443e0(value);
            } else {
                C15836a.f84054a.m80962q(m8332m()).mo80953a("ViewPager状态正常，当前位置=" + ((AbstractC1940w4) m8331l()).f8968F.getCurrentItem() + "，目标位置=" + i11, new Object[0]);
            }
            ((AbstractC1940w4) m8331l()).f8967E.post(new Runnable() { // from class: cn.c
                @Override // java.lang.Runnable
                public final void run() {
                    C2434p.m10412G();
                }
            });
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "同步ViewPager状态时发生异常", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m10442d0(C2427o0.g gVar) {
        if (!this.f11421m) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("页面不可见，跳过推送状态更新: state=" + gVar, new Object[0]);
            return;
        }
        int i10 = a.f11426b[gVar.ordinal()];
        if (i10 == 1) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("页面可见，显示进度弹窗", new Object[0]);
            m10421a0();
            return;
        }
        if (i10 == 2) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("推送成功，关闭进度弹窗", new Object[0]);
            CustomDialog customDialog = this.f11419k;
            if (customDialog != null) {
                customDialog.dismiss();
                return;
            }
            return;
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return;
            }
            C16666h.m83504a();
        } else {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("推送失败，关闭进度弹窗", new Object[0]);
            CustomDialog customDialog2 = this.f11419k;
            if (customDialog2 != null) {
                customDialog2.dismiss();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e0 */
    public final void m10443e0(final C2427o0.i iVar) {
        RecyclerView.AbstractC1126h adapter = ((AbstractC1940w4) m8331l()).f8967E.getAdapter();
        if (adapter == null || adapter.getItemCount() <= 0) {
            return;
        }
        RecyclerView recyclerView = ((AbstractC1940w4) m8331l()).f8967E;
        recyclerView.getClass();
        List<Object> listM8222g = C1571b.m8222g(recyclerView);
        if (!(listM8222g instanceof List)) {
            listM8222g = null;
        }
        if (listM8222g != null) {
            Iterator<T> it = listM8222g.iterator();
            while (it.hasNext()) {
                C2403l0 c2403l0 = (C2403l0) it.next();
                c2403l0.m10121d(c2403l0.m10119b() == iVar);
            }
        }
        adapter.notifyDataSetChanged();
        ((AbstractC1940w4) m8331l()).f8967E.post(new Runnable() { // from class: cn.l
            @Override // java.lang.Runnable
            public final void run() {
                C2434p.m10423t(iVar, this);
            }
        });
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_badge;
    }

    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        CustomDialog customDialog;
        super.onDestroyView();
        if (m10432Q().m10256p0().getValue() != C2427o0.g.PUSHING && (customDialog = this.f11419k) != null) {
            customDialog.dismiss();
        }
        this.f11419k = null;
    }

    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f11421m = false;
        C15836a.f84054a.m80962q(m8332m()).mo80953a("Fragment不可见，isFragmentVisible=false", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f11421m = true;
        C15836a.f84054a.m80962q(m8332m()).mo80953a("Fragment可见，isFragmentVisible=true", new Object[0]);
        m10436V();
        if (C21275b0.f103086a.m99167a("connected_flag", false)) {
            m10434S();
        }
        ((AbstractC1940w4) m8331l()).m4557s().post(new Runnable() { // from class: cn.a
            @Override // java.lang.Runnable
            public final void run() {
                C2434p.m10426w(this.f10383a);
            }
        });
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        m10437W();
        m10438Y();
        m10420X();
        C17762r.f90892k1.m86958a().m86931t2();
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        m10419T();
    }
}
