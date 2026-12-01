package com.zijun.zrun.p266ui.home;

import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import bm.AbstractC1695e0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.drake.spannable.span.ColorSpan;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.BPDetailActivity;
import java.text.DecimalFormat;
import ml.InterfaceC16210x;
import nl.C16503d;
import no.InterfaceC16571p;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p490n6.C16412h0;
import p583qj.C17709h;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p683vj.C19531e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21318t0;
import sa.C18444a;

/* JADX INFO: loaded from: classes5.dex */
public final class BPDetailActivity extends AbstractActivityC12349a<AbstractC1695e0> {

    /* JADX INFO: renamed from: h */
    public boolean f71616h;

    /* JADX INFO: renamed from: i */
    public long f71617i;

    /* JADX INFO: renamed from: j */
    public InterfaceC20820b2 f71618j;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BPDetailActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BPDetailActivity$init$3", m71961f = "BPDetailActivity.kt", m71962l = {59}, m71963m = "invokeSuspend")
    public static final class C12638a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71619h;

        /* JADX INFO: renamed from: i */
        public int f71620i;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BPDetailActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ BPDetailActivity f71622a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BPDetailActivity$a$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BPDetailActivity$init$3$1$1", m71961f = "BPDetailActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21642a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71623h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C16503d f71624i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ BPDetailActivity f71625j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21642a(C16503d c16503d, BPDetailActivity bPDetailActivity, InterfaceC2014e<? super C21642a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71624i = c16503d;
                    this.f71625j = bPDetailActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21642a(this.f71624i, this.f71625j, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21642a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f71623h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    C16503d c16503d = this.f71624i;
                    if (c16503d != null) {
                        BPDetailActivity bPDetailActivity = this.f71625j;
                        if (bPDetailActivity.f71616h && c16503d.m82949e() >= bPDetailActivity.f71617i) {
                            bPDetailActivity.m68630R();
                            PopTip.show(bPDetailActivity.getString(R.string.common_measure_success)).iconSuccess();
                        }
                        bPDetailActivity.m68633T(c16503d.m82948d(), c16503d.m82945a());
                        bPDetailActivity.getMBind().f7717E.setText(C21318t0.f103244a.m99338d(c16503d.m82949e()));
                        bPDetailActivity.getMBind().f7718F.setVisibility(0);
                        bPDetailActivity.getMBind().f7718F.setText(bPDetailActivity.getString(R.string.latest_measure_result));
                    }
                    return C20221e0.f100007a;
                }
            }

            public a(BPDetailActivity bPDetailActivity) {
                this.f71622a = bPDetailActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16503d c16503d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                Object objM97842g = C20842g.m97842g(C20834e1.m97805c(), new C21642a(c16503d, this.f71622a, null), interfaceC2014e);
                return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
            }
        }

        public C12638a(InterfaceC2014e<? super C12638a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BPDetailActivity.this.new C12638a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12638a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71620i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC16210x interfaceC16210xMo66937k = C17726d0.f90531a.m86442b().mo66937k();
                strM99174n.getClass();
                InterfaceC2026d<C16503d> interfaceC2026dMo81775c = interfaceC16210xMo66937k.mo81775c(strM99174n);
                a aVar = new a(BPDetailActivity.this);
                this.f71619h = C13441l.m71974a(strM99174n);
                this.f71620i = 1;
                if (interfaceC2026dMo81775c.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BPDetailActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BPDetailActivity$showWaitDialog$1", m71961f = "BPDetailActivity.kt", m71962l = {PoiResult.Contents.GUILD_BUTTON_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class C12639b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71626h;

        public C12639b(InterfaceC2014e<? super C12639b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BPDetailActivity.this.new C12639b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12639b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71626h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f71626h = 1;
                if (C20917x0.m98062a(60000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (BPDetailActivity.this.f71616h) {
                BPDetailActivity.this.m68630R();
                PopTip.show(BPDetailActivity.this.getString(R.string.common_measure_timeout)).iconWarning();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68624K(BPDetailActivity bPDetailActivity, View view) {
        C17762r.a aVar = C17762r.f90892k1;
        if (!aVar.m86958a().m86784F2()) {
            PopTip.show(bPDetailActivity.getString(R.string.device_not_connected)).iconSuccess();
        } else {
            if (bPDetailActivity.f71616h) {
                return;
            }
            bPDetailActivity.getMBind().f7718F.setVisibility(8);
            PopTip.show(bPDetailActivity.getString(R.string.common_start_measure)).iconSuccess();
            aVar.m86958a().m86825S2(true);
            bPDetailActivity.m68631U();
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m68625M(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/DetailsDataActivity").m93735w("type", 2), null, null, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final void m68630R() {
        InterfaceC20820b2 interfaceC20820b2 = this.f71618j;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f71618j = null;
        WaitDialog.dismiss();
        this.f71616h = false;
    }

    /* JADX INFO: renamed from: U */
    private final void m68631U() {
        if (this.f71616h) {
            return;
        }
        WaitDialog.show(getString(R.string.common_waiting));
        this.f71616h = true;
        this.f71617i = (System.currentTimeMillis() / ((long) 1000)) - ((long) 60);
        this.f71618j = C20852i.m97865d(C1049q.m5330a(this), null, null, new C12639b(null), 3, null);
    }

    /* JADX INFO: renamed from: S */
    public final String m68632S(int i10) {
        if (i10 < 0 || i10 >= 1001) {
            C16412h0.m82600a("Number must be between 0 and 1000 (inclusive)");
            return null;
        }
        String str = new DecimalFormat("000").format(Integer.valueOf(i10));
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: T */
    public final void m68633T(int i10, int i11) {
        getMBind().f7719G.setText(C18444a.m89472b(String.valueOf(m68632S(i11)), "mmHg", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(16, true)), 0, 4, null));
        getMBind().f7720H.setText(C18444a.m89472b(String.valueOf(m68632S(i10)), "mmHg", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(16, true)), 0, 4, null));
        getMBind().f7713A.m69596a(i10, i11);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_bp_detail;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.home_blood_pressure);
        string.getClass();
        Toolbar toolbar = getMBind().f7722J.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        m68633T(0, 0);
        getMBind().f7716D.setOnClickListener(new View.OnClickListener() { // from class: ym.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BPDetailActivity.m68625M(view);
            }
        });
        getMBind().f7721I.setOnClickListener(new View.OnClickListener() { // from class: ym.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BPDetailActivity.m68624K(this.f101702a, view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), C20834e1.m97804b(), null, new C12638a(null), 2, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f71616h) {
            C17762r.f90892k1.m86958a().m86825S2(false);
        }
    }
}
