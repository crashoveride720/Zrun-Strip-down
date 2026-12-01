package com.zijun.baidu.p263ui.navigation;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.baidu.mapapi.bikenavi.BikeNavigateHelper;
import com.baidu.mapapi.bikenavi.adapter.IBNaviStatusListener;
import com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener;
import com.baidu.mapapi.bikenavi.model.BikeNaviDisplayOption;
import com.baidu.mapapi.bikenavi.model.BikeRouteDetailInfo;
import com.baidu.mapapi.bikenavi.model.IBRouteIconInfo;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.walknavi.model.RouteGuideKind;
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
public final class BNaviGuideActivity extends ActivityC12919j implements InterfaceC18159h {
    private BaiduMap baiduMap;
    private final InterfaceC18152a deviceNavController = (InterfaceC18152a) C17709h.m86337d(InterfaceC18152a.class, new Object[0]);
    private BikeNavigateHelper naviHelper;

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
    public static void m66779t(InterfaceC16567l interfaceC16567l, Bitmap bitmap) {
        interfaceC16567l.invoke(bitmap);
    }

    @Override // p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(128);
        int intExtra = getIntent().getIntExtra("navi_type", 2);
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
        BikeNavigateHelper bikeNavigateHelper = BikeNavigateHelper.getInstance();
        bikeNavigateHelper.getClass();
        this.naviHelper = bikeNavigateHelper;
        BikeNavigateHelper bikeNavigateHelper2 = null;
        if (bikeNavigateHelper == null) {
            C15526s.m79949m("naviHelper");
            bikeNavigateHelper = null;
        }
        bikeNavigateHelper.setBikeNaviDisplayOption(new BikeNaviDisplayOption().showSpeedLayout(true).showTopGuideLayout(true).showLocationImage(true));
        BikeNavigateHelper bikeNavigateHelper3 = this.naviHelper;
        if (bikeNavigateHelper3 == null) {
            C15526s.m79949m("naviHelper");
            bikeNavigateHelper3 = null;
        }
        View viewOnCreate = bikeNavigateHelper3.onCreate(this);
        if (viewOnCreate != null) {
            setContentView(viewOnCreate);
            NavBarInsetKt.applyNavBarInset(viewOnCreate);
            BikeNavigateHelper bikeNavigateHelper4 = this.naviHelper;
            if (bikeNavigateHelper4 == null) {
                C15526s.m79949m("naviHelper");
                bikeNavigateHelper4 = null;
            }
            MapView naviMap = bikeNavigateHelper4.getNaviMap();
            naviMap.getClass();
            BaiduMap map = naviMap.getMap();
            map.getClass();
            this.baiduMap = map;
            if (map == null) {
                C15526s.m79949m("baiduMap");
                map = null;
            }
            map.setMyLocationData(NavigationViewModel.currentLocationData);
            LatLng latLng = NavigationViewModel.currentLatLng;
            if (latLng != null) {
                BaiduMap baiduMap = this.baiduMap;
                if (baiduMap == null) {
                    C15526s.m79949m("baiduMap");
                    baiduMap = null;
                }
                baiduMap.setMapStatus(MapStatusUpdateFactory.newLatLng(latLng));
                MapStatusUpdate mapStatusUpdateNewLatLngZoom = MapStatusUpdateFactory.newLatLngZoom(new LatLng(latLng.latitude, latLng.longitude), 40.0f);
                BaiduMap baiduMap2 = this.baiduMap;
                if (baiduMap2 == null) {
                    C15526s.m79949m("baiduMap");
                    baiduMap2 = null;
                }
                baiduMap2.animateMapStatus(mapStatusUpdateNewLatLngZoom);
            }
            BaiduMap baiduMap3 = this.baiduMap;
            if (baiduMap3 == null) {
                C15526s.m79949m("baiduMap");
                baiduMap3 = null;
            }
            BikingRouteOverlay bikingRouteOverlay = new BikingRouteOverlay(baiduMap3);
            bikingRouteOverlay.setData(NavigationViewModel.currentBikeRouteLine);
            bikingRouteOverlay.addToMap();
        }
        BikeNavigateHelper bikeNavigateHelper5 = this.naviHelper;
        if (bikeNavigateHelper5 == null) {
            C15526s.m79949m("naviHelper");
            bikeNavigateHelper5 = null;
        }
        bikeNavigateHelper5.setBikeNaviStatusListener(new IBNaviStatusListener() { // from class: com.zijun.baidu.ui.navigation.BNaviGuideActivity.onCreate.2
            @Override // com.baidu.mapapi.bikenavi.adapter.IBNaviStatusListener
            public void onNaviExit() {
            }
        });
        BikeNavigateHelper bikeNavigateHelper6 = this.naviHelper;
        if (bikeNavigateHelper6 == null) {
            C15526s.m79949m("naviHelper");
            bikeNavigateHelper6 = null;
        }
        bikeNavigateHelper6.setRouteGuidanceListener(this, new IBRouteGuidanceListener() { // from class: com.zijun.baidu.ui.navigation.BNaviGuideActivity.onCreate.3
            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onArriveDest() {
                InterfaceC18152a interfaceC18152a4 = BNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a4 != null) {
                    interfaceC18152a4.mo70759b(4);
                }
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onGetRouteDetailInfo(BikeRouteDetailInfo bikeRouteDetailInfo) {
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onGpsStatusChange(CharSequence charSequence, Drawable drawable) {
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onNaviLocationUpdate() {
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onReRouteComplete() {
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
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
                InterfaceC18152a interfaceC18152a4 = BNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a4 != null) {
                    interfaceC18152a4.mo70766i(i10);
                }
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onRemainTimeUpdate(CharSequence charSequence) {
                String string;
                BNaviGuideActivity bNaviGuideActivity = BNaviGuideActivity.this;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    return;
                }
                int iConvertTimeToMinutes = bNaviGuideActivity.convertTimeToMinutes(string);
                InterfaceC18152a interfaceC18152a4 = BNaviGuideActivity.this.deviceNavController;
                if (interfaceC18152a4 != null) {
                    interfaceC18152a4.mo70765h(iConvertTimeToMinutes);
                }
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onRoadGuideTextUpdate(CharSequence charSequence, CharSequence charSequence2) {
                InterfaceC18152a interfaceC18152a4 = BNaviGuideActivity.this.deviceNavController;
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

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onRouteFarAway(CharSequence charSequence, Drawable drawable) {
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onRouteGuideIconInfoUpdate(IBRouteIconInfo iBRouteIconInfo) {
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onRouteGuideIconUpdate(Drawable drawable) {
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onRouteGuideKind(RouteGuideKind routeGuideKind) {
                InterfaceC18152a interfaceC18152a4;
                if (routeGuideKind == null || (interfaceC18152a4 = BNaviGuideActivity.this.deviceNavController) == null) {
                    return;
                }
                interfaceC18152a4.mo70762e(routeGuideKind.ordinal());
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onRoutePlanYawing(CharSequence charSequence, Drawable drawable) {
            }

            @Override // com.baidu.mapapi.bikenavi.adapter.IBRouteGuidanceListener
            public void onVibrate() {
            }
        });
        BikeNavigateHelper bikeNavigateHelper7 = this.naviHelper;
        if (bikeNavigateHelper7 == null) {
            C15526s.m79949m("naviHelper");
        } else {
            bikeNavigateHelper2 = bikeNavigateHelper7;
        }
        bikeNavigateHelper2.startBikeNavi(this);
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
        BikeNavigateHelper bikeNavigateHelper = this.naviHelper;
        if (bikeNavigateHelper == null) {
            C15526s.m79949m("naviHelper");
            bikeNavigateHelper = null;
        }
        bikeNavigateHelper.quit();
        BikeNavigateHelper.getInstance().unInitNaviEngine();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        BikeNavigateHelper bikeNavigateHelper = this.naviHelper;
        if (bikeNavigateHelper == null) {
            C15526s.m79949m("naviHelper");
            bikeNavigateHelper = null;
        }
        bikeNavigateHelper.pause();
    }

    @Override // android.app.Activity
    public void onResume() {
        InterfaceC18152a interfaceC18152a = this.deviceNavController;
        if (interfaceC18152a != null) {
            interfaceC18152a.mo70764g(this, this);
        }
        super.onResume();
        BikeNavigateHelper bikeNavigateHelper = this.naviHelper;
        if (bikeNavigateHelper == null) {
            C15526s.m79949m("naviHelper");
            bikeNavigateHelper = null;
        }
        bikeNavigateHelper.resume();
    }

    @Override // p610rk.InterfaceC18159h
    public void takeSnapshot(final InterfaceC16567l<? super Bitmap, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        BaiduMap baiduMap = this.baiduMap;
        if (baiduMap == null) {
            interfaceC16567l.invoke(null);
            return;
        }
        if (baiduMap == null) {
            C15526s.m79949m("baiduMap");
            baiduMap = null;
        }
        baiduMap.snapshot(new BaiduMap.SnapshotReadyCallback() { // from class: com.zijun.baidu.ui.navigation.b
            @Override // com.baidu.mapapi.map.BaiduMap.SnapshotReadyCallback
            public final void onSnapshotReady(Bitmap bitmap) {
                BNaviGuideActivity.m66779t(interfaceC16567l, bitmap);
            }
        });
    }
}
