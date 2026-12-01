package com.baidu.navisdk.pronavi.p154ui.multiRoute;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.C5442d;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multiRoute.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6229a extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private LinearLayout f28977a;

    /* JADX INFO: renamed from: b */
    private TextView f28978b;

    /* JADX INFO: renamed from: c */
    private TextView f28979c;

    /* JADX INFO: renamed from: d */
    private TextView f28980d;

    /* JADX INFO: renamed from: e */
    private TextView f28981e;

    /* JADX INFO: renamed from: f */
    private TextView f28982f;

    /* JADX INFO: renamed from: g */
    private TextView f28983g;

    /* JADX INFO: renamed from: h */
    private View f28984h;

    /* JADX INFO: renamed from: i */
    private boolean f28985i;

    /* JADX INFO: renamed from: j */
    private C5442d f28986j;

    /* JADX INFO: renamed from: k */
    private int f28987k;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multiRoute.a$a */
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewTreeObserver viewTreeObserver = C6229a.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            C6229a.this.m30442b();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6229a(Context context) {
        super(context);
        context.getClass();
        C6378a c6378a = C6378a.f29433a;
        this.f28985i = c6378a.m31110k();
        this.f28987k = C7080b.m37805e(C4662R.dimen.nsdk_rg_multi_route_tab_second_row_view_margin);
        setOrientation(1);
        C7080b.m37782a(context, C4662R.layout.nsdk_layout_multi_route_3tab_item, this);
        this.f28977a = (LinearLayout) findViewById(C4662R.id.bnav_route_tab_top_ly);
        this.f28978b = (TextView) findViewById(C4662R.id.bnav_route_tab_time);
        this.f28979c = (TextView) findViewById(C4662R.id.bnav_route_tab_distance);
        this.f28980d = (TextView) findViewById(C4662R.id.bnav_route_tab_distance_top);
        this.f28981e = (TextView) findViewById(C4662R.id.bnav_route_tab_traffic_light);
        this.f28982f = (TextView) findViewById(C4662R.id.bnav_route_tab_toll);
        this.f28983g = (TextView) findViewById(C4662R.id.bnav_route_tab_tag);
        this.f28984h = findViewById(C4662R.id.secondRow);
        if (this.f28985i) {
            m30447b(c6378a.m31092a(context));
        }
    }

    /* JADX INFO: renamed from: c */
    private final String m30443c(int i10) {
        return JNIGuidanceControl.getInstance().getDistanceInCarPage(i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m30445a(C5442d c5442d, boolean z10) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        Boolean boolValueOf;
        this.f28986j = c5442d;
        if (c5442d != null) {
            TextView textView4 = this.f28978b;
            if (textView4 != null) {
                textView4.setText(c5442d.m26266d());
            }
            TextView textView5 = this.f28979c;
            if (textView5 != null) {
                textView5.setText(m30443c(c5442d.m26260b()));
            }
            TextView textView6 = this.f28980d;
            if (textView6 != null) {
                textView6.setText(m30443c(c5442d.m26260b()));
            }
            TextView textView7 = this.f28981e;
            if (textView7 != null) {
                textView7.setText(String.valueOf(c5442d.m26263c()));
            }
            TextView textView8 = this.f28982f;
            if (textView8 != null) {
                textView8.setText(String.valueOf(c5442d.m26270g()));
            }
            TextView textView9 = this.f28983g;
            if (textView9 != null) {
                textView9.setText(c5442d.m26257a());
            }
            TextView textView10 = this.f28981e;
            int i10 = 8;
            if (textView10 != null) {
                textView10.setVisibility(c5442d.m26263c() > 0 ? 0 : 8);
            }
            TextView textView11 = this.f28982f;
            if (textView11 != null) {
                textView11.setVisibility(c5442d.m26270g() > 0 ? 0 : 8);
            }
            TextView textView12 = this.f28983g;
            if (textView12 != null) {
                String strM26257a = c5442d.m26257a();
                if (strM26257a != null) {
                    boolValueOf = Boolean.valueOf(strM26257a.length() > 0);
                } else {
                    boolValueOf = null;
                }
                textView12.setVisibility(boolValueOf.booleanValue() ? 0 : 8);
            }
            TextView textView13 = this.f28980d;
            if (textView13 != null) {
                textView13.setVisibility(!z10 ? 0 : 8);
            }
            TextView textView14 = this.f28979c;
            if (textView14 != null) {
                textView14.setVisibility(z10 ? 0 : 8);
            }
            TextView textView15 = this.f28981e;
            if (textView15 != null) {
                ViewGroup.LayoutParams layoutParams = textView15.getLayoutParams();
                if (layoutParams == null) {
                    C3582i.m15514a("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    return;
                }
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                TextView textView16 = this.f28979c;
                layoutParams2.leftMargin = (textView16 == null || textView16.getVisibility() != 0) ? 0 : this.f28987k;
                textView15.setLayoutParams(layoutParams2);
            }
            TextView textView17 = this.f28982f;
            if (textView17 != null) {
                ViewGroup.LayoutParams layoutParams3 = textView17.getLayoutParams();
                if (layoutParams3 == null) {
                    C3582i.m15514a("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    return;
                }
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                TextView textView18 = this.f28979c;
                layoutParams4.leftMargin = ((textView18 == null || textView18.getVisibility() != 0) && ((textView3 = this.f28981e) == null || textView3.getVisibility() != 0)) ? 0 : this.f28987k;
                textView17.setLayoutParams(layoutParams4);
            }
            View view = this.f28984h;
            if (view != null) {
                TextView textView19 = this.f28979c;
                if ((textView19 != null && textView19.getVisibility() == 0) || (((textView = this.f28981e) != null && textView.getVisibility() == 0) || ((textView2 = this.f28982f) != null && textView2.getVisibility() == 0))) {
                    i10 = 0;
                }
                view.setVisibility(i10);
            }
            if (z10) {
                m30440a();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30447b(int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LinearLayout linearLayout = this.f28977a;
        if (i10 != 2) {
            ViewGroup.LayoutParams layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = ScreenUtil.getInstance().dip2px(10.0f);
            }
            TextView textView = this.f28978b;
            if (textView != null) {
                textView.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_multi_route_tab_time_text_size));
            }
            TextView textView2 = this.f28979c;
            if (textView2 != null) {
                textView2.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_multi_route_tab_distance_text_size));
            }
            TextView textView3 = this.f28980d;
            if (textView3 != null) {
                textView3.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_multi_route_tab_distance_top_text_size));
            }
            TextView textView4 = this.f28981e;
            if (textView4 != null) {
                textView4.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_multi_route_tab_traffic_light_text_size));
            }
            TextView textView5 = this.f28982f;
            if (textView5 != null) {
                textView5.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_multi_route_tab_toll_text_size));
            }
            TextView textView6 = this.f28983g;
            if (textView6 != null) {
                textView6.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_multi_route_tab_tag_text_size));
            }
            TextView textView7 = this.f28983g;
            ViewGroup.LayoutParams layoutParams2 = textView7 != null ? textView7.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_multi_route_tab_first_row_margin);
            }
            TextView textView8 = this.f28983g;
            if (textView8 != null) {
                textView8.setLayoutParams(marginLayoutParams3);
            }
            View view = this.f28984h;
            ViewGroup.LayoutParams layoutParams3 = view != null ? view.getLayoutParams() : null;
            marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_multi_route_tab_second_row_margin);
            }
            View view2 = this.f28984h;
            if (view2 == null) {
                return;
            }
            view2.setLayoutParams(marginLayoutParams3);
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = linearLayout != null ? linearLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams4 != null) {
            marginLayoutParams4.topMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_multi_route_tab_item_margin_top);
        }
        TextView textView9 = this.f28978b;
        if (textView9 != null) {
            textView9.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_multi_route_tab_time_text_size));
        }
        TextView textView10 = this.f28979c;
        if (textView10 != null) {
            textView10.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_multi_route_tab_distance_text_size));
        }
        TextView textView11 = this.f28980d;
        if (textView11 != null) {
            textView11.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_multi_route_tab_top_distance_text_size));
        }
        TextView textView12 = this.f28981e;
        if (textView12 != null) {
            textView12.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_multi_route_tab_traffic_lights_text_size));
        }
        TextView textView13 = this.f28982f;
        if (textView13 != null) {
            textView13.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_multi_route_tab_toll_text_size));
        }
        TextView textView14 = this.f28983g;
        if (textView14 != null) {
            textView14.setTextSize(0, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_multi_route_tab_tag_text_size));
        }
        TextView textView15 = this.f28983g;
        ViewGroup.LayoutParams layoutParams5 = textView15 != null ? textView15.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
        if (marginLayoutParams5 != null) {
            marginLayoutParams5.topMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_multi_route_tab_tag_margin_top);
        }
        TextView textView16 = this.f28983g;
        if (textView16 != null) {
            textView16.setLayoutParams(marginLayoutParams5);
        }
        View view3 = this.f28984h;
        ViewGroup.LayoutParams layoutParams6 = view3 != null ? view3.getLayoutParams() : null;
        marginLayoutParams = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_icar_multi_route_second_row_margin_top);
        }
        View view4 = this.f28984h;
        if (view4 == null) {
            return;
        }
        view4.setLayoutParams(marginLayoutParams);
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        super.setSelected(z10);
        TextView textView = this.f28978b;
        if (textView != null) {
            textView.setSelected(z10);
        }
        TextView textView2 = this.f28979c;
        if (textView2 != null) {
            textView2.setSelected(z10);
        }
        TextView textView3 = this.f28980d;
        if (textView3 != null) {
            textView3.setSelected(z10);
        }
        TextView textView4 = this.f28981e;
        if (textView4 != null) {
            textView4.setSelected(z10);
        }
        TextView textView5 = this.f28982f;
        if (textView5 != null) {
            textView5.setSelected(z10);
        }
        TextView textView6 = this.f28983g;
        if (textView6 == null) {
            return;
        }
        textView6.setSelected(z10);
    }

    /* JADX INFO: renamed from: a */
    private final void m30440a() {
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new a());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30446a(boolean z10) {
        TextView textView = this.f28978b;
        if (textView != null) {
            C7080b.m37791a(textView, C4662R.color.nsdk_multi_route_3tab_item_text_color);
            C7080b.m37791a(this.f28979c, C4662R.color.nsdk_multi_route_3tab_item_text_color);
            C7080b.m37791a(this.f28980d, C4662R.color.nsdk_multi_route_3tab_item_text_color);
            C7080b.m37791a(this.f28981e, C4662R.color.nsdk_multi_route_3tab_item_text_color);
            C7080b.m37791a(this.f28982f, C4662R.color.nsdk_multi_route_3tab_item_text_color);
            C7080b.m37791a(this.f28983g, C4662R.color.nsdk_multi_route_3tab_item_text_color);
            C7080b.m37792a(this.f28981e, C4662R.drawable.nsdk_ic_route_result_traffic_light_selector, 0, 0, 0);
            C7080b.m37792a(this.f28982f, C4662R.drawable.nsdk_ic_route_result_road_toll_selector, 0, 0, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30444a(int i10) {
        if (this.f28985i) {
            m30447b(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m30442b() {
        TextView textView = this.f28982f;
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        TextView textView2 = this.f28982f;
        if (textView2 != null) {
            textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
        int measuredWidth = textView.getMeasuredWidth();
        if (measuredWidth > textView.getWidth()) {
            C5442d c5442d = this.f28986j;
            if ((c5442d != null ? c5442d.m26263c() : 0) > 0) {
                int width = measuredWidth - textView.getWidth();
                TextView textView3 = this.f28981e;
                textView3.getClass();
                if (width <= textView3.getWidth() + this.f28987k) {
                    TextView textView4 = this.f28981e;
                    if (textView4 == null) {
                        return;
                    }
                    textView4.setVisibility(8);
                    return;
                }
            }
            TextView textView5 = this.f28981e;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            textView.setVisibility(8);
        }
    }
}
