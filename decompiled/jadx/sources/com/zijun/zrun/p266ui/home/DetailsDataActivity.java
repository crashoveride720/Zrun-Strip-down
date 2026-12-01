package com.zijun.zrun.p266ui.home;

import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1936w0;
import bm.AbstractC1970y8;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.drake.spannable.span.ColorSpan;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.DetailsDataActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import nl.C16498a0;
import nl.C16500b0;
import nl.C16501c;
import nl.C16503d;
import nl.C16507f;
import nl.C16508g;
import nl.C16515n;
import nl.C16519r;
import nl.C16527z;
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
import p764ym.C20703b0;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21318t0;
import sa.C18444a;

/* JADX INFO: loaded from: classes5.dex */
public final class DetailsDataActivity extends AbstractActivityC12349a<AbstractC1936w0> {

    /* JADX INFO: renamed from: j */
    public static final C12656a f71676j = new C12656a(null);

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71677h = new C1066y0(C15512k0.m79893b(C20703b0.class), new C12667l(this), new C12666k(this), new C12668m(null, this));

    /* JADX INFO: renamed from: i */
    public int f71678i;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.DetailsDataActivity$init$10", m71961f = "DetailsDataActivity.kt", m71962l = {330}, m71963m = "invokeSuspend")
    public static final class C12657b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71679h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DetailsDataActivity f71681a;

