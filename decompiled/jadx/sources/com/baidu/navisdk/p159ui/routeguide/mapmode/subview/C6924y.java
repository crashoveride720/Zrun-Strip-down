package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.C4814h;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.p127hd.C4723c;
import com.baidu.navisdk.module.international.C5101a;
import com.baidu.navisdk.p159ui.routeguide.model.C6936g;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.poisearch.C5414e;
import com.baidu.navisdk.pronavi.p139hd.C5628d;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.utils.C7431a;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.y */
/* JADX INFO: loaded from: classes3.dex */
public class C6924y extends AbstractC7059d {

    /* JADX INFO: renamed from: A */
    private final int[] f33474A;

    /* JADX INFO: renamed from: B */
    private final int[] f33475B;

    /* JADX INFO: renamed from: i */
    private ViewGroup f33476i;

    /* JADX INFO: renamed from: j */
    private ViewGroup f33477j;

    /* JADX INFO: renamed from: k */
    private ViewGroup f33478k;

    /* JADX INFO: renamed from: l */
    private TextView f33479l;

    /* JADX INFO: renamed from: m */
    private ViewGroup f33480m;

    /* JADX INFO: renamed from: n */
    private View f33481n;

    /* JADX INFO: renamed from: o */
    private View f33482o;

    /* JADX INFO: renamed from: p */
    private View f33483p;

    /* JADX INFO: renamed from: q */
    private View f33484q;

    /* JADX INFO: renamed from: r */
    private View f33485r;

    /* JADX INFO: renamed from: s */
    private View f33486s;

    /* JADX INFO: renamed from: t */
    private View f33487t;

    /* JADX INFO: renamed from: u */
    private ImageView f33488u;

    /* JADX INFO: renamed from: v */
    private C5978b f33489v;

    /* JADX INFO: renamed from: w */
    private final int[] f33490w;

    /* JADX INFO: renamed from: x */
    private final int[] f33491x;

    /* JADX INFO: renamed from: y */
    private final int[] f33492y;

