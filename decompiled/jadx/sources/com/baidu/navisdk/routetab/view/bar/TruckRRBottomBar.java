package com.baidu.navisdk.routetab.view.bar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.account.InterfaceC4674a;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.navtag.BNAutoScrollViewPager;
import com.baidu.navisdk.p159ui.navtag.C6712a;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p426k1.C15182h;

/* JADX INFO: loaded from: classes2.dex */
public class TruckRRBottomBar extends AbsRRBottomBar {

    /* JADX INFO: renamed from: b */
    private TextView f29592b;

    /* JADX INFO: renamed from: c */
    private BNAutoScrollViewPager f29593c;

    /* JADX INFO: renamed from: d */
    private C6712a f29594d;

    /* JADX INFO: renamed from: e */
    private TextView f29595e;

    /* JADX INFO: renamed from: f */
    private TextView f29596f;

    /* JADX INFO: renamed from: g */
    private View f29597g;

    /* JADX INFO: renamed from: h */
    private View f29598h;

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.bar.TruckRRBottomBar$a */
    public class ViewOnClickListenerC6419a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.bar.TruckRRBottomBar$a$a */
        public class a implements InterfaceC4674a {
            public a(ViewOnClickListenerC6419a viewOnClickListenerC6419a) {
            }
        }

        public ViewOnClickListenerC6419a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C4666b.m21082m0()) {
                TruckRRBottomBar.this.m31269b();
            } else {
                C4666b.m21008a((InterfaceC4674a) new a(this));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.bar.TruckRRBottomBar$b */
    public class ViewOnClickListenerC6420b implements View.OnClickListener {
        public ViewOnClickListenerC6420b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbsRRBottomBar.InterfaceC6417b interfaceC6417b = TruckRRBottomBar.this.f29577a;
            if (interfaceC6417b != null) {
                interfaceC6417b.m31264a((AbsRRBottomBar.EnumC6416a) view.getTag());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.bar.TruckRRBottomBar$c */
    public class ViewOnClickListenerC6421c implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View.OnClickListener f29601a;

        public ViewOnClickListenerC6421c(View.OnClickListener onClickListener) {
            this.f29601a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("TruckRRBottomBar", "truck bottom bar go to click challenge");
            }
            View.OnClickListener onClickListener = this.f29601a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public TruckRRBottomBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m31267a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m31269b() {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TruckRRBottomBar", "truck bottom bar go to community");
        }
        C4927f c4927fM20502h = BNRoutePlaner.getInstance().m20502h();
        RoutePlanNode routePlanNodeM22523o = c4927fM20502h == null ? null : c4927fM20502h.m22523o();
        RoutePlanNode routePlanNodeM22508g = c4927fM20502h != null ? c4927fM20502h.m22508g() : null;
        int districtID = routePlanNodeM22523o != null ? routePlanNodeM22523o.getDistrictID() : 0;
        int districtID2 = routePlanNodeM22508g != null ? routePlanNodeM22508g.getDistrictID() : 0;
        String str = C5044f.m23195c().f24093E.f24164c;
        if (TextUtils.isEmpty(str)) {
            str = "baidumap://map/mnp?popRoot=no&url=mapmnp://swan/VP6yPRNNLI3fnfAtmKdGbmcAougGMrzd/pages/chat/chat?nl=1&_baiduboxapp={\"from\":\"\",\"ext\":{}}&src=sug";
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(URLEncoder.encode("&startCityId=" + districtID + "&endCityId=" + districtID2, "UTF-8"));
            C4666b.m20990a(sb2.toString());
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m31270c() {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TruckRRBottomBar", "truck bottom bar go to two button ui");
        }
        this.f29596f.setVisibility(8);
        this.f29595e.setBackground(C15182h.m78401f(getResources(), C4662R.drawable.nsdk_truck_to_challenge_mode_bg_selector, null));
        this.f29595e.setTextColor(getResources().getColor(C4662R.color.nsdk_truck_to_challenge_mode_btn_text_selector));
        this.f29595e.setGravity(16);
        this.f29595e.setCompoundDrawablesWithIntrinsicBounds(C15182h.m78401f(getResources(), C4662R.drawable.bnav_drawable_start_challenge_mode, null), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f29595e.setIncludeFontPadding(false);
        this.f29595e.setWidth(ScreenUtil.getInstance().dip2px(UMErrorCode.E_UM_BE_NOT_MAINPROCESS));
        this.f29595e.setHeight(ScreenUtil.getInstance().dip2px(36));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f29595e.getLayoutParams());
        layoutParams.addRule(0, this.f29597g.getId());
        layoutParams.addRule(9);
        layoutParams.addRule(4, this.f29592b.getId());
        layoutParams.leftMargin = ScreenUtil.getInstance().dip2px(10);
        this.f29595e.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f29592b.getLayoutParams();
        layoutParams2.width = ScreenUtil.getInstance().dip2px(BNExpandConstraintLayout.MIN_DISTANCE);
        layoutParams2.addRule(1, this.f29597g.getId());
        this.f29592b.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: renamed from: a */
    public void m31271a() {
        this.f29592b = (TextView) findViewById(C4662R.id.truck_to_pro_guide);
        this.f29593c = (BNAutoScrollViewPager) findViewById(C4662R.id.to_pro_nav_tag);
        C6712a c6712a = new C6712a(getContext());
        this.f29594d = c6712a;
        this.f29593c.setAdapter(c6712a);
        this.f29595e = (TextView) findViewById(C4662R.id.truck_to_challenge);
        this.f29596f = (TextView) findViewById(C4662R.id.truck_communicate);
        this.f29597g = findViewById(C4662R.id.mid_support_view);
        if (!C5044f.m23195c().f24093E.f24162a) {
            m31270c();
        }
        this.f29596f.setText(C5044f.m23195c().f24093E.f24163b);
        this.f29596f.setOnClickListener(new ViewOnClickListenerC6419a());
        ViewOnClickListenerC6420b viewOnClickListenerC6420b = new ViewOnClickListenerC6420b();
        TextView textView = this.f29595e;
        if (textView != null) {
            textView.setTag(AbsRRBottomBar.EnumC6416a.TO_EDOG_CHALLENGE);
            this.f29595e.setOnClickListener(new ViewOnClickListenerC6421c(viewOnClickListenerC6420b));
        }
        TextView textView2 = this.f29592b;
        if (textView2 != null) {
            textView2.setTag(AbsRRBottomBar.EnumC6416a.TO_PRO_NAV);
            this.f29592b.setOnClickListener(viewOnClickListenerC6420b);
        }
    }

    public void setStartChallengeModeBtnContainerVisibility(int i10) {
        View view = this.f29598h;
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    public TruckRRBottomBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TruckRRBottomBar(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m31267a(Context context) {
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_truck_route_result_bottom_bar, this);
    }
}