            public a(DetailsDataActivity detailsDataActivity) {
                this.f71681a = detailsDataActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16527z> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71681a.getMBind().f8934B;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12657b(InterfaceC2014e<? super C12657b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DetailsDataActivity.this.new C12657b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12657b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71679h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16527z>> interfaceC2041k0M97348r0 = DetailsDataActivity.this.m68686f0().m97348r0();
                a aVar = new a(DetailsDataActivity.this);
                this.f71679h = 1;
                if (interfaceC2041k0M97348r0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.DetailsDataActivity$init$2", m71961f = "DetailsDataActivity.kt", m71962l = {254}, m71963m = "invokeSuspend")
    public static final class C12658c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71682h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DetailsDataActivity f71684a;

            public a(DetailsDataActivity detailsDataActivity) {
                this.f71684a = detailsDataActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16515n> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71684a.getMBind().f8934B;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12658c(InterfaceC2014e<? super C12658c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DetailsDataActivity.this.new C12658c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12658c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71682h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16515n>> interfaceC2041k0M97345o0 = DetailsDataActivity.this.m68686f0().m97345o0();
                a aVar = new a(DetailsDataActivity.this);
                this.f71682h = 1;
                if (interfaceC2041k0M97345o0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.DetailsDataActivity$init$3", m71961f = "DetailsDataActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER}, m71963m = "invokeSuspend")
    public static final class C12659d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71685h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DetailsDataActivity f71687a;

            public a(DetailsDataActivity detailsDataActivity) {
                this.f71687a = detailsDataActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16501c> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71687a.getMBind().f8934B;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12659d(InterfaceC2014e<? super C12659d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DetailsDataActivity.this.new C12659d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12659d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71685h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16501c>> interfaceC2041k0M97343m0 = DetailsDataActivity.this.m68686f0().m97343m0();
                a aVar = new a(DetailsDataActivity.this);
                this.f71685h = 1;
                if (interfaceC2041k0M97343m0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.DetailsDataActivity$init$4", m71961f = "DetailsDataActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_ZOOM_UPDATE}, m71963m = "invokeSuspend")
    public static final class C12660e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71688h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DetailsDataActivity f71690a;

            public a(DetailsDataActivity detailsDataActivity) {
                this.f71690a = detailsDataActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16503d> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71690a.getMBind().f8934B;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12660e(InterfaceC2014e<? super C12660e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DetailsDataActivity.this.new C12660e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12660e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71688h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16503d>> interfaceC2041k0M97344n0 = DetailsDataActivity.this.m68686f0().m97344n0();
                a aVar = new a(DetailsDataActivity.this);
                this.f71688h = 1;
                if (interfaceC2041k0M97344n0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.DetailsDataActivity$init$5", m71961f = "DetailsDataActivity.kt", m71962l = {283}, m71963m = "invokeSuspend")
    public static final class C12661f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71691h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DetailsDataActivity f71693a;

            public a(DetailsDataActivity detailsDataActivity) {
                this.f71693a = detailsDataActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16498a0> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71693a.getMBind().f8934B;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12661f(InterfaceC2014e<? super C12661f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DetailsDataActivity.this.new C12661f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12661f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71691h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16498a0>> interfaceC2041k0M97349s0 = DetailsDataActivity.this.m68686f0().m97349s0();
                a aVar = new a(DetailsDataActivity.this);
                this.f71691h = 1;
                if (interfaceC2041k0M97349s0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.DetailsDataActivity$init$6", m71961f = "DetailsDataActivity.kt", m71962l = {292}, m71963m = "invokeSuspend")
    public static final class C12662g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71694h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DetailsDataActivity f71696a;

            public a(DetailsDataActivity detailsDataActivity) {
                this.f71696a = detailsDataActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16508g> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71696a.getMBind().f8934B;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12662g(InterfaceC2014e<? super C12662g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DetailsDataActivity.this.new C12662g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12662g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71694h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16508g>> interfaceC2041k0M97342l0 = DetailsDataActivity.this.m68686f0().m97342l0();
                a aVar = new a(DetailsDataActivity.this);
                this.f71694h = 1;
                if (interfaceC2041k0M97342l0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.DetailsDataActivity$init$7", m71961f = "DetailsDataActivity.kt", m71962l = {302}, m71963m = "invokeSuspend")
    public static final class C12663h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71697h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DetailsDataActivity f71699a;

            public a(DetailsDataActivity detailsDataActivity) {
                this.f71699a = detailsDataActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16500b0> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71699a.getMBind().f8934B;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12663h(InterfaceC2014e<? super C12663h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DetailsDataActivity.this.new C12663h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12663h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71697h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16500b0>> interfaceC2041k0M97350t0 = DetailsDataActivity.this.m68686f0().m97350t0();
                a aVar = new a(DetailsDataActivity.this);
                this.f71697h = 1;
                if (interfaceC2041k0M97350t0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.DetailsDataActivity$init$8", m71961f = "DetailsDataActivity.kt", m71962l = {312}, m71963m = "invokeSuspend")
    public static final class C12664i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71700h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DetailsDataActivity f71702a;

            public a(DetailsDataActivity detailsDataActivity) {
                this.f71702a = detailsDataActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16507f> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71702a.getMBind().f8934B;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12664i(InterfaceC2014e<? super C12664i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DetailsDataActivity.this.new C12664i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12664i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71700h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16507f>> interfaceC2041k0M97341k0 = DetailsDataActivity.this.m68686f0().m97341k0();
                a aVar = new a(DetailsDataActivity.this);
                this.f71700h = 1;
                if (interfaceC2041k0M97341k0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.DetailsDataActivity$init$9", m71961f = "DetailsDataActivity.kt", m71962l = {321}, m71963m = "invokeSuspend")
    public static final class C12665j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71703h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DetailsDataActivity f71705a;

            public a(DetailsDataActivity detailsDataActivity) {
                this.f71705a = detailsDataActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16519r> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                RecyclerView recyclerView = this.f71705a.getMBind().f8934B;
                recyclerView.getClass();
                C1571b.m8229n(recyclerView, list, false, null, 6, null);
                return C20221e0.f100007a;
            }
        }

        public C12665j(InterfaceC2014e<? super C12665j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DetailsDataActivity.this.new C12665j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12665j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71703h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16519r>> interfaceC2041k0M97346p0 = DetailsDataActivity.this.m68686f0().m97346p0();
                a aVar = new a(DetailsDataActivity.this);
                this.f71703h = 1;
                if (interfaceC2041k0M97346p0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$k */
    public static final class C12666k extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71706f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12666k(ActivityC12919j activityC12919j) {
            super(0);
            this.f71706f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71706f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$l */
    public static final class C12667l extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71707f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12667l(ActivityC12919j activityC12919j) {
            super(0);
            this.f71707f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71707f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$m */
    public static final class C12668m extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71708f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71709g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12668m(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71708f = interfaceC16556a;
            this.f71709g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71708f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71709g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m68666K(C16515n c16515n, int i10) {
        c16515n.getClass();
        return R.layout.item_detail_data;
    }

    /* JADX INFO: renamed from: M */
    public static int m68667M(C16500b0 c16500b0, int i10) {
        c16500b0.getClass();
        return R.layout.item_detail_data;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m68668N(C19275e.a aVar) throws IllegalAccessException {
        AbstractC1970y8 abstractC1970y8;
        aVar.getClass();
        C16527z c16527z = (C16527z) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1970y8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1970y8)) {
                    objInvoke = null;
                }
                abstractC1970y8 = (AbstractC1970y8) objInvoke;
                aVar.m93086o(abstractC1970y8);
            } catch (InvocationTargetException unused) {
                abstractC1970y8 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1970y8)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1970y8 = (AbstractC1970y8) interfaceC18964aM93084m;
        }
        if (abstractC1970y8 != null) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            abstractC1970y8.f9117B.setText(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Integer.valueOf(c16527z.m83124c())}, 1)), new ColorSpan("#6FE2B0"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null));
            abstractC1970y8.f9116A.setText(C21318t0.f103244a.m99343i(c16527z.m83125d()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static int m68669O(C16519r c16519r, int i10) {
        c16519r.getClass();
        return R.layout.item_detail_data;
    }

    /* JADX INFO: renamed from: P */
    public static int m68670P(C16501c c16501c, int i10) {
        c16501c.getClass();
        return R.layout.item_detail_data;
    }

    /* JADX INFO: renamed from: Q */
    public static C20221e0 m68671Q(C19275e.a aVar) throws IllegalAccessException {
        AbstractC1970y8 abstractC1970y8;
        aVar.getClass();
        C16519r c16519r = (C16519r) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1970y8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1970y8)) {
                    objInvoke = null;
                }
                abstractC1970y8 = (AbstractC1970y8) objInvoke;
                aVar.m93086o(abstractC1970y8);
            } catch (InvocationTargetException unused) {
                abstractC1970y8 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1970y8)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1970y8 = (AbstractC1970y8) interfaceC18964aM93084m;
        }
        if (abstractC1970y8 != null) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            abstractC1970y8.f9117B.setText(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c16519r.m83056c())}, 1)), new ColorSpan("#D291FE"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null));
            abstractC1970y8.f9116A.setText(C21318t0.f103244a.m99343i(c16519r.m83057d()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m68672R(C19275e.a aVar) throws IllegalAccessException {
        AbstractC1970y8 abstractC1970y8;
        aVar.getClass();
        C16503d c16503d = (C16503d) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1970y8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1970y8)) {
                    objInvoke = null;
                }
                abstractC1970y8 = (AbstractC1970y8) objInvoke;
                aVar.m93086o(abstractC1970y8);
            } catch (InvocationTargetException unused) {
                abstractC1970y8 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1970y8)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1970y8 = (AbstractC1970y8) interfaceC18964aM93084m;
        }
        if (abstractC1970y8 != null) {
            abstractC1970y8.f9117B.setText(C18444a.m89472b(C18444a.m89480j(c16503d.m82945a() + WatchConstant.FAT_FS_ROOT + c16503d.m82948d(), new ColorSpan("#FF8245"), 0, 2, null), "BPM", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
            abstractC1970y8.f9116A.setText(C21318t0.f103244a.m99343i(c16503d.m82949e()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static int m68673S(C16498a0 c16498a0, int i10) {
        c16498a0.getClass();
        return R.layout.item_detail_data;
    }

    /* JADX INFO: renamed from: T */
    public static C20221e0 m68674T(C19275e.a aVar) throws IllegalAccessException {
        AbstractC1970y8 abstractC1970y8;
        aVar.getClass();
        C16507f c16507f = (C16507f) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1970y8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1970y8)) {
                    objInvoke = null;
                }
                abstractC1970y8 = (AbstractC1970y8) objInvoke;
                aVar.m93086o(abstractC1970y8);
            } catch (InvocationTargetException unused) {
                abstractC1970y8 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1970y8)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1970y8 = (AbstractC1970y8) interfaceC18964aM93084m;
        }
        if (abstractC1970y8 != null) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            abstractC1970y8.f9117B.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c16507f.m82973f())}, 1)), new ColorSpan("#FC925E"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
            abstractC1970y8.f9116A.setText(C21318t0.f103244a.m99343i(c16507f.m82972e()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    public static C20221e0 m68675U(DetailsDataActivity detailsDataActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        switch (detailsDataActivity.f71678i) {
            case 0:
                InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: ym.s
                    @Override // no.InterfaceC16571p
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(DetailsDataActivity.m68666K((C16515n) obj, ((Integer) obj2).intValue()));
                    }
                };
                if (Modifier.isInterface(C16515n.class.getModifiers())) {
                    c19275e.m93039A().put(C15512k0.m79901j(C16515n.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
                } else {
                    c19275e.m93047I().put(C15512k0.m79901j(C16515n.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
                }
                c19275e.m93052N(new InterfaceC16567l() { // from class: ym.j
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return DetailsDataActivity.m68681a0((C19275e.a) obj);
                    }
                });
                break;
            case 1:
                InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: ym.k
                    @Override // no.InterfaceC16571p
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(DetailsDataActivity.m68670P((C16501c) obj, ((Integer) obj2).intValue()));
                    }
                };
                if (Modifier.isInterface(C16501c.class.getModifiers())) {
                    c19275e.m93039A().put(C15512k0.m79901j(C16501c.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
                } else {
                    c19275e.m93047I().put(C15512k0.m79901j(C16501c.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
                }
                c19275e.m93052N(new InterfaceC16567l() { // from class: ym.l
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return DetailsDataActivity.m68679Y((C19275e.a) obj);
                    }
                });
                break;
            case 2:
                InterfaceC16571p interfaceC16571p3 = new InterfaceC16571p() { // from class: ym.m
                    @Override // no.InterfaceC16571p
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(DetailsDataActivity.m68682b0((C16503d) obj, ((Integer) obj2).intValue()));
                    }
                };
                if (Modifier.isInterface(C16503d.class.getModifiers())) {
                    c19275e.m93039A().put(C15512k0.m79901j(C16503d.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p3, 2));
                } else {
                    c19275e.m93047I().put(C15512k0.m79901j(C16503d.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p3, 2));
                }
                c19275e.m93052N(new InterfaceC16567l() { // from class: ym.n
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return DetailsDataActivity.m68672R((C19275e.a) obj);
                    }
                });
                break;
            case 3:
                InterfaceC16571p interfaceC16571p4 = new InterfaceC16571p() { // from class: ym.o
                    @Override // no.InterfaceC16571p
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(DetailsDataActivity.m68673S((C16498a0) obj, ((Integer) obj2).intValue()));
                    }
                };
                if (Modifier.isInterface(C16498a0.class.getModifiers())) {
                    c19275e.m93039A().put(C15512k0.m79901j(C16498a0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p4, 2));
                } else {
                    c19275e.m93047I().put(C15512k0.m79901j(C16498a0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p4, 2));
                }
                c19275e.m93052N(new InterfaceC16567l() { // from class: ym.p
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return DetailsDataActivity.m68680Z((C19275e.a) obj);
                    }
                });
                break;
            case 4:
                InterfaceC16571p interfaceC16571p5 = new InterfaceC16571p() { // from class: ym.q
                    @Override // no.InterfaceC16571p
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(DetailsDataActivity.m68677W((C16508g) obj, ((Integer) obj2).intValue()));
                    }
                };
                if (Modifier.isInterface(C16508g.class.getModifiers())) {
                    c19275e.m93039A().put(C15512k0.m79901j(C16508g.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p5, 2));
                } else {
                    c19275e.m93047I().put(C15512k0.m79901j(C16508g.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p5, 2));
                }
                c19275e.m93052N(new InterfaceC16567l() { // from class: ym.r
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return DetailsDataActivity.m68684d0((C19275e.a) obj);
                    }
                });
                break;
            case 5:
                InterfaceC16571p interfaceC16571p6 = new InterfaceC16571p() { // from class: ym.t
                    @Override // no.InterfaceC16571p
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(DetailsDataActivity.m68667M((C16500b0) obj, ((Integer) obj2).intValue()));
                    }
                };
                if (Modifier.isInterface(C16500b0.class.getModifiers())) {
                    c19275e.m93039A().put(C15512k0.m79901j(C16500b0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p6, 2));
                } else {
                    c19275e.m93047I().put(C15512k0.m79901j(C16500b0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p6, 2));
                }
                c19275e.m93052N(new InterfaceC16567l() { // from class: ym.u
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return DetailsDataActivity.m68683c0((C19275e.a) obj);
                    }
                });
                break;
            case 6:
                InterfaceC16571p interfaceC16571p7 = new InterfaceC16571p() { // from class: ym.v
                    @Override // no.InterfaceC16571p
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(DetailsDataActivity.m68678X((C16507f) obj, ((Integer) obj2).intValue()));
                    }
                };
                if (Modifier.isInterface(C16507f.class.getModifiers())) {
                    c19275e.m93039A().put(C15512k0.m79901j(C16507f.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p7, 2));
                } else {
                    c19275e.m93047I().put(C15512k0.m79901j(C16507f.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p7, 2));
                }
                c19275e.m93052N(new InterfaceC16567l() { // from class: ym.w
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return DetailsDataActivity.m68674T((C19275e.a) obj);
                    }
                });
                break;
            case 7:
                InterfaceC16571p interfaceC16571p8 = new InterfaceC16571p() { // from class: ym.x
                    @Override // no.InterfaceC16571p
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(DetailsDataActivity.m68669O((C16519r) obj, ((Integer) obj2).intValue()));
                    }
                };
                if (Modifier.isInterface(C16519r.class.getModifiers())) {
                    c19275e.m93039A().put(C15512k0.m79901j(C16519r.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p8, 2));
                } else {
                    c19275e.m93047I().put(C15512k0.m79901j(C16519r.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p8, 2));
                }
                c19275e.m93052N(new InterfaceC16567l() { // from class: ym.y
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return DetailsDataActivity.m68671Q((C19275e.a) obj);
                    }
                });
                break;
            case 8:
                InterfaceC16571p interfaceC16571p9 = new InterfaceC16571p() { // from class: ym.z
                    @Override // no.InterfaceC16571p
                    public final Object invoke(Object obj, Object obj2) {
                        return Integer.valueOf(DetailsDataActivity.m68676V((C16527z) obj, ((Integer) obj2).intValue()));
                    }
                };
                if (Modifier.isInterface(C16527z.class.getModifiers())) {
                    c19275e.m93039A().put(C15512k0.m79901j(C16527z.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p9, 2));
                } else {
                    c19275e.m93047I().put(C15512k0.m79901j(C16527z.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p9, 2));
                }
                c19275e.m93052N(new InterfaceC16567l() { // from class: ym.a0
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return DetailsDataActivity.m68668N((C19275e.a) obj);
                    }
                });
                break;
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: V */
    public static int m68676V(C16527z c16527z, int i10) {
        c16527z.getClass();
        return R.layout.item_detail_data;
    }

    /* JADX INFO: renamed from: W */
    public static int m68677W(C16508g c16508g, int i10) {
        c16508g.getClass();
        return R.layout.item_detail_data;
    }

    /* JADX INFO: renamed from: X */
    public static int m68678X(C16507f c16507f, int i10) {
        c16507f.getClass();
        return R.layout.item_detail_data;
    }

    /* JADX INFO: renamed from: Y */
    public static C20221e0 m68679Y(C19275e.a aVar) throws IllegalAccessException {
        AbstractC1970y8 abstractC1970y8;
        aVar.getClass();
        C16501c c16501c = (C16501c) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1970y8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1970y8)) {
                    objInvoke = null;
                }
                abstractC1970y8 = (AbstractC1970y8) objInvoke;
                aVar.m93086o(abstractC1970y8);
            } catch (InvocationTargetException unused) {
                abstractC1970y8 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1970y8)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1970y8 = (AbstractC1970y8) interfaceC18964aM93084m;
        }
        if (abstractC1970y8 != null) {
            abstractC1970y8.f9117B.setText(C18444a.m89472b(C18444a.m89480j(String.valueOf(c16501c.m82929a()), new ColorSpan("#6FE2B0"), 0, 2, null), "%", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
            abstractC1970y8.f9116A.setText(C21318t0.f103244a.m99343i(c16501c.m82932d()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Z */
    public static C20221e0 m68680Z(C19275e.a aVar) throws IllegalAccessException {
        AbstractC1970y8 abstractC1970y8;
        aVar.getClass();
        C16498a0 c16498a0 = (C16498a0) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1970y8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1970y8)) {
                    objInvoke = null;
                }
                abstractC1970y8 = (AbstractC1970y8) objInvoke;
                aVar.m93086o(abstractC1970y8);
            } catch (InvocationTargetException unused) {
                abstractC1970y8 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1970y8)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1970y8 = (AbstractC1970y8) interfaceC18964aM93084m;
        }
        if (abstractC1970y8 != null) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            abstractC1970y8.f9117B.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c16498a0.m82904a() / 100.0f)}, 1)), new ColorSpan("#6FE2B0"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "℃", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
            abstractC1970y8.f9116A.setText(C21318t0.f103244a.m99343i(c16498a0.m82908e()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a0 */
    public static C20221e0 m68681a0(C19275e.a aVar) throws IllegalAccessException {
        AbstractC1970y8 abstractC1970y8;
        aVar.getClass();
        C16515n c16515n = (C16515n) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1970y8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1970y8)) {
                    objInvoke = null;
                }
                abstractC1970y8 = (AbstractC1970y8) objInvoke;
                aVar.m93086o(abstractC1970y8);
            } catch (InvocationTargetException unused) {
                abstractC1970y8 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1970y8)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1970y8 = (AbstractC1970y8) interfaceC18964aM93084m;
        }
        if (abstractC1970y8 != null) {
            abstractC1970y8.f9117B.setText(C18444a.m89472b(C18444a.m89480j(String.valueOf(c16515n.m83030a()), new ColorSpan("#FF5F66"), 0, 2, null), "BPM", C20803r.m97728o(new ColorSpan("#252525"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
            abstractC1970y8.f9116A.setText(C21318t0.f103244a.m99343i(c16515n.m83033d()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b0 */
    public static int m68682b0(C16503d c16503d, int i10) {
        c16503d.getClass();
        return R.layout.item_detail_data;
    }

    /* JADX INFO: renamed from: c0 */
    public static C20221e0 m68683c0(C19275e.a aVar) throws IllegalAccessException {
        AbstractC1970y8 abstractC1970y8;
        aVar.getClass();
        C16500b0 c16500b0 = (C16500b0) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1970y8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1970y8)) {
                    objInvoke = null;
                }
                abstractC1970y8 = (AbstractC1970y8) objInvoke;
                aVar.m93086o(abstractC1970y8);
            } catch (InvocationTargetException unused) {
                abstractC1970y8 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1970y8)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1970y8 = (AbstractC1970y8) interfaceC18964aM93084m;
        }
        if (abstractC1970y8 != null) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            abstractC1970y8.f9117B.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(c16500b0.m82927d())}, 1)), new ColorSpan("#FFB777"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "umol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
            abstractC1970y8.f9116A.setText(C21318t0.f103244a.m99343i(c16500b0.m82926c()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d0 */
    public static C20221e0 m68684d0(C19275e.a aVar) throws IllegalAccessException {
        AbstractC1970y8 abstractC1970y8;
        aVar.getClass();
        C16508g c16508g = (C16508g) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1970y8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1970y8)) {
                    objInvoke = null;
                }
                abstractC1970y8 = (AbstractC1970y8) objInvoke;
                aVar.m93086o(abstractC1970y8);
            } catch (InvocationTargetException unused) {
                abstractC1970y8 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1970y8)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1970y8 = (AbstractC1970y8) interfaceC18964aM93084m;
        }
        if (abstractC1970y8 != null) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            abstractC1970y8.f9117B.setText(C18444a.m89472b(C18444a.m89480j(C18444a.m89480j(String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c16508g.m82976a())}, 1)), new ColorSpan("#FFDA45"), 0, 2, null), new AbsoluteSizeSpan(30, true), 0, 2, null), "mmol/L", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(12, true)), 0, 4, null));
            abstractC1970y8.f9116A.setText(C21318t0.f103244a.m99343i(c16508g.m82979d()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: f0 */
    public final C20703b0 m68686f0() {
        return (C20703b0) this.f71677h.getValue();
    }

    /* JADX INFO: renamed from: g0 */
    public final void m68687g0(int i10) {
        this.f71678i = i10;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_details_data;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.common_data_details);
        string.getClass();
        Toolbar toolbar = getMBind().f8935C.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8933A.setOnDateChangeListener(m68686f0().m97347q0());
        m68686f0().m97340D0(this.f71678i);
        RecyclerView recyclerView = getMBind().f8934B;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: ym.i
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return DetailsDataActivity.m68675U(this.f101829a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        switch (this.f71678i) {
            case 0:
                C15836a.f84054a.m80962q(getTAG()).mo80953a("心率详情", new Object[0]);
                m68686f0().m97355y0(new Date());
                C20852i.m97865d(C1049q.m5330a(this), null, null, new C12658c(null), 3, null);
                break;
            case 1:
                C15836a.f84054a.m80962q(getTAG()).mo80953a("血氧详情", new Object[0]);
                m68686f0().m97353w0(new Date());
                C20852i.m97865d(C1049q.m5330a(this), null, null, new C12659d(null), 3, null);
                break;
            case 2:
                C15836a.f84054a.m80962q(getTAG()).mo80953a("血压详情", new Object[0]);
                m68686f0().m97354x0(new Date());
                C20852i.m97865d(C1049q.m5330a(this), null, null, new C12660e(null), 3, null);
                break;
            case 3:
                C15836a.f84054a.m80962q(getTAG()).mo80953a("体温详情", new Object[0]);
                m68686f0().m97338B0(new Date());
                C20852i.m97865d(C1049q.m5330a(this), null, null, new C12661f(null), 3, null);
                break;
            case 4:
                C15836a.f84054a.m80962q(getTAG()).mo80953a("血糖详情", new Object[0]);
                m68686f0().m97352v0(new Date());
                C20852i.m97865d(C1049q.m5330a(this), null, null, new C12662g(null), 3, null);
                break;
            case 5:
                C15836a.f84054a.m80962q(getTAG()).mo80953a("尿酸详情", new Object[0]);
                m68686f0().m97339C0(new Date());
                C20852i.m97865d(C1049q.m5330a(this), null, null, new C12663h(null), 3, null);
                break;
            case 6:
                C15836a.f84054a.m80962q(getTAG()).mo80953a("血脂详情", new Object[0]);
                m68686f0().m97351u0(new Date());
                C20852i.m97865d(C1049q.m5330a(this), null, null, new C12664i(null), 3, null);
                break;
            case 7:
                C15836a.f84054a.m80962q(getTAG()).mo80953a("梅脱详情", new Object[0]);
                m68686f0().m97356z0(new Date());
                C20852i.m97865d(C1049q.m5330a(this), null, null, new C12665j(null), 3, null);
                break;
            case 8:
                C15836a.f84054a.m80962q(getTAG()).mo80953a("压力详情", new Object[0]);
                m68686f0().m97337A0(new Date());
                C20852i.m97865d(C1049q.m5330a(this), null, null, new C12657b(null), 3, null);
                break;
            default:
                C20221e0 c20221e0 = C20221e0.f100007a;
                break;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.DetailsDataActivity$a */
    public static final class C12656a {
        public /* synthetic */ C12656a(C15509j c15509j) {
            this();
        }

        public C12656a() {
        }
    }
}
