package com.baidu.platform.comapi.bikenavi.widget;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.bikenavi.controllers.BNavigatorWrapper;
import com.baidu.mapapi.bikenavi.model.BikeNaviDisplayOption;
import com.baidu.mapapi.bikenavi.model.C3767c;
import com.baidu.platform.comapi.bikenavi.p172ui.BikeUiController;
import com.baidu.platform.comapi.bikenavi.p172ui.BikeUiRes;
import com.baidu.platform.comapi.bikenavi.setting.BWNaviConst;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p199k.p202f.AbstractC7766b;
import com.baidu.platform.comapi.walknavi.p199k.p203g.C7769b;
import com.baidu.platform.comapi.wnplatform.p223p.p224p.C7865a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7585b extends AbstractC7766b {

    /* JADX INFO: renamed from: b */
    private Activity f36537b;

    /* JADX INFO: renamed from: c */
    private BikeUiController f36538c;

    /* JADX INFO: renamed from: d */
    private ImageView f36539d;

    /* JADX INFO: renamed from: e */
    private TextView f36540e;

    /* JADX INFO: renamed from: f */
    private TextView f36541f;

    /* JADX INFO: renamed from: g */
    private TextView f36542g;

    /* JADX INFO: renamed from: h */
    private View f36543h;

    /* JADX INFO: renamed from: i */
    private RelativeLayout f36544i;

    /* JADX INFO: renamed from: j */
    private C3767c f36545j = null;

    /* JADX INFO: renamed from: k */
    private boolean f36546k = false;

    /* JADX INFO: renamed from: l */
    private final BikeUiRes f36547l;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.b$a */
    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C7585b.this.f36543h.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bikenavi.widget.b$b */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C7585b.this.f36543h.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public C7585b(Context context, BikeUiController bikeUiController, View view, BikeUiRes bikeUiRes) {
        this.f36537b = (Activity) context;
        this.f36538c = bikeUiController;
        this.f36547l = bikeUiRes;
        m40353b(view);
        m40354f();
    }

    /* JADX INFO: renamed from: a */
    private boolean m40352a(BikeNaviDisplayOption bikeNaviDisplayOption) {
        if (bikeNaviDisplayOption == null) {
            Log.e("CustomWNaviView", "Load BikeTopGuide layout failed,BikeNaviDisplayOption is null.");
            return false;
        }
        int topGuideLayout = bikeNaviDisplayOption.getTopGuideLayout();
        if (topGuideLayout == 0) {
            Log.e("CustomWNaviView", "BikeTopGuide layout resource is empty.");
            return false;
        }
        if (this.f36544i == null) {
            Log.e("CustomWNaviView", "BikeTopGuide layout add failed.");
            return false;
        }
        View viewInflate = LayoutInflater.from(this.f36537b).inflate(topGuideLayout, (ViewGroup) this.f36544i, false);
        if (viewInflate == null) {
            Log.e("CustomWNaviView", "Load BikeTopGuide layout failed,please checking layout.");
            return false;
        }
        if (!C7769b.m41752a().m41762a(this.f36537b, 4, topGuideLayout, this)) {
            Log.e("CustomWNaviView", "Parser BikeTopGuide layout failed,please checking layout.");
            return false;
        }
        C3767c c3767c = this.f36545j;
        if (c3767c == null) {
            Log.e("CustomWNaviView", "Parser BikeTopGuide layout failed,missing other keywords like TAG attribute or ID attribute.");
            return false;
        }
        if (TextUtils.isEmpty(c3767c.m16577c()) || TextUtils.isEmpty(this.f36545j.m16579d()) || TextUtils.isEmpty(this.f36545j.m16581e()) || TextUtils.isEmpty(this.f36545j.m16575b()) || TextUtils.isEmpty(this.f36545j.m16573a())) {
            Log.e("CustomWNaviView", "BikeTopGuide layout missing other keywords like TAG attribute or ID attribute.");
            return false;
        }
        try {
            this.f36543h = viewInflate.findViewById(Integer.parseInt(this.f36545j.m16577c().replace("@", "")));
            this.f36539d = (ImageView) viewInflate.findViewById(Integer.parseInt(this.f36545j.m16579d().replace("@", "")));
            this.f36540e = (TextView) viewInflate.findViewById(Integer.parseInt(this.f36545j.m16581e().replace("@", "")));
            this.f36541f = (TextView) viewInflate.findViewById(Integer.parseInt(this.f36545j.m16575b().replace("@", "")));
            TextView textView = (TextView) viewInflate.findViewById(Integer.parseInt(this.f36545j.m16573a().replace("@", "")));
            this.f36542g = textView;
            if (this.f36540e == null || this.f36539d == null || this.f36543h == null || this.f36541f == null || textView == null) {
                Log.e("CustomWNaviView", "BikeTopGuide layout control initialize failed,Missing other keywords like TAG attribute or ID attribute.");
                return false;
            }
            this.f36544i.removeAllViews();
            this.f36544i.addView(viewInflate);
            this.f36546k = true;
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            Log.e("CustomWNaviView", "BikeTopGuide layout control type error.");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m40353b(View view) {
        this.f36544i = (RelativeLayout) view.findViewById(C3594R.id.rl_bike_top_guide);
        BNavigatorWrapper.getWNavigator();
        BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
        if (bikeNaviDisplayOptionM41089d != null && !bikeNaviDisplayOptionM41089d.getShowTopLayout()) {
            this.f36544i.setVisibility(8);
        }
        if (bikeNaviDisplayOptionM41089d == null || !bikeNaviDisplayOptionM41089d.isUseCustomTopGuideLayout()) {
            m40351a(view);
            this.f36541f.setText(C7865a.m42379b(this.f36537b, this.f36547l.m42305z()));
            this.f36542g.setText(C7865a.m42379b(this.f36537b, this.f36547l.m40290c0()));
        } else {
            if (!m40352a(bikeNaviDisplayOptionM41089d)) {
                m40351a(view);
            }
            this.f36541f.setText(C7865a.m42379b(this.f36537b, this.f36547l.m42305z()));
            this.f36542g.setText(C7865a.m42379b(this.f36537b, this.f36547l.m40290c0()));
            this.f36543h.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m40354f() {
        BNavigatorWrapper.getWNavigator();
        BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
        if (bikeNaviDisplayOptionM41089d == null || bikeNaviDisplayOptionM41089d.getBikeNaviTypeface() == null) {
            return;
        }
        TextView textView = this.f36540e;
        if (textView != null) {
            textView.setTypeface(bikeNaviDisplayOptionM41089d.getBikeNaviTypeface());
        }
        TextView textView2 = this.f36541f;
        if (textView2 != null) {
            textView2.setTypeface(bikeNaviDisplayOptionM41089d.getBikeNaviTypeface());
        }
        TextView textView3 = this.f36542g;
        if (textView3 != null) {
            textView3.setTypeface(bikeNaviDisplayOptionM41089d.getBikeNaviTypeface());
        }
    }

    /* JADX INFO: renamed from: e */
    public void m40357e() {
        if (this.f36543h.getVisibility() == 0) {
            Animation animationM42383c = C7865a.m42383c(this.f36537b, C3594R.anim.wsdk_anim_fadeaway);
            animationM42383c.setAnimationListener(new b());
            this.f36543h.startAnimation(animationM42383c);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m40358g() {
        BNavigatorWrapper.getWNavigator();
        BikeNaviDisplayOption bikeNaviDisplayOptionM41089d = C7699b.m41013m().m41089d();
        if ((bikeNaviDisplayOptionM41089d == null || bikeNaviDisplayOptionM41089d.getShowTopLayout()) && this.f36543h.getVisibility() == 8) {
            this.f36543h.setVisibility(0);
            Animation animationM42383c = C7865a.m42383c(this.f36537b, C3594R.anim.wsdk_anim_comeout);
            this.f36543h.setAnimation(animationM42383c);
            animationM42383c.setAnimationListener(new a());
            animationM42383c.start();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40351a(View view) {
        if (view != null) {
            this.f36543h = view.findViewById(C3594R.id.gps_weak_layout);
            this.f36539d = (ImageView) view.findViewById(C3594R.id.guidance_icon);
            this.f36540e = (TextView) view.findViewById(C3594R.id.guidance_tv);
            this.f36541f = (TextView) view.findViewById(C3594R.id.tv_gps_weak);
            this.f36542g = (TextView) view.findViewById(C3594R.id.tv_gps_hint);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40355a(int i10, String str) {
        if (i10 != C3594R.drawable.bn_start_blue && i10 != C3594R.drawable.bn_gps_blue) {
            this.f36540e.setVisibility(0);
        } else {
            this.f36540e.setVisibility(8);
        }
        boolean z10 = BWNaviConst.f36419a;
        ImageView imageView = this.f36539d;
        if (z10) {
            imageView.setImageDrawable(C7865a.m42388e().getDrawable(i10));
        } else {
            imageView.setImageResource(i10);
        }
        this.f36540e.setText(str);
    }

    /* JADX INFO: renamed from: a */
    public void m40356a(C3767c c3767c) {
        this.f36545j = c3767c;
    }
}
