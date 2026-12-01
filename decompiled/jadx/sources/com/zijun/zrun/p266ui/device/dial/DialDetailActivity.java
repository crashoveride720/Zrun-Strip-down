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
import bm.AbstractC1640a1;
import bo.InterfaceC2014e;
import cm.EnumC2301x;
import co.C2524c;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.qix.library.bean.MassiveDialInfo;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.dial.DialDetailActivity;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import okhttp3.internal.http.StatusLine;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p300e7.C13290a;
import p300e7.C13291b;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.C17762r;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21307o;

/* JADX INFO: loaded from: classes5.dex */
public final class DialDetailActivity extends AbstractActivityC12349a<AbstractC1640a1> {

    /* JADX INFO: renamed from: k */
    public static final C12476a f70328k = new C12476a(null);

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70329h = new C1066y0(C15512k0.m79893b(C12536a.class), new C12488m(this), new C12487l(this), new C12489n(null, this));

    /* JADX INFO: renamed from: i */
    public CustomDialog f70330i;

    /* JADX INFO: renamed from: j */
    public boolean f70331j;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$b */
    public static final /* synthetic */ class C12477b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f70332a;

        static {
            int[] iArr = new int[EnumC2301x.values().length];
            try {
                iArr[EnumC2301x.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f70332a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$init$1", m71961f = "DialDetailActivity.kt", m71962l = {92}, m71963m = "invokeSuspend")
    public static final class C12478c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70333h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Object f70335j;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DialDetailActivity f70336a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Object f70337b;

            public a(DialDetailActivity dialDetailActivity, Object obj) {
                this.f70336a = dialDetailActivity;
                this.f70337b = obj;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(EnumC2301x enumC2301x, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70336a.m67680X(this.f70337b);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12478c(Object obj, InterfaceC2014e<? super C12478c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f70335j = obj;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DialDetailActivity.this.new C12478c(this.f70335j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12478c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70333h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<EnumC2301x> interfaceC2041k0M67899w0 = DialDetailActivity.this.m67679W().m67899w0();
                a aVar = new a(DialDetailActivity.this, this.f70335j);
                this.f70333h = 1;
                if (interfaceC2041k0M67899w0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$observeViewModel$1", m71961f = "DialDetailActivity.kt", m71962l = {188}, m71963m = "invokeSuspend")
    public static final class C12479d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70338h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DialDetailActivity f70340a;

            public a(DialDetailActivity dialDetailActivity) {
                this.f70340a = dialDetailActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MassiveDialInfo massiveDialInfo, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                String str;
                if (massiveDialInfo != null) {
                    double freeSpace = massiveDialInfo.getFreeSpace() / 1024.0d;
                    if (freeSpace >= 1024.0d) {
                        C15518n0 c15518n0 = C15518n0.f83341a;
                        str = String.format("%.1f MB", Arrays.copyOf(new Object[]{C13431b.m71956c(freeSpace / 1024.0d)}, 1));
                    } else {
                        str = ((long) freeSpace) + " KB";
                    }
                    this.f70340a.getMBind().f7406Q.setText(this.f70340a.getString(R.string.dial_remaining_space) + str);
                }
                return C20221e0.f100007a;
            }
        }

        public C12479d(InterfaceC2014e<? super C12479d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DialDetailActivity.this.new C12479d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12479d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70338h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<MassiveDialInfo> interfaceC2041k0M86852Z1 = C17762r.f90892k1.m86958a().m86852Z1();
                a aVar = new a(DialDetailActivity.this);
                this.f70338h = 1;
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$observeViewModel$2", m71961f = "DialDetailActivity.kt", m71962l = {202}, m71963m = "invokeSuspend")
    public static final class C12480e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70341h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DialDetailActivity f70343a;

            public a(DialDetailActivity dialDetailActivity) {
                this.f70343a = dialDetailActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67686a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (i10 == 2) {
                    CustomDialog customDialog = this.f70343a.f70330i;
                    if (customDialog != null) {
                        customDialog.dismiss();
                    }
                    WaitDialog.show(this.f70343a.getString(R.string.dial_install_setting));
                    this.f70343a.m67679W().m67889m0();
                } else if (i10 == 3) {
                    CustomDialog customDialog2 = this.f70343a.f70330i;
                    if (customDialog2 != null) {
                        customDialog2.dismiss();
                    }
                    PopTip.show(this.f70343a.getString(R.string.dial_push_fail)).iconError();
                } else if (i10 == 4) {
                    CustomDialog customDialog3 = this.f70343a.f70330i;
                    if (customDialog3 != null) {
                        customDialog3.dismiss();
                    }
                    PopTip.show(this.f70343a.getString(R.string.badge_error_send_timeout)).iconError();
                } else if (i10 == 5) {
                    CustomDialog customDialog4 = this.f70343a.f70330i;
                    if (customDialog4 != null) {
                        customDialog4.dismiss();
                    }
                    PopTip.show(this.f70343a.getString(R.string.common_disconnected)).iconError();
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67686a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12480e(InterfaceC2014e<? super C12480e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DialDetailActivity.this.new C12480e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12480e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70341h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M67876F0 = DialDetailActivity.this.m67679W().m67876F0();
                a aVar = new a(DialDetailActivity.this);
                this.f70341h = 1;
                if (interfaceC2041k0M67876F0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$observeViewModel$3", m71961f = "DialDetailActivity.kt", m71962l = {228}, m71963m = "invokeSuspend")
    public static final class C12481f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70344h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DialDetailActivity f70346a;

            public a(DialDetailActivity dialDetailActivity) {
                this.f70346a = dialDetailActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m67687a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70346a.m67683a0(z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67687a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12481f(InterfaceC2014e<? super C12481f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DialDetailActivity.this.new C12481f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12481f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70344h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M67871A0 = DialDetailActivity.this.m67679W().m67871A0();
                a aVar = new a(DialDetailActivity.this);
                this.f70344h = 1;
                if (interfaceC2041k0M67871A0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$observeViewModel$4", m71961f = "DialDetailActivity.kt", m71962l = {233}, m71963m = "invokeSuspend")
    public static final class C12482g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70347h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DialDetailActivity f70349a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$g$a$a, reason: collision with other inner class name */
            public static final /* synthetic */ class C21606a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f70350a;

                static {
                    int[] iArr = new int[C12536a.d.values().length];
                    try {
                        iArr[C12536a.d.PASS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[C12536a.d.SPACE_INSUFFICIENT.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[C12536a.d.COUNT_LIMIT.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[C12536a.d.TIMEOUT.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f70350a = iArr;
                }
            }

            public a(DialDetailActivity dialDetailActivity) {
                this.f70349a = dialDetailActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12536a.d dVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                WaitDialog.dismiss();
                int i10 = C21606a.f70350a[dVar.ordinal()];
                if (i10 == 1) {
                    this.f70349a.m67682Z();
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } else if (i10 == 2) {
                    PopTip.show(this.f70349a.getString(R.string.dial_space_insufficient)).iconError();
                } else if (i10 == 3) {
                    PopTip.show(this.f70349a.getString(R.string.dial_count_limit)).iconError();
                } else {
                    if (i10 != 4) {
                        C16666h.m83504a();
                        return null;
                    }
                    PopTip.show(this.f70349a.getString(R.string.badge_error_send_timeout)).iconError();
                }
                return C20221e0.f100007a;
            }
        }

        public C12482g(InterfaceC2014e<? super C12482g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DialDetailActivity.this.new C12482g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12482g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70347h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C12536a.d> interfaceC2021a0M67873C0 = DialDetailActivity.this.m67679W().m67873C0();
                a aVar = new a(DialDetailActivity.this);
                this.f70347h = 1;
                if (interfaceC2021a0M67873C0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$observeViewModel$5", m71961f = "DialDetailActivity.kt", m71962l = {249}, m71963m = "invokeSuspend")
    public static final class C12483h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70351h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DialDetailActivity f70353a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$h$a$a, reason: collision with other inner class name */
            public static final /* synthetic */ class C21607a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f70354a;

                static {
                    int[] iArr = new int[C12536a.c.values().length];
                    try {
                        iArr[C12536a.c.SUCCESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[C12536a.c.FAILURE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[C12536a.c.TIMEOUT.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f70354a = iArr;
                }
            }

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$h$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$observeViewModel$5$1", m71961f = "DialDetailActivity.kt", m71962l = {256}, m71963m = "emit")
            public static final class b extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public Object f70355h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f70356i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ a<T> f70357j;

                /* JADX INFO: renamed from: k */
                public int f70358k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(a<? super T> aVar, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f70357j = aVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f70356i = obj;
                    this.f70358k |= Integer.MIN_VALUE;
                    return this.f70357j.emit(null, this);
                }
            }

            public a(DialDetailActivity dialDetailActivity) {
                this.f70353a = dialDetailActivity;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12536a.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                b bVar;
                if (interfaceC2014e instanceof b) {
                    bVar = (b) interfaceC2014e;
                    int i10 = bVar.f70358k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f70358k = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, interfaceC2014e);
                    }
                } else {
                    bVar = new b(this, interfaceC2014e);
                }
                Object objM67891o0 = bVar.f70356i;
                Object objM10689f = C2524c.m10689f();
                int i11 = bVar.f70358k;
                if (i11 == 0) {
                    C20234p.m95621b(objM67891o0);
                    WaitDialog.dismiss();
                    int i12 = C21607a.f70354a[cVar.ordinal()];
                    if (i12 == 1) {
                        C21275b0.f103086a.m99175p("massive_dial_image_path", this.f70353a.m67679W().m67901y0());
                        PopTip.show(this.f70353a.getString(R.string.dial_push_success)).iconSuccess();
                        C12536a c12536aM67679W = this.f70353a.m67679W();
                        bVar.f70355h = C13441l.m71974a(cVar);
                        bVar.f70358k = 1;
                        objM67891o0 = c12536aM67679W.m67891o0(bVar);
                        if (objM67891o0 == objM10689f) {
                            return objM10689f;
                        }
                    } else if (i12 == 2) {
                        PopTip.show(this.f70353a.getString(R.string.dial_install_fail)).iconError();
                    } else {
                        if (i12 != 3) {
                            C16666h.m83504a();
                            return null;
                        }
                        PopTip.show(this.f70353a.getString(R.string.badge_error_send_timeout)).iconError();
                    }
                    return C20221e0.f100007a;
                }
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(objM67891o0);
                C19531e.m93722s(C17709h.m86336c((String) objM67891o0).m93734v(603979776), null, null, 3, null);
                this.f70353a.finish();
                C20221e0 c20221e0 = C20221e0.f100007a;
                return C20221e0.f100007a;
            }
        }

        public C12483h(InterfaceC2014e<? super C12483h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DialDetailActivity.this.new C12483h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12483h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70351h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C12536a.c> interfaceC2021a0M67902z0 = DialDetailActivity.this.m67679W().m67902z0();
                a aVar = new a(DialDetailActivity.this);
                this.f70351h = 1;
                if (interfaceC2021a0M67902z0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$observeViewModel$6", m71961f = "DialDetailActivity.kt", m71962l = {271}, m71963m = "invokeSuspend")
    public static final class C12484i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70359h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DialDetailActivity f70361a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$i$a$a, reason: collision with other inner class name */
            public static final /* synthetic */ class C21608a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f70362a;

                static {
                    int[] iArr = new int[C12536a.e.values().length];
                    try {
                        iArr[C12536a.e.SUCCESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[C12536a.e.FAILURE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[C12536a.e.TIMEOUT.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f70362a = iArr;
                }
            }

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$i$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$observeViewModel$6$1", m71961f = "DialDetailActivity.kt", m71962l = {286}, m71963m = "emit")
            public static final class b extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public Object f70363h;

                /* JADX INFO: renamed from: i */
                public int f70364i;

                /* JADX INFO: renamed from: j */
                public /* synthetic */ Object f70365j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ a<T> f70366k;

                /* JADX INFO: renamed from: l */
                public int f70367l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(a<? super T> aVar, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f70366k = aVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f70365j = obj;
                    this.f70367l |= Integer.MIN_VALUE;
                    return this.f70366k.emit(null, this);
                }
            }

            public a(DialDetailActivity dialDetailActivity) {
                this.f70361a = dialDetailActivity;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12536a.e eVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                b bVar;
                if (interfaceC2014e instanceof b) {
                    bVar = (b) interfaceC2014e;
                    int i10 = bVar.f70367l;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar.f70367l = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, interfaceC2014e);
                    }
                } else {
                    bVar = new b(this, interfaceC2014e);
                }
                Object objM67891o0 = bVar.f70365j;
                Object objM10689f = C2524c.m10689f();
                int i11 = bVar.f70367l;
                if (i11 == 0) {
                    C20234p.m95621b(objM67891o0);
                    WaitDialog.dismiss();
                    int i12 = C21608a.f70362a[eVar.ordinal()];
                    if (i12 == 1) {
                        int iM67892p0 = this.f70361a.m67679W().m67892p0();
                        if (iM67892p0 >= 0) {
                            C19531e.m93722s(C17709h.m86336c("/app/CustomDialActivity").m93735w("index", iM67892p0).m93733u("fromMassive", !this.f70361a.f70331j), null, null, 3, null);
                        } else {
                            C15836a.f84054a.m80962q(this.f70361a.getTAG()).mo80959n("设置自定义成功后未获取到槽位索引,回设备页", new Object[0]);
                            C12536a c12536aM67679W = this.f70361a.m67679W();
                            bVar.f70363h = C13441l.m71974a(eVar);
                            bVar.f70364i = iM67892p0;
                            bVar.f70367l = 1;
                            objM67891o0 = c12536aM67679W.m67891o0(bVar);
                            if (objM67891o0 == objM10689f) {
                                return objM10689f;
                            }
                        }
                        this.f70361a.finish();
                        C20221e0 c20221e0 = C20221e0.f100007a;
                    } else if (i12 == 2) {
                        PopTip.show(this.f70361a.getString(R.string.dial_set_custom_fail)).iconError();
                    } else {
                        if (i12 != 3) {
                            C16666h.m83504a();
                            return null;
                        }
                        PopTip.show(this.f70361a.getString(R.string.badge_error_send_timeout)).iconError();
                    }
                    return C20221e0.f100007a;
                }
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(objM67891o0);
                C19531e.m93722s(C17709h.m86336c((String) objM67891o0).m93734v(603979776), null, null, 3, null);
                this.f70361a.finish();
                C20221e0 c20221e1 = C20221e0.f100007a;
                return C20221e0.f100007a;
            }
        }

        public C12484i(InterfaceC2014e<? super C12484i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DialDetailActivity.this.new C12484i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12484i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70359h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C12536a.e> interfaceC2021a0M67875E0 = DialDetailActivity.this.m67679W().m67875E0();
                a aVar = new a(DialDetailActivity.this);
                this.f70359h = 1;
                if (interfaceC2021a0M67875E0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$observeViewModel$7", m71961f = "DialDetailActivity.kt", m71962l = {302}, m71963m = "invokeSuspend")
    public static final class C12485j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70368h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ DialDetailActivity f70370a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$j$a$a, reason: collision with other inner class name */
            public static final /* synthetic */ class C21609a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f70371a;

                static {
                    int[] iArr = new int[C12536a.b.values().length];
                    try {
                        iArr[C12536a.b.SUCCESS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[C12536a.b.FAILURE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[C12536a.b.TIMEOUT.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f70371a = iArr;
                }
            }

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$j$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$observeViewModel$7$1", m71961f = "DialDetailActivity.kt", m71962l = {StatusLine.HTTP_PERM_REDIRECT}, m71963m = "emit")
            public static final class b extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public Object f70372h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f70373i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ a<T> f70374j;

                /* JADX INFO: renamed from: k */
                public int f70375k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(a<? super T> aVar, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f70374j = aVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f70373i = obj;
                    this.f70375k |= Integer.MIN_VALUE;
                    return this.f70374j.emit(null, this);
                }
            }

            public a(DialDetailActivity dialDetailActivity) {
                this.f70370a = dialDetailActivity;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12536a.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                b bVar2;
                if (interfaceC2014e instanceof b) {
                    bVar2 = (b) interfaceC2014e;
                    int i10 = bVar2.f70375k;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        bVar2.f70375k = i10 - Integer.MIN_VALUE;
                    } else {
                        bVar2 = new b(this, interfaceC2014e);
                    }
                } else {
                    bVar2 = new b(this, interfaceC2014e);
                }
                Object objM67891o0 = bVar2.f70373i;
                Object objM10689f = C2524c.m10689f();
                int i11 = bVar2.f70375k;
                if (i11 == 0) {
                    C20234p.m95621b(objM67891o0);
                    WaitDialog.dismiss();
                    int i12 = C21609a.f70371a[bVar.ordinal()];
                    if (i12 == 1) {
                        PopTip.show(this.f70370a.getString(R.string.dial_delete_success)).iconSuccess();
                        C12536a c12536aM67679W = this.f70370a.m67679W();
                        bVar2.f70372h = C13441l.m71974a(bVar);
                        bVar2.f70375k = 1;
                        objM67891o0 = c12536aM67679W.m67891o0(bVar2);
                        if (objM67891o0 == objM10689f) {
                            return objM10689f;
                        }
                    } else if (i12 == 2) {
                        PopTip.show(this.f70370a.getString(R.string.dial_delete_fail)).iconError();
                    } else {
                        if (i12 != 3) {
                            C16666h.m83504a();
                            return null;
                        }
                        PopTip.show(this.f70370a.getString(R.string.badge_error_send_timeout)).iconError();
                    }
                    return C20221e0.f100007a;
                }
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(objM67891o0);
                C19531e.m93722s(C17709h.m86336c((String) objM67891o0).m93734v(603979776), null, null, 3, null);
                this.f70370a.finish();
                C20221e0 c20221e0 = C20221e0.f100007a;
                return C20221e0.f100007a;
            }
        }

        public C12485j(InterfaceC2014e<? super C12485j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return DialDetailActivity.this.new C12485j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12485j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70368h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C12536a.b> interfaceC2021a0M67898v0 = DialDetailActivity.this.m67679W().m67898v0();
                a aVar = new a(DialDetailActivity.this);
                this.f70368h = 1;
                if (interfaceC2021a0M67898v0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$k */
    public static final class C12486k extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$k$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.DialDetailActivity$showInstallProgress$1$onBind$1", m71961f = "DialDetailActivity.kt", m71962l = {335}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70377h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DialDetailActivity f70378i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProgressBar f70379j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TextView f70380k;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$k$a$a, reason: collision with other inner class name */
            public static final class C21610a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ProgressBar f70381a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TextView f70382b;

                public C21610a(ProgressBar progressBar, TextView textView) {
                    this.f70381a = progressBar;
                    this.f70382b = textView;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67692a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f70381a.setProgress(i10);
                    this.f70382b.setText(i10 + "%");
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67692a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DialDetailActivity dialDetailActivity, ProgressBar progressBar, TextView textView, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70378i = dialDetailActivity;
                this.f70379j = progressBar;
                this.f70380k = textView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70378i, this.f70379j, this.f70380k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70377h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M67874D0 = this.f70378i.m67679W().m67874D0();
                    C21610a c21610a = new C21610a(this.f70379j, this.f70380k);
                    this.f70377h = 1;
                    if (interfaceC2041k0M67874D0.mo1397a(c21610a, this) == objM10689f) {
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

        public C12486k(int i10) {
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
            DialDetailActivity.this.m67679W().m67893q0(DialDetailActivity.this.m67679W().m67895s0());
            C20852i.m97865d(C1049q.m5330a(DialDetailActivity.this), null, null, new a(DialDetailActivity.this, progressBar, textView, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$l */
    public static final class C12487l extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70383f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12487l(ActivityC12919j activityC12919j) {
            super(0);
            this.f70383f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70383f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$m */
    public static final class C12488m extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70384f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12488m(ActivityC12919j activityC12919j) {
            super(0);
            this.f70384f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70384f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$n */
    public static final class C12489n extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70385f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70386g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12489n(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70385f = interfaceC16556a;
            this.f70386g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70385f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70386g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static boolean m67668K(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public static void m67669M(DialDetailActivity dialDetailActivity, View view) {
        if (dialDetailActivity.m67679W().m67892p0() < 0) {
            C15836a.f84054a.m80962q(dialDetailActivity.getTAG()).mo80959n("未获取到槽位索引,无法设置自定义表盘", new Object[0]);
            PopTip.show(dialDetailActivity.getString(R.string.device_not_connected)).iconError();
        } else {
            WaitDialog.show(dialDetailActivity.getString(R.string.dial_setting_custom));
            dialDetailActivity.m67679W().m67883P0();
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m67670N(DialDetailActivity dialDetailActivity, View view) {
        WaitDialog.show(dialDetailActivity.getString(R.string.album_loading));
        dialDetailActivity.m67679W().m67878J0();
    }

    /* JADX INFO: renamed from: O */
    public static void m67671O(DialDetailActivity dialDetailActivity, View view) {
        dialDetailActivity.m67681Y();
    }

    /* JADX INFO: renamed from: P */
    public static boolean m67672P(DialDetailActivity dialDetailActivity, MessageDialog messageDialog, View view) {
        WaitDialog.show(dialDetailActivity.getString(R.string.dial_deleting));
        dialDetailActivity.m67679W().m67890n0();
        return false;
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12479d(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12480e(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12481f(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12482g(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12483h(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12484i(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12485j(null), 3, null);
    }

    /* JADX INFO: renamed from: W */
    public final C12536a m67679W() {
        return (C12536a) this.f70329h.getValue();
    }

    /* JADX INFO: renamed from: X */
    public final void m67680X(Object obj) {
        ImageView imageView = getMBind().f7403N;
        imageView.getClass();
        InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
        C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(obj), imageView);
        C1527h.m8089b(aVarM8114r, true);
        if (C12477b.f70332a[m67679W().m67899w0().getValue().ordinal()] == 1) {
            C1527h.m8096i(aVarM8114r, new C13290a());
        } else {
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
        }
        interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
    }

    /* JADX INFO: renamed from: Y */
    public final void m67681Y() {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.dial_delete)).setMessage(getString(R.string.dial_delete_confirm));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: om.g0
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return DialDetailActivity.m67672P(this.f87358a, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: om.h0
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return DialDetailActivity.m67668K((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: Z */
    public final void m67682Z() {
        this.f70330i = CustomDialog.show(new C12486k(R.layout.progress_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m67683a0(boolean z10) {
        if (this.f70331j) {
            getMBind().f7395F.setVisibility(8);
            getMBind().f7390A.setVisibility(8);
            getMBind().f7404O.setVisibility(0);
        } else {
            getMBind().f7395F.setVisibility(z10 ? 8 : 0);
            getMBind().f7404O.setVisibility(z10 ? 0 : 8);
            getMBind().f7390A.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_dial_detail;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String str;
        String strM99174n;
        String string = getString(R.string.dial_detail_title);
        string.getClass();
        Toolbar toolbar = getMBind().f7405P.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        View viewM4557s = getMBind().m4557s();
        viewM4557s.getClass();
        m66915D(viewM4557s);
        getWindow().addFlags(128);
        String stringExtra = getIntent().getStringExtra("img");
        String str2 = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("bin");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        int intExtra = getIntent().getIntExtra("binSize", 0);
        String stringExtra3 = getIntent().getStringExtra("dialId");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        int intExtra2 = getIntent().getIntExtra("platform", 1);
        String stringExtra4 = getIntent().getStringExtra("categoryName");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        boolean booleanExtra = getIntent().getBooleanExtra("installed", false);
        this.f70331j = getIntent().getBooleanExtra("fromFixed", false);
        int intExtra3 = getIntent().getIntExtra("slotIndex", -1);
        C12536a c12536aM67679W = m67679W();
        if (intExtra2 == 2) {
            stringExtra3 = C19614g0.m93900c1(stringExtra3, JNISearchConst.LAYER_ID_DIVIDER, null, 2, null);
        }
        c12536aM67679W.m67884Q0(stringExtra3);
        m67679W().m67887T0(intExtra2);
        m67679W().m67886S0(stringExtra);
        m67679W().m67881N0(stringExtra2);
        m67679W().m67880M0(intExtra);
        m67679W().m67882O0(stringExtra4);
        m67679W().m67877G0(booleanExtra);
        if (this.f70331j) {
            m67679W().m67885R0(intExtra3);
        }
        if (getIntent().getBooleanExtra("customBgApplied", false) && (strM99174n = C21275b0.f103086a.m99174n("custom_dial_image_path", "")) != null) {
            str2 = strM99174n;
        }
        if (str2.length() <= 0) {
            str2 = null;
        }
        if (str2 != null) {
            stringExtra = str2;
        }
        m67679W().m67879K0();
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12478c(stringExtra, null), 3, null);
        getMBind().f7391B.setText(stringExtra4);
        double d10 = ((double) intExtra) / 1024.0d;
        if (d10 >= 1024.0d) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            str = String.format("%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(d10 / 1024.0d)}, 1));
        } else {
            C15518n0 c15518n1 = C15518n0.f83341a;
            str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(d10)}, 1));
        }
        getMBind().f7392C.setText(str);
        getMBind().f7394E.setText(getString(intExtra2 == 2 ? R.string.dial_vip_tag : R.string.dial_free_tag));
        m67683a0(booleanExtra);
        if (this.f70331j) {
            getMBind().f7391B.setVisibility(8);
            getMBind().f7394E.setVisibility(8);
            getMBind().f7392C.setVisibility(8);
            getMBind().f7406Q.setVisibility(8);
            getMBind().f7393D.setVisibility(8);
            getMBind().f7398I.setVisibility(8);
            getMBind().f7396G.setVisibility(8);
            getMBind().f7399J.setVisibility(8);
            getMBind().f7397H.setVisibility(8);
            getMBind().f7400K.setVisibility(8);
            getMBind().f7401L.setVisibility(8);
        }
        C17762r.f90892k1.m86958a().m86864c2();
        getMBind().f7395F.setOnClickListener(new View.OnClickListener() { // from class: om.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialDetailActivity.m67670N(this.f87346a, view);
            }
        });
        getMBind().f7404O.setOnClickListener(new View.OnClickListener() { // from class: om.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialDetailActivity.m67669M(this.f87349a, view);
            }
        });
        getMBind().f7390A.setOnClickListener(new View.OnClickListener() { // from class: om.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialDetailActivity.m67671O(this.f87353a, view);
            }
        });
        observeViewModel();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WaitDialog.dismiss();
        CustomDialog customDialog = this.f70330i;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f70330i = null;
        super.onDestroy();
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.DialDetailActivity$a */
    public static final class C12476a {
        public /* synthetic */ C12476a(C15509j c15509j) {
            this();
        }

        public C12476a() {
        }
    }
}
