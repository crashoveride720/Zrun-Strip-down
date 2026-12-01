package com.zijun.zrun.p266ui.upgrade;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1965y3;
import bo.InterfaceC2014e;
import co.C2524c;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.upgrade.UpgradeActivity;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.AbstractC12931v;
import p269d.ActivityC12919j;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p508o6.C16666h;
import p585ql.C17755n0;
import p585ql.C17779z0;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: loaded from: classes5.dex */
public final class UpgradeActivity extends AbstractActivityC12349a<AbstractC1965y3> {

    /* JADX INFO: renamed from: i */
    public CustomDialog f72459i;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f72458h = new C1066y0(C15512k0.m79893b(C12851a.class), new C12849f(this), new C12848e(this), new C12850g(null, this));

    /* JADX INFO: renamed from: j */
    public final C12844a f72460j = new C12844a();

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$a */
    public static final class C12844a extends AbstractC12931v {
        public C12844a() {
            super(false);
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: d */
        public void mo4911d() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeActivity$observeOTACheckState$1", m71961f = "UpgradeActivity.kt", m71962l = {134}, m71963m = "invokeSuspend")
    public static final class C12845b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72461h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ UpgradeActivity f72463a;

            public a(UpgradeActivity upgradeActivity) {
                this.f72463a = upgradeActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12851a.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (!(cVar instanceof C12851a.c.d) && !(cVar instanceof C12851a.c.b)) {
                    if (cVar instanceof C12851a.c.C21685c) {
                        C12851a.c.C21685c c21685c = (C12851a.c.C21685c) cVar;
                        this.f72463a.m69409X(c21685c.m69497a(), c21685c.m69502f(), c21685c.m69498b(), c21685c.m69499c(), c21685c.m69500d(), c21685c.m69501e());
                    } else if (cVar instanceof C12851a.c.e) {
                        this.f72463a.m69413b0();
                    } else if (cVar instanceof C12851a.c.a) {
                        PopTip.show(this.f72463a.getString(R.string.upgrade_check_failed, ((C12851a.c.a) cVar).m69496a())).iconError();
                    } else {
                        if (!(cVar instanceof C12851a.c.f)) {
                            C16666h.m83504a();
                            return null;
                        }
                        PopTip.show(((C12851a.c.f) cVar).m69503a()).iconError();
                    }
                }
                return C20221e0.f100007a;
            }
        }

