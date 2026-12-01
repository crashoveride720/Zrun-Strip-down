package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.baidu.mapframework.widget.MProgressDialog;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.walk.InterfaceC4743a;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.module.park.C5203a;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6805f;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.utils.C7049a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNCommonProgressDialog;
import com.baidu.navisdk.pronavi.p154ui.park.bottom.C6326a;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.ugc.dialog.C6473g;
import com.baidu.navisdk.ugc.listener.InterfaceC6526b;
import com.baidu.navisdk.util.common.C7265g0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.utils.C7431a;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.m */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewOnClickListenerC6899m extends AbstractC6874h implements View.OnClickListener {

    /* JADX INFO: renamed from: c */
    private View f33049c;

    /* JADX INFO: renamed from: d */
    private TextView f33050d;

    /* JADX INFO: renamed from: e */
    private TextView f33051e;

    /* JADX INFO: renamed from: f */
    private TextView f33052f;

    /* JADX INFO: renamed from: g */
    private TextView f33053g;

    /* JADX INFO: renamed from: h */
    private ImageView f33054h;

    /* JADX INFO: renamed from: i */
    private ImageView f33055i;

    /* JADX INFO: renamed from: j */
    private ImageView f33056j;

    /* JADX INFO: renamed from: k */
    private View f33057k;

    /* JADX INFO: renamed from: l */
    private View f33058l;

    /* JADX INFO: renamed from: m */
    private View f33059m;

    /* JADX INFO: renamed from: n */
    private View f33060n;

    /* JADX INFO: renamed from: o */
    private TextView f33061o;

    /* JADX INFO: renamed from: p */
    private View f33062p;

    /* JADX INFO: renamed from: q */
    private String f33063q;

    /* JADX INFO: renamed from: r */
    private C5203a f33064r;

    /* JADX INFO: renamed from: s */
    private InterfaceC6526b f33065s;

    /* JADX INFO: renamed from: u */
    private boolean f33067u;

    /* JADX INFO: renamed from: v */
    private boolean f33068v;

    /* JADX INFO: renamed from: w */
    private boolean f33069w;

    /* JADX INFO: renamed from: x */
    private BNCommonProgressDialog f33070x;

    /* JADX INFO: renamed from: z */
    private final AbstractRunnableC7425b f33072z;

    /* JADX INFO: renamed from: t */
    private int f33066t = -1;

    /* JADX INFO: renamed from: y */
    private final AbstractRunnableC7425b f33071y = new e();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.m$b */
    public static final class b implements InterfaceC4743a.a {
        public b(ViewOnClickListenerC6899m viewOnClickListenerC6899m) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.m$d */
    public static final class d extends AbstractRunnableC7425b {
        public d() {
            super("ace_drc_cl");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            MProgressDialog.dismiss();
            C6784b.m34169g0().m34188R();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.m$e */
    public static final class e extends AbstractRunnableC7425b {
        public e() {
            super("ace_drc_l");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            ViewOnClickListenerC6899m.this.m35978z();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.m$f */
    public static final class f implements C6326a.a {
        @Override // com.baidu.navisdk.pronavi.p154ui.park.bottom.C6326a.a
        /* JADX INFO: renamed from: a */
        public void mo30806a(int i10, String str, Throwable th2) {
            C6326a.a.C21527a.m30807a(this, i10, str, th2);
            MProgressDialog.dismiss();
            TipTool.toast("保存失败，请稍后再试");
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.park.bottom.C6326a.a
        public void onStart() {
            Activity activityM34220c = C6784b.m34169g0().m34220c();
            if (activityM34220c != null) {
                MProgressDialog.show((FragmentActivity) activityM34220c, (String) null, "加载中", (DialogInterface.OnCancelListener) null);
            } else {
                C3582i.m15514a("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            }
        }

        @Override // com.baidu.navisdk.pronavi.p154ui.park.bottom.C6326a.a
        public void onSuccess() {
            MProgressDialog.dismiss();
            C6784b.m34169g0().m34219b0();
            TipTool.toast("已保存车辆位置");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.m$g */
    public static final class g extends AbstractRunnableC7425b {
        public g() {
            super("drc_s");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            int iDip2px = ScreenUtil.getInstance().dip2px(20);
            if (1 == C5255k.f25691a) {
                C6378a c6378a = C6378a.f29433a;
                int iM31101e = c6378a.m31101e() - iDip2px;
                int statusBarHeightFullScreen = ScreenUtil.getInstance().getStatusBarHeightFullScreen(ViewOnClickListenerC6899m.this.f32822b) + iDip2px;
                int iM31099d = c6378a.m31099d();
                View view = ViewOnClickListenerC6899m.this.f33049c;
                view.getClass();
                BNMapController.getInstance().setMapShowScreenRect(iDip2px, statusBarHeightFullScreen, iM31101e, (iM31099d - view.getHeight()) - iDip2px);
            } else {
                BNMapController.getInstance().setMapShowScreenRect(iDip2px, iDip2px, C6828x.m34987a().m35362x() - iDip2px, C7049a.f34325a.m37568a() - iDip2px);
            }
            BNMapController.getInstance().resetRouteDetailIndex(false);
        }
    }

    static {
        new a(null);
    }

    public ViewOnClickListenerC6899m(C5203a c5203a, boolean z10) {
        d dVar = new d();
        this.f33072z = dVar;
        this.f32821a = ARPMessageType.MSG_TYPE_MUSIC_RESET_RES;
        boolean zM21082m0 = C4666b.m21082m0();
        this.f33068v = zM21082m0;
        this.f33064r = c5203a;
        this.f33067u = z10 && zM21082m0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("initView mShowNotSaveBtn = ");
            sb2.append(this.f33067u);
            sb2.append(", saveParkListData -> ");
            C5203a c5203a2 = this.f33064r;
            sb2.append(c5203a2 != null ? c5203a2.toString() : null);
            sb2.append(", userIsLogin = ");
            sb2.append(this.f33068v);
            enumC7268i.m38122e("RGMMDestRecommendCard", sb2.toString());
        }
        m35981l();
        m35976x();
        m35975w();
        m35974v();
        m35965m();
        C7424a.m39134a((AbstractRunnableC7425b) dVar, 20000L);
    }

    /* JADX INFO: renamed from: A */
    private final void m35951A() {
        C5203a c5203a = this.f33064r;
        if (c5203a == null || c5203a.m24625f() == null) {
            ImageView imageView = this.f33056j;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.f33054h;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            ImageView imageView3 = this.f33055i;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(8);
            return;
        }
        ImageView imageView4 = this.f33054h;
        if (imageView4 != null) {
            C5203a c5203a2 = this.f33064r;
            c5203a2.getClass();
            imageView4.setImageBitmap(c5203a2.m24625f());
            imageView4.setVisibility(0);
            ImageView imageView5 = this.f33055i;
            if (imageView5 != null) {
                imageView5.setVisibility(0);
            }
            ImageView imageView6 = this.f33056j;
            if (imageView6 == null) {
                return;
            }
            imageView6.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: B */
    private final void m35952B() {
        C7424a.m39130a(this.f33072z);
    }

    /* JADX INFO: renamed from: a */
    private final void m35954a(C5203a c5203a) {
        if (c5203a == null) {
            return;
        }
        this.f33064r = c5203a;
        SpannableString spannableString = new SpannableString(TextUtils.isEmpty(c5203a.m24622c()) ? c5203a.m24617a() : c5203a.m24622c());
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#3377FF")), 0, spannableString.length(), 0);
        TextView textView = this.f33050d;
        if (textView != null) {
            textView.setText(this.f33067u ? "是否保存车在" : "已保存车在");
        }
        TextView textView2 = this.f33050d;
        if (textView2 != null) {
            textView2.append(spannableString);
        }
        TextView textView3 = this.f33050d;
        if (textView3 != null) {
            textView3.append("附近");
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m35960b(C5203a c5203a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDestRecommendCard", "showRecommendPoi : recommendStallNode: " + c5203a);
        }
        if (c5203a == null || !c5203a.m24633n()) {
            return;
        }
        BNDynamicOverlay dynamicOverlay = BNMapController.getDynamicOverlay();
        dynamicOverlay.clear(BNDynamicOverlay.Key.ACE_CUR_STALL_BUBBLE);
        C4873b c4873b = new C4873b();
        c4873b.m22042b(1620);
        c4873b.m22040a(TextUtils.isEmpty(c5203a.m24622c()) ? c5203a.m24617a() : c5203a.m24622c());
        c4873b.m22037a(new C7505c(c5203a.m24631l(), c5203a.m24629j()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(c4873b);
        dynamicOverlay.setDataSet(BNDynamicOverlay.Key.ACE_CUR_STALL_BUBBLE, (List<C4873b>) arrayList);
        dynamicOverlay.showAll(BNDynamicOverlay.Key.ACE_CUR_STALL_BUBBLE);
    }

    /* JADX INFO: renamed from: m */
    private final void m35965m() {
        RoutePlanNode routePlanNodeM34439c = C6805f.f32242a.m34439c();
        if (routePlanNodeM34439c == null) {
            return;
        }
        m35979a();
        int iM20989a = C4666b.m20989a(C7286r.m38259a(routePlanNodeM34439c.getGeoPoint()), routePlanNodeM34439c.getUID(), routePlanNodeM34439c.getName(), new b(this));
        this.f33066t = iM20989a;
        if (iM20989a == -1) {
            TipTool.toast(UIMsg.UI_TIP_DEFAULT_SERVER_ERROR);
            m35980b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final void m35966n() {
        C6473g.m31595e().m31606c();
    }

    /* JADX INFO: renamed from: o */
    private final C5203a m35967o() {
        C5203a c5203aM24616c = C5203a.m24616c(C4666b.m21091v());
        if (c5203aM24616c != null && c5203aM24616c.m24633n()) {
            this.f33064r = c5203aM24616c;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("getSaveParkData-->saveParkListData:");
                C5203a c5203a = this.f33064r;
                sb2.append(c5203a != null ? c5203a.toString() : null);
                enumC7268i.m38122e("RGMMDestRecommendCard", sb2.toString());
            }
        }
        return this.f33064r;
    }

    /* JADX INFO: renamed from: p */
    private final int m35968p() {
        C4906l c4906lM38704a = C7365g.m38703j().m38704a();
        RoutePlanNode routePlanNodeM34439c = C6805f.f32242a.m34439c();
        if (routePlanNodeM34439c != null && routePlanNodeM34439c.getLatitudeE6() != 0 && routePlanNodeM34439c.getLongitudeE6() != 0 && c4906lM38704a != null) {
            double d10 = c4906lM38704a.f23359b;
            if (d10 != -1.0d) {
                double d11 = c4906lM38704a.f23358a;
                if (d11 != -1.0d) {
                    double d12 = ComplexPt.TEN_THOUSAND;
                    double dM38208a = C7283p0.m38208a(d10 * d12, d11 * d12, routePlanNodeM34439c.getLongitudeE6(), routePlanNodeM34439c.getLatitudeE6());
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGMMDestRecommendCard", "getSphereDisFromCurPoint2RpNodeEnd,sphereDist: " + dM38208a);
                    }
                    return (int) dM38208a;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    private final void m35969q() {
        Activity activityM34220c = C6784b.m34169g0().m34220c();
        if (activityM34220c != null) {
            C6473g.m31595e().m31598a(activityM34220c, 1, this.f33065s, 5);
        }
    }

    /* JADX INFO: renamed from: r */
    private final void m35970r() {
        C5203a c5203a = this.f33064r;
        if (c5203a == null) {
            return;
        }
        c5203a.m24618a((Bitmap) null);
        m35951A();
    }

    /* JADX INFO: renamed from: s */
    private final void m35971s() {
        C5203a c5203a = this.f33064r;
        if (c5203a == null || TextUtils.isEmpty(c5203a.m24624e())) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        C5203a c5203a2 = this.f33064r;
        c5203a2.getClass();
        String strM24624e = c5203a2.m24624e();
        strM24624e.getClass();
        arrayList.add(strM24624e);
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("img_url_list", arrayList);
        C4666b.m21004a(bundle);
    }

    /* JADX INFO: renamed from: t */
    private final void m35972t() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDestRecommendCard", "hideCurStallPoi---");
        }
        BNMapController.getDynamicOverlay().hideAll(BNDynamicOverlay.Key.ACE_CUR_STALL_BUBBLE);
    }

    /* JADX INFO: renamed from: u */
    private final void m35973u() {
        if (this.f33065s == null) {
            this.f33065s = new c();
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m35974v() {
        C4666b.m21023b();
        BNMapController.getInstance().setPreFinishStatus(true);
        BNMapController.getInstance().clearLayer(8);
        BNMapController.getInstance().showLayer(8, false);
        BNRouteGuider.getInstance().removeRoute(0);
    }

    /* JADX INFO: renamed from: w */
    private final void m35975w() {
        boolean z10 = this.f33067u && this.f33064r != null;
        m35962b(this.f33064r != null && this.f33068v);
        View view = this.f33058l;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
        TextView textView = this.f33061o;
        if (textView != null) {
            textView.setText(z10 ? "保存并结束导航" : "结束导航");
        }
        TextView textView2 = this.f33051e;
        if (textView2 != null) {
            textView2.setVisibility(z10 ? 0 : 8);
        }
        TextView textView3 = this.f33051e;
        if (textView3 != null) {
            textView3.setText(z10 ? "是否保存车辆位置？" : "");
        }
        m35960b(this.f33064r);
        RoutePlanNode routePlanNodeM34439c = C6805f.f32242a.m34439c();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDestRecommendCard", "initView endNode = " + routePlanNodeM34439c);
        }
        View view2 = this.f33059m;
        view2.getClass();
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            return;
        }
        ((LinearLayout.LayoutParams) layoutParams).topMargin = -C7080b.m37804d(C4662R.dimen.navi_dimens_14dp);
        if (routePlanNodeM34439c != null) {
            if (this.f33052f != null && !TextUtils.isEmpty(routePlanNodeM34439c.getName())) {
                TextView textView4 = this.f33052f;
                textView4.getClass();
                textView4.setText(routePlanNodeM34439c.getName());
            }
            View view3 = this.f33059m;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            C7411b.m39083r().m39087a("38.0.21.1479", null, null, null);
        } else {
            View view4 = this.f33059m;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        m35954a(this.f33064r);
    }

    /* JADX INFO: renamed from: x */
    private final void m35976x() {
        View view = this.f33062p;
        if (view != null) {
            view.setOnClickListener(this);
        }
        View view2 = this.f33049c;
        view2.getClass();
        View viewFindViewById = view2.findViewById(C4662R.id.bnav_walk_navi);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        TextView textView = this.f33061o;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = this.f33055i;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        View view3 = this.f33057k;
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        View view4 = this.f33058l;
        if (view4 != null) {
            view4.setOnClickListener(this);
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m35977y() {
        int iM35968p = m35968p();
        TextView textView = this.f33053g;
        if (iM35968p == -1) {
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (textView != null) {
            textView.setText("步行" + iM35968p + (char) 31859);
        }
        TextView textView2 = this.f33053g;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final void m35978z() {
        if (this.f33070x == null) {
            Activity activityM34220c = C6784b.m34169g0().m34220c();
            if (activityM34220c == null || activityM34220c.isFinishing()) {
                return;
            }
            BNCommonProgressDialog bNCommonProgressDialog = new BNCommonProgressDialog(activityM34220c);
            this.f33070x = bNCommonProgressDialog;
            bNCommonProgressDialog.setMessage("路线规划中...");
            BNCommonProgressDialog bNCommonProgressDialog2 = this.f33070x;
            bNCommonProgressDialog2.getClass();
            bNCommonProgressDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.baidu.navisdk.ui.routeguide.mapmode.subview.i0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ViewOnClickListenerC6899m.m35956a(this.f32974a, dialogInterface);
                }
            });
        }
        BNCommonProgressDialog bNCommonProgressDialog3 = this.f33070x;
        if (bNCommonProgressDialog3 != null) {
            bNCommonProgressDialog3.show();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: d */
    public RelativeLayout.LayoutParams mo35432d() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (C6828x.m34987a().m35163G0()) {
            layoutParams.setMargins(0, 0, 0, 0);
        } else {
            layoutParams.setMargins(C6828x.m34987a().m35362x(), 0, 0, 0);
        }
        layoutParams.addRule(12);
        return layoutParams;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: e */
    public View mo35433e() {
        View view = this.f33049c;
        view.getClass();
        return view;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: h */
    public void mo35434h() {
        C4666b.m21023b();
        BNMapController.getInstance().setRedLineRender(BNCommSettingManager.getInstance().getShowCarLogoToEnd());
        m35972t();
        this.f33070x = null;
        m35952B();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
        C6821q.m34723c().m34730b();
        BNMapController.getInstance().setMap2DLook(false);
        C4666b.m21023b();
        BNMapController.getInstance().setRedLineRender(BNCommSettingManager.getInstance().getShowCarLogoToEnd());
        this.f33070x = null;
        m35972t();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        if (this.f33049c != null) {
            Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 600L);
            View view = this.f33049c;
            view.getClass();
            view.startAnimation(animationM39143a);
        }
        C7424a.m39137c(new g());
        BNMapController.getInstance().setCarLogoOffsetXY(0, 0, true);
    }

    /* JADX INFO: renamed from: l */
    public final void m35981l() {
        View viewM37781a = C7080b.m37781a(C4665a.m20958c().m20959a(), C4662R.layout.nsdk_layout_rg_ace_dest_recommend_card);
        this.f33049c = viewM37781a;
        viewM37781a.getClass();
        this.f33050d = (TextView) viewM37781a.findViewById(C4662R.id.bnav_stall_title);
        View view = this.f33049c;
        view.getClass();
        this.f33051e = (TextView) view.findViewById(C4662R.id.bnav_stall_save_time);
        View view2 = this.f33049c;
        view2.getClass();
        this.f33054h = (ImageView) view2.findViewById(C4662R.id.bnav_stall_photo);
        View view3 = this.f33049c;
        view3.getClass();
        this.f33052f = (TextView) view3.findViewById(C4662R.id.bnav_recommend_title);
        View view4 = this.f33049c;
        view4.getClass();
        this.f33053g = (TextView) view4.findViewById(C4662R.id.bnav_recommend_desc);
        View view5 = this.f33049c;
        view5.getClass();
        this.f33055i = (ImageView) view5.findViewById(C4662R.id.bnav_remove_stall_photo);
        View view6 = this.f33049c;
        view6.getClass();
        this.f33056j = (ImageView) view6.findViewById(C4662R.id.save_park_null_icon);
        View view7 = this.f33049c;
        view7.getClass();
        this.f33057k = view7.findViewById(C4662R.id.save_park_icon_container);
        View view8 = this.f33049c;
        view8.getClass();
        this.f33058l = view8.findViewById(C4662R.id.bnav_not_save);
        View view9 = this.f33049c;
        view9.getClass();
        this.f33059m = view9.findViewById(C4662R.id.topContainer);
        View view10 = this.f33049c;
        view10.getClass();
        this.f33060n = view10.findViewById(C4662R.id.bottomContainer);
        View view11 = this.f33049c;
        view11.getClass();
        this.f33061o = (TextView) view11.findViewById(C4662R.id.bnav_quit_navi_container);
        View view12 = this.f33049c;
        view12.getClass();
        this.f33062p = view12.findViewById(C4662R.id.bnav_refresh_stall);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C5203a c5203a;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = C4662R.id.bnav_refresh_stall;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDestRecommendCard", "刷新当前位置");
            }
            C7411b.m39083r().m39087a("38.0.21.1478", null, null, null);
            this.f33069w = true;
            m35967o();
            m35954a(this.f33064r);
            m35960b(this.f33064r);
            return;
        }
        int i11 = C4662R.id.bnav_remove_stall_photo;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            m35970r();
            return;
        }
        int i12 = C4662R.id.bnav_walk_navi;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGMMDestRecommendCard", "步行导航");
            }
            C7411b.m39083r().m39087a("38.0.21.1480", null, null, null);
            RoutePlanNode routePlanNodeM34439c = C6805f.f32242a.m34439c();
            if (routePlanNodeM34439c == null) {
                return;
            }
            C7505c c7505cM38259a = C7286r.m38259a(routePlanNodeM34439c.getGeoPoint());
            Bundle bundle = new Bundle();
            bundle.putInt("x", c7505cM38259a.m39801c());
            bundle.putInt("y", c7505cM38259a.m39802d());
            bundle.putString("uid", routePlanNodeM34439c.getUID());
            bundle.putString("name", routePlanNodeM34439c.getName());
            C6784b.m34169g0().m34202a(2, false, bundle);
            return;
        }
        int i13 = C4662R.id.bnav_not_save;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGMMDestRecommendCard", "DestRemind 不保存 ->");
            }
            C6784b.m34169g0().m34219b0();
            return;
        }
        int i14 = C4662R.id.bnav_quit_navi_container;
        if (numValueOf != null && numValueOf.intValue() == i14) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGMMDestRecommendCard", "DestRemind 结束导航 ->");
            }
            if (this.f33067u) {
                C7411b.m39083r().m39087a("38.0.21.1482", null, null, null);
            } else {
                C7411b.m39083r().m39087a("38.0.21.1481", null, null, null);
            }
            if ((this.f33067u || this.f33069w) && (c5203a = this.f33064r) != null && this.f33068v) {
                C6326a.f29227a.m30805a(c5203a, new f());
                return;
            } else {
                C6784b.m34169g0().m34219b0();
                return;
            }
        }
        int i15 = C4662R.id.save_park_icon_container;
        if (numValueOf != null && numValueOf.intValue() == i15) {
            ImageView imageView = this.f33056j;
            if (imageView != null && imageView.getVisibility() == 0) {
                m35973u();
                m35969q();
                return;
            }
            ImageView imageView2 = this.f33055i;
            if (imageView2 == null || imageView2.getVisibility() != 0) {
                return;
            }
            m35971s();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.m$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.m$c */
    public static final class c implements InterfaceC6526b {
        public c() {
        }

        @Override // com.baidu.navisdk.ugc.listener.InterfaceC6526b
        /* JADX INFO: renamed from: a */
        public void mo32129a(C7265g0.a aVar) {
            if (aVar == null) {
                return;
            }
            ViewOnClickListenerC6899m.this.f33063q = aVar.f34714a;
            C5203a c5203a = ViewOnClickListenerC6899m.this.f33064r;
            if (c5203a != null) {
                c5203a.m24619a(aVar.f34714a);
                c5203a.m24618a(aVar.f34715b);
            }
            ViewOnClickListenerC6899m viewOnClickListenerC6899m = ViewOnClickListenerC6899m.this;
            Bitmap bitmap = aVar.f34715b;
            bitmap.getClass();
            viewOnClickListenerC6899m.m35953a(bitmap);
            ViewOnClickListenerC6899m.this.m35966n();
        }

        @Override // com.baidu.navisdk.ugc.listener.InterfaceC6526b
        /* JADX INFO: renamed from: a */
        public void mo32130a(String str) {
            str.getClass();
            ViewOnClickListenerC6899m.this.m35966n();
            ViewOnClickListenerC6899m.this.f33063q = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m35953a(Bitmap bitmap) {
        if (this.f33064r == null) {
            this.f33064r = new C5203a();
        }
        C5203a c5203a = this.f33064r;
        c5203a.getClass();
        c5203a.m24618a(bitmap);
        m35951A();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: a */
    public void mo35431a(boolean z10) {
        super.mo35431a(z10);
        TextView textView = this.f33050d;
        if (textView != null) {
            C7080b.m37791a(textView, C4662R.color.nsdk_ace_dest_recommend_text);
        }
        TextView textView2 = this.f33051e;
        if (textView2 != null) {
            C7080b.m37791a(textView2, C4662R.color.nsdk_ace_dest_recommend_text);
        }
        TextView textView3 = this.f33053g;
        if (textView3 != null) {
            C7080b.m37791a(textView3, C4662R.color.nsdk_ace_dest_walk_desc_text);
        }
        TextView textView4 = this.f33052f;
        if (textView4 != null) {
            C7080b.m37791a(textView4, C4662R.color.nsdk_ace_dest_recommend_text);
        }
        View view = this.f33059m;
        if (view != null) {
            C7080b.m37787a(view, C4662R.drawable.bnav_bg_ace_dest_card_top);
        }
        View view2 = this.f33060n;
        if (view2 != null) {
            C7080b.m37787a(view2, C4662R.drawable.bnav_bg_ace_dest_card_bottom);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m35956a(ViewOnClickListenerC6899m viewOnClickListenerC6899m, DialogInterface dialogInterface) {
        viewOnClickListenerC6899m.getClass();
        int i10 = viewOnClickListenerC6899m.f33066t;
        if (i10 != -1) {
            C4666b.m21024b(i10);
            viewOnClickListenerC6899m.f33066t = -1;
        }
        viewOnClickListenerC6899m.m35977y();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m35979a() {
        if (!C6784b.m34169g0().m34178H()) {
            C7424a.m39134a(this.f33071y, 300L);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m35980b() {
        C7424a.m39130a(this.f33071y);
        BNCommonProgressDialog bNCommonProgressDialog = this.f33070x;
        if (bNCommonProgressDialog != null) {
            bNCommonProgressDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m35962b(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDestRecommendCard", "setCurStallInfoVisibility showStallInfo = " + z10);
        }
        int i10 = z10 ? 0 : 8;
        TextView textView = this.f33050d;
        if (textView != null) {
            textView.setVisibility(i10);
        }
        TextView textView2 = this.f33051e;
        if (textView2 != null) {
            textView2.setVisibility(i10);
        }
        View view = this.f33062p;
        if (view != null) {
            view.setVisibility(i10);
        }
        if (i10 == 8) {
            View view2 = this.f33058l;
            if (view2 != null) {
                view2.setVisibility(i10);
            }
            TextView textView3 = this.f33061o;
            if (textView3 == null) {
                return;
            }
            textView3.setText("结束导航");
        }
    }
}