    /* JADX INFO: renamed from: z */
    private final int[] f33493z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.y$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str;
            if (((AbstractC7059d) C6924y.this).f34376c == null || view == null) {
                return;
            }
            if (view == C6924y.this.f33476i) {
                C6924y.this.m36358S();
                return;
            }
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            if (!C5101a.m23461a(((AbstractC7059d) C6924y.this).f34374a)) {
                if (view == C6924y.this.f33481n) {
                    str = IBNRouteResultManager.NearbySearchKeyword.Gas_Station;
                } else if (view == C6924y.this.f33482o) {
                    str = IBNRouteResultManager.NearbySearchKeyword.Toilet;
                } else if (view == C6924y.this.f33483p) {
                    str = IBNRouteResultManager.NearbySearchKeyword.Bank;
                } else if (view == C6924y.this.f33484q) {
                    str = IBNRouteResultManager.NearbySearchKeyword.Spots;
                } else if (view == C6924y.this.f33485r) {
                    str = IBNRouteResultManager.NearbySearchKeyword.Charging_Station;
                } else {
                    str = view == C6924y.this.f33486s ? IBNRouteResultManager.NearbySearchKeyword.Hotel : "";
                }
                C7411b.m39083r().m39087a("3.5.3", C5414e.m26035c(str), null, "1");
                arrayList.add(C7269i0.m38129a(((AbstractC7059d) C6924y.this).f34374a).m38134a(str, ""));
                map.put(str, arrayList);
                ((AbstractC7059d) C6924y.this).f34376c.mo37326a(9, 0, 0, map);
            }
            C6936g.f33635g = false;
            C6924y.this.mo23851a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.y$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C6936g.f33635g = false;
            C6924y.this.mo23851a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.y$c */
    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C6924y.this.m36373R();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public C6924y(C5978b c5978b, Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f33487t = null;
        this.f33488u = null;
        this.f33490w = new int[]{C4662R.id.bnav_rs_gas_station_iv, C4662R.id.bnav_rs_charging_station_iv, C4662R.id.bnav_rs_toilet_iv, C4662R.id.bnav_rs_bank_iv, C4662R.id.bnav_rs_hotel_iv, C4662R.id.bnav_rs_spots_iv};
        this.f33491x = new int[]{C4662R.id.bnav_rs_gas_station_tv, C4662R.id.bnav_rs_charging_station_tv, C4662R.id.bnav_rs_toilet_tv, C4662R.id.bnav_rs_bank_tv, C4662R.id.bnav_rs_hotel_tv, C4662R.id.bnav_rs_spots_tv};
        this.f33492y = new int[]{C4662R.string.nsdk_string_nearby_search_as_gas_station, C4662R.string.nsdk_string_nearby_search_as_charging_station, C4662R.string.nsdk_string_nearby_search_as_toilet, C4662R.string.nsdk_string_nearby_search_as_bank, C4662R.string.nsdk_string_nearby_search_as_hotel, C4662R.string.nsdk_string_nearby_search_as_spots, C4662R.string.nsdk_string_nearby_search_as_car_service, C4662R.string.nsdk_string_nearby_search_as_park, C4662R.string.nsdk_string_close};
        this.f33493z = new int[]{C4662R.drawable.nsdk_drawable_rg_route_search_gas_station_new, C4662R.drawable.nsdk_drawable_rg_route_search_charging_station_new, C4662R.drawable.nsdk_drawable_rg_route_search_toilet_new, C4662R.drawable.nsdk_drawable_rg_route_search_bank_new, C4662R.drawable.nsdk_drawable_rg_route_search_hotel_new, C4662R.drawable.nsdk_drawable_rg_route_search_spots_new};
        this.f33474A = new int[]{C4662R.id.iv_h_divider_1};
        this.f33475B = new int[0];
        this.f33489v = c5978b;
        m36360U();
        mo23857a(C7080b.m37800b());
        m36359T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m36358S() {
        C5978b c5978b = this.f33489v;
        if (c5978b != null) {
            c5978b.m20786j().m19141e("RGNearbySearchComponent").m19123a(10002).m19126a();
        }
    }

    /* JADX INFO: renamed from: T */
    private void m36359T() {
        a aVar = new a();
        if (this.f33478k == null) {
            LogUtil.m37974e("RGMMRouteSearchView", "initListener return mRouteSearchView is null");
            return;
        }
        this.f33481n.setOnClickListener(aVar);
        this.f33482o.setOnClickListener(aVar);
        this.f33483p.setOnClickListener(aVar);
        this.f33484q.setOnClickListener(aVar);
        this.f33485r.setOnClickListener(aVar);
        this.f33486s.setOnClickListener(aVar);
        this.f33476i.setOnClickListener(aVar);
        this.f33488u.setOnClickListener(new b());
    }

    /* JADX INFO: renamed from: U */
    private void m36360U() {
        ViewGroup viewGroup = this.f34375b;
        if (viewGroup == null) {
            return;
        }
        this.f33476i = (ViewGroup) viewGroup.findViewById(C4662R.id.bnav_rg_route_search_panel);
        ViewGroup viewGroup2 = (ViewGroup) this.f34375b.findViewById(C4662R.id.bnav_rg_route_search_container);
        this.f33477j = viewGroup2;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        ViewGroup viewGroup3 = (ViewGroup) JarUtils.inflate(this.f34374a, C4662R.layout.nsdk_layout_rg_mapmode_route_search, null);
        this.f33478k = viewGroup3;
        if (this.f33477j == null || viewGroup3 == null) {
            return;
        }
        int dimensionPixelOffset = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_toolbox_margin_left);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(!m37700N() ? C7050b.m37599g() : -1, -2);
        layoutParams.setMargins(m37700N() ? 0 : C7050b.m37578a(false, C6378a.f29433a.m31110k()), dimensionPixelOffset, 0, 0);
        this.f33478k.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_layout_route_sort_background));
        this.f33477j.addView(this.f33478k, layoutParams);
        mo23869h();
        this.f33480m = (ViewGroup) this.f33478k.findViewById(C4662R.id.route_search_inner_panel);
        this.f33479l = (TextView) this.f33478k.findViewById(C4662R.id.tv_route_search_title);
        this.f33481n = this.f33478k.findViewById(C4662R.id.bnav_rs_gas_station);
        this.f33482o = this.f33478k.findViewById(C4662R.id.bnav_rs_toilet);
        this.f33483p = this.f33478k.findViewById(C4662R.id.bnav_rs_bank);
        this.f33484q = this.f33478k.findViewById(C4662R.id.bnav_rs_spots);
        this.f33485r = this.f33478k.findViewById(C4662R.id.bnav_rs_charging_station);
        this.f33486s = this.f33478k.findViewById(C4662R.id.bnav_rs_hotel);
        this.f33487t = this.f33478k.findViewById(C4662R.id.bnav_rg_close_content_panel);
        this.f33488u = (ImageView) this.f33478k.findViewById(C4662R.id.bnav_rg_close_iv);
        boolean zM37700N = m37700N();
        C4723c c4723cM37699L = m37699L();
        C5628d.f27281a.m27468a(this.f33477j, zM37700N, c4723cM37699L.f22389c, zM37700N ? c4723cM37699L.f22390d : c4723cM37699L.f22391e, false);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: M */
    public void mo23839M() {
        m36358S();
    }

    /* JADX INFO: renamed from: R */
    public void m36373R() {
        ViewGroup viewGroup = this.f33480m;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.f33476i;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.f33477j;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23857a(boolean z10) {
        super.mo23857a(z10);
        TextView textView = this.f33479l;
        if (textView != null) {
            textView.setTextColor(C7080b.m37796b(C4662R.color.nsdk_cl_text_b_mm_title));
        }
        ViewGroup viewGroup = this.f33480m;
        if (viewGroup != null) {
            viewGroup.setBackgroundColor(C7080b.m37796b(C4662R.color.nsdk_cl_bg_d));
        }
        ImageView imageView = this.f33488u;
        if (imageView != null) {
            C7080b.m37789a(imageView, C4662R.drawable.bnav_ugc_main_card_close_icon);
        }
        View view = this.f33487t;
        if (view != null) {
            view.setBackgroundColor(C7080b.m37796b(C4662R.color.nsdk_cl_bg_d));
        }
        ViewGroup viewGroup2 = this.f33478k;
        if (viewGroup2 != null) {
            viewGroup2.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_layout_route_sort_background));
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int[] iArr = this.f33474A;
                if (i11 >= iArr.length) {
                    break;
                }
                View viewFindViewById = this.f33478k.findViewById(iArr[i11]);
                if (viewFindViewById != null) {
                    viewFindViewById.setBackgroundColor(C7080b.m37796b(C4662R.color.bnav_divide_color));
                }
                i11++;
            }
            int i12 = 0;
            while (true) {
                int[] iArr2 = this.f33475B;
                if (i12 >= iArr2.length) {
                    break;
                }
                View viewFindViewById2 = this.f33478k.findViewById(iArr2[i12]);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setBackgroundColor(C7080b.m37796b(C4662R.color.nsdk_cl_bg_d_mm));
                }
                i12++;
            }
            int i13 = 0;
            while (true) {
                int[] iArr3 = this.f33491x;
                if (i13 >= iArr3.length) {
                    break;
                }
                TextView textView2 = (TextView) this.f33478k.findViewById(iArr3[i13]);
                if (textView2 != null) {
                    textView2.setText(C7080b.m37807g(this.f33492y[i13]));
                    textView2.setTextColor(C7080b.m37796b(C4662R.color.nsdk_cl_text_b_mm_title));
                }
                i13++;
            }
            while (true) {
                int[] iArr4 = this.f33490w;
                if (i10 >= iArr4.length) {
                    break;
                }
                ImageView imageView2 = (ImageView) this.f33478k.findViewById(iArr4[i10]);
                if (imageView2 != null) {
                    imageView2.setImageDrawable(C7080b.m37806f(this.f33493z[i10]));
                }
                i10++;
            }
        }
        View view2 = this.f33481n;
        if (view2 != null) {
            view2.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_common_bt_pressed_bg));
        }
        View view3 = this.f33482o;
        if (view3 != null) {
            view3.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_common_bt_pressed_bg));
        }
        View view4 = this.f33483p;
        if (view4 != null) {
            view4.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_common_bt_pressed_bg));
        }
        View view5 = this.f33484q;
        if (view5 != null) {
            view5.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_common_bt_pressed_bg));
        }
        View view6 = this.f33485r;
        if (view6 != null) {
            view6.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_common_bt_pressed_bg));
        }
        View view7 = this.f33486s;
        if (view7 != null) {
            view7.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_common_bt_pressed_bg));
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        mo30386K();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        super.mo23955g();
        m37705d(10000);
        ViewGroup viewGroup = this.f33477j;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.f33476i;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(0);
            this.f33476i.setBackgroundColor(C4814h.m21694c());
        }
        if (this.f33480m == null) {
            return true;
        }
        this.f33480m.startAnimation(C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 300L));
        this.f33480m.setVisibility(0);
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: h */
    public void mo23869h() {
        super.mo23869h();
        if (m37700N()) {
            return;
        }
        m37703a(m37699L().m21265a(), this.f33477j);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        mo30386K();
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_OUT, 0L, 300L);
        animationM39143a.setFillAfter(true);
        animationM39143a.setAnimationListener(new c());
        ViewGroup viewGroup = this.f33480m;
        if (viewGroup != null) {
            viewGroup.startAnimation(animationM39143a);
        }
    }
}
