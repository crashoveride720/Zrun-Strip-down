package com.baidu.navisdk.p159ui.chargelist.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.p159ui.chargelist.C6658d;
import com.baidu.navisdk.p159ui.chargelist.C6663e;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6662d;
import com.baidu.navisdk.p159ui.widget.BNFlowLayout;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes3.dex */
public final class ChargeListItemView extends BNRelativeLayout {

    /* JADX INFO: renamed from: a */
    private int f31610a;

    /* JADX INFO: renamed from: b */
    public RelativeLayout f31611b;

    /* JADX INFO: renamed from: c */
    public RelativeLayout f31612c;

    /* JADX INFO: renamed from: d */
    public BNFlowLayout f31613d;

    /* JADX INFO: renamed from: e */
    public TextView f31614e;

    /* JADX INFO: renamed from: f */
    public ImageView f31615f;

    /* JADX INFO: renamed from: g */
    public BNFlowLayout f31616g;

    /* JADX INFO: renamed from: h */
    public BNFlowLayout f31617h;

    /* JADX INFO: renamed from: i */
    public BNFlowLayout f31618i;

    /* JADX INFO: renamed from: j */
    public TextView f31619j;

    /* JADX INFO: renamed from: k */
    public TextView f31620k;

    /* JADX INFO: renamed from: l */
    public View f31621l;

    /* JADX INFO: renamed from: m */
    public ImageView f31622m;

    public /* synthetic */ ChargeListItemView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX INFO: renamed from: a */
    private final void m33687a(boolean z10, boolean z11) {
        Drawable drawableM33573b;
        Drawable drawableM33573b2;
        Drawable drawableM76423d = z10 ? C14715a.m76423d(getContext(), C4662R.drawable.nsdk_energy_charge_normal_approach_add) : C14715a.m76423d(getContext(), C4662R.drawable.nsdk_energy_charge_approach_img);
        if (!m33692e()) {
            getChargeListAddApproachImg().setBackground(drawableM76423d);
            return;
        }
        if (z10) {
            C6663e c6663e = C6663e.f31518a;
            drawableM33573b = c6663e.m33573b(true, C4662R.drawable.nsdk_energy_charge_approach_add);
            drawableM33573b.getClass();
            drawableM33573b2 = c6663e.m33573b(m33692e(), C4662R.drawable.bnav_charge_navi_normal_added_bg);
            drawableM33573b2.getClass();
            getChargeListNaviAddNode().setTextColor(Color.parseColor("#FFFFFFFF"));
        } else if (z11) {
            drawableM33573b = C6663e.f31518a.m33573b(true, C4662R.drawable.nsdk_energy_charge_approach_selected);
            drawableM33573b.getClass();
            getChargeListNaviAddNode().setTextColor(Color.parseColor("#FFFFFFFF"));
            drawableM33573b2 = C14715a.m76423d(getContext(), C4662R.drawable.bnav_charge_navi_large_bg);
            drawableM33573b2.getClass();
        } else {
            C6663e c6663e2 = C6663e.f31518a;
            drawableM33573b = c6663e2.m33573b(true, C4662R.drawable.nsdk_energy_charge_approach_img);
            drawableM33573b.getClass();
            getChargeListNaviAddNode().setTextColor(Color.parseColor("#FF0FA47E"));
            drawableM33573b2 = c6663e2.m33573b(m33692e(), C4662R.drawable.bnav_charge_navi_normal_bg);
            drawableM33573b2.getClass();
        }
        getChargeListNaviAddNodeContainer().setBackground(drawableM33573b2);
        drawableM33573b.setBounds(0, 0, ScreenUtil.getInstance().dip2px(12), ScreenUtil.getInstance().dip2px(12));
        getChargeListNaviAddNode().setCompoundDrawables(drawableM33573b, null, null, null);
        getChargeListNaviAddNode().setText(z10 ? "已添加" : "途经点");
    }

    /* JADX INFO: renamed from: c */
    private final boolean m33688c() {
        return this.f31610a == 2;
    }

