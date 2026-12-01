package com.zijun.baidu.p263ui.navigation;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.walknavi.WalkNavigateHelper;
import com.baidu.mapapi.walknavi.adapter.IWNaviStatusListener;
import com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener;
import com.baidu.mapapi.walknavi.model.IWRouteIconInfo;
import com.baidu.mapapi.walknavi.model.RouteGuideKind;
import com.baidu.mapapi.walknavi.model.WalkNaviDisplayOption;
import com.baidu.mapapi.walknavi.model.WalkSimpleMapInfo;
import com.baidu.platform.comapi.walknavi.WalkNaviModeSwitchListener;
import com.zijun.baidu.base.NavBarInsetKt;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p269d.ActivityC12919j;
import p583qj.C17709h;
import p610rk.C18160i;
import p610rk.InterfaceC18152a;
import p610rk.InterfaceC18159h;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public final class WNaviGuideActivity extends ActivityC12919j implements InterfaceC18159h {
    private final InterfaceC18152a deviceNavController = (InterfaceC18152a) C17709h.m86337d(InterfaceC18152a.class, new Object[0]);
    private MapView mapView;
    private WalkNavigateHelper naviHelper;

    /* JADX INFO: Access modifiers changed from: private */
    public final int convertTimeToMinutes(String str) {
        Integer numM93802v;
        Matcher matcher = Pattern.compile("(\\d+)\\s*(小时|天|分)").matcher(str);
        int i10 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (strGroup != null && (numM93802v = C19604b0.m93802v(strGroup)) != null) {
                int iIntValue = numM93802v.intValue();
                String strGroup2 = matcher.group(2);
                if (strGroup2 != null) {
                    int iHashCode = strGroup2.hashCode();
                    if (iHashCode != 20998) {
                        if (iHashCode != 22825) {
                            if (iHashCode == 756679 && strGroup2.equals("小时")) {
                                iIntValue *= 60;
                                i10 += iIntValue;
                            }
                        } else if (strGroup2.equals("天")) {
                            iIntValue *= 1440;
                            i10 += iIntValue;
                        }
                    } else if (strGroup2.equals("分")) {
                        i10 += iIntValue;
                    }
                }
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: t */
    public static void m66803t(InterfaceC16567l interfaceC16567l, Bitmap bitmap) {
        interfaceC16567l.invoke(bitmap);
    }

    @Override // p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(128);
        int intExtra = getIntent().getIntExtra("navi_type", 0);
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70758a(intExtra);
        }
        int intExtra2 = getIntent().getIntExtra("navi_mode", 0);
        InterfaceC18152a interfaceC18152a2 = this.deviceNavController;
        if (interfaceC18152a2 != null) {
            interfaceC18152a2.mo70763f((byte) 1);
        }
        InterfaceC18152a interfaceC18152a3 = this.deviceNavController;
        if (interfaceC18152a3 != null) {
            interfaceC18152a3.mo70768k(intExtra2);
        }
        WalkNavigateHelper walkNavigateHelper = WalkNavigateHelper.getInstance();
        walkNavigateHelper.getClass();
        this.naviHelper = walkNavigateHelper;
        WalkNavigateHelper walkNavigateHelper2 = null;
        if (walkNavigateHelper == null) {
            C15526s.m79949m("naviHelper");
            walkNavigateHelper = null;
        }
        walkNavigateHelper.setWalkNaviDisplayOption(new WalkNaviDisplayOption().showCalorieLayoutEnable(true).showLocationImage(true));
        WalkNavigateHelper walkNavigateHelper3 = this.naviHelper;
        if (walkNavigateHelper3 == null) {
            C15526s.m79949m("naviHelper");
            walkNavigateHelper3 = null;
        }
        View viewOnCreate = walkNavigateHelper3.onCreate(this);
        if (viewOnCreate != null) {
            setContentView(viewOnCreate);
            NavBarInsetKt.applyNavBarInset(viewOnCreate);
            WalkNavigateHelper walkNavigateHelper4 = this.naviHelper;
            if (walkNavigateHelper4 == null) {
                C15526s.m79949m("naviHelper");
                walkNavigateHelper4 = null;
            }
            MapView naviMap = walkNavigateHelper4.getNaviMap();
            naviMap.getClass();
            this.mapView = naviMap;
            if (naviMap == null) {
                C15526s.m79949m("mapView");
                naviMap = null;
            }
            BaiduMap map = naviMap.getMap();
            map.getClass();
            map.setMyLocationData(NavigationViewModel.currentLocationData);
            LatLng latLng = NavigationViewModel.currentLatLng;
            if (latLng != null) {
                map.setMapStatus(MapStatusUpdateFactory.newLatLng(latLng));
                map.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(new LatLng(latLng.latitude, latLng.longitude), 40.0f));
            }
            WalkingRouteOverlay walkingRouteOverlay = new WalkingRouteOverlay(map);
            walkingRouteOverlay.setData(NavigationViewModel.currentWalkRouteLine);
            walkingRouteOverlay.addToMap();
        }
        WalkNavigateHelper walkNavigateHelper5 = this.naviHelper;
        if (walkNavigateHelper5 == null) {
            C15526s.m79949m("naviHelper");
            walkNavigateHelper5 = null;
        }
        walkNavigateHelper5.setWalkNaviStatusListener(new IWNaviStatusListener() { // from class: com.zijun.baidu.ui.navigation.WNaviGuideActivity.onCreate.2
            @Override // com.baidu.mapapi.walknavi.adapter.IWNaviStatusListener
            public void onNaviExit() {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWNaviStatusListener
            public void onWalkNaviModeChange(int i10, WalkNaviModeSwitchListener walkNaviModeSwitchListener) {
                walkNaviModeSwitchListener.getClass();
                WalkNavigateHelper walkNavigateHelper6 = WNaviGuideActivity.this.naviHelper;
                if (walkNavigateHelper6 == null) {
                    C15526s.m79949m("naviHelper");
                    walkNavigateHelper6 = null;
                }
                walkNavigateHelper6.switchWalkNaviMode(WNaviGuideActivity.this, i10, walkNaviModeSwitchListener);
            }
        });
        WalkNavigateHelper walkNavigateHelper6 = this.naviHelper;
        if (walkNavigateHelper6 == null) {
            C15526s.m79949m("naviHelper");
            walkNavigateHelper6 = null;
        }
        walkNavigateHelper6.setRouteGuidanceListener(this, new IWRouteGuidanceListener() { // from class: com.zijun.baidu.ui.navigation.WNaviGuideActivity.onCreate.3
            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onArriveDest() {
                InterfaceC18152a interfaceC18152a4 = WNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a4 != null) {
                    interfaceC18152a4.mo70759b(4);
                }
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onFinalEnd(Message message) {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onGpsStatusChange(CharSequence charSequence, Drawable drawable) {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onIndoorEnd(Message message) {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onNaviLocationUpdate() {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onReRouteComplete() {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onRemainDistanceUpdate(CharSequence charSequence) {
                String string;
                int iM93919m0;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    return;
                }
                int i10 = 0;
                if (C19614g0.m93895a0(string, "公里", false, 2, null)) {
                    int iM93919m1 = C19614g0.m93919m0(string, "公里", 0, false, 6, null);
                    if (iM93919m1 != -1) {
                        i10 = (int) (Double.parseDouble(string.substring(0, iM93919m1)) * ((double) 1000));
                    }
                } else if (C19614g0.m93895a0(string, "米", false, 2, null) && (iM93919m0 = C19614g0.m93919m0(string, "米", 0, false, 6, null)) != -1) {
                    i10 = Integer.parseInt(string.substring(0, iM93919m0));
                }
                InterfaceC18152a interfaceC18152a4 = WNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a4 != null) {
                    interfaceC18152a4.mo70766i(i10);
                }
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onRemainTimeUpdate(CharSequence charSequence) {
                String string;
                WNaviGuideActivity wNaviGuideActivity = WNaviGuideActivity.this;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    return;
                }
                int iConvertTimeToMinutes = wNaviGuideActivity.convertTimeToMinutes(string);
                InterfaceC18152a interfaceC18152a4 = WNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a4 != null) {
                    interfaceC18152a4.mo70765h(iConvertTimeToMinutes);
                }
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onRoadGuideTextUpdate(CharSequence charSequence, CharSequence charSequence2) {
                InterfaceC18152a interfaceC18152a4 = WNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a4 != null) {
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    if (charSequence2 == null) {
                        charSequence2 = "";
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append((Object) charSequence);
                    sb2.append((Object) charSequence2);
                    interfaceC18152a4.mo70767j(sb2.toString());
                }
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onRouteFarAway(CharSequence charSequence, Drawable drawable) {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onRouteGuideIconInfoUpdate(IWRouteIconInfo iWRouteIconInfo) {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onRouteGuideIconUpdate(Drawable drawable) {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onRouteGuideKind(RouteGuideKind routeGuideKind) {
                InterfaceC18152a interfaceC18152a4;
                if (routeGuideKind == null || (interfaceC18152a4 = WNaviGuideActivity.this.deviceNavController) == null) {
                    return;
                }
                interfaceC18152a4.mo70762e(routeGuideKind.ordinal());
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onRoutePlanYawing(CharSequence charSequence, Drawable drawable) {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onSimpleMapInfoUpdate(WalkSimpleMapInfo walkSimpleMapInfo) {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onVibrate() {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onRemainTimeUpdate(int i10) {
            }

            @Override // com.baidu.mapapi.walknavi.adapter.IWRouteGuidanceListener
            public void onRemainDistanceUpdate(int i10) {
            }
        });
        WalkNavigateHelper walkNavigateHelper7 = this.naviHelper;
        if (walkNavigateHelper7 == null) {
            C15526s.m79949m("naviHelper");
        } else {
            walkNavigateHelper2 = walkNavigateHelper7;
        }
        walkNavigateHelper2.startWalkNavi(this);
        C18160i.f93260a.m88474b(this);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        C18160i.f93260a.m88475c(this);
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70761d();
        }
        InterfaceC18152a interfaceC18152a2 = this.deviceNavController;
        if (interfaceC18152a2 != null) {
            interfaceC18152a2.mo70759b(3);
        }
        InterfaceC18152a interfaceC18152a3 = this.deviceNavController;
        if (interfaceC18152a3 != null) {
            interfaceC18152a3.mo70763f((byte) 0);
        }
        WalkNavigateHelper walkNavigateHelper = this.naviHelper;
        if (walkNavigateHelper == null) {
            C15526s.m79949m("naviHelper");
            walkNavigateHelper = null;
        }
        walkNavigateHelper.quit();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        WalkNavigateHelper walkNavigateHelper = this.naviHelper;
        if (walkNavigateHelper == null) {
            C15526s.m79949m("naviHelper");
            walkNavigateHelper = null;
        }
        walkNavigateHelper.pause();
    }

    @Override // android.app.Activity
    public void onResume() {
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70764g(this, this);
        }
        super.onResume();
        WalkNavigateHelper walkNavigateHelper = this.naviHelper;
        if (walkNavigateHelper == null) {
            C15526s.m79949m("naviHelper");
            walkNavigateHelper = null;
        }
        walkNavigateHelper.resume();
    }

    @Override // p610rk.InterfaceC18159h
    public void takeSnapshot(final InterfaceC16567l<? super Bitmap, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        MapView mapView = this.mapView;
        if (mapView == null) {
            interfaceC16567l.invoke(null);
            return;
        }
        if (mapView == null) {
            C15526s.m79949m("mapView");
            mapView = null;
        }
        mapView.getMap().snapshot(new BaiduMap.SnapshotReadyCallback() { // from class: com.zijun.baidu.ui.navigation.z
            @Override // com.baidu.mapapi.map.BaiduMap.SnapshotReadyCallback
            public final void onSnapshotReady(Bitmap bitmap) {
                WNaviGuideActivity.m66803t(interfaceC16567l, bitmap);
            }
        });
    }
}
