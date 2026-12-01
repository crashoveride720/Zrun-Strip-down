package com.baidu.navisdk.module.plate.view;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.module.asr.C4965a;
import com.baidu.navisdk.module.plate.InterfaceC5207a;
import com.baidu.navisdk.module.plate.InterfaceC5209b;
import com.baidu.navisdk.module.plate.InterfaceC5211c;
import com.baidu.navisdk.module.plate.adapter.C5208a;
import com.baidu.navisdk.module.plate.base.C5210a;
import com.baidu.navisdk.module.plate.view.C5222c;
import com.baidu.navisdk.module.routepreference.C5264c;
import com.baidu.navisdk.module.routeresult.logic.plate.C5276a;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5350b;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingSwitchItem;
import com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.utils.C7431a;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5221b<T extends C5222c> extends AbstractC6648a<T> implements C5208a.e {

    /* JADX INFO: renamed from: A */
    private C5208a f25469A;

    /* JADX INFO: renamed from: B */
    protected InterfaceC5207a f25470B;

    /* JADX INFO: renamed from: C */
    private boolean f25471C;

    /* JADX INFO: renamed from: D */
    private boolean f25472D;

    /* JADX INFO: renamed from: p */
    private boolean f25473p;

    /* JADX INFO: renamed from: q */
    protected final int f25474q;

    /* JADX INFO: renamed from: r */
    private int f25475r;

    /* JADX INFO: renamed from: s */
    private int f25476s;

    /* JADX INFO: renamed from: t */
    private BNSettingSwitchItem f25477t;

    /* JADX INFO: renamed from: u */
    private RelativeLayout f25478u;

    /* JADX INFO: renamed from: v */
    private BNPassportView f25479v;

    /* JADX INFO: renamed from: w */
    private RecyclerView f25480w;

    /* JADX INFO: renamed from: x */
    private List<C5210a> f25481x;

    /* JADX INFO: renamed from: y */
    private h f25482y;

    /* JADX INFO: renamed from: z */
    private InterfaceC5209b f25483z;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.b$a */
    public class a implements View.OnClickListener {
        public a(C5221b c5221b) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.b$b */
    public class b implements BNSettingSwitchItem.InterfaceC5376b {
        public b() {
        }

        @Override // com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingSwitchItem.InterfaceC5376b
        public boolean onChecked(int i10, boolean z10) {
            if (C5221b.this.f25476s == 2 && !z10) {
                TipTool.onCreateToastDialog(((AbstractC6648a) C5221b.this).f31408a, "摩托车强制开启限行!");
                return false;
            }
            if (C7259d0.m38034b(((AbstractC6648a) C5221b.this).f31408a)) {
                C5221b.this.f25477t.setChecked(z10);
                C5221b.this.m24740e(z10);
                C5221b.this.m24742f(z10);
            } else {
                LogUtil.m37974e("BasePlateLimitSettingVi", "isNetworkAvailable = false!");
                TipTool.onCreateToastDialog(((AbstractC6648a) C5221b.this).f31408a, C4662R.string.nsdk_route_result_vehicle_limit_no_net_toast);
                C5221b.this.f25477t.setChecked(true);
                C5221b.this.m24740e(true);
                C5221b.this.m24742f(true);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.b$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5221b.this.m33428b(false);
            if (C5221b.this.f25482y != null) {
                C5221b.this.f25482y.m24766b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.b$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i10 = C5221b.this.f25476s;
            if (C5221b.this.f25471C) {
                i10 = 4;
            }
            Bundle bundle = new Bundle();
            bundle.putString("openapi", "baidumap://map/navi/limitinfo?entry=8&vehicleType=" + i10 + "&mode=MAP_MODE&cityid=" + C4666b.m21085p());
            C4666b.m20999a(32, (Object) bundle);
            C7411b.m39083r().mo21702a("52.0.26.1723", C5221b.this.m24751p());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.b$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Bundle bundle = new Bundle();
            bundle.putString("source", C5221b.this.m24750o());
            bundle.putString("plate", C5221b.this.m24749n());
            bundle.putString("is_new_energy", String.valueOf(C5221b.this.f25471C ? 1 : 0));
            C4666b.m20998a(C5221b.this.f25476s, bundle);
            C5221b.this.f25472D = true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.b$f */
    public class f implements Animation.AnimationListener {
        public f() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BasePlateLimitSettingVi", "end nearby search panel view show anim!");
            }
            C5221b.this.f25473p = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BasePlateLimitSettingVi", "start nearby search panel view show anim!");
            }
            C5221b.this.f25473p = true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.b$g */
    public class g implements Animation.AnimationListener {
        public g() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BasePlateLimitSettingVi", "end nearby search panel view hide anim!");
            }
            C5221b.this.f25473p = false;
            ((AbstractC6648a) C5221b.this).f31411d.setVisibility(8);
            ((AbstractC6648a) C5221b.this).f31411d.clearAnimation();
            C5221b.this.m33428b(false);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BasePlateLimitSettingVi", "start nearby search panel view hide anim!");
            }
            C5221b.this.f25473p = true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.b$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        void m24765a();

        /* JADX INFO: renamed from: b */
        void m24766b();
    }

    public C5221b(Context context, T t10) {
        super(context, t10);
        this.f25471C = false;
        this.f25472D = false;
        this.f25474q = t10.f25490i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m24740e(boolean z10) {
        BNSettingSwitchItem bNSettingSwitchItem = this.f25477t;
        if (bNSettingSwitchItem != null) {
            bNSettingSwitchItem.setDescText(z10 ? "为您提示并规避限行，避免违章" : "建议开启限行功能，避免违章");
            boolean z11 = this.f25471C;
            BNSettingSwitchItem bNSettingSwitchItem2 = this.f25477t;
            if (z11) {
                bNSettingSwitchItem2.setDescTextColor(z10 ? Color.parseColor("#878D99") : Color.parseColor("#11A67E"));
            } else {
                bNSettingSwitchItem2.setDescTextColor(z10 ? Color.parseColor("#878D99") : Color.parseColor("#3377FF"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m24742f(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.CAR_PLATE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BasePlateLimitSettingVi", "updateCarLimitState: isOpen " + z10);
        }
        m24760d(z10);
        C7411b.m39083r().m39087a("b.1", z10 ? "1" : "0", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        if (this.f25482y != null) {
            C4965a.m22720b().m22722a(true);
            this.f25482y.m24765a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public String m24749n() {
        if (this.f25476s == 3) {
            return C5350b.m25536f().mo25529a();
        }
        return this.f25471C ? C5276a.m25105b().m25114a(1).getPlate() : C5276a.m25105b().m25113a().getPlate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public String m24750o() {
        if (this.f25476s == 3) {
            return "NavSettingPG1_Truck";
        }
        return this.f25471C ? "NavSettingPG1_NewEnergy" : "NavSettingPG1_Car";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public String m24751p() {
        int i10 = this.f25476s;
        int i11 = 3;
        if (i10 != 3) {
            i11 = 2;
            if (i10 == 2) {
                i11 = 4;
            } else if (!this.f25471C) {
                i11 = 1;
            }
        }
        return String.valueOf(i11);
    }

    /* JADX INFO: renamed from: q */
    private void m24752q() {
        BNPassportView bNPassportView = this.f25479v;
        if (bNPassportView != null) {
            bNPassportView.setVisibility(this.f25476s == 2 ? 8 : 0);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m24753r() {
        int i10 = this.f25476s;
        BNSettingSwitchItem bNSettingSwitchItem = this.f25477t;
        if (i10 == 3) {
            if (bNSettingSwitchItem != null) {
                bNSettingSwitchItem.setChecked(C5350b.m25536f().mo25534d());
            }
            m24740e(C5350b.m25536f().mo25534d());
        } else {
            if (bNSettingSwitchItem != null) {
                bNSettingSwitchItem.setChecked(C5264c.m25062h(i10));
            }
            m24740e(C5264c.m25062h(this.f25476s));
        }
    }

    @Override // com.baidu.navisdk.module.plate.adapter.C5208a.e
    /* JADX INFO: renamed from: a */
    public void mo24685a(C5210a c5210a, InterfaceC5211c interfaceC5211c) {
        Bundle bundle = new Bundle();
        bundle.putInt("vehicle", c5210a.f25422j);
        bundle.putInt("ext_tag", c5210a.f25423k);
        bundle.putString("plate", c5210a.f25413a);
        bundle.putInt("electric_plate_type", this.f25471C ? 1 : 0);
        C4666b.m21028b(bundle, interfaceC5211c);
        m24758b(c5210a.f25413a);
    }

    /* JADX INFO: renamed from: b */
    public void m24758b(String str) {
        BNPassportView bNPassportView = this.f25479v;
        if (bNPassportView == null || bNPassportView.getVisibility() != 0) {
            return;
        }
        this.f25479v.m24713a(str);
    }

    /* JADX INFO: renamed from: d */
    public void m24760d(boolean z10) {
        int i10 = this.f25476s;
        if (i10 == 3) {
            C5350b.m25536f().mo25532b(z10);
        } else {
            C5264c.m25052a(i10, z10);
        }
    }

    @Override // com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: g */
    public void mo24724g() {
        super.mo24724g();
        C4965a.m22720b().m22722a(false);
        C7411b.m39083r().m39086a("11.9.5", String.valueOf(this.f25474q), m24751p());
    }

    @Override // com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: j */
    public void mo24761j() {
        ViewGroup viewGroup = this.f31411d;
        if (viewGroup != null) {
            viewGroup.clearAnimation();
            Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_OUT, 0L, 300L);
            animationM39143a.setFillAfter(true);
            animationM39143a.setAnimationListener(new g());
            ViewGroup viewGroup2 = this.f31411d;
            if (viewGroup2 != null) {
                viewGroup2.startAnimation(animationM39143a);
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: k */
    public void mo24762k() {
        ViewGroup viewGroup = this.f31411d;
        if (viewGroup != null) {
            viewGroup.clearAnimation();
            this.f31411d.setVisibility(0);
            Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 300L);
            animationM39143a.setAnimationListener(new f());
            this.f31411d.startAnimation(animationM39143a);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m24763l() {
        View viewM33426b = m33426b(C4662R.id.plate_limit_setting_container);
        if (viewM33426b != null) {
            viewM33426b.setOnClickListener(new a(this));
        }
        BNSettingSwitchItem bNSettingSwitchItem = (BNSettingSwitchItem) m33426b(C4662R.id.limit_setting_switch);
        this.f25477t = bNSettingSwitchItem;
        if (bNSettingSwitchItem != null) {
            AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
            if (abstractC4714bM21157g != null && abstractC4714bM21157g.mo21251y0()) {
                this.f25477t.setVisibility(8);
            }
            this.f25477t.setOnCheckedListener(new b());
        }
        RelativeLayout relativeLayout = (RelativeLayout) m33426b(C4662R.id.plate_btn_close_layout);
        this.f25478u = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new c());
        }
        View viewM33426b2 = m33426b(C4662R.id.layout_limit_search);
        if (viewM33426b2 != null) {
            AbstractC4714b abstractC4714bM21157g2 = C4678c.m21147p().m21157g();
            if (abstractC4714bM21157g2 != null && abstractC4714bM21157g2.mo21251y0()) {
                viewM33426b2.setVisibility(8);
            }
            viewM33426b2.setOnClickListener(new d());
        }
        AbstractC4714b abstractC4714bM21157g3 = C4678c.m21147p().m21157g();
        if (abstractC4714bM21157g3 != null && !abstractC4714bM21157g3.mo21251y0()) {
            BNPassportView bNPassportView = (BNPassportView) m33426b(C4662R.id.layout_passport);
            this.f25479v = bNPassportView;
            if (this.f25476s != 2) {
                bNPassportView.setVisibility(0);
            }
            this.f25479v.setOnClickListener(new e());
        }
        this.f25480w = (RecyclerView) m33426b(C4662R.id.plate_limit_setting_recycle);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f31408a, 0, false);
        RecyclerView recyclerView = this.f25480w;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
            if (this.f25469A == null) {
                m24756a(new C5208a(this.f31408a, this.f25475r, this.f25474q));
            }
            this.f25480w.addItemDecoration(new C5225f(null, false));
        }
    }

    /* JADX INFO: renamed from: m */
    public void m24764m() {
        this.f25483z = null;
    }

    /* JADX INFO: renamed from: d */
    public void m24759d(int i10) {
        this.f25476s = i10;
        m24753r();
        m24752q();
    }

    @Override // com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: a */
    public void mo24721a(Bundle bundle) {
        super.mo24721a(bundle);
        m33429c(C4662R.layout.bnav_plate_limit_setting_panel_layout);
        m24763l();
    }

    /* JADX INFO: renamed from: a */
    public void m24754a(View.OnClickListener onClickListener) {
        RelativeLayout relativeLayout = this.f25478u;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24756a(C5208a c5208a) {
        if (c5208a == null) {
            return;
        }
        this.f25469A = c5208a;
        List<C5210a> list = this.f25481x;
        if (list != null) {
            c5208a.m24682a(list);
        }
        RecyclerView recyclerView = this.f25480w;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.f25469A);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24757a(InterfaceC5209b interfaceC5209b) {
        this.f25483z = interfaceC5209b;
    }

    /* JADX INFO: renamed from: a */
    public void m24755a(InterfaceC5207a interfaceC5207a) {
        this.f25470B = interfaceC5207a;
    }

    @Override // com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: e */
    public void mo24723e() {
        super.mo24723e();
        C4965a.m22720b().m22722a(true);
        this.f25471C = false;
        InterfaceC5209b interfaceC5209b = this.f25483z;
        if (interfaceC5209b != null) {
            interfaceC5209b.mo24696c();
            this.f25483z = null;
        }
        h hVar = this.f25482y;
        if (hVar != null && this.f25472D) {
            this.f25472D = false;
            hVar.m24765a();
        }
        BNPassportView bNPassportView = this.f25479v;
        if (bNPassportView != null) {
            bNPassportView.m24712a();
        }
    }
}