    /* JADX INFO: renamed from: d */
    private final void m33689d(C6662d c6662d) {
        getListStationContainer().removeAllViews();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, ScreenUtil.getInstance().dip2px(4), 0);
        if (!TextUtils.isEmpty(c6662d.m33560m())) {
            Context context = getContext();
            context.getClass();
            ChargeListStationLayout chargeListStationLayout = new ChargeListStationLayout(context, null, 0, 6, null);
            chargeListStationLayout.setBackground(C14715a.m76423d(getContext(), C4662R.drawable.bnav_charge_station_fast_bg));
            chargeListStationLayout.getStationInfo().setText(c6662d.m33560m());
            chargeListStationLayout.getStationInfo().setTextColor(Color.parseColor("#FFFF5B23"));
            chargeListStationLayout.getStationImg().setBackground(C14715a.m76423d(getContext(), C4662R.drawable.nsdk_energy_charge_fast));
            getListStationContainer().addView(chargeListStationLayout, layoutParams);
        }
        if (!TextUtils.isEmpty(c6662d.m33566s())) {
            Context context2 = getContext();
            context2.getClass();
            ChargeListStationLayout chargeListStationLayout2 = new ChargeListStationLayout(context2, null, 0, 6, null);
            chargeListStationLayout2.setBackground(C14715a.m76423d(getContext(), C4662R.drawable.bnav_charge_station_slow_bg));
            chargeListStationLayout2.getStationInfo().setText(c6662d.m33566s());
            chargeListStationLayout2.getStationInfo().setTextColor(Color.parseColor("#FF009F75"));
            chargeListStationLayout2.getStationImg().setBackground(C14715a.m76423d(getContext(), C4662R.drawable.nsdk_energy_charge_slow));
            getListStationContainer().addView(chargeListStationLayout2, layoutParams);
        }
        if (!TextUtils.isEmpty(c6662d.m33556i())) {
            Context context3 = getContext();
            context3.getClass();
            ChargeListStationLayout chargeListStationLayout3 = new ChargeListStationLayout(context3, null, 0, 6, null);
            chargeListStationLayout3.setBackground(C14715a.m76423d(getContext(), C4662R.drawable.bnav_charge_station_watts_bg));
            chargeListStationLayout3.getStationInfo().setText(c6662d.m33556i());
            chargeListStationLayout3.getStationInfo().setTextColor(Color.parseColor("#FF878D99"));
            chargeListStationLayout3.getStationImg().setVisibility(8);
            getListStationContainer().addView(chargeListStationLayout3, layoutParams);
        }
        if (!TextUtils.isEmpty(c6662d.m33558k())) {
            Context context4 = getContext();
            context4.getClass();
            ChargeListStationLayout chargeListStationLayout4 = new ChargeListStationLayout(context4, null, 0, 6, null);
            chargeListStationLayout4.getStationInfo().setText(c6662d.m33558k());
            chargeListStationLayout4.getStationInfo().setTextColor(Color.parseColor("#FF4D4D"));
            chargeListStationLayout4.getStationImg().setVisibility(8);
            getListStationContainer().addView(chargeListStationLayout4, layoutParams);
        }
        if (!TextUtils.isEmpty(c6662d.m33555h())) {
            Context context5 = getContext();
            context5.getClass();
            ChargeListStationLayout chargeListStationLayout5 = new ChargeListStationLayout(context5, null, 0, 6, null);
            chargeListStationLayout5.getStationInfo().setText(c6662d.m33555h());
            if (TextUtils.isEmpty(c6662d.m33558k())) {
                chargeListStationLayout5.getStationInfo().setTextColor(Color.parseColor("#FF4D4D"));
            } else {
                chargeListStationLayout5.getStationInfo().setTextColor(Color.parseColor("#878D99"));
            }
            if (!TextUtils.isEmpty(c6662d.m33558k())) {
                chargeListStationLayout5.getStationInfo().getPaint().setFlags(16);
            }
            chargeListStationLayout5.getStationImg().setVisibility(8);
            getListStationContainer().addView(chargeListStationLayout5, layoutParams);
        }
        getListStationContainer().setVisibility(getListStationContainer().getChildCount() <= 0 ? 8 : 0);
    }

    /* JADX INFO: renamed from: e */
    private final void m33691e(C6662d c6662d) {
        int iM33542b;
        int iMo22365e = c6662d.mo22365e();
        if (iMo22365e == 0) {
            iM33542b = C4662R.drawable.bnav_energy_item_normal_radius_bg;
        } else if (iMo22365e != 1) {
            iM33542b = (iMo22365e == 2 || iMo22365e != 3) ? C4662R.drawable.bnav_energy_item_normal_bg : C4662R.drawable.bnav_energy_item_bottom_radius_bg;
        } else {
            iM33542b = C4662R.drawable.bnav_energy_item_top_radius_bg;
        }
        C6663e c6663e = C6663e.f31518a;
        RelativeLayout chargeListItemContainer = getChargeListItemContainer();
        boolean zM33692e = m33692e();
        if (c6662d.m22367g()) {
            iM33542b = C6658d.f31480a.m33542b(c6662d.mo22360a());
        }
        c6663e.m33571a(chargeListItemContainer, zM33692e, iM33542b);
    }

    /* JADX INFO: renamed from: f */
    private final void m33693f(C6662d c6662d) {
        if (c6662d.m33563p() == null || TextUtils.isEmpty(c6662d.m33563p().f24159a)) {
            getTagIv().setVisibility(8);
        } else {
            getTagIv().setVisibility(0);
            ImageLoader.with(getContext()).load(c6662d.m33563p().f24159a).override(c6662d.m33563p().f24160b, c6662d.m33563p().f24161c).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).into(getTagIv());
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m33694g(C6662d c6662d) {
        ArrayList arrayList = new ArrayList();
        if (arrayList.size() <= 0) {
            getChargeListInfoCost().setVisibility(8);
            return;
        }
        getChargeListInfoCost().setVisibility(0);
        getChargeListInfoCost().removeAllViews();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            TextView textView = new TextView(getContext());
            textView.setText((CharSequence) arrayList.get(i10));
            textView.setGravity(17);
            textView.setIncludeFontPadding(false);
            textView.setTextSize(1, 11.0f);
            C6663e.f31518a.m33572a(textView, m33692e(), C4662R.color.bnav_charge_list_info_cost_color);
            getChargeListInfoCost().addView(textView, layoutParams);
            if (i10 != arrayList.size() - 1) {
                View view = new View(getContext());
                view.setBackgroundColor(Color.parseColor("#FF7A8199"));
                view.setTag(C4662R.id.id_flow_layout_split_line, BNFlowLayout.SPLIT_LINE);
                int iDip2px = ScreenUtil.getInstance().dip2px(4);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ScreenUtil.getInstance().dip2px(1), ScreenUtil.getInstance().dip2px(10));
                layoutParams2.setMargins(iDip2px, ScreenUtil.getInstance().dip2px(1), iDip2px, 0);
                getChargeListInfoCost().addView(view, layoutParams2);
            }
        }
    }

    private final int getStationContainerVisible() {
        if (getListStationContainer().getChildCount() > 0) {
            return 0;
        }
        return (getChargeListInfoCost().getChildCount() == 0 && getChargeListInfoDes().getChildCount() == 0) ? 4 : 8;
    }

    /* JADX INFO: renamed from: h */
    private final void m33695h(C6662d c6662d) {
        if (c6662d.m33564q().size() <= 0) {
            getChargeListInfoDes().setVisibility(8);
            return;
        }
        getChargeListInfoDes().setVisibility(0);
        getChargeListInfoDes().removeAllViews();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, ScreenUtil.getInstance().dip2px(4), 0);
        int size = c6662d.m33564q().size();
        for (int i10 = 0; i10 < size; i10++) {
            TextView textView = new TextView(getContext());
            textView.setText(c6662d.m33564q().get(i10).m22141b());
            textView.setGravity(17);
            textView.setPadding(ScreenUtil.getInstance().dip2px(4), 0, ScreenUtil.getInstance().dip2px(4), 0);
            if (c6662d.m33564q().get(i10).m22140a() == 1) {
                textView.setTextAppearance(getContext(), C4662R.style.BNCommonNeHighlightLabel);
                C6663e.f31518a.m33571a((View) textView, m33692e(), C4662R.drawable.bnav_charge_highlight_bg);
            } else {
                textView.setTextAppearance(getContext(), C4662R.style.BNCommonNeNormalLabel);
                C6663e.f31518a.m33571a((View) textView, m33692e(), C4662R.drawable.bnav_charge_normal_bg);
            }
            getChargeListInfoDes().addView(textView, layoutParams);
            getChargeListInfoDes().setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m33696i(C6662d c6662d) {
        if (c6662d.m33559l().size() <= 0) {
            getChargeListInfoDetail().setVisibility(8);
            return;
        }
        for (String str : c6662d.m33559l()) {
            getChargeListInfoDetail().setVisibility(0);
            getChargeListInfoDetail().removeAllViews();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            int size = c6662d.m33559l().size();
            for (int i10 = 0; i10 < size; i10++) {
                TextView textView = new TextView(getContext());
                textView.setText(c6662d.m33559l().get(i10));
                textView.setGravity(17);
                textView.setIncludeFontPadding(false);
                textView.setTextSize(1, 12.0f);
                C6663e.f31518a.m33572a(textView, m33692e(), C4662R.color.bnav_charge_list_info_detail_color);
                getChargeListInfoDetail().addView(textView, layoutParams);
                if (i10 != c6662d.m33559l().size() - 1) {
                    View view = new View(getContext());
                    view.setBackgroundColor(Color.parseColor("#FF7A8199"));
                    view.setTag(C4662R.id.id_flow_layout_split_line, BNFlowLayout.SPLIT_LINE);
                    int iDip2px = ScreenUtil.getInstance().dip2px(4);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ScreenUtil.getInstance().dip2px(1), ScreenUtil.getInstance().dip2px(10));
                    layoutParams2.setMargins(iDip2px, ScreenUtil.getInstance().dip2px(2), iDip2px, 0);
                    getChargeListInfoDetail().addView(view, layoutParams2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m33697j(C6662d c6662d) {
        C6663e.f31518a.m33572a(getChargeListInfoLocation(), m33692e(), C4662R.color.bnav_charge_list_info_location_color);
        getChargeListInfoLocation().setText(c6662d.m33565r());
    }

    /* JADX INFO: renamed from: k */
    private final void m33698k(C6662d c6662d) {
        if (c6662d.m22367g()) {
            getChargeListDivider().setVisibility(8);
            getChargeListInfoDetail().setVisibility(0);
            getListStationContainer().setVisibility(getStationContainerVisible());
            getChargeListInfoCost().setVisibility(getChargeListInfoCost().getChildCount() > 0 ? 0 : 8);
            getChargeListInfoDes().setVisibility(getChargeListInfoDes().getChildCount() > 0 ? 0 : 8);
            if (m33688c()) {
                getChargeListGoRouteResult().setVisibility(8);
                getChargeListAddApproachImg().setVisibility(8);
                getChargeListNaviAddNodeContainer().setVisibility(0);
            } else {
                getChargeListGoRouteResult().setVisibility(0);
                getChargeListAddApproachImg().setVisibility(0);
                getChargeListNaviAddNodeContainer().setVisibility(8);
            }
        } else {
            int iMo22365e = c6662d.mo22365e();
            if (iMo22365e != 0) {
                if (iMo22365e == 1) {
                    getChargeListDivider().setVisibility(0);
                    getChargeListInfoDetail().setVisibility(0);
                    getListStationContainer().setVisibility(0);
                    getChargeListInfoCost().setVisibility(8);
                    getChargeListInfoDes().setVisibility(8);
                    if (m33688c()) {
                        getChargeListGoRouteResult().setVisibility(8);
                        getChargeListAddApproachImg().setVisibility(8);
                        getChargeListNaviAddNodeContainer().setVisibility(0);
                    } else {
                        getChargeListGoRouteResult().setVisibility(0);
                        getChargeListAddApproachImg().setVisibility(0);
                        getChargeListNaviAddNodeContainer().setVisibility(8);
                    }
                } else if (iMo22365e == 2) {
                    getChargeListDivider().setVisibility(0);
                    getChargeListInfoDetail().setVisibility(0);
                    getListStationContainer().setVisibility(8);
                    getChargeListInfoCost().setVisibility(8);
                    getChargeListInfoDes().setVisibility(8);
                    getChargeListGoRouteResult().setVisibility(8);
                    if (m33688c()) {
                        getChargeListAddApproachImg().setVisibility(8);
                        getChargeListNaviAddNodeContainer().setVisibility(0);
                    } else {
                        getChargeListAddApproachImg().setVisibility(0);
                        getChargeListNaviAddNodeContainer().setVisibility(8);
                    }
                } else if (iMo22365e == 3) {
                    getChargeListDivider().setVisibility(0);
                    getChargeListInfoDetail().setVisibility(0);
                    getListStationContainer().setVisibility(8);
                    getChargeListInfoCost().setVisibility(8);
                    getChargeListInfoDes().setVisibility(8);
                    getChargeListGoRouteResult().setVisibility(8);
                    if (m33688c()) {
                        getChargeListAddApproachImg().setVisibility(8);
                        getChargeListNaviAddNodeContainer().setVisibility(0);
                    } else {
                        getChargeListAddApproachImg().setVisibility(0);
                        getChargeListNaviAddNodeContainer().setVisibility(8);
                    }
                }
            } else if (m33690d()) {
                getChargeListDivider().setVisibility(8);
                getChargeListInfoDetail().setVisibility(0);
                getListStationContainer().setVisibility(getStationContainerVisible());
                getChargeListInfoCost().setVisibility(getChargeListInfoCost().getChildCount() > 0 ? 0 : 8);
                getChargeListInfoDes().setVisibility(getChargeListInfoDes().getChildCount() > 0 ? 0 : 8);
                getChargeListGoRouteResult().setVisibility(0);
                getChargeListAddApproachImg().setVisibility(0);
                getChargeListNaviAddNodeContainer().setVisibility(8);
            } else {
                getChargeListDivider().setVisibility(8);
                getChargeListInfoDetail().setVisibility(0);
                getChargeListInfoCost().setVisibility(8);
                getChargeListInfoDes().setVisibility(8);
                getChargeListGoRouteResult().setVisibility(8);
                if (c6662d.mo22364d() == 1) {
                    getListStationContainer().setVisibility(8);
                } else {
                    getListStationContainer().setVisibility(getListStationContainer().getChildCount() > 0 ? 0 : 4);
                }
                if (m33688c()) {
                    getChargeListAddApproachImg().setVisibility(8);
                    getChargeListNaviAddNodeContainer().setVisibility(0);
                } else {
                    getChargeListAddApproachImg().setVisibility(0);
                    getChargeListNaviAddNodeContainer().setVisibility(8);
                    getChargeListGoRouteResult().setVisibility(c6662d.mo22364d() == 1 ? 8 : 0);
                }
            }
        }
        if (m33688c()) {
            getListStationContainer().setVisibility(0);
            getChargeListInfoCost().setVisibility(8);
            getChargeListInfoDes().setVisibility(8);
        }
    }

    public final ImageView getChargeListAddApproachImg() {
        ImageView imageView = this.f31615f;
        if (imageView != null) {
            return imageView;
        }
        C15526s.m79949m("chargeListAddApproachImg");
        return null;
    }

    public final View getChargeListDivider() {
        View view = this.f31621l;
        if (view != null) {
            return view;
        }
        C15526s.m79949m("chargeListDivider");
        return null;
    }

    public final TextView getChargeListGoRouteResult() {
        TextView textView = this.f31619j;
        if (textView != null) {
            return textView;
        }
        C15526s.m79949m("chargeListGoRouteResult");
        return null;
    }

    public final BNFlowLayout getChargeListInfoCost() {
        BNFlowLayout bNFlowLayout = this.f31617h;
        if (bNFlowLayout != null) {
            return bNFlowLayout;
        }
        C15526s.m79949m("chargeListInfoCost");
        return null;
    }

    public final BNFlowLayout getChargeListInfoDes() {
        BNFlowLayout bNFlowLayout = this.f31618i;
        if (bNFlowLayout != null) {
            return bNFlowLayout;
        }
        C15526s.m79949m("chargeListInfoDes");
        return null;
    }

    public final BNFlowLayout getChargeListInfoDetail() {
        BNFlowLayout bNFlowLayout = this.f31616g;
        if (bNFlowLayout != null) {
            return bNFlowLayout;
        }
        C15526s.m79949m("chargeListInfoDetail");
        return null;
    }

    public final TextView getChargeListInfoLocation() {
        TextView textView = this.f31614e;
        if (textView != null) {
            return textView;
        }
        C15526s.m79949m("chargeListInfoLocation");
        return null;
    }

    public final RelativeLayout getChargeListItemContainer() {
        RelativeLayout relativeLayout = this.f31611b;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        C15526s.m79949m("chargeListItemContainer");
        return null;
    }

    public final TextView getChargeListNaviAddNode() {
        TextView textView = this.f31620k;
        if (textView != null) {
            return textView;
        }
        C15526s.m79949m("chargeListNaviAddNode");
        return null;
    }

    public final RelativeLayout getChargeListNaviAddNodeContainer() {
        RelativeLayout relativeLayout = this.f31612c;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        C15526s.m79949m("chargeListNaviAddNodeContainer");
        return null;
    }

    public final BNFlowLayout getListStationContainer() {
        BNFlowLayout bNFlowLayout = this.f31613d;
        if (bNFlowLayout != null) {
            return bNFlowLayout;
        }
        C15526s.m79949m("listStationContainer");
        return null;
    }

    public final int getShowFromType() {
        return this.f31610a;
    }

    public final ImageView getTagIv() {
        ImageView imageView = this.f31622m;
        if (imageView != null) {
            return imageView;
        }
        C15526s.m79949m("tagIv");
        return null;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.bnav_layout_charge_list_view_item, (ViewGroup) this, true);
        View viewFindViewById = findViewById(C4662R.id.charge_list_item_container);
        viewFindViewById.getClass();
        setChargeListItemContainer((RelativeLayout) viewFindViewById);
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_navi_add_node_container);
        viewFindViewById2.getClass();
        setChargeListNaviAddNodeContainer((RelativeLayout) viewFindViewById2);
        View viewFindViewById3 = findViewById(C4662R.id.charge_list_navi_add_node);
        viewFindViewById3.getClass();
        setChargeListNaviAddNode((TextView) viewFindViewById3);
        View viewFindViewById4 = findViewById(C4662R.id.charge_list_info_location);
        viewFindViewById4.getClass();
        setChargeListInfoLocation((TextView) viewFindViewById4);
        View viewFindViewById5 = findViewById(C4662R.id.charge_list_add_approach_img);
        viewFindViewById5.getClass();
        setChargeListAddApproachImg((ImageView) viewFindViewById5);
        View viewFindViewById6 = findViewById(C4662R.id.charge_list_info_detail);
        viewFindViewById6.getClass();
        setChargeListInfoDetail((BNFlowLayout) viewFindViewById6);
        View viewFindViewById7 = findViewById(C4662R.id.charge_list_info_station_container);
        viewFindViewById7.getClass();
        setListStationContainer((BNFlowLayout) viewFindViewById7);
        View viewFindViewById8 = findViewById(C4662R.id.charge_list_info_cost);
        viewFindViewById8.getClass();
        setChargeListInfoCost((BNFlowLayout) viewFindViewById8);
        View viewFindViewById9 = findViewById(C4662R.id.charge_list_info_des);
        viewFindViewById9.getClass();
        setChargeListInfoDes((BNFlowLayout) viewFindViewById9);
        View viewFindViewById10 = findViewById(C4662R.id.charge_list_go_route_result);
        viewFindViewById10.getClass();
        setChargeListGoRouteResult((TextView) viewFindViewById10);
        View viewFindViewById11 = findViewById(C4662R.id.charge_list_divider);
        viewFindViewById11.getClass();
        setChargeListDivider(viewFindViewById11);
        View viewFindViewById12 = findViewById(C4662R.id.tagIv);
        viewFindViewById12.getClass();
        setTagIv((ImageView) viewFindViewById12);
    }

    public final void setAddApproachNodeListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        getChargeListAddApproachImg().setOnClickListener(onClickListener);
    }

    public final void setChargeListAddApproachImg(ImageView imageView) {
        imageView.getClass();
        this.f31615f = imageView;
    }

    public final void setChargeListDivider(View view) {
        view.getClass();
        this.f31621l = view;
    }

    public final void setChargeListGoRouteResult(TextView textView) {
        textView.getClass();
        this.f31619j = textView;
    }

    public final void setChargeListInfoCost(BNFlowLayout bNFlowLayout) {
        bNFlowLayout.getClass();
        this.f31617h = bNFlowLayout;
    }

    public final void setChargeListInfoDes(BNFlowLayout bNFlowLayout) {
        bNFlowLayout.getClass();
        this.f31618i = bNFlowLayout;
    }

    public final void setChargeListInfoDetail(BNFlowLayout bNFlowLayout) {
        bNFlowLayout.getClass();
        this.f31616g = bNFlowLayout;
    }

    public final void setChargeListInfoLocation(TextView textView) {
        textView.getClass();
        this.f31614e = textView;
    }

    public final void setChargeListItemContainer(RelativeLayout relativeLayout) {
        relativeLayout.getClass();
        this.f31611b = relativeLayout;
    }

    public final void setChargeListNaviAddNode(TextView textView) {
        textView.getClass();
        this.f31620k = textView;
    }

    public final void setChargeListNaviAddNodeContainer(RelativeLayout relativeLayout) {
        relativeLayout.getClass();
        this.f31612c = relativeLayout;
    }

    public final void setItemContainerListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        getChargeListItemContainer().setOnClickListener(onClickListener);
    }

    public final void setJumpToRouteResultListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        getChargeListGoRouteResult().setOnClickListener(onClickListener);
    }

    public final void setListStationContainer(BNFlowLayout bNFlowLayout) {
        bNFlowLayout.getClass();
        this.f31613d = bNFlowLayout;
    }

    public final void setNaviAddNodeListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        getChargeListNaviAddNodeContainer().setOnClickListener(onClickListener);
    }

    public final void setShowFromType(int i10) {
        this.f31610a = i10;
    }

    public final void setTagIv(ImageView imageView) {
        imageView.getClass();
        this.f31622m = imageView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChargeListItemView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChargeListItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f31610a = 1;
        initView();
    }

    /* JADX INFO: renamed from: e */
    private final boolean m33692e() {
        return this.f31610a == 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m33699a(int i10, C6662d c6662d) {
        c6662d.getClass();
        this.f31610a = i10;
        m33691e(c6662d);
        m33697j(c6662d);
        m33696i(c6662d);
        m33689d(c6662d);
        m33694g(c6662d);
        m33695h(c6662d);
        m33698k(c6662d);
        m33687a(c6662d.m33568u(), c6662d.m22367g());
        m33693f(c6662d);
    }

    /* JADX INFO: renamed from: d */
    private final boolean m33690d() {
        return this.f31610a == 3;
    }
}
