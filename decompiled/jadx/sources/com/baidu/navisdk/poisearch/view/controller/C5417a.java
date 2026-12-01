package com.baidu.navisdk.poisearch.view.controller;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.baidunavis.maplayer.C3587d;
import com.baidu.baidunavis.maplayer.C3588e;
import com.baidu.baidunavis.maplayer.InterfaceC3592i;
import com.baidu.entity.p068pb.Cars;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.poisearch.view.RouteCarPopup;
import com.baidu.navisdk.poisearch.view.model.C5419a;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.poisearch.view.controller.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5417a {

    /* JADX INFO: renamed from: c */
    private long f26444c;

    /* JADX INFO: renamed from: d */
    private C3587d f26445d;

    /* JADX INFO: renamed from: e */
    private b f26446e;

    /* JADX INFO: renamed from: a */
    private final C5419a f26442a = new C5419a();

    /* JADX INFO: renamed from: b */
    private C5419a f26443b = new C5419a();

    /* JADX INFO: renamed from: f */
    private final AbstractC7421f<String, String> f26447f = new a(this, "mHideRouteNearbySearchOverlay-BNRouteResultBubbleController", null);

    /* JADX INFO: renamed from: com.baidu.navisdk.poisearch.view.controller.a$a */
    public class a extends AbstractC7421f<String, String> {
        public a(C5417a c5417a, String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C3588e.m15545k().m15565g();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.poisearch.view.controller.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean m26107a();
    }

    /* JADX INFO: renamed from: f */
    private void m26096f() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f26447f, false);
        C7418c.m39119a().mo39124a(this.f26447f, new C7420e(99, 0), 300L);
    }

    /* JADX INFO: renamed from: a */
    public void m26101a(Context context, C5419a c5419a, boolean z10, String str, String str2, int i10, InterfaceC3592i interfaceC3592i, int i11, boolean z11) {
        if (LogUtil.LOGGABLE) {
            if (c5419a == null || c5419a.m26111b() == null) {
                TipTool.onCreateToastDialog(context, "ApproachPoint or approachPoint.point is null!!!");
            } else {
                Bundle bundleM38261b = C7286r.m38261b(c5419a.m26111b().m39801c(), c5419a.m26111b().m39802d());
                GeoPoint geoPoint = new GeoPoint();
                geoPoint.setLongitudeE6(bundleM38261b.getInt("LLx"));
                geoPoint.setLatitudeE6(bundleM38261b.getInt("LLy"));
                C5119a c5119aM23664a = EnumC5120b.INSTANCE.m23664a(c5419a.m26108a(), geoPoint);
                if (c5119aM23664a != null) {
                    TipTool.onCreateToastDialog(context, "category is " + c5119aM23664a.m23646b() + ", brandName is " + c5119aM23664a.m23644a());
                }
            }
        }
        LogUtil.m37974e("BNRouteResultBubbleController", "showRouteNearbySearchPopup ");
        int i12 = 0;
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f26447f, false);
        this.f26443b = null;
        RouteCarPopup routeCarPopup = new RouteCarPopup(context);
        routeCarPopup.setPoiName(c5419a.m26108a());
        routeCarPopup.setPoiInfo(str);
        routeCarPopup.setShopOpenTime(str2);
        routeCarPopup.setPinPlaceholderHeight(i10);
        if (z10) {
            routeCarPopup.m26092a("途经点", context.getResources().getColor(C4662R.color.nsdk_route_nearby_add_color));
            routeCarPopup.setRightBtnDrawable(C4662R.drawable.nsdk_drawable_route_result_nearby_search_add_viapoint);
            routeCarPopup.setRightBtnBackgroundDrawable(C4662R.drawable.nsdk_drawable_route_result_dest_pop_bg_right_blue);
        } else {
            routeCarPopup.m26092a("删除", context.getResources().getColor(C4662R.color.nsdk_route_nearby_del_color));
            routeCarPopup.setRightBtnDrawable(C4662R.drawable.nsdk_drawable_route_result_nearby_search_del_viapoint);
            routeCarPopup.setRightBtnBackgroundDrawable(C4662R.drawable.nsdk_drawable_route_result_dest_pop_bg_right_red);
            i12 = 1;
        }
        m26098a(context, routeCarPopup, c5419a, interfaceC3592i, i11, z11, i12);
        C3584a.m15515h().m15519a(c5419a.m26111b().m39793a(), c5419a.m26111b().m39798b(), 300);
    }

    /* JADX INFO: renamed from: b */
    public C3587d m26103b() {
        return this.f26445d;
    }

    /* JADX INFO: renamed from: c */
    public C5419a m26104c() {
        return this.f26443b;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<C3587d> m26105d() {
        Cars carsM22499d = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22499d();
        ArrayList arrayList = new ArrayList();
        if (carsM22499d != null && carsM22499d.hasOption() && carsM22499d.getOption().getEndCount() > 1) {
            List<Cars.Option.End> endList = carsM22499d.getOption().getEndList();
            for (int i10 = 0; i10 < endList.size() - 1; i10++) {
                arrayList.add(new C7505c(m26094a(endList.get(i10).getSptList())));
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        ArrayList<C3587d> arrayList2 = new ArrayList<>();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            C3587d c3587d = new C3587d((C7505c) arrayList.get(i11), "throughNode", "");
            c3587d.m15538a(C7080b.m37806f(C4662R.drawable.nsdk_drawable_route_result_icon_through_node));
            arrayList2.add(c3587d);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: e */
    public void m26106e() {
        if (!m26095a(300L)) {
            C3588e.m15545k().m15565g();
        } else {
            LogUtil.m37974e("BNRouteResultBubbleController", "hideRouteNearbySearchItemizedOverlay --> duplicate execute!!!");
            m26096f();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m26099a(Context context, C5419a c5419a, boolean z10, InterfaceC3592i interfaceC3592i, int i10) {
        m26101a(context, c5419a, z10, null, null, ScreenUtil.getInstance().dip2px(56), interfaceC3592i, i10, false);
    }

    /* JADX INFO: renamed from: a */
    public void m26100a(Context context, C5419a c5419a, boolean z10, InterfaceC3592i interfaceC3592i, int i10, boolean z11) {
        m26099a(context, c5419a, z10, interfaceC3592i, i10);
        if (z11) {
            this.f26443b = c5419a;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m26102a(C3587d c3587d) {
        if (c3587d != null) {
            c3587d.m15538a(C7089k.m37845a(C7080b.m37806f(C4662R.drawable.nsdk_drawable_route_result_regeo_poiont), 1.0f));
        }
        this.f26445d = c3587d;
    }

    /* JADX INFO: renamed from: a */
    private C3587d m26093a(RouteCarPopup routeCarPopup, C5419a c5419a) {
        C7505c c7505cM15549a = C3588e.m15545k().m15549a(new C7505c(c5419a.m26111b().m39793a(), c5419a.m26111b().m39798b()));
        C3587d c3587d = new C3587d(C3588e.m15545k().m15548a(c7505cM15549a.m39801c(), c7505cM15549a.m39802d()), c5419a.m26108a(), "");
        c3587d.m15536a(0.5f, 1.0f);
        routeCarPopup.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        routeCarPopup.layout(0, 0, routeCarPopup.getMeasuredWidth(), routeCarPopup.getMeasuredHeight());
        routeCarPopup.buildDrawingCache();
        Bitmap drawingCache = routeCarPopup.getDrawingCache();
        c3587d.m15539a(routeCarPopup.getLeftContentSizeBundle());
        c3587d.m15539a(routeCarPopup.getRightContentSizeBundle());
        if (drawingCache == null) {
            return null;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(drawingCache);
        routeCarPopup.setDrawingCacheEnabled(false);
        c3587d.m15538a(bitmapDrawable);
        return c3587d;
    }

    /* JADX INFO: renamed from: a */
    public void m26098a(Context context, RouteCarPopup routeCarPopup, C5419a c5419a, InterfaceC3592i interfaceC3592i, int i10, boolean z10, int i11) {
        b bVar = this.f26446e;
        ArrayList<C3587d> arrayListM26105d = (bVar == null || !bVar.m26107a()) ? null : m26105d();
        C3587d c3587dM26093a = m26093a(routeCarPopup, c5419a);
        if (c3587dM26093a == null) {
            return;
        }
        if (i10 == 1) {
            c3587dM26093a.m15536a(0.5f, 0.85f);
        } else if (i10 == 2) {
            c3587dM26093a.m15536a(0.5f, 0.7f);
        } else if (i10 == 3) {
            c3587dM26093a.m15536a(0.5f, 0.9f);
        } else if (i10 == 4) {
            c3587dM26093a.m15537a(1);
        } else if (i10 == 5) {
            c3587dM26093a.m15536a(0.5f, 0.7f);
        }
        if (arrayListM26105d == null) {
            arrayListM26105d = new ArrayList<>();
        }
        Drawable drawable = (i11 == 0 || i11 == 1) ? context.getResources().getDrawable(C4662R.drawable.nsdk_drawable_route_result_regeo_poiont) : null;
        arrayListM26105d.add(c3587dM26093a);
        C3587d c3587dM26103b = m26103b();
        if (c3587dM26103b != null) {
            arrayListM26105d.add(c3587dM26103b);
        }
        C3588e.m15545k().m15551a(drawable, arrayListM26105d, interfaceC3592i, z10);
    }

    /* JADX INFO: renamed from: a */
    private boolean m26095a(long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j11 = jElapsedRealtime - this.f26444c;
        if (0 < j11 && j11 < j10) {
            return true;
        }
        this.f26444c = jElapsedRealtime;
        return false;
    }

    /* JADX INFO: renamed from: a */
    public C5419a m26097a() {
        return this.f26442a;
    }

    /* JADX INFO: renamed from: a */
    private C7505c m26094a(List<? extends Number> list) {
        if (list != null && list.size() >= 2) {
            return new C7505c(list.get(0).doubleValue(), list.get(1).doubleValue());
        }
        return new C7505c();
    }
}