        public C12845b(InterfaceC2014e<? super C12845b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return UpgradeActivity.this.new C12845b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12845b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72461h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C12851a.c> interfaceC2041k0M69469P0 = UpgradeActivity.this.m69408W().m69469P0();
                a aVar = new a(UpgradeActivity.this);
                this.f72461h = 1;
                if (interfaceC2041k0M69469P0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeActivity$observeUpgradeState$1", m71961f = "UpgradeActivity.kt", m71962l = {177}, m71963m = "invokeSuspend")
    public static final class C12846c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72464h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ UpgradeActivity f72466a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$c$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeActivity$observeUpgradeState$1$1", m71961f = "UpgradeActivity.kt", m71962l = {185}, m71963m = "emit")
            public static final class C21683a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public int f72467h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f72468i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ a<T> f72469j;

                /* JADX INFO: renamed from: k */
                public int f72470k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C21683a(a<? super T> aVar, InterfaceC2014e<? super C21683a> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f72469j = aVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f72468i = obj;
                    this.f72470k |= Integer.MIN_VALUE;
                    return this.f72469j.m69415a(0, this);
                }
            }

            public a(UpgradeActivity upgradeActivity) {
                this.f72466a = upgradeActivity;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: a */
            public final Object m69415a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                C21683a c21683a;
                if (interfaceC2014e instanceof C21683a) {
                    c21683a = (C21683a) interfaceC2014e;
                    int i11 = c21683a.f72470k;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c21683a.f72470k = i11 - Integer.MIN_VALUE;
                    } else {
                        c21683a = new C21683a(this, interfaceC2014e);
                    }
                } else {
                    c21683a = new C21683a(this, interfaceC2014e);
                }
                Object obj = c21683a.f72468i;
                Object objM10689f = C2524c.m10689f();
                int i12 = c21683a.f72470k;
                if (i12 == 0) {
                    C20234p.m95621b(obj);
                    if (i10 == 2) {
                        c21683a.f72467h = i10;
                        c21683a.f72470k = 1;
                        if (C20917x0.m98062a(2000L, c21683a) == objM10689f) {
                            return objM10689f;
                        }
                    } else if (i10 == 3) {
                        this.f72466a.f72460j.m69791j(false);
                        CustomDialog customDialog = this.f72466a.f72459i;
                        if (customDialog != null) {
                            customDialog.dismiss();
                        }
                        PopTip.show(this.f72466a.getString(R.string.dial_push_fail)).iconError();
                    } else if (i10 == 4) {
                        this.f72466a.f72460j.m69791j(false);
                        CustomDialog customDialog2 = this.f72466a.f72459i;
                        if (customDialog2 != null) {
                            customDialog2.dismiss();
                        }
                        PopTip.show(this.f72466a.getString(R.string.upgrade_timeout)).iconError();
                    } else if (i10 == 5) {
                        this.f72466a.f72460j.m69791j(false);
                        CustomDialog customDialog3 = this.f72466a.f72459i;
                        if (customDialog3 != null) {
                            customDialog3.dismiss();
                        }
                        PopTip.show(this.f72466a.getString(R.string.upgrade_device_disconnected)).iconError();
                    }
                    return C20221e0.f100007a;
                }
                if (i12 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f72466a.f72460j.m69791j(false);
                CustomDialog customDialog4 = this.f72466a.f72459i;
                if (customDialog4 != null) {
                    customDialog4.dismiss();
                }
                PopTip.show(this.f72466a.getString(R.string.dial_push_success)).iconSuccess();
                this.f72466a.finish();
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m69415a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12846c(InterfaceC2014e<? super C12846c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return UpgradeActivity.this.new C12846c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12846c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72464h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M69473T0 = UpgradeActivity.this.m69408W().m69473T0();
                a aVar = new a(UpgradeActivity.this);
                this.f72464h = 1;
                if (interfaceC2041k0M69473T0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$d */
    public static final class C12847d extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeActivity$showProgress$1$onBind$1", m71961f = "UpgradeActivity.kt", m71962l = {289}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72472h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UpgradeActivity f72473i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProgressBar f72474j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TextView f72475k;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$d$a$a, reason: collision with other inner class name */
            public static final class C21684a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ProgressBar f72476a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ UpgradeActivity f72477b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ TextView f72478c;

                public C21684a(ProgressBar progressBar, UpgradeActivity upgradeActivity, TextView textView) {
                    this.f72476a = progressBar;
                    this.f72477b = upgradeActivity;
                    this.f72478c = textView;
                }

                /* JADX INFO: renamed from: a */
                public final Object m69416a(float f10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f72476a.setProgress((int) f10);
                    if (this.f72477b.m69408W().m69471R0().getValue().length() == 0) {
                        this.f72478c.setText(String.format("%.1f%%", Arrays.copyOf(new Object[]{C13431b.m71957d(f10)}, 1)));
                    }
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m69416a(((Number) obj).floatValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpgradeActivity upgradeActivity, ProgressBar progressBar, TextView textView, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72473i = upgradeActivity;
                this.f72474j = progressBar;
                this.f72475k = textView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72473i, this.f72474j, this.f72475k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72472h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Float> interfaceC2041k0M69472S0 = this.f72473i.m69408W().m69472S0();
                    C21684a c21684a = new C21684a(this.f72474j, this.f72473i, this.f72475k);
                    this.f72472h = 1;
                    if (interfaceC2041k0M69472S0.mo1397a(c21684a, this) == objM10689f) {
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

        /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$d$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.upgrade.UpgradeActivity$showProgress$1$onBind$2", m71961f = "UpgradeActivity.kt", m71962l = {297}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72479h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UpgradeActivity f72480i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TextView f72481j;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$d$b$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ TextView f72482a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ UpgradeActivity f72483b;

                public a(TextView textView, UpgradeActivity upgradeActivity) {
                    this.f72482a = textView;
                    this.f72483b = upgradeActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    int length = str.length();
                    TextView textView = this.f72482a;
                    if (length > 0) {
                        textView.setText(str);
                    } else {
                        textView.setText(String.format("%.1f%%", Arrays.copyOf(new Object[]{this.f72483b.m69408W().m69472S0().getValue()}, 1)));
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpgradeActivity upgradeActivity, TextView textView, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72480i = upgradeActivity;
                this.f72481j = textView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f72480i, this.f72481j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72479h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<String> interfaceC2041k0M69471R0 = this.f72480i.m69408W().m69471R0();
                    a aVar = new a(this.f72481j, this.f72480i);
                    this.f72479h = 1;
                    if (interfaceC2041k0M69471R0.mo1397a(aVar, this) == objM10689f) {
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

        public C12847d(int i10) {
            super(i10);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progressBar);
            TextView textView = (TextView) view.findViewById(R.id.progress_tv);
            progressBar.setProgress(0);
            textView.setText("0.0%");
            C20852i.m97865d(C1049q.m5330a(UpgradeActivity.this), null, null, new a(UpgradeActivity.this, progressBar, textView, null), 3, null);
            C20852i.m97865d(C1049q.m5330a(UpgradeActivity.this), null, null, new b(UpgradeActivity.this, textView, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$e */
    public static final class C12848e extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72484f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12848e(ActivityC12919j activityC12919j) {
            super(0);
            this.f72484f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f72484f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$f */
    public static final class C12849f extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72485f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12849f(ActivityC12919j activityC12919j) {
            super(0);
            this.f72485f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f72485f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.upgrade.UpgradeActivity$g */
    public static final class C12850g extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f72486f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f72487g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12850g(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f72486f = interfaceC16556a;
            this.f72487g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f72486f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f72487g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m69396K(UpgradeActivity upgradeActivity, View view) {
        C12851a.m69420F0(upgradeActivity.m69408W(), C17755n0.f90816a.m86628m(), null, 2, null);
    }

    /* JADX INFO: renamed from: M */
    public static boolean m69397M(UpgradeActivity upgradeActivity, String str, String str2, MessageDialog messageDialog, View view) {
        upgradeActivity.m69407c0();
        upgradeActivity.m69408W().m69465L0(str, str2);
        return false;
    }

    /* JADX INFO: renamed from: N */
    public static boolean m69398N(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m69399O(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: P */
    public static boolean m69400P(UpgradeActivity upgradeActivity, MessageDialog messageDialog, View view) {
        if (upgradeActivity.m69408W().m69463J0()) {
            upgradeActivity.m69407c0();
            return false;
        }
        PopTip.show(upgradeActivity.getString(R.string.upgrade_file_missing)).iconError();
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m69401Q(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: c0 */
    private final void m69407c0() {
        this.f72460j.m69791j(true);
        getMBind().f9093A.setEnabled(false);
        this.f72459i = CustomDialog.show(new C12847d(R.layout.progress_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: W */
    public final C12851a m69408W() {
        return (C12851a) this.f72458h.getValue();
    }

    /* JADX INFO: renamed from: X */
    public final void m69409X(final String str, String str2, int i10, final String str3, String str4, String str5) {
        MessageDialog okButton = MessageDialog.build().setTitle(getString(R.string.upgrade_dialog_title)).setMessage(C17779z0.f91531a.m87003k(this, str2, str4, str5)).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: ln.b
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return UpgradeActivity.m69397M(this.f84039a, str, str3, (MessageDialog) baseDialog, view);
            }
        });
        if (i10 == 2) {
            okButton.show();
            return;
        }
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        okButton.setCancelTextInfo(textInfo).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: ln.c
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return UpgradeActivity.m69398N((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: Y */
    public final void m69410Y() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12845b(null), 3, null);
    }

    /* JADX INFO: renamed from: Z */
    public final void m69411Z() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12846c(null), 3, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m69412a0() {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.upgrade_continue_title)).setMessage(getString(R.string.upgrade_continue_message));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: ln.e
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return UpgradeActivity.m69400P(this.f84042a, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: ln.f
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return UpgradeActivity.m69399O((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m69413b0() {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.common_tip)).setMessage(getString(R.string.common_latest_version_tip));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: ln.d
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return UpgradeActivity.m69401Q((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_upgrade;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    @SuppressLint({"SdCardPath"})
    public void init() {
        String string = getString(R.string.badge_upgrade_title);
        string.getClass();
        Toolbar toolbar = getMBind().f9097E.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getWindow().addFlags(128);
        C21275b0 c21275b0 = C21275b0.f103086a;
        getMBind().f9096D.setText(c21275b0.m99174n("device_mac", ""));
        getMBind().f9098F.setText(c21275b0.m99174n("device_firmware_version", ""));
        m69408W().m69477X0(this);
        getOnBackPressedDispatcher().m69800h(this, this.f72460j);
        getMBind().f9093A.setOnClickListener(new View.OnClickListener() { // from class: ln.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpgradeActivity.m69396K(this.f84038a, view);
            }
        });
        m69410Y();
        m69411Z();
        String stringExtra = getIntent().getStringExtra("auto_upgrade_url");
        if (stringExtra != null && stringExtra.length() != 0) {
            String stringExtra2 = getIntent().getStringExtra("auto_ota_type");
            if (stringExtra2 == null) {
                stringExtra2 = "OTA";
            }
            m69407c0();
            m69408W().m69465L0(stringExtra, stringExtra2);
            return;
        }
        if (!getIntent().getBooleanExtra("auto_continue_rescue", false) || !m69408W().m69476W0()) {
            if (m69408W().m69476W0()) {
                m69412a0();
            }
        } else if (m69408W().m69463J0()) {
            m69407c0();
        } else {
            PopTip.show(getString(R.string.upgrade_file_missing)).iconError();
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        m69408W().m69484e1();
        super.onDestroy();
    }
}
