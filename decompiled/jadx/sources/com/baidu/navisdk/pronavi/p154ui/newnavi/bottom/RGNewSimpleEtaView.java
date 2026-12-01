package com.baidu.navisdk.pronavi.p154ui.newnavi.bottom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNFrameLayout;
import com.baidu.navisdk.pronavi.data.C5440b;
import com.baidu.navisdk.pronavi.data.C5456l;
import com.baidu.navisdk.pronavi.style.AbstractC5950c;
import com.baidu.navisdk.pronavi.style.C5952e;
import com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewSimpleEtaView extends BNFrameLayout {

    /* JADX INFO: renamed from: a */
    private View f29099a;

    /* JADX INFO: renamed from: b */
    private View f29100b;

    /* JADX INFO: renamed from: c */
    private View f29101c;

    /* JADX INFO: renamed from: d */
    private TextView f29102d;

    /* JADX INFO: renamed from: e */
    private TextView f29103e;

    /* JADX INFO: renamed from: f */
    private View f29104f;

    /* JADX INFO: renamed from: g */
    private TextView f29105g;

    /* JADX INFO: renamed from: h */
    private TextView f29106h;

    /* JADX INFO: renamed from: i */
    private Animation f29107i;

    /* JADX INFO: renamed from: j */
    private Animation f29108j;

    /* JADX INFO: renamed from: k */
    private AnimationSet f29109k;

    /* JADX INFO: renamed from: l */
    private Handler f29110l;

    /* JADX INFO: renamed from: m */
    private InterfaceC5953a f29111m;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.bottom.RGNewSimpleEtaView$b */
    @SuppressLint({"HandlerLeak"})
    public static final class HandlerC6258b extends HandlerC7426a {
        public HandlerC6258b() {
            super("RGNewSimpleEtaView");
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            message.getClass();
            if (message.what == 1) {
                RGNewSimpleEtaView.this.m30599k();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.bottom.RGNewSimpleEtaView$c */
    public static final class C6259c extends AbstractC5950c {
        public C6259c(Integer[] numArr) {
            super(numArr);
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: a */
        public String mo24560a() {
            return "RGSimpleEtaView";
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: b */
        public void mo24561b(String str) {
            RGNewSimpleEtaView.this.m30598j();
        }

        @Override // com.baidu.navisdk.pronavi.style.p152i.InterfaceC5953a
        /* JADX INFO: renamed from: c */
        public void mo24562c() {
            mo28983a(RGNewSimpleEtaView.this.f29102d);
            mo28983a(RGNewSimpleEtaView.this.f29103e);
            mo28981a(RGNewSimpleEtaView.this.f29099a);
            RGNewSimpleEtaView.this.m30589b(false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.bottom.RGNewSimpleEtaView$d */
    public static final class AnimationAnimationListenerC6260d implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            animation.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNewSimpleEtaView", "onAnimationEnd: ");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            animation.getClass();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            animation.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNewSimpleEtaView", "onAnimationStart: ");
            }
        }
    }

    static {
        new C6257a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGNewSimpleEtaView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        m30604b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m30589b(boolean z10) {
        InterfaceC5953a interfaceC5953a = this.f29111m;
        if (interfaceC5953a != null) {
            TextView textView = this.f29106h;
            if (textView != null) {
                interfaceC5953a.mo28983a(textView);
            }
            if (this.f29105g != null) {
                InterfaceC5953a interfaceC5953a2 = this.f29111m;
                interfaceC5953a2.getClass();
                interfaceC5953a2.mo28983a(this.f29105g);
            }
            if (z10) {
                InterfaceC5953a interfaceC5953a3 = this.f29111m;
                interfaceC5953a3.getClass();
                interfaceC5953a3.mo28984a("RGCommonWidget");
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m30592e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNewSimpleEtaView", "hideViaLayout: " + this.f29104f);
        }
        View view = this.f29104f;
        if (view != null) {
            view.clearAnimation();
            View view2 = this.f29104f;
            view2.getClass();
            view2.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m30594f() {
        this.f29099a = findViewById(C4662R.id.bn_rg_simple_bottom_ly);
        this.f29100b = findViewById(C4662R.id.bnav_rg_simple_eta_ly);
        this.f29101c = findViewById(C4662R.id.bnav_rg_main_eta_details_layout);
        this.f29102d = (TextView) findViewById(C4662R.id.bnav_rg_toolbox_remain_time_and_dist);
        this.f29103e = (TextView) findViewById(C4662R.id.bnav_rg_toolbox_arrive_time);
    }

    /* JADX INFO: renamed from: g */
    private final void m30595g() {
        if (this.f29110l == null) {
            this.f29110l = new HandlerC6258b();
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m30596h() {
        try {
            ViewStub viewStub = (ViewStub) findViewById(C4662R.id.bnav_rg_toolbox_via_time_dist_ly_stub);
            if (viewStub != null) {
                C7080b.m37784a(viewStub);
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNewSimpleEtaView", "initViaPointView ViewStub exception: " + e10);
            }
            if (enumC7268i.m38114b()) {
                enumC7268i.m38108a("load initViaPointView exception", e10);
            }
        }
        View viewFindViewById = findViewById(C4662R.id.bnav_rg_toolbox_via_time_and_dist_ly);
        this.f29104f = viewFindViewById;
        if (viewFindViewById != null) {
            this.f29105g = (TextView) viewFindViewById.findViewById(C4662R.id.bnav_rg_toolbox_via_remain_time_and_dist);
            View view = this.f29104f;
            view.getClass();
            this.f29106h = (TextView) view.findViewById(C4662R.id.bnav_rg_toolbox_via_arrive_title);
            m30592e();
            m30589b(true);
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m30597i() {
        if (this.f29111m == null) {
            C6259c c6259c = new C6259c(new Integer[0]);
            this.f29111m = c6259c;
            C5952e.f28160a.m29024a("RGCommonWidget", c6259c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m30598j() {
        View view = this.f29099a;
        if (view != null) {
            C7080b.m37787a(view, C4662R.drawable.bnav_rg_route_name_bg);
        }
        TextView textView = this.f29102d;
        if (textView != null) {
            C7080b.m37791a(textView, C4662R.color.nsdk_cl_text_b_mm_title);
        }
        TextView textView2 = this.f29103e;
        if (textView2 != null) {
            C7080b.m37791a(textView2, C4662R.color.nsdk_cl_text_c_mm);
        }
        TextView textView3 = this.f29106h;
        if (textView3 != null) {
            C7080b.m37791a(textView3, C4662R.color.nsdk_cl_text_b_mm_title);
        }
        TextView textView4 = this.f29105g;
        if (textView4 != null) {
            C7080b.m37791a(textView4, C4662R.color.nsdk_cl_text_b_mm_title);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00b8  */
    /* JADX INFO: renamed from: k */
    public final void m30599k() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGNewSimpleEtaView VIA_ETA", "startViaEtaAnim");
        }
        if (this.f29104f == null) {
            m30596h();
        }
        if (this.f29101c == null || this.f29104f == null) {
            return;
        }
        if (this.f29109k == null || this.f29107i == null || this.f29108j == null) {
            AnimationSet animationSet = new AnimationSet(true);
            this.f29109k = animationSet;
            animationSet.setFillAfter(true);
            this.f29107i = AnimationUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_toolbox_eta_switch_in);
            this.f29108j = AnimationUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_toolbox_eta_switch_out);
            AnimationSet animationSet2 = this.f29109k;
            animationSet2.getClass();
            animationSet2.addAnimation(this.f29107i);
            AnimationSet animationSet3 = this.f29109k;
            animationSet3.getClass();
            animationSet3.addAnimation(this.f29108j);
            View view = this.f29104f;
            if (view != null) {
                view.setVisibility(0);
            }
            AnimationSet animationSet4 = this.f29109k;
            animationSet4.getClass();
            animationSet4.setAnimationListener(new AnimationAnimationListenerC6260d());
        }
        View view2 = this.f29104f;
        view2.getClass();
        if (view2.getAnimation() != null) {
            View view3 = this.f29104f;
            view3.getClass();
            if (view3.getAnimation() == this.f29108j) {
                View view4 = this.f29101c;
                view4.getClass();
                view4.clearAnimation();
                View view5 = this.f29104f;
                view5.getClass();
                view5.clearAnimation();
                View view6 = this.f29101c;
                view6.getClass();
                view6.setAnimation(this.f29108j);
                View view7 = this.f29104f;
                view7.getClass();
                view7.setAnimation(this.f29107i);
            } else {
                View view8 = this.f29101c;
                view8.getClass();
                view8.clearAnimation();
                View view9 = this.f29104f;
                view9.getClass();
                view9.clearAnimation();
                View view10 = this.f29104f;
                view10.getClass();
                view10.setAnimation(this.f29108j);
                View view11 = this.f29101c;
                view11.getClass();
                view11.setAnimation(this.f29107i);
            }
        } else {
            View view12 = this.f29101c;
            view12.getClass();
            view12.clearAnimation();
            View view13 = this.f29104f;
            view13.getClass();
            view13.clearAnimation();
            View view14 = this.f29101c;
            view14.getClass();
            view14.setAnimation(this.f29108j);
            View view15 = this.f29104f;
            view15.getClass();
            view15.setAnimation(this.f29107i);
        }
        AnimationSet animationSet5 = this.f29109k;
        animationSet5.getClass();
        animationSet5.start();
        m30595g();
        Handler handler = this.f29110l;
        if (handler != null) {
            if (handler.hasMessages(1)) {
                Handler handler2 = this.f29110l;
                handler2.getClass();
                handler2.removeMessages(1);
            }
            Handler handler3 = this.f29110l;
            handler3.getClass();
            handler3.sendEmptyMessageDelayed(1, 5000L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX INFO: renamed from: a */
    public final void m30601a(C5440b c5440b) {
        if (c5440b == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGNewSimpleEtaView", "updateDestinationEtaInfo: destEtaInfo == null ");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGNewSimpleEtaView", "updateDestinationEtaInfo: " + this.f29101c);
        }
        TextView textView = this.f29102d;
        if (textView != null) {
            textView.setText(c5440b.m26241b());
            if (TextUtils.isEmpty(c5440b.m26241b())) {
                TextView textView2 = this.f29102d;
                textView2.getClass();
                textView2.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp));
            } else {
                String strM26241b = c5440b.m26241b();
                Objects.requireNonNull(strM26241b);
                if (strM26241b.length() > 6) {
                    TextView textView3 = this.f29102d;
                    textView3.getClass();
                    textView3.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp));
                } else {
                    TextView textView4 = this.f29102d;
                    textView4.getClass();
                    textView4.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp));
                }
            }
        }
        TextView textView5 = this.f29103e;
        if (textView5 != null) {
            textView5.setText(c5440b.m26238a());
            boolean zM30587a = m30587a(c5440b.m26238a());
            TextView textView6 = this.f29103e;
            if (zM30587a) {
                textView6.getClass();
                textView6.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp));
            } else {
                textView6.getClass();
                textView6.setTextSize(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_15dp));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m30605c() {
        m30603a(false);
        this.f29104f = null;
        m30604b();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m30606d() {
        View view = this.f29100b;
        if (view != null) {
            view.setVisibility(0);
        }
        C5952e.f28160a.m29024a("RGCommonWidget", this.f29111m);
        return true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.bottom.RGNewSimpleEtaView$a */
    public static final class C6257a {
        public /* synthetic */ C6257a(C15509j c15509j) {
            this();
        }

        private C6257a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGNewSimpleEtaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGNewSimpleEtaView(Context context) {
        this(context, null);
        context.getClass();
    }

    /* JADX INFO: renamed from: b */
    public final void m30604b() {
        C7080b.m37783a(getContext(), C4662R.layout.nsdk_layout_rg_simple_bottom, this, true);
        m30594f();
        m30597i();
    }

    /* JADX INFO: renamed from: a */
    private final boolean m30587a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("[0-9]*").matcher(str.charAt(0) + "").matches();
    }

    /* JADX INFO: renamed from: a */
    public final void m30602a(C5456l c5456l) {
        if (c5456l != null && c5456l.m26386e()) {
            if (this.f29104f == null) {
                m30596h();
            }
            TextView textView = this.f29106h;
            textView.getClass();
            textView.setText(c5456l.m26383c());
            TextView textView2 = this.f29105g;
            textView2.getClass();
            textView2.setText(c5456l.m26381b());
            m30595g();
            Handler handler = this.f29110l;
            handler.getClass();
            if (handler.hasMessages(1)) {
                return;
            }
            Handler handler2 = this.f29110l;
            handler2.getClass();
            handler2.sendEmptyMessageDelayed(1, 5000L);
            return;
        }
        m30603a(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m30603a(boolean z10) {
        Handler handler;
        if (z10 && (handler = this.f29110l) != null) {
            handler.removeMessages(1);
        }
        m30592e();
        View view = this.f29101c;
        if (view != null) {
            view.clearAnimation();
        }
        this.f29107i = null;
        this.f29108j = null;
        this.f29109k = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m30600a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNewSimpleEtaView", "dispose: ");
        }
        Handler handler = this.f29110l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f29110l = null;
        }
        m30592e();
        View view = this.f29101c;
        if (view != null) {
            view.clearAnimation();
            View view2 = this.f29101c;
            view2.getClass();
            view2.setVisibility(0);
        }
        View view3 = this.f29100b;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        C5952e.f28160a.m29025b("RGCommonWidget", this.f29111m);
    }
}
