package com.baidu.navisdk.pronavi.p154ui.newnavi.bottom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import com.baidu.navisdk.pronavi.data.C5440b;
import com.baidu.navisdk.pronavi.data.C5456l;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.p057b.C3582i;
import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewNaviEtaView extends BNRelativeLayout {

    /* JADX INFO: renamed from: a */
    private View f29052a;

    /* JADX INFO: renamed from: b */
    private TextView f29053b;

    /* JADX INFO: renamed from: c */
    private TextView f29054c;

    /* JADX INFO: renamed from: d */
    private TextView f29055d;

    /* JADX INFO: renamed from: e */
    private View f29056e;

    /* JADX INFO: renamed from: f */
    private ImageView f29057f;

    /* JADX INFO: renamed from: g */
    private TextView f29058g;

    /* JADX INFO: renamed from: h */
    private TextView f29059h;

    /* JADX INFO: renamed from: i */
    private TextView f29060i;

    /* JADX INFO: renamed from: j */
    private Animation f29061j;

    /* JADX INFO: renamed from: k */
    private Animation f29062k;

    /* JADX INFO: renamed from: l */
    private AnimationSet f29063l;

    /* JADX INFO: renamed from: m */
    private Handler f29064m;

    /* JADX INFO: renamed from: n */
    private C6253b f29065n;

    /* JADX INFO: renamed from: o */
    private C6253b f29066o;

    /* JADX INFO: renamed from: p */
    private ImageView f29067p;

    /* JADX INFO: renamed from: q */
    private boolean f29068q;

    /* JADX INFO: renamed from: r */
    private int f29069r;

    /* JADX INFO: renamed from: s */
    private int f29070s;

    /* JADX INFO: renamed from: t */
    private int f29071t;

    /* JADX INFO: renamed from: u */
    private boolean f29072u;

    /* JADX INFO: renamed from: v */
    private boolean f29073v;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.bottom.RGNewNaviEtaView$c */
    @SuppressLint({"HandlerLeak"})
    public static final class HandlerC6254c extends HandlerC7426a {
        public HandlerC6254c() {
            super("RGNewNaviEtaView");
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            message.getClass();
            if (message.what == 1) {
                RGNewNaviEtaView.this.m30550j();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.bottom.RGNewNaviEtaView$d */
    public static final class C6255d extends AbstractRunnableC7425b {
        public C6255d(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            RGNewNaviEtaView rGNewNaviEtaView = RGNewNaviEtaView.this;
            rGNewNaviEtaView.m30539b(rGNewNaviEtaView.f29069r);
            RGNewNaviEtaView rGNewNaviEtaView2 = RGNewNaviEtaView.this;
            rGNewNaviEtaView2.m30542c(rGNewNaviEtaView2.f29070s);
        }
    }

    static {
        new C6252a(null);
    }

    public RGNewNaviEtaView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m30537a(String str) {
        View view = this.f29052a;
        if (view != null && this.f29054c != null) {
            int measuredWidth = view.getMeasuredWidth() - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_4dp);
            TextView textView = this.f29054c;
            textView.getClass();
            int iM30533a = m30533a(textView, str);
            TextView textView2 = this.f29053b;
            int iM37843a = textView2 != null ? C7089k.m37843a(textView2, textView2.getText().toString()) + iM30533a : iM30533a;
            if (m30548h()) {
                ImageView imageView = this.f29067p;
                imageView.getClass();
                iM37843a += imageView.getMeasuredWidth() + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_5dp);
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNewNaviEtaView", "isTrafficLightWidthEnough-> trafficLightCount= " + str + ", maxWidth= " + measuredWidth + ", needWidth" + iM37843a + ", trafficLightViewWidth= " + iM30533a);
            }
            if (measuredWidth > iM37843a) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: b */
    public final void m30539b(int i10) {
        C6253b c6253b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNewNaviEtaView", "updateDestinationTrafficLight: " + i10);
        }
        if (!C15526s.m79938b(Looper.myLooper(), Looper.getMainLooper())) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGNewNaviEtaView", "updateTrafficCount not main thread, return!");
                return;
            }
            return;
        }
        TextView textView = this.f29054c;
        if (textView == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNewNaviEtaView", "updateDestinationTrafficLight: mTrafficLightCount == null ");
                return;
            }
            return;
        }
        boolean z10 = false;
        if (i10 > 0) {
            textView.setText(i10 + "");
            if (this.f29065n == null) {
                this.f29065n = new C6253b();
            }
            if (m30536a(this.f29054c, this.f29053b, i10, this.f29065n)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNewNaviEtaView", "updateDestinationTrafficLight: isNeedCalcTrafficLightWidthEnough");
                }
                C6253b c6253b2 = this.f29065n;
                if (c6253b2 != null) {
                    c6253b2.m30565a(i10);
                }
                TextView textView2 = this.f29053b;
                if (textView2 != null && (c6253b = this.f29065n) != null) {
                    c6253b.m30566a(String.valueOf(textView2.getText()));
                }
                if (m30537a(i10 + "")) {
                    setTrafficLightVisibility(0);
                } else {
                    setTrafficLightVisibility(8);
                }
            }
        } else {
            setTrafficLightVisibility(8);
        }
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("updateDestinationTrafficLight: ");
            TextView textView3 = this.f29054c;
            if (textView3 != null && textView3.getVisibility() == 0) {
                z10 = true;
            }
            sb2.append(z10);
            enumC7268i.m38122e("RGNewNaviEtaView", sb2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: c */
    public final void m30542c(int i10) {
        C6253b c6253b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNewNaviEtaView", "updateViaPointTrafficLight: " + i10);
        }
        TextView textView = this.f29058g;
        if (textView != null) {
            if (i10 <= 0) {
                setViaTrafficLightVisibility(8);
                return;
            }
            textView.setText(i10 + "");
            if (this.f29066o == null) {
                this.f29066o = new C6253b();
            }
            if (m30536a(this.f29058g, this.f29059h, i10, this.f29066o)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGNewNaviEtaView", "updateViaPointTrafficLight:isNeedCalcTrafficLightWidthEnough ");
                }
                C6253b c6253b2 = this.f29066o;
                if (c6253b2 != null) {
                    c6253b2.m30565a(i10);
                }
                TextView textView2 = this.f29059h;
                if (textView2 != null && (c6253b = this.f29066o) != null) {
                    c6253b.m30566a(String.valueOf(textView2.getText()));
                }
                if (m30541b(i10 + "")) {
                    setViaTrafficLightVisibility(0);
                } else {
                    setViaTrafficLightVisibility(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m30544d() {
        if (!this.f29068q || this.f29072u) {
            m30556p();
            m30557q();
            m30554n();
            m30551k();
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m30545e() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGNewNaviEtaView", "initEtaView> isOrientationPortrait = " + this.f29072u);
        }
        this.f29052a = findViewById(C4662R.id.bnav_rg_toolbox_time_and_dist_ly);
        this.f29053b = (TextView) findViewById(C4662R.id.bnav_rg_toolbox_remain_time_and_dist);
        this.f29055d = (TextView) findViewById(C4662R.id.bnav_rg_toolbox_arrive_time);
        this.f29054c = (TextView) findViewById(C4662R.id.bnav_rg_toolbox_traffic_light_count);
        this.f29067p = (ImageView) findViewById(C4662R.id.bnav_rg_toolbox_rookie_mode_tag);
    }

    /* JADX INFO: renamed from: f */
    private final void m30546f() {
        if (this.f29064m == null) {
            this.f29064m = new HandlerC6254c();
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m30547g() {
        try {
            ViewStub viewStub = (ViewStub) findViewById(C4662R.id.bnav_rg_toolbox_via_time_dist_ly_stub);
            if (viewStub != null) {
                C7080b.m37784a(viewStub);
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNewNaviEtaView", "initViaPointView ViewStub exception: " + e10);
            }
            if (enumC7268i.m38114b()) {
                enumC7268i.m38108a("load initViaPointView exception", e10);
            }
        }
        View viewFindViewById = findViewById(C4662R.id.bnav_rg_toolbox_via_time_and_dist_ly);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGNewNaviEtaView VIA_ETA", "initViaEtaView->parent=" + getParent());
        }
        if (viewFindViewById != null) {
            this.f29056e = viewFindViewById;
            this.f29059h = (TextView) findViewById(C4662R.id.bnav_rg_toolbox_via_remain_time_and_dist);
            this.f29060i = (TextView) findViewById(C4662R.id.bnav_rg_toolbox_via_arrive_title);
            this.f29057f = (ImageView) findViewById(C4662R.id.bnav_rg_toolbox_via_rookie_mode_tag);
            this.f29058g = (TextView) findViewById(C4662R.id.bnav_rg_toolbox_via_traffic_light_count);
            View view = this.f29056e;
            view.getClass();
            view.setVisibility(8);
        }
        m30556p();
        m30557q();
        m30555o();
        m30551k();
    }

    /* JADX INFO: renamed from: h */
    private final boolean m30548h() {
        ImageView imageView = this.f29067p;
        return imageView != null && imageView.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: i */
    private final void m30549i() {
        C6253b c6253b = this.f29065n;
        if (c6253b != null) {
            c6253b.m30564a();
        }
        C6253b c6253b2 = this.f29066o;
        if (c6253b2 != null) {
            c6253b2.m30564a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
    /* JADX INFO: renamed from: j */
    public final void m30550j() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGNewNaviEtaView VIA_ETA", "startViaEtaAnim");
        }
        if (this.f29056e == null) {
            m30547g();
        }
        if (this.f29052a == null || this.f29056e == null) {
            return;
        }
        if (this.f29063l == null || this.f29061j == null || this.f29062k == null) {
            AnimationSet animationSet = new AnimationSet(true);
            this.f29063l = animationSet;
            animationSet.setFillAfter(true);
            this.f29061j = AnimationUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_toolbox_eta_switch_in);
            this.f29062k = AnimationUtils.loadAnimation(C4665a.m20958c().m20959a(), C4662R.anim.nsdk_anim_toolbox_eta_switch_out);
            AnimationSet animationSet2 = this.f29063l;
            animationSet2.getClass();
            animationSet2.addAnimation(this.f29061j);
            AnimationSet animationSet3 = this.f29063l;
            animationSet3.getClass();
            animationSet3.addAnimation(this.f29062k);
        }
        View view = this.f29056e;
        view.getClass();
        if (view.getAnimation() != null) {
            View view2 = this.f29056e;
            view2.getClass();
            if (view2.getAnimation() == this.f29062k) {
                View view3 = this.f29052a;
                view3.getClass();
                view3.clearAnimation();
                View view4 = this.f29056e;
                view4.getClass();
                view4.clearAnimation();
                View view5 = this.f29052a;
                view5.getClass();
                view5.setAnimation(this.f29062k);
                View view6 = this.f29056e;
                view6.getClass();
                view6.setAnimation(this.f29061j);
                View view7 = this.f29056e;
                view7.getClass();
                view7.setVisibility(0);
            } else {
                View view8 = this.f29052a;
                view8.getClass();
                view8.clearAnimation();
                View view9 = this.f29056e;
                view9.getClass();
                view9.clearAnimation();
                View view10 = this.f29056e;
                view10.getClass();
                view10.setAnimation(this.f29062k);
                View view11 = this.f29052a;
                view11.getClass();
                view11.setAnimation(this.f29061j);
                View view12 = this.f29056e;
                view12.getClass();
                view12.setVisibility(8);
            }
        } else {
            View view13 = this.f29052a;
            view13.getClass();
            view13.clearAnimation();
            View view14 = this.f29056e;
            view14.getClass();
            view14.clearAnimation();
            View view15 = this.f29052a;
            view15.getClass();
            view15.setAnimation(this.f29062k);
            View view16 = this.f29056e;
            view16.getClass();
            view16.setAnimation(this.f29061j);
            View view17 = this.f29056e;
            view17.getClass();
            view17.setVisibility(0);
        }
        m30555o();
        m30542c(this.f29070s);
        AnimationSet animationSet4 = this.f29063l;
        animationSet4.getClass();
        animationSet4.start();
        m30546f();
        Handler handler = this.f29064m;
        if (handler != null) {
            if (handler.hasMessages(1)) {
                Handler handler2 = this.f29064m;
                handler2.getClass();
                handler2.removeMessages(1);
            }
            Handler handler3 = this.f29064m;
            handler3.getClass();
            handler3.sendEmptyMessageDelayed(1, 5000L);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m30551k() {
        TextView textView = this.f29055d;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams == null) {
                C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (!this.f29073v || this.f29072u) ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_1dp) : JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_icar_eta_arrive_time_margin_top);
            textView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m30552l() {
        ImageView imageView = this.f29067p;
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        ImageView imageView2 = this.f29057f;
        ViewGroup.LayoutParams layoutParams2 = imageView2 != null ? imageView2.getLayoutParams() : null;
        if (this.f29072u) {
            if (layoutParams != null) {
                layoutParams.height = C7080b.m37805e(C4662R.dimen.navi_dimens_19dp);
            }
            if (layoutParams2 != null) {
                layoutParams2.height = C7080b.m37805e(C4662R.dimen.navi_dimens_19dp);
            }
        } else if (this.f29073v) {
            if (layoutParams != null) {
                layoutParams.height = C7080b.m37805e(C4662R.dimen.nsdk_rg_icar_eta_rookie_height);
            }
            if (layoutParams2 != null) {
                layoutParams2.height = C7080b.m37805e(C4662R.dimen.nsdk_rg_icar_eta_rookie_height);
            }
        } else {
            if (layoutParams != null) {
                layoutParams.height = C7080b.m37805e(C4662R.dimen.navi_dimens_16dp);
            }
            if (layoutParams2 != null) {
                layoutParams2.height = C7080b.m37805e(C4662R.dimen.navi_dimens_16dp);
            }
        }
        ImageView imageView3 = this.f29067p;
        if (imageView3 != null) {
            imageView3.setLayoutParams(layoutParams);
        }
        ImageView imageView4 = this.f29057f;
        if (imageView4 == null) {
            return;
        }
        imageView4.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: renamed from: m */
    private final void m30553m() {
        int i10 = this.f29071t;
        if (i10 == 0) {
            ImageView imageView = this.f29067p;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            return;
        }
        if (i10 == 1) {
            ImageView imageView2 = this.f29067p;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = this.f29067p;
            if (imageView3 != null) {
                imageView3.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_rg_bottombar_convoy_bg));
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        ImageView imageView4 = this.f29067p;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        ImageView imageView5 = this.f29067p;
        if (imageView5 != null) {
            imageView5.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_rg_bottombar_rookie_mode_bg));
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m30554n() {
        C7424a.m39134a((AbstractRunnableC7425b) new C6255d("BNWorkerCenter:updateDestinationTrafficLight"), 500L);
    }

    /* JADX INFO: renamed from: o */
    private final void m30555o() {
        int i10 = this.f29071t;
        if (i10 == 0) {
            ImageView imageView = this.f29057f;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
            return;
        }
        if (i10 == 1) {
            ImageView imageView2 = this.f29057f;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = this.f29057f;
            if (imageView3 != null) {
                imageView3.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_rg_bottombar_convoy_bg));
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        ImageView imageView4 = this.f29057f;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        ImageView imageView5 = this.f29057f;
        if (imageView5 != null) {
            imageView5.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_rg_bottombar_rookie_mode_bg));
        }
    }

    /* JADX INFO: renamed from: p */
    private final void m30556p() {
        if (this.f29072u) {
            TextView textView = this.f29053b;
            if (textView != null) {
                textView.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_20dp));
            }
            TextView textView2 = this.f29054c;
            if (textView2 != null) {
                textView2.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_20dp));
            }
            TextView textView3 = this.f29055d;
            if (textView3 != null) {
                textView3.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_16dp));
            }
            TextView textView4 = this.f29058g;
            if (textView4 != null) {
                textView4.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_18dp));
            }
            TextView textView5 = this.f29059h;
            if (textView5 != null) {
                textView5.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_18dp));
            }
            TextView textView6 = this.f29060i;
            if (textView6 != null) {
                textView6.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_20dp));
            }
        } else {
            boolean z10 = this.f29073v;
            TextView textView7 = this.f29053b;
            if (z10) {
                if (textView7 != null) {
                    textView7.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_eta_remain_time_txt_size));
                }
                TextView textView8 = this.f29054c;
                if (textView8 != null) {
                    textView8.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_eta_traffic_light_txt_size));
                }
                TextView textView9 = this.f29055d;
                if (textView9 != null) {
                    textView9.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_eta__arrive_time_txt_size));
                }
                TextView textView10 = this.f29058g;
                if (textView10 != null) {
                    textView10.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_eta_via_txt_size));
                }
                TextView textView11 = this.f29059h;
                if (textView11 != null) {
                    textView11.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_eta_via_txt_size));
                }
                TextView textView12 = this.f29060i;
                if (textView12 != null) {
                    textView12.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_eta_via_title_txt_size));
                }
            } else {
                if (textView7 != null) {
                    textView7.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_17dp));
                }
                TextView textView13 = this.f29054c;
                if (textView13 != null) {
                    textView13.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_17dp));
                }
                TextView textView14 = this.f29055d;
                if (textView14 != null) {
                    textView14.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_15dp));
                }
                TextView textView15 = this.f29058g;
                if (textView15 != null) {
                    textView15.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_15dp));
                }
                TextView textView16 = this.f29059h;
                if (textView16 != null) {
                    textView16.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_15dp));
                }
                TextView textView17 = this.f29060i;
                if (textView17 != null) {
                    textView17.setTextSize(0, C7054f.f34366a.m37677a(C4662R.dimen.navi_dimens_17dp));
                }
            }
        }
        m30552l();
    }

    /* JADX INFO: renamed from: q */
    private final void m30557q() {
        if (!this.f29073v || this.f29072u) {
            TextView textView = this.f29055d;
            if (textView != null) {
                textView.setTypeface(Typeface.defaultFromStyle(0));
            }
            TextView textView2 = this.f29058g;
            if (textView2 != null) {
                textView2.setTypeface(Typeface.defaultFromStyle(0));
            }
            TextView textView3 = this.f29059h;
            if (textView3 == null) {
                return;
            }
            textView3.setTypeface(Typeface.defaultFromStyle(0));
            return;
        }
        TextView textView4 = this.f29055d;
        if (textView4 != null) {
            textView4.setTypeface(Typeface.defaultFromStyle(1));
        }
        TextView textView5 = this.f29058g;
        if (textView5 != null) {
            textView5.setTypeface(Typeface.defaultFromStyle(1));
        }
        TextView textView6 = this.f29059h;
        if (textView6 == null) {
            return;
        }
        textView6.setTypeface(Typeface.defaultFromStyle(1));
    }

    private final void setTrafficLightVisibility(int i10) {
        TextView textView = this.f29054c;
        if (textView == null) {
            return;
        }
        textView.setVisibility(i10);
    }

    private final void setViaTrafficLightVisibility(int i10) {
        TextView textView = this.f29058g;
        if (textView == null) {
            return;
        }
        textView.setVisibility(i10);
    }

    public final boolean getMIsICar() {
        return this.f29073v;
    }

    public final boolean getMIsPort() {
        return this.f29072u;
    }

    public final void initView() {
        C7080b.m37783a(getContext(), C4662R.layout.nsdk_layout_rg_bottombar_new_eta_view, this, true);
        m30545e();
        m30544d();
    }

    public final void setMIsICar(boolean z10) {
        this.f29073v = z10;
    }

    public final void setMIsPort(boolean z10) {
        this.f29072u = z10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.bottom.RGNewNaviEtaView$a */
    public static final class C6252a {
        public /* synthetic */ C6252a(C15509j c15509j) {
            this();
        }

        private C6252a() {
        }
    }

    public RGNewNaviEtaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RGNewNaviEtaView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.bottom.RGNewNaviEtaView$b */
    public static final class C6253b {

        /* JADX INFO: renamed from: a */
        private int f29074a;

        /* JADX INFO: renamed from: b */
        private String f29075b;

        /* JADX INFO: renamed from: a */
        public final boolean m30567a(String str, int i10) {
            if (TextUtils.isEmpty(this.f29075b) || i10 >= this.f29074a) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str.getClass();
            int length = str.length();
            String str2 = this.f29075b;
            str2.getClass();
            return length > str2.length();
        }

        /* JADX INFO: renamed from: a */
        public final void m30566a(String str) {
            this.f29075b = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m30565a(int i10) {
            this.f29074a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m30564a() {
            this.f29074a = 0;
            this.f29075b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30560a(C5440b c5440b) {
        if (c5440b == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGNewNaviEtaView", "updateDestinationEtaInfo: destEtaInfo == null ");
                return;
            }
            return;
        }
        TextView textView = this.f29053b;
        if (textView != null) {
            C15518n0 c15518n0 = C15518n0.f83341a;
            textView.setText(String.format("%s %s", Arrays.copyOf(new Object[]{c5440b.m26241b(), c5440b.m26243c()}, 2)));
        }
        TextView textView2 = this.f29055d;
        if (textView2 != null) {
            textView2.setText(c5440b.m26238a());
        }
        int iM26245d = c5440b.m26245d();
        this.f29069r = iM26245d;
        m30539b(iM26245d);
    }

    /* JADX INFO: renamed from: a */
    public final void m30561a(C5456l c5456l) {
        if (c5456l != null && c5456l.m26386e()) {
            if (this.f29056e == null) {
                m30547g();
            }
            TextView textView = this.f29060i;
            if (textView != null) {
                textView.setText(c5456l.m26383c());
            }
            TextView textView2 = this.f29059h;
            if (textView2 != null) {
                C15518n0 c15518n0 = C15518n0.f83341a;
                textView2.setText(String.format("%s %s", Arrays.copyOf(new Object[]{c5456l.m26378a(), c5456l.m26381b()}, 2)));
            }
            m30546f();
            Handler handler = this.f29064m;
            handler.getClass();
            if (!handler.hasMessages(1)) {
                Handler handler2 = this.f29064m;
                handler2.getClass();
                handler2.sendEmptyMessageDelayed(1, 5000L);
            }
            int iM26385d = c5456l.m26385d();
            this.f29070s = iM26385d;
            m30542c(iM26385d);
            return;
        }
        m30562b(true);
    }

    /* JADX INFO: renamed from: c */
    public final void m30563c() {
        Handler handler = this.f29064m;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f29064m = null;
        m30549i();
    }

    /* JADX INFO: renamed from: a */
    public final void m30558a(int i10) {
        this.f29071t = i10;
        m30553m();
        m30555o();
        m30554n();
    }

    /* JADX INFO: renamed from: a */
    public final void m30559a(ViewGroup viewGroup, int i10) {
        this.f29072u = i10 == 1;
        m30549i();
        m30562b(false);
        m30544d();
        this.f29056e = null;
        m30556p();
        m30557q();
        m30551k();
    }

    /* JADX INFO: renamed from: a */
    private final boolean m30536a(View view, TextView textView, int i10, C6253b c6253b) {
        if ((view == null || view.getVisibility() == 0) && c6253b != null) {
            return c6253b.m30567a(textView != null ? textView.getText().toString() : null, i10);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private final int m30533a(TextView textView, String str) {
        return C7089k.m37843a(textView, str) + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_toolbox_traffic_light_margin_left) + textView.getCompoundPaddingLeft();
    }

    /* JADX INFO: renamed from: b */
    public final void m30562b(boolean z10) {
        Handler handler;
        View view = this.f29056e;
        if (view != null) {
            view.clearAnimation();
        }
        View view2 = this.f29056e;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.f29052a;
        if (view3 != null) {
            view3.clearAnimation();
        }
        this.f29061j = null;
        this.f29062k = null;
        this.f29063l = null;
        if (!z10 || (handler = this.f29064m) == null) {
            return;
        }
        handler.removeMessages(1);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m30541b(String str) {
        View view = this.f29052a;
        if (view != null && this.f29058g != null) {
            int measuredWidth = view.getMeasuredWidth() - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_4dp);
            TextView textView = this.f29058g;
            textView.getClass();
            int iM30533a = m30533a(textView, str);
            TextView textView2 = this.f29059h;
            int iM37843a = textView2 != null ? C7089k.m37843a(textView2, textView2.getText().toString()) + iM30533a : iM30533a;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGNewNaviEtaView:", "isViaTrafficLightWidthEnough-> trafficLightCount= " + str + ", maxWidth= " + measuredWidth + ", needWidth" + iM37843a + ", trafficLightViewWidth= " + iM30533a);
            }
            if (measuredWidth > iM37843a) {
                return true;
            }
        }
        return false;
    }
}
