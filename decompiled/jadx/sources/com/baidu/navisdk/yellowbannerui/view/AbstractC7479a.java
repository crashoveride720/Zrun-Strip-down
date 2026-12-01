package com.baidu.navisdk.yellowbannerui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.ViewGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.yellowbannerui.config.C7473f;
import com.baidu.navisdk.yellowbannerui.view.params.C7486a;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.view.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7479a extends AbstractC6648a {

    /* JADX INFO: renamed from: p */
    protected C7495d f35829p;

    /* JADX INFO: renamed from: q */
    protected C7473f.b f35830q;

    /* JADX INFO: renamed from: r */
    protected boolean f35831r;

    /* JADX INFO: renamed from: s */
    protected ValueAnimator f35832s;

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowbannerui.view.a$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams;
            Integer num = (Integer) valueAnimator.getAnimatedValue();
            ViewGroup viewGroup = ((AbstractC6648a) AbstractC7479a.this).f31411d;
            if (viewGroup == null || (layoutParams = viewGroup.getLayoutParams()) == null) {
                return;
            }
            layoutParams.height = ScreenUtil.getInstance().dip2px(num.intValue());
            LogUtil.m37974e("RouteCarYBannerBaseView", "onAnimationUpdate-> " + num + ", " + layoutParams.height);
            viewGroup.requestLayout();
        }
    }

    public AbstractC7479a(Context context, C7486a c7486a) {
        super(context, c7486a);
        this.f35832s = null;
        this.f35829p = c7486a.m39497j();
        if (c7486a.m39498k() == null) {
            this.f35830q = new C7473f.a();
        } else {
            this.f35830q = c7486a.m39498k();
        }
        this.f35831r = c7486a.m39499l();
    }

    /* JADX INFO: renamed from: q */
    private void m39460q() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.f31411d;
        if (viewGroup == null || (layoutParams = viewGroup.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = -2;
        layoutParams.width = -1;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo39461a(int i10, boolean z10);

    /* JADX INFO: renamed from: d */
    public int m39463d(int i10) {
        return i10 == 1 ? Color.parseColor("#333333") : Color.parseColor("#ffffff");
    }

    /* JADX INFO: renamed from: e */
    public int m39464e(int i10) {
        if (i10 == 0) {
            return C4662R.drawable.bnav_route_banner_yellow_tips_notice_yellow_bg;
        }
        if (i10 == 2) {
            return C4662R.drawable.bnav_route_banner_yellow_tips_notice_red_bg;
        }
        if (i10 == 4) {
            return C4662R.drawable.bnav_route_banner_yellow_tips_notice_green_bg;
        }
        return i10 == 5 ? C4662R.drawable.bnav_route_banner_yellow_tips_notice_blue_bg : C4662R.drawable.bnav_route_banner_yellow_tips_notice_yellow_bg;
    }

    /* JADX INFO: renamed from: f */
    public int m39465f(int i10) {
        if (m39469n()) {
            if (i10 == 0) {
                return C4662R.drawable.bnav_route_banner_car_yellow_yaw_overly_bg;
            }
            if (i10 == 2) {
                return C4662R.drawable.bnav_route_banner_car_yellow_red_overly_bg;
            }
            if (i10 == 4) {
                return C4662R.drawable.bnav_route_banner_car_yellow_green_overly_bg;
            }
            return i10 == 5 ? C4662R.drawable.bnav_route_banner_car_yellow_blue_overly_bg : C4662R.drawable.bnav_route_banner_car_yellow_yaw_overly_bg;
        }
        if (i10 == 0) {
            return C4662R.drawable.bnav_route_banner_yellow_yaw_overly_bg;
        }
        if (i10 == 2) {
            return C4662R.drawable.bnav_route_banner_yellow_red_overly_bg;
        }
        if (i10 == 4) {
            return C4662R.drawable.bnav_route_banner_yellow_green_overly_bg;
        }
        return i10 == 5 ? C4662R.drawable.bnav_route_banner_yellow_blue_overly_bg : C4662R.drawable.bnav_route_banner_yellow_yaw_overly_bg;
    }

    /* JADX INFO: renamed from: g */
    public void m39466g(int i10) {
        mo39461a(i10, this.f35831r);
    }

    @Override // com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: j */
    public void mo24761j() {
        this.f31411d.clearAnimation();
        ValueAnimator valueAnimator = this.f35832s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f35832s = null;
        }
        super.mo24761j();
    }

    @Override // com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: k */
    public void mo24762k() {
        super.mo24762k();
        this.f31411d.clearAnimation();
        ValueAnimator valueAnimator = this.f35832s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f35832s = null;
        }
        this.f31411d.setVisibility(0);
        int iMo39468m = mo39468m();
        if (iMo39468m > 0) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iMo39468m);
            this.f35832s = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(500L);
            this.f35832s.addUpdateListener(new a());
            this.f35832s.start();
        }
    }

    /* JADX INFO: renamed from: l */
    public C7486a m39467l() {
        return (C7486a) this.f31409b;
    }

    /* JADX INFO: renamed from: m */
    public abstract int mo39468m();

    /* JADX INFO: renamed from: n */
    public boolean m39469n() {
        return m39471p() && m39470o();
    }

    /* JADX INFO: renamed from: o */
    public boolean m39470o() {
        return ScreenUtil.isLandscape(this.f31408a.getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: p */
    public boolean m39471p() {
        return ScreenUtil.isTablet(this.f31408a.getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: a */
    public void mo39462a(C7486a c7486a) {
    }

    @Override // com.baidu.navisdk.p159ui.baseview.p161ui.AbstractC6648a
    /* JADX INFO: renamed from: d */
    public void mo33432d() {
        super.mo33432d();
        m39460q();
    }
}
