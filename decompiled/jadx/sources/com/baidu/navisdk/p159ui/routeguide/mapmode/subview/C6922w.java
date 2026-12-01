package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.routeguide.adapter.C6730b;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.model.C6951v;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.utils.C7431a;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.w */
/* JADX INFO: loaded from: classes3.dex */
public class C6922w extends AbstractC6872g {

    /* JADX INFO: renamed from: e */
    private View f33429e;

    /* JADX INFO: renamed from: f */
    private View f33430f;

    /* JADX INFO: renamed from: g */
    private ImageView f33431g;

    /* JADX INFO: renamed from: h */
    private TextView f33432h;

    /* JADX INFO: renamed from: i */
    private TextView f33433i;

    /* JADX INFO: renamed from: j */
    private TextView f33434j;

    /* JADX INFO: renamed from: k */
    private RecyclerView f33435k;

    /* JADX INFO: renamed from: l */
    private ImageView f33436l;

    /* JADX INFO: renamed from: m */
    private final ArrayList<C6951v.a> f33437m = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    private C6730b f33438n;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.w$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6922w.this.m36335p();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.w$b */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMRemainStallView", "onAnimationEnd: ");
            }
            if (C6922w.this.f33429e != null) {
                C6922w.this.f33429e.clearAnimation();
            }
            C6815k.m34664g().m34669b(ARPMessageType.MSG_TYPE_MUSIC_RESET);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public C6922w() {
        this.f32821a = ARPMessageType.MSG_TYPE_MUSIC_RESET;
        m36333s();
        m36331q();
        mo35431a(C7080b.m37800b());
    }

    /* JADX INFO: renamed from: q */
    private void m36331q() {
        a aVar = new a();
        this.f33436l.setOnClickListener(aVar);
        this.f33434j.setOnClickListener(aVar);
    }

    /* JADX INFO: renamed from: r */
    private void m36332r() {
        this.f33435k.setLayoutManager(new LinearLayoutManager(this.f32822b, 0, false));
        C6730b c6730b = this.f33438n;
        ArrayList<C6951v.a> arrayList = this.f33437m;
        if (c6730b != null) {
            c6730b.m33875a(arrayList);
            return;
        }
        C6730b c6730b2 = new C6730b(arrayList);
        this.f33438n = c6730b2;
        this.f33435k.setAdapter(c6730b2);
    }

    /* JADX INFO: renamed from: s */
    private void m36333s() {
        View viewM37781a = C7080b.m37781a(C4665a.m20958c().m20959a(), C4662R.layout.nsdk_layout_rg_remain_stall_card);
        this.f33429e = viewM37781a;
        this.f33430f = viewM37781a.findViewById(C4662R.id.bnav_rg_top_bg);
        this.f33436l = (ImageView) this.f33429e.findViewById(C4662R.id.bnav_rg_close_iv);
        this.f33431g = (ImageView) this.f33429e.findViewById(C4662R.id.bnav_rg_charge_brand_iv);
        this.f33432h = (TextView) this.f33429e.findViewById(C4662R.id.bnav_rg_title);
        this.f33433i = (TextView) this.f33429e.findViewById(C4662R.id.bnav_rg_stall);
        this.f33434j = (TextView) this.f33429e.findViewById(C4662R.id.bnav_confirm);
        this.f33435k = (RecyclerView) this.f33429e.findViewById(C4662R.id.bnav_rg_recycler_view);
        m36332r();
    }

    /* JADX INFO: renamed from: a */
    public void m36334a(C6951v c6951v) {
        String str;
        String str2;
        if (c6951v == null || c6951v.m36824b() == null || c6951v.m36824b().size() <= 0) {
            return;
        }
        if (!TextUtils.isEmpty(c6951v.m36826d())) {
            String strM36826d = c6951v.m36826d();
            String strValueOf = (!c6951v.m36829g() || c6951v.m36827e() > 0) ? String.valueOf(c6951v.m36827e()) : "已满";
            SpannableString spannableString = new SpannableString(strValueOf);
            if (c6951v.m36829g()) {
                str = c6951v.m36827e() > 0 ? "#0ABF92" : "#FF4D4D";
            } else {
                str = "#3377FF";
            }
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(str)), 0, spannableString.length(), 0);
            this.f33432h.setText(strM36826d);
            TextView textView = this.f33433i;
            if (c6951v.m36829g()) {
                str2 = c6951v.m36827e() > 0 ? "空闲" : "";
            } else {
                str2 = "剩余车位";
            }
            textView.setText(str2);
            this.f33433i.append(spannableString);
            if (!c6951v.m36829g() || c6951v.m36827e() > 0) {
                this.f33433i.append("个");
            }
            this.f33431g.setVisibility(c6951v.m36829g() ? 0 : 8);
        }
        boolean zM36829g = c6951v.m36829g();
        TextView textView2 = this.f33434j;
        if (zM36829g) {
            C7080b.m37787a((View) textView2, C4662R.drawable.bn_bg_rg_remain_stall_confim_btn_green);
            C7080b.m37787a(this.f33429e, C4662R.drawable.nsdk_nav_notification_remain_stall_background_tesla);
            this.f33430f.setVisibility(4);
        } else {
            C7080b.m37787a((View) textView2, C4662R.drawable.bn_bg_rg_remain_stall_confim_btn);
            C7080b.m37787a(this.f33429e, C4662R.drawable.nsdk_nav_notification_remain_stall_background);
            this.f33430f.setVisibility(0);
        }
        this.f33437m.clear();
        this.f33437m.addAll(c6951v.m36824b());
        this.f33438n.m33875a(this.f33437m);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: d */
    public RelativeLayout.LayoutParams mo35432d() {
        RelativeLayout.LayoutParams layoutParams;
        if (C6828x.m34987a().m35163G0()) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(0, 0, 0, 0);
        } else {
            int iM37578a = C7050b.m37578a(false, C6378a.f29433a.m31110k());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(C7050b.m37599g(), -2);
            layoutParams2.setMargins(iM37578a, 0, iM37578a, 0);
            layoutParams = layoutParams2;
        }
        layoutParams.addRule(12);
        return layoutParams;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: e */
    public View mo35433e() {
        return this.f33429e;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: h */
    public void mo35434h() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6872g, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
        super.mo35435j();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6872g, com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        super.mo35436k();
        m36332r();
        if (this.f33429e != null) {
            this.f33429e.startAnimation(C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 600L));
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6872g
    /* JADX INFO: renamed from: l */
    public int mo35643l() {
        return 20000;
    }

    /* JADX INFO: renamed from: p */
    public void m36335p() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMRemainStallView", "hideOnAnimation: ");
        }
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_OUT, 0L, 500L);
        animationM39143a.setFillAfter(true);
        animationM39143a.setAnimationListener(new b());
        View view = this.f33429e;
        if (view != null) {
            view.startAnimation(animationM39143a);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: a */
    public void mo35431a(boolean z10) {
        C7080b.m37791a(this.f33432h, C4662R.color.nsdk_service_area_zone_type_item_text);
        C7080b.m37789a(this.f33436l, C4662R.drawable.bnav_ugc_main_card_close_icon);
    }
}
