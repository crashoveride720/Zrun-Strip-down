package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6807h;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.g0 */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC6873g0 extends AbstractC6870f implements View.OnClickListener {

    /* JADX INFO: renamed from: e */
    private View f32816e;

    /* JADX INFO: renamed from: f */
    private Button f32817f;

    /* JADX INFO: renamed from: g */
    private Context f32818g;

    /* JADX INFO: renamed from: h */
    private int f32819h;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.g0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnClickListenerC6873g0.m35650b(ViewOnClickListenerC6873g0.this);
            ViewOnClickListenerC6873g0 viewOnClickListenerC6873g0 = ViewOnClickListenerC6873g0.this;
            viewOnClickListenerC6873g0.m35648a(viewOnClickListenerC6873g0.f32819h);
        }
    }

    public ViewOnClickListenerC6873g0() {
        this.f32821a = 1002;
        this.f32818g = C6784b.m34169g0().m34226e();
        m35651r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35648a(int i10) {
        Context context;
        if (i10 <= 0) {
            mo35630p();
            mo35628n();
            return;
        }
        Button button = this.f32817f;
        if (button == null || (context = this.f32818g) == null) {
            return;
        }
        button.setText(context.getString(C4662R.string.motor_dest_arrive_btn, Integer.valueOf(i10)));
        HandlerC7426a handlerC7426a = this.f32806c;
        if (handlerC7426a != null) {
            handlerC7426a.postDelayed(new a(), 1000L);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m35650b(ViewOnClickListenerC6873g0 viewOnClickListenerC6873g0) {
        int i10 = viewOnClickListenerC6873g0.f32819h - 1;
        viewOnClickListenerC6873g0.f32819h = i10;
        return i10;
    }

    /* JADX INFO: renamed from: r */
    private void m35651r() {
        View viewM37781a = C7080b.m37781a(C6784b.m34169g0().m34220c(), C4662R.layout.motor_layout_dest_reminder_dest_arrive_card);
        this.f32816e = viewM37781a;
        if (viewM37781a != null) {
            Button button = (Button) viewM37781a.findViewById(C4662R.id.motor_dest_arrive_finish_navi_btn);
            this.f32817f = button;
            button.setOnClickListener(this);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: d */
    public RelativeLayout.LayoutParams mo35432d() {
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_toolbox_margin_left);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (!C6828x.m34987a().m35163G0()) {
            layoutParams.width = C6807h.m34492i().m34498b();
        }
        layoutParams.setMargins(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        return layoutParams;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: e */
    public View mo35433e() {
        return this.f32816e;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: h */
    public void mo35434h() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
        super.mo35435j();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMotorArriveDestRemindCard - DestRemind", "onHide!");
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMotorArriveDestRemindCard - DestRemind", "onShow! isBackgroundNavi = " + C6784b.m34169g0().m34174D() + ", mRootView = " + this.f32816e);
        }
        if (this.f32816e == null) {
            C6784b.m34169g0().m34219b0();
            return;
        }
        this.f32819h = 10;
        super.mo35436k();
        m35648a(this.f32819h);
        C6807h.m34492i().m34497a(true);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f
    /* JADX INFO: renamed from: l */
    public int mo35626l() {
        return 10000;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f
    /* JADX INFO: renamed from: n */
    public void mo35628n() {
        super.mo35628n();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMotorArriveDestRemindCard - DestRemind", "onAutoHideCard!");
        }
        C6784b.m34169g0().m34219b0();
        C7411b.m39083r().m39087a("3.p.2", null, null, "");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        mo35630p();
        if (view.getId() == C4662R.id.motor_dest_arrive_finish_navi_btn) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMotorArriveDestRemindCard - DestRemind", "DestRemind clickFinishNaviBtn ->");
            }
            C7411b.m39083r().m39087a("3.p.2", null, "1", null);
            C6784b.m34169g0().m34219b0();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f
    /* JADX INFO: renamed from: p */
    public void mo35630p() {
        super.mo35630p();
        HandlerC7426a handlerC7426a = this.f32806c;
        if (handlerC7426a != null) {
            handlerC7426a.removeCallbacksAndMessages(null);
            this.f32806c = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6870f
    /* JADX INFO: renamed from: q */
    public boolean mo35631q() {
        return true;
    }
}
