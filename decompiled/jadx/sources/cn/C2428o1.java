package cn;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.C1004v0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1672c5;
import bm.AbstractC1759i8;
import bm.AbstractC1840o8;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.zrun.R;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import nl.C16511j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p016an.AbstractC0359d;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p029b7.EnumC1522c;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p300e7.C13290a;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p363h7.C14177a;
import p402j1.C14715a;
import p409j8.C14784f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p583qj.C17709h;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20230l;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.AbstractC20787i0;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import pk.EnumC17471d;
import to.C18908d;
import to.C18910f;
import to.C18912h;

/* JADX INFO: renamed from: cn.o1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2428o1 extends AbstractC1636e<AbstractC1672c5> {

    /* JADX INFO: renamed from: p */
    public static final b f11352p = new b(null);

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f11353i;

    /* JADX INFO: renamed from: j */
    public C2427o0 f11354j;

    /* JADX INFO: renamed from: k */
    public boolean f11355k;

    /* JADX INFO: renamed from: l */
    public boolean f11356l;

    /* JADX INFO: renamed from: m */
    public boolean f11357m;

    /* JADX INFO: renamed from: n */
    public int f11358n;

    /* JADX INFO: renamed from: o */
    public ValueAnimator f11359o;

    /* JADX INFO: renamed from: cn.o1$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f11360a;

        /* JADX INFO: renamed from: b */
        public final boolean f11361b;

        public a(int i10, boolean z10) {
            this.f11360a = i10;
            this.f11361b = z10;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ a m10377b(a aVar, int i10, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = aVar.f11360a;
            }
            if ((i11 & 2) != 0) {
                z10 = aVar.f11361b;
            }
            return aVar.m10378a(i10, z10);
        }

        /* JADX INFO: renamed from: a */
        public final a m10378a(int i10, boolean z10) {
            return new a(i10, z10);
        }

        /* JADX INFO: renamed from: c */
        public final int m10379c() {
            return this.f11360a;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m10380d() {
            return this.f11361b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11360a == aVar.f11360a && this.f11361b == aVar.f11361b;
        }

        public int hashCode() {
            return (Integer.hashCode(this.f11360a) * 31) + Boolean.hashCode(this.f11361b);
        }

        public String toString() {
            return "ColorItem(color=" + this.f11360a + ", isSelected=" + this.f11361b + ")";
        }
    }

    /* JADX INFO: renamed from: cn.o1$c */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11362a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f11363b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f11364c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f11365d;

        static {
            int[] iArr = new int[C2328c2.b.values().length];
            try {
                iArr[C2328c2.b.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2328c2.b.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2328c2.b.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C2328c2.b.EXTRA_LARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11362a = iArr;
            int[] iArr2 = new int[C2427o0.h.values().length];
            try {
                iArr2[C2427o0.h.ACTIVE_ADD_DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C2427o0.h.ACTIVE_SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[C2427o0.h.INACTIVE_SYNC.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f11363b = iArr2;
            int[] iArr3 = new int[C2328c2.c.values().length];
            try {
                iArr3[C2328c2.c.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[C2328c2.c.GENERATING.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[C2328c2.c.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[C2328c2.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            f11364c = iArr3;
            int[] iArr4 = new int[C2427o0.c.values().length];
            try {
                iArr4[C2427o0.c.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[C2427o0.c.FETCHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[C2427o0.c.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[C2427o0.c.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[C2427o0.c.TIMEOUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            f11365d = iArr4;
        }
    }

    /* JADX INFO: renamed from: cn.o1$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$observeHistoryList$1", m71961f = "DanmakuFragment.kt", m71962l = {465}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11366h;

        /* JADX INFO: renamed from: cn.o1$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2428o1 f11368a;

            public a(C2428o1 c2428o1) {
                this.f11368a = c2428o1;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10382a(C2428o1 c2428o1, List list) {
                c2428o1.m10366p0();
                c2428o1.m10354b1(list);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final List<C16511j> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2428o1 c2428o1 = this.f11368a;
                c2428o1.m10337B0("updateHistoryList", new InterfaceC16556a() { // from class: cn.p1
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2428o1.d.a.m10382a(c2428o1, list);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2428o1.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11366h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C16511j>> historyList = C2428o1.this.m10361j0().getHistoryList();
                a aVar = new a(C2428o1.this);
                this.f11366h = 1;
                if (historyList.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$observeUiEvents$1", m71961f = "DanmakuFragment.kt", m71962l = {457}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11369h;

        /* JADX INFO: renamed from: cn.o1$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2428o1 f11371a;

            public a(C2428o1 c2428o1) {
                this.f11371a = c2428o1;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10384a(C2428o1 c2428o1, C2328c2.d dVar) {
                c2428o1.m10363l0(dVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2328c2.d dVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2428o1 c2428o1 = this.f11371a;
                c2428o1.m10337B0("handleUiEvent", new InterfaceC16556a() { // from class: cn.q1
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2428o1.e.a.m10384a(c2428o1, dVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2428o1.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11369h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C2328c2.d> uiEvents = C2428o1.this.m10361j0().getUiEvents();
                a aVar = new a(C2428o1.this);
                this.f11369h = 1;
                if (uiEvents.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$observeVideoStates$1", m71961f = "DanmakuFragment.kt", m71962l = {416}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11372h;

        /* JADX INFO: renamed from: cn.o1$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2428o1 f11374a;

            public a(C2428o1 c2428o1) {
                this.f11374a = c2428o1;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10386a(C2428o1 c2428o1) {
                c2428o1.m10355c1();
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2428o1 c2428o1 = this.f11374a;
                c2428o1.m10337B0("updatePreview-text", new InterfaceC16556a() { // from class: cn.r1
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2428o1.f.a.m10386a(c2428o1);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2428o1.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11372h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M9812b0 = C2428o1.this.m10361j0().m9812b0();
                a aVar = new a(C2428o1.this);
                this.f11372h = 1;
                if (interfaceC2041k0M9812b0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$observeVideoStates$2", m71961f = "DanmakuFragment.kt", m71962l = {422}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11375h;

        /* JADX INFO: renamed from: cn.o1$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2428o1 f11377a;

            public a(C2428o1 c2428o1) {
                this.f11377a = c2428o1;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10388a(C2428o1 c2428o1, C2328c2.b bVar) {
                c2428o1.m10352Z0(bVar);
                c2428o1.m10355c1();
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2328c2.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2428o1 c2428o1 = this.f11377a;
                c2428o1.m10337B0("updateFontSizeSelection", new InterfaceC16556a() { // from class: cn.s1
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2428o1.g.a.m10388a(c2428o1, bVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2428o1.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11375h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2328c2.b> interfaceC2041k0M9815e0 = C2428o1.this.m10361j0().m9815e0();
                a aVar = new a(C2428o1.this);
                this.f11375h = 1;
                if (interfaceC2041k0M9815e0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$observeVideoStates$3", m71961f = "DanmakuFragment.kt", m71962l = {431}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11378h;

        /* JADX INFO: renamed from: cn.o1$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2428o1 f11380a;

            public a(C2428o1 c2428o1) {
                this.f11380a = c2428o1;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10390a(C2428o1 c2428o1, int i10) {
                c2428o1.m10351Y0(i10);
                c2428o1.m10355c1();
                return C20221e0.f100007a;
            }

            /* JADX INFO: renamed from: c */
            public final Object m10391c(final int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2428o1 c2428o1 = this.f11380a;
                c2428o1.m10337B0("updateFontColorSelection", new InterfaceC16556a() { // from class: cn.t1
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2428o1.h.a.m10390a(c2428o1, i10);
                    }
                });
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m10391c(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2428o1.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11378h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M9814d0 = C2428o1.this.m10361j0().m9814d0();
                a aVar = new a(C2428o1.this);
                this.f11378h = 1;
                if (interfaceC2041k0M9814d0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$observeVideoStates$4", m71961f = "DanmakuFragment.kt", m71962l = {440}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11381h;

        /* JADX INFO: renamed from: cn.o1$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2428o1 f11383a;

            public a(C2428o1 c2428o1) {
                this.f11383a = c2428o1;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10392a(C2428o1 c2428o1, int i10) {
                c2428o1.m10349W0(i10);
                c2428o1.m10355c1();
                return C20221e0.f100007a;
            }

            /* JADX INFO: renamed from: c */
            public final Object m10393c(final int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2428o1 c2428o1 = this.f11383a;
                c2428o1.m10337B0("updateBackgroundColorSelection", new InterfaceC16556a() { // from class: cn.u1
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2428o1.i.a.m10392a(c2428o1, i10);
                    }
                });
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m10393c(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2428o1.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11381h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M9811a0 = C2428o1.this.m10361j0().m9811a0();
                a aVar = new a(C2428o1.this);
                this.f11381h = 1;
                if (interfaceC2041k0M9811a0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$observeVideoStates$5", m71961f = "DanmakuFragment.kt", m71962l = {449}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11384h;

        /* JADX INFO: renamed from: cn.o1$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2428o1 f11386a;

            public a(C2428o1 c2428o1) {
                this.f11386a = c2428o1;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10394a(C2428o1 c2428o1, C2328c2.c cVar) {
                c2428o1.m10353a1(cVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2328c2.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2428o1 c2428o1 = this.f11386a;
                c2428o1.m10337B0("updateGenerateState", new InterfaceC16556a() { // from class: cn.v1
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2428o1.j.a.m10394a(c2428o1, cVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2428o1.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11384h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2328c2.c> interfaceC2041k0M9816f0 = C2428o1.this.m10361j0().m9816f0();
                a aVar = new a(C2428o1.this);
                this.f11384h = 1;
                if (interfaceC2041k0M9816f0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$pushToDevice$1", m71961f = "DanmakuFragment.kt", m71962l = {604}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11387h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11388i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f11389j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C2427o0 c2427o0, String str, InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11388i = c2427o0;
            this.f11389j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new k(this.f11388i, this.f11389j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11387h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2427o0 c2427o0 = this.f11388i;
                String str = this.f11389j;
                this.f11387h = 1;
                if (c2427o0.m10240C0(str, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$l */
    public static final class l extends OnBindView<CustomDialog> {
        public l(int i10) {
            super(i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static void m10396a(WheelView wheelView, C2428o1 c2428o1, CustomDialog customDialog, View view) {
            String value;
            String value2;
            String str = (String) wheelView.getCurrentItem();
            str.getClass();
            int i10 = Integer.parseInt(str);
            int iIntValue = c2428o1.m10361j0().m9813c0().getValue().intValue();
            if (i10 != iIntValue && (((value = c2428o1.m10361j0().m9818h0().getValue()) != null && value.length() != 0) || ((value2 = c2428o1.m10361j0().m9817g0().getValue()) != null && value2.length() != 0))) {
                C15836a.f84054a.m80962q(c2428o1.m8332m()).mo80953a("时长改变：" + iIntValue + "秒 -> " + i10 + "秒，清空当前预览", new Object[0]);
                c2428o1.m10360i0();
            }
            String string = c2428o1.getString(R.string.badge_unit_seconds);
            string.getClass();
            ((AbstractC1672c5) c2428o1.m8331l()).f7586J.setText(str.concat(string));
            c2428o1.m10361j0().m9824n0(i10);
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m10397b(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            C18908d c18908dM91903o = C18912h.m91903o(new C18910f(3, 15), 1);
            ArrayList arrayList = new ArrayList(C20804s.m97735v(c18908dM91903o, 10));
            Iterator<Integer> it = c18908dM91903o.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((AbstractC20787i0) it).nextInt()));
            }
            wheelView.setData(arrayList);
            wheelView.setTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setSelectedTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setCurvedEnabled(true);
            wheelView.setCurtainEnabled(true);
            wheelView.setSelectedTextBold(true);
            wheelView.setTextSize(60.0f);
            wheelView.setSelectedTextSize(60.0f);
            wheelView.setCurtainCorner(1);
            wheelView.setCurtainRadius(40.0f);
            wheelView.setCyclicEnabled(false);
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final C2428o1 c2428o1 = C2428o1.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: cn.w1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2428o1.l.m10396a(wheelView, c2428o1, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: cn.x1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2428o1.l.m10397b(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: cn.o1$m */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$setupBadgeObservers$1", m71961f = "DanmakuFragment.kt", m71962l = {106}, m71963m = "invokeSuspend")
    public static final class m extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11391h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11392i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2428o1 f11393j;

        /* JADX INFO: renamed from: cn.o1$m$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2428o1 f11394a;

            public a(C2428o1 c2428o1) {
                this.f11394a = c2428o1;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10398a(C2428o1 c2428o1, AbstractC0359d abstractC0359d) {
                c2428o1.m10356d1(abstractC0359d);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final AbstractC0359d abstractC0359d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2428o1 c2428o1 = this.f11394a;
                c2428o1.m10337B0("updateSyncButtonByDeviceState", new InterfaceC16556a() { // from class: cn.y1
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2428o1.m.a.m10398a(c2428o1, abstractC0359d);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C2427o0 c2427o0, C2428o1 c2428o1, InterfaceC2014e<? super m> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11392i = c2427o0;
            this.f11393j = c2428o1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new m(this.f11392i, this.f11393j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((m) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11391h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<AbstractC0359d> interfaceC2041k0M10254n0 = this.f11392i.m10254n0();
                a aVar = new a(this.f11393j);
                this.f11391h = 1;
                if (interfaceC2041k0M10254n0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$setupBadgeObservers$2", m71961f = "DanmakuFragment.kt", m71962l = {114}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11395h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11396i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2428o1 f11397j;

        /* JADX INFO: renamed from: cn.o1$n$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2428o1 f11398a;

            public a(C2428o1 c2428o1) {
                this.f11398a = c2428o1;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10400a(C2428o1 c2428o1, C2427o0.c cVar) {
                c2428o1.m10357e1(cVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2428o1 c2428o1 = this.f11398a;
                c2428o1.m10337B0("updateSyncButtonForFetchState", new InterfaceC16556a() { // from class: cn.z1
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2428o1.n.a.m10400a(c2428o1, cVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C2427o0 c2427o0, C2428o1 c2428o1, InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11396i = c2427o0;
            this.f11397j = c2428o1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new n(this.f11396i, this.f11397j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11395h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.c> interfaceC2041k0M10251k0 = this.f11396i.m10251k0();
                a aVar = new a(this.f11397j);
                this.f11395h = 1;
                if (interfaceC2041k0M10251k0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuFragment$setupBadgeObservers$3", m71961f = "DanmakuFragment.kt", m71962l = {UMErrorCode.E_UM_BE_ERROR_WORK_MODE}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11399h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C2427o0 f11400i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C2428o1 f11401j;

        /* JADX INFO: renamed from: cn.o1$o$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2428o1 f11402a;

            public a(C2428o1 c2428o1) {
                this.f11402a = c2428o1;
            }

            /* JADX INFO: renamed from: a */
            public static C20221e0 m10402a(C2428o1 c2428o1, C2427o0.h hVar) {
                c2428o1.m10358f1(hVar);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object emit(final C2427o0.h hVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                final C2428o1 c2428o1 = this.f11402a;
                c2428o1.m10337B0("updateSyncButtonState", new InterfaceC16556a() { // from class: cn.a2
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2428o1.o.a.m10402a(c2428o1, hVar);
                    }
                });
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(C2427o0 c2427o0, C2428o1 c2428o1, InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f11400i = c2427o0;
            this.f11401j = c2428o1;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new o(this.f11400i, this.f11401j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11399h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2427o0.h> interfaceC2041k0M10258r0 = this.f11400i.m10258r0();
                a aVar = new a(this.f11401j);
                this.f11399h = 1;
                if (interfaceC2041k0M10258r0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: cn.o1$p */
    public static final class p implements ViewTreeObserver.OnGlobalLayoutListener {
        public p() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (C2428o1.this.f11357m || ((AbstractC1672c5) C2428o1.this.m8331l()).f7589M.getWidth() <= 0) {
                return;
            }
            C2428o1.this.m10365o0();
            C2428o1.this.f11357m = true;
            ((AbstractC1672c5) C2428o1.this.m8331l()).f7589M.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: renamed from: cn.o1$q */
    public static final class q implements TextWatcher {
        public q() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            C2328c2 c2328c2M10361j0 = C2428o1.this.m10361j0();
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            c2328c2M10361j0.m9823m0(string);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: cn.o1$r */
    public static final class r extends AbstractC15528u implements InterfaceC16556a<Fragment> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f11405f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Fragment fragment) {
            super(0);
            this.f11405f = fragment;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f11405f;
        }
    }

    /* JADX INFO: renamed from: cn.o1$s */
    public static final class s extends AbstractC15528u implements InterfaceC16556a<InterfaceC1018b1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f11406f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(InterfaceC16556a interfaceC16556a) {
            super(0);
            this.f11406f = interfaceC16556a;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1018b1 invoke() {
            return (InterfaceC1018b1) this.f11406f.invoke();
        }
    }

    /* JADX INFO: renamed from: cn.o1$t */
    public static final class t extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC20227i f11407f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11407f = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return C1004v0.m5167c(this.f11407f).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: cn.o1$u */
    public static final class u extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f11408f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f11409g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(InterfaceC16556a interfaceC16556a, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11408f = interfaceC16556a;
            this.f11409g = interfaceC20227i;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f11408f;
            if (interfaceC16556a != null && (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) != null) {
                return abstractC15623a;
            }
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f11409g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return interfaceC1031h != null ? interfaceC1031h.getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
        }
    }

    /* JADX INFO: renamed from: cn.o1$v */
    public static final class v extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f11410f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f11411g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(Fragment fragment, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f11410f = fragment;
            this.f11411g = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            C1068z0.c defaultViewModelProviderFactory;
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f11411g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return (interfaceC1031h == null || (defaultViewModelProviderFactory = interfaceC1031h.getDefaultViewModelProviderFactory()) == null) ? this.f11410f.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public C2428o1() {
        InterfaceC20227i interfaceC20227iM95604b = C20228j.m95604b(EnumC20229k.NONE, new s(new r(this)));
        this.f11353i = C1004v0.m5166b(this, C15512k0.m79893b(C2328c2.class), new t(interfaceC20227iM95604b), new u(null, interfaceC20227iM95604b), new v(this, interfaceC20227iM95604b));
    }

    /* JADX INFO: renamed from: A */
    public static void m10294A(C2428o1 c2428o1, View view) {
        c2428o1.m10361j0().m9820j0();
    }

    /* JADX INFO: renamed from: B */
    public static void m10295B(C2428o1 c2428o1, View view) {
        c2428o1.m10338C0();
    }

    /* JADX INFO: renamed from: C */
    public static void m10296C(C2428o1 c2428o1, View view) {
        c2428o1.m10361j0().m9826p0(C2328c2.b.EXTRA_LARGE);
    }

    /* JADX INFO: renamed from: D */
    public static void m10297D(C2428o1 c2428o1, View view) {
        c2428o1.m10361j0().m9826p0(C2328c2.b.LARGE);
    }

    /* JADX INFO: renamed from: E */
    public static C20221e0 m10298E(C2428o1 c2428o1, C19275e.a aVar, int i10) {
        aVar.getClass();
        c2428o1.m10361j0().m9809Y(((C16511j) aVar.m93082k()).m82999e());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: F */
    public static C20221e0 m10299F(final C2428o1 c2428o1, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: cn.c1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2428o1.m10304K((C16511j) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16511j.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16511j.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16511j.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: cn.d1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2428o1.m10306N((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.badge_item, new InterfaceC16571p() { // from class: cn.e1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2428o1.m10335z(this.f10727a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.delete_iv, new InterfaceC16571p() { // from class: cn.f1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2428o1.m10298E(this.f10737a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: G */
    public static C20221e0 m10300G(final C2428o1 c2428o1, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: cn.v0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2428o1.m10308P((C2428o1.a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: cn.w0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2428o1.m10334y((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.color_item, new InterfaceC16571p() { // from class: cn.x0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2428o1.m10305M(this.f11678a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: H */
    public static void m10301H(C2428o1 c2428o1, View view) {
        c2428o1.m10362k0();
    }

    /* JADX INFO: renamed from: I */
    public static C20221e0 m10302I(C2428o1 c2428o1, C19275e.a aVar, int i10) {
        aVar.getClass();
        c2428o1.m10361j0().m9825o0(((a) aVar.m93082k()).m10379c());
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    public static void m10303J(C2428o1 c2428o1, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        if (!c2428o1.isAdded() || c2428o1.f7346e == 0) {
            return;
        }
        View view = ((AbstractC1672c5) c2428o1.m8331l()).f7591O;
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        view.setTranslationX(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: renamed from: K */
    public static int m10304K(C16511j c16511j, int i10) {
        c16511j.getClass();
        return R.layout.item_badge_history;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m10305M(C2428o1 c2428o1, C19275e.a aVar, int i10) {
        aVar.getClass();
        c2428o1.m10361j0().m9822l0(((a) aVar.m93082k()).m10379c());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m10306N(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C16511j c16511j = (C16511j) aVar.m93082k();
        AbstractC1759i8 abstractC1759i8 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1759i8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1759i8)) {
                    objInvoke = null;
                }
                AbstractC1759i8 abstractC1759i9 = (AbstractC1759i8) objInvoke;
                aVar.m93086o(abstractC1759i9);
                abstractC1759i8 = abstractC1759i9;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1759i8 = (AbstractC1759i8) (interfaceC18964aM93084m instanceof AbstractC1759i8 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1759i8 != null) {
            ImageView imageView = abstractC1759i8.f8155C;
            imageView.getClass();
            String strM83001g = c16511j.m83001g();
            InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
            C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(strM83001g), imageView);
            C14177a.m74607f(aVarM8114r, 1000L);
            C1530k.m8113q(aVarM8114r, R.drawable.ic_image_placeholder);
            C1530k.m8100d(aVarM8114r, R.drawable.ic_image_placeholder);
            C1527h.m8096i(aVarM8114r, new C13290a());
            EnumC1522c enumC1522c = EnumC1522c.ENABLED;
            aVarM8114r.m8047i(enumC1522c);
            aVarM8114r.m8042d(enumC1522c);
            C1530k.m8099c(aVarM8114r, BNExpandConstraintLayout.MIN_DISTANCE);
            interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static int m10307O(a aVar, int i10) {
        aVar.getClass();
        return R.layout.item_color_selector;
    }

    /* JADX INFO: renamed from: P */
    public static int m10308P(a aVar, int i10) {
        aVar.getClass();
        return R.layout.item_color_selector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public static void m10309Q(C2428o1 c2428o1, C2427o0.h hVar, int i10) {
        if (!c2428o1.isAdded() || c2428o1.getContext() == null || c2428o1.f7346e == 0) {
            return;
        }
        try {
            int i11 = c.f11363b[hVar.ordinal()];
            if (i11 == 1) {
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setBackgroundResource(i10);
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setTextColor(C14715a.m76421b(c2428o1.requireContext(), android.R.color.white));
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setEnabled(true);
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setText(c2428o1.m10336A0(R.string.badge_add_device));
            } else if (i11 == 2) {
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setBackgroundResource(i10);
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setTextColor(C14715a.m76421b(c2428o1.requireContext(), android.R.color.white));
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setEnabled(true);
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setText(c2428o1.m10336A0(R.string.badge_sync));
            } else {
                if (i11 != 3) {
                    throw new C20230l();
                }
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setBackgroundResource(R.drawable.button_gray_bg);
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setTextColor(C14715a.m76421b(c2428o1.requireContext(), R.color.gray_text));
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setEnabled(false);
                ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.setText(c2428o1.m10336A0(R.string.badge_connecting));
            }
            ((AbstractC1672c5) c2428o1.m8331l()).f7602Z.animate().alpha(1.0f).setDuration(150L).start();
        } catch (IllegalStateException e10) {
            C15836a.f84054a.m80962q(c2428o1.m8332m()).mo80955c(e10, "动画回调中更新按钮外观失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: U0 */
    private final void m10314U0() {
        m10345R0();
        m10341F0();
        m10347T0();
        m10343N0();
        m10342J0();
        m10339D0();
        m10346S0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m0 */
    private final void m10327m0() {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(((AbstractC1672c5) m8331l()).f7579C.getWindowToken(), 0);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m10328s(C2428o1 c2428o1, View view) {
        c2428o1.m10361j0().m9826p0(C2328c2.b.SMALL);
    }

    /* JADX INFO: renamed from: t */
    public static C20221e0 m10329t(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        a aVar2 = (a) aVar.m93082k();
        AbstractC1840o8 abstractC1840o8 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1840o8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1840o8)) {
                    objInvoke = null;
                }
                AbstractC1840o8 abstractC1840o9 = (AbstractC1840o8) objInvoke;
                aVar.m93086o(abstractC1840o9);
                abstractC1840o8 = abstractC1840o9;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1840o8 = (AbstractC1840o8) (interfaceC18964aM93084m instanceof AbstractC1840o8 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1840o8 != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(aVar2.m10379c());
            abstractC1840o8.f8534C.setBackground(gradientDrawable);
            abstractC1840o8.f8532A.setVisibility(aVar2.m10380d() ? 0 : 8);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: u */
    public static C20221e0 m10330u(final C2428o1 c2428o1, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: cn.y0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C2428o1.m10307O((C2428o1.a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: cn.z0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2428o1.m10329t((C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.color_item, new InterfaceC16571p() { // from class: cn.a1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2428o1.m10302I(this.f10385a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public static boolean m10331v(C2428o1 c2428o1, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !((AbstractC1672c5) c2428o1.m8331l()).f7579C.isFocused()) {
            return false;
        }
        EditText editText = ((AbstractC1672c5) c2428o1.m8331l()).f7579C;
        editText.getClass();
        if (c2428o1.m10367q0(motionEvent, editText)) {
            return false;
        }
        c2428o1.m10327m0();
        ((AbstractC1672c5) c2428o1.m8331l()).f7579C.clearFocus();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public static boolean m10332w(C2428o1 c2428o1, TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        c2428o1.m10327m0();
        ((AbstractC1672c5) c2428o1.m8331l()).f7579C.clearFocus();
        return true;
    }

    /* JADX INFO: renamed from: x */
    public static void m10333x(C2428o1 c2428o1, View view) {
        c2428o1.m10361j0().m9826p0(C2328c2.b.MEDIUM);
    }

    /* JADX INFO: renamed from: y */
    public static C20221e0 m10334y(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        a aVar2 = (a) aVar.m93082k();
        AbstractC1840o8 abstractC1840o8 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1840o8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1840o8)) {
                    objInvoke = null;
                }
                AbstractC1840o8 abstractC1840o9 = (AbstractC1840o8) objInvoke;
                aVar.m93086o(abstractC1840o9);
                abstractC1840o8 = abstractC1840o9;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1840o8 = (AbstractC1840o8) (interfaceC18964aM93084m instanceof AbstractC1840o8 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1840o8 != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(aVar2.m10379c());
            abstractC1840o8.f8534C.setBackground(gradientDrawable);
            abstractC1840o8.f8532A.setVisibility(aVar2.m10380d() ? 0 : 8);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: z */
    public static C20221e0 m10335z(C2428o1 c2428o1, C19275e.a aVar, int i10) {
        aVar.getClass();
        C16511j c16511j = (C16511j) aVar.m93082k();
        c2428o1.m10361j0().m9821k0(c16511j);
        c2428o1.m10368r0(c16511j);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A0 */
    public final String m10336A0(int i10) {
        String strM10376z0 = m10376z0(i10);
        return strM10376z0 == null ? "" : strM10376z0;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m10337B0(String str, InterfaceC16556a<C20221e0> interfaceC16556a) {
        if (!isAdded() || getContext() == null || this.f7346e == 0) {
            return;
        }
        try {
            interfaceC16556a.invoke();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "UI更新失败: " + str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m10338C0() {
        CustomDialog.show(new l(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D0 */
    public final void m10339D0() {
        RecyclerView recyclerView = ((AbstractC1672c5) m8331l()).f7578B;
        recyclerView.getClass();
        C19275e c19275eM8231p = C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: cn.b1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2428o1.m10300G(this.f10483a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        List<Integer> listM10455a = C2435p0.f11474a.m10455a();
        ArrayList arrayList = new ArrayList(C20804s.m97735v(listM10455a, 10));
        Iterator<T> it = listM10455a.iterator();
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                c19275eM8231p.m93064a0(arrayList);
                this.f11356l = true;
                return;
            }
            Object next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            int iIntValue = ((Number) next).intValue();
            if (i10 != 0) {
                z10 = false;
            }
            arrayList.add(new a(iIntValue, z10));
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m10340E0() {
        C2427o0 c2427o0 = this.f11354j;
        if (c2427o0 == null) {
            return;
        }
        C20852i.m97865d(C1049q.m5330a(this), null, null, new m(c2427o0, this, null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new n(c2427o0, this, null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new o(c2427o0, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: F0 */
    public final void m10341F0() {
        String string = getString(R.string.badge_unit_seconds);
        string.getClass();
        ((AbstractC1672c5) m8331l()).f7586J.setText("5" + string);
        ((AbstractC1672c5) m8331l()).f7586J.setOnClickListener(new View.OnClickListener() { // from class: cn.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2428o1.m10295B(this.f10751a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J0 */
    public final void m10342J0() {
        RecyclerView recyclerView = ((AbstractC1672c5) m8331l()).f7588L;
        recyclerView.getClass();
        C19275e c19275eM8231p = C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: cn.l1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2428o1.m10330u(this.f11085a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        List<Integer> listM10456b = C2435p0.f11474a.m10456b();
        ArrayList arrayList = new ArrayList(C20804s.m97735v(listM10456b, 10));
        int i10 = 0;
        for (Object obj : listM10456b) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            arrayList.add(new a(((Number) obj).intValue(), i10 == 0));
            i10 = i11;
        }
        c19275eM8231p.m93064a0(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N0 */
    public final void m10343N0() {
        ((AbstractC1672c5) m8331l()).f7595S.setOnClickListener(new View.OnClickListener() { // from class: cn.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2428o1.m10328s(this.f10932a, view);
            }
        });
        ((AbstractC1672c5) m8331l()).f7594R.setOnClickListener(new View.OnClickListener() { // from class: cn.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2428o1.m10333x(this.f10941a, view);
            }
        });
        ((AbstractC1672c5) m8331l()).f7593Q.setOnClickListener(new View.OnClickListener() { // from class: cn.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2428o1.m10297D(this.f10978a, view);
            }
        });
        ((AbstractC1672c5) m8331l()).f7590N.setOnClickListener(new View.OnClickListener() { // from class: cn.k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2428o1.m10296C(this.f10986a, view);
            }
        });
        ((AbstractC1672c5) m8331l()).f7589M.getViewTreeObserver().addOnGlobalLayoutListener(new p());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q0 */
    public final void m10344Q0() {
        RecyclerView recyclerView = ((AbstractC1672c5) m8331l()).f7597U;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: cn.u0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C2428o1.m10299F(this.f11640a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R0 */
    public final void m10345R0() {
        ((AbstractC1672c5) m8331l()).f7599W.setOnClickListener(new View.OnClickListener() { // from class: cn.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2428o1.m10294A(this.f11493a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S0 */
    public final void m10346S0() {
        ((AbstractC1672c5) m8331l()).f7602Z.setOnClickListener(new View.OnClickListener() { // from class: cn.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2428o1.m10301H(this.f11486a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: T0 */
    public final void m10347T0() {
        EditText editText = ((AbstractC1672c5) m8331l()).f7579C;
        editText.getClass();
        editText.addTextChangedListener(new q());
        ((AbstractC1672c5) m8331l()).f7579C.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: cn.m1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return C2428o1.m10332w(this.f11092a, textView, i10, keyEvent);
            }
        });
        ((AbstractC1672c5) m8331l()).m4557s().setOnTouchListener(new View.OnTouchListener() { // from class: cn.n1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C2428o1.m10331v(this.f11100a, view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: V0 */
    public final void m10348V0() {
        WaitDialog.show(getString(R.string.danmaku_generating));
        m10361j0().m9810Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: W0 */
    public final void m10349W0(int i10) {
        if (this.f11356l) {
            try {
                RecyclerView recyclerView = ((AbstractC1672c5) m8331l()).f7578B;
                recyclerView.getClass();
                List<Object> listM8222g = C1571b.m8222g(recyclerView);
                if (!(listM8222g instanceof List)) {
                    listM8222g = null;
                }
                if (listM8222g == null) {
                    return;
                }
                List<Object> list = listM8222g;
                ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    arrayList.add(a.m10377b(aVar, 0, aVar.m10379c() == i10, 1, null));
                }
                RecyclerView recyclerView2 = ((AbstractC1672c5) m8331l()).f7578B;
                recyclerView2.getClass();
                C1571b.m8230o(recyclerView2, arrayList);
            } catch (Exception unused) {
                C15836a.f84054a.m80962q(m8332m()).mo80959n("updateBackgroundColorSelection跳过: RecyclerView未初始化", new Object[0]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X0 */
    public final void m10350X0(final C2427o0.h hVar) {
        final int i10 = R.drawable.button_gradient_bg;
        ViewPropertyAnimator duration = ((AbstractC1672c5) m8331l()).f7602Z.animate().alpha(0.3f).setDuration(150L);
        duration.getClass();
        duration.withEndAction(new Runnable() { // from class: cn.s0
            @Override // java.lang.Runnable
            public final void run() {
                C2428o1.m10309Q(this.f11503a, hVar, i10);
            }
        });
        duration.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Y0 */
    public final void m10351Y0(int i10) {
        if (this.f11356l) {
            try {
                RecyclerView recyclerView = ((AbstractC1672c5) m8331l()).f7588L;
                recyclerView.getClass();
                List<Object> listM8222g = C1571b.m8222g(recyclerView);
                if (!(listM8222g instanceof List)) {
                    listM8222g = null;
                }
                if (listM8222g == null) {
                    return;
                }
                List<Object> list = listM8222g;
                ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    arrayList.add(a.m10377b(aVar, 0, aVar.m10379c() == i10, 1, null));
                }
                RecyclerView recyclerView2 = ((AbstractC1672c5) m8331l()).f7588L;
                recyclerView2.getClass();
                C1571b.m8230o(recyclerView2, arrayList);
            } catch (Exception unused) {
                C15836a.f84054a.m80962q(m8332m()).mo80959n("updateFontColorSelection跳过: RecyclerView未初始化", new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m10352Z0(C2328c2.b bVar) {
        int i10 = c.f11362a[bVar.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            i11 = 3;
            if (i10 == 3) {
                i11 = 2;
            } else if (i10 != 4) {
                C16666h.m83504a();
                return;
            }
        }
        m10359h0(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a1 */
    public final void m10353a1(C2328c2.c cVar) {
        int i10 = c.f11364c[cVar.ordinal()];
        if (i10 == 1) {
            WaitDialog.dismiss();
            ((AbstractC1672c5) m8331l()).f7602Z.setEnabled(true);
            return;
        }
        if (i10 == 2) {
            ((AbstractC1672c5) m8331l()).f7602Z.setEnabled(false);
            return;
        }
        if (i10 == 3) {
            WaitDialog.dismiss();
            m10374x0();
        } else {
            if (i10 != 4) {
                C16666h.m83504a();
                return;
            }
            WaitDialog.dismiss();
            ((AbstractC1672c5) m8331l()).f7602Z.setEnabled(true);
            PopTip.show(getString(R.string.danmaku_generate_failed)).iconError();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b1 */
    public final void m10354b1(List<C16511j> list) {
        RecyclerView recyclerView = ((AbstractC1672c5) m8331l()).f7597U;
        recyclerView.getClass();
        C1571b.m8230o(recyclerView, list);
        ((AbstractC1672c5) m8331l()).f7596T.setVisibility(list.isEmpty() ? 8 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c1 */
    public final void m10355c1() {
        String value = m10361j0().m9812b0().getValue();
        C2328c2.b value2 = m10361j0().m9815e0().getValue();
        int iIntValue = m10361j0().m9814d0().getValue().intValue();
        int iIntValue2 = m10361j0().m9811a0().getValue().intValue();
        TextView textView = ((AbstractC1672c5) m8331l()).f7601Y;
        if (C19614g0.m93923o0(value)) {
            value = getString(R.string.danmaku_preview_placeholder);
        }
        textView.setText(value);
        ((AbstractC1672c5) m8331l()).f7601Y.setTextSize(value2.m9829c());
        ((AbstractC1672c5) m8331l()).f7601Y.setTextColor(iIntValue);
        ((AbstractC1672c5) m8331l()).f7599W.setBackgroundColor(iIntValue2);
        ((AbstractC1672c5) m8331l()).f7601Y.setSelected(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d1 */
    public final void m10356d1(AbstractC0359d abstractC0359d) {
        InterfaceC2041k0<C2427o0.c> interfaceC2041k0M10251k0;
        C2427o0 c2427o0 = this.f11354j;
        if (((c2427o0 == null || (interfaceC2041k0M10251k0 = c2427o0.m10251k0()) == null) ? null : interfaceC2041k0M10251k0.getValue()) == C2427o0.c.FETCHING) {
            return;
        }
        if (abstractC0359d instanceof AbstractC0359d.a) {
            ((AbstractC1672c5) m8331l()).f7602Z.setText(m10336A0(R.string.badge_sync));
            ((AbstractC1672c5) m8331l()).f7602Z.setEnabled(true);
        } else if (!(abstractC0359d instanceof AbstractC0359d.b) && !(abstractC0359d instanceof AbstractC0359d.c)) {
            C16666h.m83504a();
        } else {
            ((AbstractC1672c5) m8331l()).f7602Z.setText(m10336A0(R.string.badge_add_device));
            ((AbstractC1672c5) m8331l()).f7602Z.setEnabled(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e1 */
    public final void m10357e1(C2427o0.c cVar) {
        int i10 = c.f11365d[cVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                ((AbstractC1672c5) m8331l()).f7602Z.setEnabled(false);
                ((AbstractC1672c5) m8331l()).f7602Z.setText(m10336A0(R.string.badge_fetching_device_info));
            } else {
                if (i10 == 3) {
                    m10375y0();
                    return;
                }
                if (i10 == 4) {
                    m10375y0();
                } else if (i10 == 5) {
                    m10375y0();
                } else {
                    C16666h.m83504a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: f1 */
    public void m10358f1(C2427o0.h hVar) {
        hVar.getClass();
        if (!isAdded() || this.f7346e == 0) {
            return;
        }
        m10350X0(hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h0 */
    public final void m10359h0(int i10) {
        if (!this.f11357m || i10 == this.f11358n) {
            return;
        }
        int width = ((((AbstractC1672c5) m8331l()).f7589M.getWidth() - ((AbstractC1672c5) m8331l()).f7589M.getPaddingStart()) - ((AbstractC1672c5) m8331l()).f7589M.getPaddingEnd()) / 4;
        float translationX = ((AbstractC1672c5) m8331l()).f7591O.getTranslationX();
        float f10 = width * i10;
        ValueAnimator valueAnimator = this.f11359o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(translationX, f10);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cn.t0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C2428o1.m10303J(this.f11517a, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.start();
        this.f11359o = valueAnimatorOfFloat;
        this.f11358n = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i0 */
    public final void m10360i0() {
        ((AbstractC1672c5) m8331l()).f7601Y.setText(getString(R.string.danmaku_preview_placeholder));
        m10361j0().m9808X();
        C15836a.f84054a.m80962q(m8332m()).mo80953a("已清空当前弹幕预览", new Object[0]);
    }

    /* JADX INFO: renamed from: j0 */
    public final C2328c2 m10361j0() {
        return (C2328c2) this.f11353i.getValue();
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_danmaku;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m10362k0() {
        C2427o0 c2427o0 = this.f11354j;
        if (c2427o0 == null) {
            return;
        }
        int i10 = c.f11363b[c2427o0.m10258r0().getValue().ordinal()];
        if (i10 == 1) {
            m10369s0();
            return;
        }
        if (i10 == 2) {
            m10373w0();
        } else if (i10 == 3) {
            PopTip.show(m10336A0(R.string.badge_connecting)).iconWarning();
        } else {
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m10363l0(C2328c2.d dVar) {
        if (dVar instanceof C2328c2.d.C21463d) {
            PopTip.show(((C2328c2.d.C21463d) dVar).m9832a()).iconSuccess();
            return;
        }
        if (dVar instanceof C2328c2.d.c) {
            WaitDialog.dismiss();
            PopTip.show(((C2328c2.d.c) dVar).m9831a()).iconError();
        } else if (C15526s.m79938b(dVar, C2328c2.d.b.f10623a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("弹幕视频生成开始", new Object[0]);
        } else if (C15526s.m79938b(dVar, C2328c2.d.a.f10622a)) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("弹幕视频生成完成", new Object[0]);
        } else {
            C16666h.m83504a();
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m10364n0() {
        try {
            Fragment parentFragment = getParentFragment();
            if (!(parentFragment instanceof C2434p)) {
                C15836a.f84054a.m80962q(m8332m()).mo80954b("parentFragment不是BadgeFragment类型", new Object[0]);
            } else {
                this.f11354j = ((C2434p) parentFragment).m10432Q();
                C15836a.f84054a.m80962q(m8332m()).mo80953a("BadgeViewModel获取成功", new Object[0]);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8332m()).mo80955c(e10, "获取BadgeViewModel失败", new Object[0]);
            this.f11354j = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o0 */
    public final void m10365o0() {
        int width = ((((AbstractC1672c5) m8331l()).f7589M.getWidth() - ((AbstractC1672c5) m8331l()).f7589M.getPaddingStart()) - ((AbstractC1672c5) m8331l()).f7589M.getPaddingEnd()) / 4;
        ViewGroup.LayoutParams layoutParams = ((AbstractC1672c5) m8331l()).f7591O.getLayoutParams();
        layoutParams.width = width;
        ((AbstractC1672c5) m8331l()).f7591O.setLayoutParams(layoutParams);
        int i10 = c.f11362a[m10361j0().m9815e0().getValue().ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            i11 = 3;
            if (i10 == 3) {
                i11 = 2;
            } else if (i10 != 4) {
                C16666h.m83504a();
                return;
            }
        }
        this.f11358n = i11;
        ((AbstractC1672c5) m8331l()).f7591O.setTranslationX(width * i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ValueAnimator valueAnimator = this.f11359o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f11359o = null;
        if (this.f7346e != 0) {
            ((AbstractC1672c5) m8331l()).f7602Z.animate().cancel();
        }
        WaitDialog.dismiss();
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        m10364n0();
        m10340E0();
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        m10314U0();
    }

    /* JADX INFO: renamed from: p0 */
    public final void m10366p0() {
        if (this.f11355k) {
            return;
        }
        m10344Q0();
        this.f11355k = true;
    }

    /* JADX INFO: renamed from: q0 */
    public final boolean m10367q0(MotionEvent motionEvent, View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        m10372v0();
        m10371u0();
        m10370t0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r0 */
    public final void m10368r0(C16511j c16511j) {
        ((AbstractC1672c5) m8331l()).f7579C.setText(c16511j.m83003i());
        String string = getString(R.string.badge_unit_seconds);
        string.getClass();
        ((AbstractC1672c5) m8331l()).f7586J.setText(c16511j.m82996b() + string);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m10369s0() {
        C15836a.f84054a.m80962q(m8332m()).mo80953a("跳转到设备连接页面", new Object[0]);
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.BAJI.m85422c()), null, null, 3, null);
        PopTip.show(m10336A0(R.string.badge_error_device_not_connected)).iconWarning();
    }

    /* JADX INFO: renamed from: t0 */
    public final void m10370t0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new d(null), 3, null);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m10371u0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new e(null), 3, null);
    }

    /* JADX INFO: renamed from: v0 */
    public final void m10372v0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new f(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new g(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new h(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new i(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new j(null), 3, null);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m10373w0() {
        if (C19614g0.m93923o0(m10361j0().m9812b0().getValue())) {
            PopTip.show(m10336A0(R.string.danmaku_error_empty_text)).iconError();
            return;
        }
        String value = m10361j0().m9817g0().getValue();
        if (value == null || value.length() == 0 || !new File(value).exists()) {
            m10348V0();
        } else {
            m10374x0();
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m10374x0() {
        String value = m10361j0().m9817g0().getValue();
        if (value == null || value.length() == 0) {
            PopTip.show(getString(R.string.danmaku_error_no_file)).iconError();
            return;
        }
        C2427o0 c2427o0 = this.f11354j;
        if (c2427o0 == null) {
            return;
        }
        String value2 = m10361j0().m9818h0().getValue();
        if (value2 == null) {
            value2 = value;
        }
        c2427o0.m10241D0(1, value2, value);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new k(c2427o0, value, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y0 */
    public final void m10375y0() {
        C2427o0 c2427o0 = this.f11354j;
        if (c2427o0 == null) {
            return;
        }
        AbstractC0359d value = c2427o0.m10254n0().getValue();
        if (value instanceof AbstractC0359d.a) {
            ((AbstractC1672c5) m8331l()).f7602Z.setEnabled(true);
            ((AbstractC1672c5) m8331l()).f7602Z.setText(m10336A0(R.string.badge_sync));
        } else if (!(value instanceof AbstractC0359d.b) && !(value instanceof AbstractC0359d.c)) {
            C16666h.m83504a();
        } else {
            ((AbstractC1672c5) m8331l()).f7602Z.setEnabled(true);
            ((AbstractC1672c5) m8331l()).f7602Z.setText(m10336A0(R.string.badge_add_device));
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final String m10376z0(int i10) {
        if (!isAdded() || getContext() == null) {
            return null;
        }
        try {
            return getString(i10);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: cn.o1$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2428o1 m10381a() {
            return new C2428o1();
        }

        public b() {
        }
    }
}
