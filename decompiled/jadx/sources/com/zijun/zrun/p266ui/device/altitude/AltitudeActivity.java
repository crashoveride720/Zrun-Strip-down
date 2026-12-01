package com.zijun.zrun.p266ui.device.altitude;

import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1857q;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.mapapi.http.HttpClient;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import java.text.DecimalFormat;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class AltitudeActivity extends AbstractActivityC12349a<AbstractC1857q> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f69893h = new C1066y0(C15512k0.m79893b(C12405a.class), new C12403d(this), new C12402c(this), new C12404e(null, this));

    /* JADX INFO: renamed from: i */
    public final DecimalFormat f69894i = new DecimalFormat("0.00");

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$a */
    public static final /* synthetic */ class C12400a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f69895a;

        static {
            int[] iArr = new int[C12405a.b.values().length];
            try {
                iArr[C12405a.b.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C12405a.b.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C12405a.b.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C12405a.b.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f69895a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeActivity$observeViewModel$1", m71961f = "AltitudeActivity.kt", m71962l = {42}, m71963m = "invokeSuspend")
    public static final class C12401b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69896h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeActivity$observeViewModel$1$1", m71961f = "AltitudeActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69898h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f69899i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AltitudeActivity f69900j;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeActivity$observeViewModel$1$1$1", m71961f = "AltitudeActivity.kt", m71962l = {45}, m71963m = "invokeSuspend")
            public static final class C21586a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69901h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AltitudeActivity f69902i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$a$a, reason: collision with other inner class name */
                public static final class C21587a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ AltitudeActivity f69903a;

                    public C21587a(AltitudeActivity altitudeActivity) {
                        this.f69903a = altitudeActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m67298a(float f10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f69903a.m67293W(f10);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m67298a(((Number) obj).floatValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21586a(AltitudeActivity altitudeActivity, InterfaceC2014e<? super C21586a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69902i = altitudeActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21586a(this.f69902i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21586a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69901h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Float> interfaceC2041k0M67311X = this.f69902i.m67290T().m67311X();
                        C21587a c21587a = new C21587a(this.f69902i);
                        this.f69901h = 1;
                        if (interfaceC2041k0M67311X.mo1397a(c21587a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeActivity$observeViewModel$1$1$2", m71961f = "AltitudeActivity.kt", m71962l = {51}, m71963m = "invokeSuspend")
            public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69904h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AltitudeActivity f69905i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$b$a, reason: collision with other inner class name */
                public static final class C21588a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ AltitudeActivity f69906a;

                    public C21588a(AltitudeActivity altitudeActivity) {
                        this.f69906a = altitudeActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m67299a(float f10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f69906a.m67297a0(f10);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m67299a(((Number) obj).floatValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(AltitudeActivity altitudeActivity, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69905i = altitudeActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new b(this.f69905i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69904h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Float> interfaceC2041k0M67316c0 = this.f69905i.m67290T().m67316c0();
                        C21588a c21588a = new C21588a(this.f69905i);
                        this.f69904h = 1;
                        if (interfaceC2041k0M67316c0.mo1397a(c21588a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$c */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeActivity$observeViewModel$1$1$3", m71961f = "AltitudeActivity.kt", m71962l = {57}, m71963m = "invokeSuspend")
            public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69907h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AltitudeActivity f69908i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$c$a, reason: collision with other inner class name */
                public static final class C21589a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ AltitudeActivity f69909a;

                    public C21589a(AltitudeActivity altitudeActivity) {
                        this.f69909a = altitudeActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m67300a(double d10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f69909a.m67295Y(d10);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m67300a(((Number) obj).doubleValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(AltitudeActivity altitudeActivity, InterfaceC2014e<? super c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69908i = altitudeActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new c(this.f69908i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69907h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Double> interfaceC2041k0M67313Z = this.f69908i.m67290T().m67313Z();
                        C21589a c21589a = new C21589a(this.f69908i);
                        this.f69907h = 1;
                        if (interfaceC2041k0M67313Z.mo1397a(c21589a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$d */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeActivity$observeViewModel$1$1$4", m71961f = "AltitudeActivity.kt", m71962l = {63}, m71963m = "invokeSuspend")
            public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69910h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AltitudeActivity f69911i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$d$a, reason: collision with other inner class name */
                public static final class C21590a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ AltitudeActivity f69912a;

                    public C21590a(AltitudeActivity altitudeActivity) {
                        this.f69912a = altitudeActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m67301a(double d10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f69912a.m67296Z(d10);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m67301a(((Number) obj).doubleValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(AltitudeActivity altitudeActivity, InterfaceC2014e<? super d> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69911i = altitudeActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new d(this.f69911i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69910h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Double> interfaceC2041k0M67315b0 = this.f69911i.m67290T().m67315b0();
                        C21590a c21590a = new C21590a(this.f69911i);
                        this.f69910h = 1;
                        if (interfaceC2041k0M67315b0.mo1397a(c21590a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$e */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeActivity$observeViewModel$1$1$5", m71961f = "AltitudeActivity.kt", m71962l = {69}, m71963m = "invokeSuspend")
            public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69913h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AltitudeActivity f69914i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$e$a, reason: collision with other inner class name */
                public static final class C21591a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ AltitudeActivity f69915a;

                    public C21591a(AltitudeActivity altitudeActivity) {
                        this.f69915a = altitudeActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f69915a.m67294X(str);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(AltitudeActivity altitudeActivity, InterfaceC2014e<? super e> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69914i = altitudeActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new e(this.f69914i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69913h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<String> interfaceC2041k0M67312Y = this.f69914i.m67290T().m67312Y();
                        C21591a c21591a = new C21591a(this.f69914i);
                        this.f69913h = 1;
                        if (interfaceC2041k0M67312Y.mo1397a(c21591a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$f */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeActivity$observeViewModel$1$1$6", m71961f = "AltitudeActivity.kt", m71962l = {PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER}, m71963m = "invokeSuspend")
            public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69916h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AltitudeActivity f69917i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$f$a, reason: collision with other inner class name */
                public static final class C21592a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ AltitudeActivity f69918a;

                    public C21592a(AltitudeActivity altitudeActivity) {
                        this.f69918a = altitudeActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C12405a.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f69918a.m67291U(bVar);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(AltitudeActivity altitudeActivity, InterfaceC2014e<? super f> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69917i = altitudeActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new f(this.f69917i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69916h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C12405a.b> interfaceC2041k0M67314a0 = this.f69917i.m67290T().m67314a0();
                        C21592a c21592a = new C21592a(this.f69917i);
                        this.f69916h = 1;
                        if (interfaceC2041k0M67314a0.mo1397a(c21592a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$g */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.altitude.AltitudeActivity$observeViewModel$1$1$7", m71961f = "AltitudeActivity.kt", m71962l = {81}, m71963m = "invokeSuspend")
            public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69919h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AltitudeActivity f69920i;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$b$a$g$a, reason: collision with other inner class name */
                public static final class C21593a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ AltitudeActivity f69921a;

                    public C21593a(AltitudeActivity altitudeActivity) {
                        this.f69921a = altitudeActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C12405a.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f69921a.m67292V(cVar);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public g(AltitudeActivity altitudeActivity, InterfaceC2014e<? super g> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69920i = altitudeActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new g(this.f69920i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69919h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<C12405a.c> uiEvents = this.f69920i.m67290T().getUiEvents();
                        C21593a c21593a = new C21593a(this.f69920i);
                        this.f69919h = 1;
                        if (uiEvents.mo1397a(c21593a, this) == objM10689f) {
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
            public a(AltitudeActivity altitudeActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69900j = altitudeActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f69900j, interfaceC2014e);
                aVar.f69899i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f69899i;
                C2524c.m10689f();
                if (this.f69898h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21586a(this.f69900j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new b(this.f69900j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new c(this.f69900j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new d(this.f69900j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new e(this.f69900j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new f(this.f69900j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new g(this.f69900j, null), 3, null);
                return C20221e0.f100007a;
            }
        }

        public C12401b(InterfaceC2014e<? super C12401b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AltitudeActivity.this.new C12401b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12401b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69896h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AltitudeActivity altitudeActivity = AltitudeActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(altitudeActivity, null);
                this.f69896h = 1;
                if (C1030g0.m5278b(altitudeActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$c */
    public static final class C12402c extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f69922f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12402c(ActivityC12919j activityC12919j) {
            super(0);
            this.f69922f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f69922f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$d */
    public static final class C12403d extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f69923f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12403d(ActivityC12919j activityC12919j) {
            super(0);
            this.f69923f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f69923f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.altitude.AltitudeActivity$e */
    public static final class C12404e extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f69924f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f69925g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12404e(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f69924f = interfaceC16556a;
            this.f69925g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f69924f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f69925g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12401b(null), 3, null);
    }

    /* JADX INFO: renamed from: T */
    public final C12405a m67290T() {
        return (C12405a) this.f69893h.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final void m67291U(C12405a.b bVar) {
        int i10 = C12400a.f69895a[bVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                WaitDialog.show(getString(R.string.altitude_locating_waiting));
                return;
            }
            if (i10 == 3) {
                WaitDialog.dismiss();
                C15836a.f84054a.m80962q(getTAG()).mo80953a("海拔气压数据加载成功", new Object[0]);
            } else if (i10 != 4) {
                C16666h.m83504a();
            } else {
                WaitDialog.dismiss();
                C15836a.f84054a.m80962q(getTAG()).mo80954b("海拔气压数据加载失败", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m67292V(C12405a.c cVar) {
        if (cVar instanceof C12405a.c.a) {
            C15836a.f84054a.m80962q(getTAG()).mo80954b(((C12405a.c.a) cVar).m67321a(), new Object[0]);
        } else {
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m67293W(float f10) {
        getMBind().f8595B.setText(this.f69894i.format(Float.valueOf(f10)));
    }

    /* JADX INFO: renamed from: X */
    public final void m67294X(String str) {
        TextView textView = getMBind().f8597D;
        if (str.length() == 0) {
            str = HttpClient.ENDFLAG;
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: Y */
    public final void m67295Y(double d10) {
        getMBind().f8600G.setText(d10 == 0.0d ? "00.00" : this.f69894i.format(d10));
    }

    /* JADX INFO: renamed from: Z */
    public final void m67296Z(double d10) {
        getMBind().f8601H.setText(d10 == 0.0d ? "000.00" : this.f69894i.format(d10));
    }

    /* JADX INFO: renamed from: a0 */
    public final void m67297a0(float f10) {
        getMBind().f8602I.setText(f10 > LlmConfig.TEMPERATURE_MIN ? String.valueOf((int) f10) : HttpClient.ENDFLAG);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_altitude;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.altitude_toolbar_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8603J.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        observeViewModel();
        m67290T().m67318e0();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WaitDialog.dismiss();
        m67290T().cleanup();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m67290T().m67318e0();
    }
}
