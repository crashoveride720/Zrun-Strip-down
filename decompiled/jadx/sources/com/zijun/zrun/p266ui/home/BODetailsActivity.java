package com.zijun.zrun.p266ui.home;

import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import bm.AbstractC1638a;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.mapapi.http.HttpClient;
import com.drake.spannable.span.ColorSpan;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.BODetailsActivity;
import ml.InterfaceC16146p;
import nl.C16501c;
import no.InterfaceC16571p;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p583qj.C17709h;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p683vj.C19531e;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21318t0;
import sa.C18444a;

/* JADX INFO: loaded from: classes5.dex */
public final class BODetailsActivity extends AbstractActivityC12349a<AbstractC1638a> {

    /* JADX INFO: renamed from: h */
    public boolean f71602h;

    /* JADX INFO: renamed from: i */
    public long f71603i;

    /* JADX INFO: renamed from: j */
    public InterfaceC20820b2 f71604j;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BODetailsActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BODetailsActivity$init$3", m71961f = "BODetailsActivity.kt", m71962l = {70}, m71963m = "invokeSuspend")
    public static final class C12636a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f71605h;

        /* JADX INFO: renamed from: i */
        public int f71606i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f71607j;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BODetailsActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC20877n0 f71609a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ BODetailsActivity f71610b;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BODetailsActivity$a$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BODetailsActivity$init$3$1$1", m71961f = "BODetailsActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
            public static final class C21641a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f71611h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C16501c f71612i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ BODetailsActivity f71613j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21641a(C16501c c16501c, BODetailsActivity bODetailsActivity, InterfaceC2014e<? super C21641a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f71612i = c16501c;
                    this.f71613j = bODetailsActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21641a(this.f71612i, this.f71613j, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21641a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    C2524c.m10689f();
                    if (this.f71611h != 0) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    C16501c c16501c = this.f71612i;
                    if (c16501c != null) {
                        BODetailsActivity bODetailsActivity = this.f71613j;
                        if (bODetailsActivity.f71602h && c16501c.m82932d() >= bODetailsActivity.f71603i) {
                            bODetailsActivity.m68621Q();
                            PopTip.show(bODetailsActivity.getString(R.string.common_measure_success)).iconSuccess();
                        }
                        bODetailsActivity.getMBind().f7360F.setText(C18444a.m89472b(String.valueOf(c16501c.m82929a()), "%", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(16, true)), 0, 4, null));
                        bODetailsActivity.getMBind().f7362H.m69630h(80, c16501c.m82929a());
                        bODetailsActivity.getMBind().f7358D.setText(C21318t0.f103244a.m99338d(c16501c.m82932d()));
                        bODetailsActivity.getMBind().f7359E.setVisibility(0);
                        bODetailsActivity.getMBind().f7359E.setText(bODetailsActivity.getString(R.string.latest_measure_result));
                    }
                    return C20221e0.f100007a;
                }
            }

            public a(InterfaceC20877n0 interfaceC20877n0, BODetailsActivity bODetailsActivity) {
                this.f71609a = interfaceC20877n0;
                this.f71610b = bODetailsActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C16501c c16501c, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C20852i.m97865d(this.f71609a, C20834e1.m97805c(), null, new C21641a(c16501c, this.f71610b, null), 2, null);
                return C20221e0.f100007a;
            }
        }

        public C12636a(InterfaceC2014e<? super C12636a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C12636a c12636a = BODetailsActivity.this.new C12636a(interfaceC2014e);
            c12636a.f71607j = obj;
            return c12636a;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12636a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f71607j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71606i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                InterfaceC16146p interfaceC16146pMo66936j = C17726d0.f90531a.m86442b().mo66936j();
                strM99174n.getClass();
                InterfaceC2026d<C16501c> interfaceC2026dMo82001c = interfaceC16146pMo66936j.mo82001c(strM99174n);
                a aVar = new a(interfaceC20877n0, BODetailsActivity.this);
                this.f71607j = C13441l.m71974a(interfaceC20877n0);
                this.f71605h = C13441l.m71974a(strM99174n);
                this.f71606i = 1;
                if (interfaceC2026dMo82001c.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.BODetailsActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.BODetailsActivity$showWaitDialog$1", m71961f = "BODetailsActivity.kt", m71962l = {106}, m71963m = "invokeSuspend")
    public static final class C12637b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71614h;

        public C12637b(InterfaceC2014e<? super C12637b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return BODetailsActivity.this.new C12637b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12637b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71614h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f71614h = 1;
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
            if (BODetailsActivity.this.f71602h) {
                BODetailsActivity.this.m68621Q();
                PopTip.show(BODetailsActivity.this.getString(R.string.common_measure_timeout)).showLong().iconWarning();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68616K(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/DetailsDataActivity").m93735w("type", 1), null, null, 3, null);
    }

    /* JADX INFO: renamed from: M */
    public static void m68617M(BODetailsActivity bODetailsActivity, View view) {
        C17762r.a aVar = C17762r.f90892k1;
        if (!aVar.m86958a().m86784F2()) {
            PopTip.show(bODetailsActivity.getString(R.string.device_not_connected)).iconSuccess();
        } else {
            if (bODetailsActivity.f71602h) {
                return;
            }
            bODetailsActivity.getMBind().f7359E.setVisibility(8);
            PopTip.show(bODetailsActivity.getString(R.string.common_start_measure)).iconSuccess();
            aVar.m86958a().m86821R2(true);
            bODetailsActivity.m68622R();
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m68621Q() {
        InterfaceC20820b2 interfaceC20820b2 = this.f71604j;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f71604j = null;
        WaitDialog.dismiss();
        this.f71602h = false;
    }

    /* JADX INFO: renamed from: R */
    public final void m68622R() {
        if (this.f71602h) {
            return;
        }
        WaitDialog.show(getString(R.string.common_masure));
        this.f71602h = true;
        this.f71603i = (System.currentTimeMillis() / ((long) 1000)) - ((long) 60);
        this.f71604j = C20852i.m97865d(C1049q.m5330a(this), null, null, new C12637b(null), 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.acitivty_bo_details;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.home_blood_oxygen);
        string.getClass();
        Toolbar toolbar = getMBind().f7363I.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f7360F.setText(C18444a.m89472b(HttpClient.ENDFLAG, "%", C20803r.m97728o(new ColorSpan("#999999"), new AbsoluteSizeSpan(16, true)), 0, 4, null));
        getMBind().f7362H.m69630h(80, 80);
        getMBind().f7362H.m69629g(100, 80);
        getMBind().f7362H.setTextInterval(5);
        getMBind().f7357C.setOnClickListener(new View.OnClickListener() { // from class: ym.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BODetailsActivity.m68616K(view);
            }
        });
        getMBind().f7361G.setOnClickListener(new View.OnClickListener() { // from class: ym.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BODetailsActivity.m68617M(this.f101624a, view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), C20834e1.m97804b(), null, new C12636a(null), 2, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f71602h) {
            C17762r.f90892k1.m86958a().m86821R2(false);
        }
    }
}
