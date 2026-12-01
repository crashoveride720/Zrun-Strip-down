package com.baidu.navisdk.comapi.mapcontrol;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.android.mltcode.paycertification.utils.Constant;
import com.baidu.baidunavis.maplayer.C3584a;
import com.baidu.navisdk.comapi.base.AbstractC4541a;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.p159ui.util.C7082d;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.nplatform.comapi.map.C7548m;
import com.baidu.nplatform.comapi.map.C7551p;
import com.baidu.nplatform.comapi.map.InterfaceC7560w;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.nplatform.comapi.map.gesture.opt.C7542d;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.ccg.C11902a;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BNMapController extends AbstractC4541a {
    private static final String TAG = "BNMapController";

    /* JADX INFO: renamed from: me */
    private static volatile BNMapController f21814me = new BNMapController();
    private static BNDynamicOverlay sDynamicMap;
    private final AbstractHandlerC7427b mHandler;
    private int mLayerMode;
    private ViewOnKeyListenerC7547l mMapController;
    private C7548m mSDKMapController;
    private final BNMapOperationStatistic mapOperation;

    public class BNMapConfigParams {
        public static final String KEY_SCREEN_HEIGHT = "screen_height";
        public static final String KEY_SCREEN_WIDTH = "screen_width";

        public BNMapConfigParams() {
        }
    }

    public class NavMapViewListener implements InterfaceC7560w {
        private long mLastTime = 0;

        public NavMapViewListener() {
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickDestNodeBubble(MapItem mapItem) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(BNMapController.TAG, "onClickDestNodeBubble: " + mapItem);
            }
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_DEST_NODE_BUBBLE, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickIndoorParkspace(MapItem mapItem) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(BNMapController.TAG, "onClickIndoorParkspace: " + mapItem);
            }
            BNMapController.getInstance().notifyMapObservers(1, 530, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedBackground(int i10, int i11) {
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_BACKGROUD, null);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedBaseLayer() {
            LogUtil.m37974e("Map", "onClickedBaseLayer");
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_BASE_LAYER, null);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedBasePOILayer(MapItem mapItem) {
            LogUtil.m37974e("Map", "onClickedBasePOILayer");
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedCarLogo(MapItem mapItem) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(BNMapController.TAG, "onClickedCarLogo: " + mapItem);
            }
            BNMapController.getInstance().notifyMapObservers(1, 521, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedCompassLayer() {
            LogUtil.m37974e("Map", "onClickedCompassLayer");
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER, null);
        }

        public void onClickedCustomLayer(MapItem mapItem, int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("item", mapItem);
            bundle.putInt("clickedX", i10);
            bundle.putInt("clickedY", i11);
            BNMapController.getInstance().notifyMapObservers(1, 512, bundle);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedEndLayer(MapItem mapItem, int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("item", mapItem);
            bundle.putInt("clickedX", i10);
            bundle.putInt("clickedY", i11);
            BNMapController.getInstance().notifyMapObservers(1, 513, bundle);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedFavPoiLayer(MapItem mapItem) {
            LogUtil.m37974e("Map", "onClickedFavPoiLayer");
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_FAV_POI_LAYER, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedMgData(MapItem mapItem) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(BNMapController.TAG, "onClickedMgData: " + mapItem);
            }
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_DYNAMIC_LAYER_ITEM, mapItem);
            if (BNMapController.sDynamicMap != null) {
                BNMapController.sDynamicMap.onClicked(mapItem);
            }
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedPOIBkgLayer(MapItem mapItem) {
            LogUtil.m37974e("Map", "onClickedPOIBkgLayer");
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_POI_BKG_LAYER, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedPOILayer(MapItem mapItem) {
            LogUtil.m37974e("Map", "onClickedPOILayer");
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_POI_LAYER, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedPopupLayer() {
            LogUtil.m37974e("Map", "onClickedPopupLayer");
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_POPUP_LAYER, null);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedRcPredictionElement(MapItem mapItem) {
            BNMapController.getInstance().notifyMapObservers(1, 520, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedRoute(MapItem mapItem) {
            BNMapController.getInstance().notifyMapObservers(1, 514, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedRouteAroundElement(MapItem mapItem) {
            BNMapController.getInstance().notifyMapObservers(1, 518, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedRoutePanItem(MapItem mapItem) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(BNMapController.TAG, "onClickedRoutePanItem: " + mapItem);
            }
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_PAN_ITEM, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedRouteSpecLayer(MapItem mapItem) {
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_CLICKED_ROUTE_SPEC_LAYER, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedRouteUgcItem(MapItem mapItem) {
            BNMapController.getInstance().notifyMapObservers(1, 515, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedStartLayer(MapItem mapItem, int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("item", mapItem);
            bundle.putInt("clickedX", i10);
            bundle.putInt("clickedY", i11);
            BNMapController.getInstance().notifyMapObservers(1, 516, bundle);
        }

        public void onClickedStreetIndoorPoi(C7551p c7551p) {
        }

        public void onClickedStreetPopup(String str) {
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedThroughNodeLayer(MapItem mapItem, int i10, int i11) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("item", mapItem);
            bundle.putInt("clickedX", i10);
            bundle.putInt("clickedY", i11);
            BNMapController.getInstance().notifyMapObservers(1, 517, bundle);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedTrafficLightItem(MapItem mapItem) {
            BNMapController.getInstance().notifyMapObservers(1, 519, mapItem);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onClickedUgcItem(MapItem mapItem) {
            BNMapController.getInstance().notifyMapObservers(1, 515, mapItem);
        }

        public void onDoubleFingerRotate() {
            BNMapController.getInstance().notifyMapObservers(2, 521, null);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onDoubleFingerZoom() {
            LogUtil.m37974e("Map", "onDoubleFingerZoom");
            BNMapController.getInstance().notifyMapObservers(2, 520, null);
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onMapAnimationFinish() {
            EnumC7268i enumC7268i = EnumC7268i.MAP;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("onMapAnimationFinish");
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.mLastTime < 100) {
                return;
            }
            this.mLastTime = jElapsedRealtime;
            BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED, null);
            if (BNMapController.this.mMapController != null) {
                BNMapController.this.mMapController.m40137m(10);
            }
        }

        @Override // com.baidu.nplatform.comapi.map.InterfaceC7560w
        public void onMapNetworkingChanged(boolean z10) {
            LogUtil.m37974e("Map", "onMapNetworkingChanged");
            if (z10) {
                BNMapController.getInstance().notifyMapObservers(1, BNMapObserver.EventMapView.EVENT_MAP_NETWORKING_CHANGED, null);
            }
        }

        public void onMapObviousMove() {
            LogUtil.m37974e("Map", "onMapObviousMove");
            BNMapController.getInstance().notifyMapObservers(2, 519, null);
        }
    }

    public BNMapController() {
        AbstractHandlerC7427b abstractHandlerC7427b = new AbstractHandlerC7427b("MC") { // from class: com.baidu.navisdk.comapi.mapcontrol.BNMapController.1
            @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
            public void careAbout() {
                observe(4200);
                observe(4097);
                observe(4196);
                observe(4138);
                observe(Constant.RESULT_CODE_4201);
                observe(4611);
            }

            @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
            public void onMessage(Message message) {
                int i10 = message.what;
                if (i10 != 4097) {
                    if (i10 == 4196) {
                        BNMapController.this.notifyObservers(1, BNMapObserver.EventMapView.EVENT_MAP_GLRENDER, message);
                        return;
                    }
                    if (i10 != 4611) {
                        if (i10 == 4200) {
                            BNMapController.this.notifyObservers(1, BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN, Integer.valueOf(message.arg2));
                            return;
                        } else {
                            if (i10 != 4201) {
                                return;
                            }
                            BNMapController.this.notifyObservers(1, BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER, message);
                            return;
                        }
                    }
                }
                BNMapController.this.notifyObservers(1, BNMapObserver.EventMapView.EVENT_MAP_ZOOM_UPDATE, null);
            }
        };
        this.mHandler = abstractHandlerC7427b;
        this.mapOperation = new BNMapOperationStatistic();
        C7439b.m39156a(abstractHandlerC7427b);
    }

    private static byte[] bitmap2Bytes(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused) {
        }
        return byteArray;
    }

    private void checkMapSize() {
        if (this.mMapController == null) {
            return;
        }
        int iM15529e = C3584a.m15515h().m15529e();
        int iM15528d = C3584a.m15515h().m15528d();
        if (this.mMapController.m40152u() == iM15529e && this.mMapController.m40150t() == iM15528d) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "check map size, not match, resize it");
        }
        resizeScreen(iM15529e, iM15528d);
    }

    public static void destory() {
        if (f21814me != null) {
            synchronized (BNMapController.class) {
                try {
                    if (f21814me != null) {
                        f21814me.dispose();
                        f21814me = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private void dispose() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40025I();
            this.mMapController = null;
        }
        C7548m c7548m = this.mSDKMapController;
        if (c7548m != null) {
            c7548m.m40174c();
            this.mSDKMapController = null;
        }
    }

    public static BNDynamicOverlay getDynamicOverlay() {
        if (sDynamicMap == null) {
            sDynamicMap = new BNDynamicOverlay();
        }
        return sDynamicMap;
    }

    public static BNMapController getInstance() {
        if (f21814me == null) {
            synchronized (BNMapController.class) {
                try {
                    if (f21814me == null) {
                        f21814me = new BNMapController();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f21814me;
    }

    public float GetZoomToBound(Bundle bundle, float f10, float f11) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        return viewOnKeyListenerC7547l != null ? viewOnKeyListenerC7547l.m40028a(bundle, f10, f11) : LlmConfig.TEMPERATURE_MIN;
    }

    public void ResetGLHandleWhenCreateOrDestroyContext(boolean z10) {
        if (this.mMapController == null) {
            LogUtil.m37974e("MinimapTexture", "BNMapController ReleaseMinimap mMapController == null");
        } else {
            LogUtil.m37974e("BaiduGLSurfaceView", " BNMapController --> ResetGLHandleWhenCreateOrDestroyContext");
            this.mMapController.m40101d(z10);
        }
    }

    public boolean SetMinimapWinSize(int i10, int i11) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40054a(i10, i11);
        }
        return false;
    }

    public boolean allViewSerialAnimation() {
        LogUtil.m37974e(TAG, "allViewSerialAnimation: mMapController --> " + this.mMapController);
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40083b();
    }

    public void awakeDrawWaitEvent() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40088c();
    }

    public boolean checkMapViewCameraAvailable(long j10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "checkMapViewCameraAvailable --> baseMapAddr = " + j10 + ", mMapController = " + this.mMapController);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40061a(j10);
    }

    public boolean checkRoadConditionSupport(int i10) {
        return true;
    }

    public boolean clearLayer(int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        viewOnKeyListenerC7547l.m40053a(i10);
        return true;
    }

    public void createMiniMapControl() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40099d();
    }

    public void destroyMiniMapControl() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40105e();
    }

    public void dynamicWindowChange(int i10, int i11, int i12) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40074b(i10, i11, i12);
    }

    public void dynamicWindowDraw(int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40073b(i10);
    }

    public boolean dynamicWindowInit(int i10, Bundle bundle) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40058a(i10, bundle);
    }

    public void dynamicWindowShutDown(int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40089c(i10);
    }

    public void enableTouchEventLookover(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40115g(z10);
        }
    }

    public void enterCarPlayMode(long j10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "enterCarPlayMode --> baseMapAddr = " + j10 + ", mMapController = " + this.mMapController);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40079b(j10);
    }

    public void enterNavi() {
        setMap2DLook(false);
    }

    public void exitCarPlayMode() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "exitCarPlayMode --> mMapController = " + this.mMapController);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40111f();
    }

    public boolean focusItem(int i10, int i11, boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40084b(i10, i11, z10);
        }
        return false;
    }

    public void getCameraAndLightData(Bundle bundle) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            EnumC7268i.MAP.m38116c(TAG, "getCameraAndLightData --> mMapController is null");
        } else {
            viewOnKeyListenerC7547l.m40042a(bundle);
        }
    }

    public boolean getCameraStatus(int i10) {
        if (this.mMapController == null) {
            return false;
        }
        LogUtil.m37974e(TAG, "setCameraStatus --> type =" + i10);
        return this.mMapController.m40102d(i10);
    }

    public Rect getCarLogoOffsetRegion() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return null;
        }
        return viewOnKeyListenerC7547l.m40119h();
    }

    public PointF getCarLogoOffsetXY() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40123i();
        }
        EnumC7268i.MAP.m38116c(TAG, "getCarLogoOffsetXY --> mMapController is null");
        return null;
    }

    public float getCruiseDefaultLevel() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return -1.0f;
        }
        return viewOnKeyListenerC7547l.m40126j();
    }

    public float getCruiseDefaultOverLooking() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return -1.0f;
        }
        return viewOnKeyListenerC7547l.m40129k();
    }

    public float getDpiScale() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        return viewOnKeyListenerC7547l == null ? LlmConfig.TEMPERATURE_MIN : viewOnKeyListenerC7547l.mo39990a();
    }

    public float getFloatOverLooking() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return -1.0f;
        }
        return viewOnKeyListenerC7547l.m40148s();
    }

    public float getFloatZoomLevel() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40132l();
        }
        return 18.0f;
    }

    public GeoPoint getGeoPosByScreenPos(int i10, int i11) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40072b(i10, i11);
        }
        return null;
    }

    public C7504b.a getGeoRound() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return null;
        }
        return viewOnKeyListenerC7547l.getMapStatus().f36063h;
    }

    public int getLayerMode() {
        return this.mLayerMode;
    }

    public ViewOnKeyListenerC7547l getMapController() {
        return this.mMapController;
    }

    public float getMapLevel() {
        return getMapStatus().f36056a;
    }

    public C7504b getMapStatus() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.getMapStatus();
        }
        return null;
    }

    public C7548m getSDKMapController() {
        return this.mSDKMapController;
    }

    public int getScreenHeight() {
        checkMapSize();
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        int iM40150t = viewOnKeyListenerC7547l != null ? viewOnKeyListenerC7547l.m40150t() : 0;
        if (iM40150t <= 0) {
            EnumC7268i enumC7268i = EnumC7268i.MAP;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "getScreenHeight,height invalid, will use ScreenUtil instead");
            }
            iM40150t = ScreenUtil.getInstance().getHeightPixels();
        }
        EnumC7268i enumC7268i2 = EnumC7268i.MAP;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(TAG, "getScreenHeight,height:" + iM40150t);
        }
        return iM40150t;
    }

    public C7505c getScreenPosByGeoPos(GeoPoint geoPoint) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40031a(geoPoint);
        }
        return null;
    }

    public boolean getScreenShot(int i10, int i11, int i12, Bitmap bitmap) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40056a(i10, i11, i12, bitmap);
    }

    public boolean getScreenShotImage(Bundle bundle) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40085b(bundle);
    }

    public int getScreenWidth() {
        checkMapSize();
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        int iM40152u = viewOnKeyListenerC7547l != null ? viewOnKeyListenerC7547l.m40152u() : 0;
        if (iM40152u <= 0) {
            EnumC7268i enumC7268i = EnumC7268i.MAP;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "getScreenWidth,width invalid, will use ScreenUtil instead");
            }
            iM40152u = ScreenUtil.getInstance().getWidthPixels();
        }
        EnumC7268i enumC7268i2 = EnumC7268i.MAP;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(TAG, "getScreenWidth,width:" + iM40152u);
        }
        return iM40152u;
    }

    public Rect getShowScreenRect() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        return viewOnKeyListenerC7547l == null ? new Rect() : viewOnKeyListenerC7547l.m40142p();
    }

    public int getZoomLevel() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40154v();
        }
        return 18;
    }

    public double getZoomUnitsInMeter() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        return (viewOnKeyListenerC7547l != null ? viewOnKeyListenerC7547l.m40156w() : 1.0d) / (((double) ScreenUtil.getInstance().getDPI()) / 310.0d);
    }

    public int glDrawMinimap() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return -1;
        }
        return viewOnKeyListenerC7547l.m40158x();
    }

    public boolean handleDoubleTouch(Object obj) {
        if (this.mMapController == null) {
            return true;
        }
        C4591b.m20535f().m20553d("ds");
        if (obj != null) {
            this.mMapController.m40081b((MotionEvent) obj);
        }
        getInstance().notifyMapObservers(2, 513, null);
        return true;
    }

    public boolean handleSingleTouch(Object obj) {
        if (this.mMapController == null) {
            return true;
        }
        C4591b.m20535f().m20553d("dd");
        if (obj != null) {
            this.mMapController.m40044a((MotionEvent) obj);
        }
        getInstance().notifyMapObservers(2, 514, obj);
        return true;
    }

    public void initMapController(Context context, Bundle bundle) {
        if (this.mMapController == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("right", bundle.getInt(BNMapConfigParams.KEY_SCREEN_WIDTH));
            bundle2.putInt("bottom", bundle.getInt(BNMapConfigParams.KEY_SCREEN_HEIGHT));
            ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = new ViewOnKeyListenerC7547l(context);
            this.mMapController = viewOnKeyListenerC7547l;
            viewOnKeyListenerC7547l.m40095c(bundle2);
            this.mMapController.m40048a(new NavMapViewListener());
            getDynamicOverlay().setMapController(this.mMapController);
        }
        if (this.mSDKMapController == null) {
            C7548m c7548m = new C7548m();
            this.mSDKMapController = c7548m;
            c7548m.m40173b();
        }
    }

    public void initMiniRenderEngine(int i10, int i11, int i12) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40091c(i10, i11, i12);
    }

    public void injectRenderMsg() {
        AbstractHandlerC7427b abstractHandlerC7427b = this.mHandler;
        if (abstractHandlerC7427b != null) {
            abstractHandlerC7427b.sendEmptyMessage(4196);
        }
    }

    public void notifyMapObservers(int i10, int i11, Object obj) {
        notifyObservers(i10, i11, obj);
        if (C7542d.f36279l && i11 == 520) {
            this.mapOperation.addMapOP(i10, 521);
        } else {
            this.mapOperation.addMapOP(i10, i11);
        }
    }

    public void notifyOrientation(boolean z10) {
        if (this.mMapController == null) {
            EnumC7268i.MAP.m38122e(TAG, "notifyOrientation controller = null");
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "notifyOrientation, isPortrait = " + z10);
        }
        this.mMapController.mo39993a(z10);
    }

    public void onMapAnimationFinish() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40162z();
        }
    }

    public boolean onMapItemClick(String str, int i10, int i11) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40064a(str, i10, i11);
        }
        return false;
    }

    public void onPause() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40015A();
        }
    }

    public void onResume() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40017B();
        }
    }

    public boolean preNextRouteDetail(boolean z10) {
        LogUtil.m37974e(TAG, "preNextRouteDetail: mMapController --> " + this.mMapController + ", bPre=" + z10);
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40125i(z10);
    }

    public void recoveryHighLightRoute() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40107e(0, 0);
        getInstance().updateLayer(10);
        if (LogUtil.LOGGABLE) {
            int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
            LogUtil.m37974e(TAG, "recoveryHighLightRoute mainRouteIdx:" + selectRouteIdx);
        }
    }

    public boolean resetRouteDetailIndex() {
        String str = TAG;
        LogUtil.m37974e(str, "resetRouteDetailIndex: mMapController --> " + this.mMapController);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(str, "resetRouteDetailIndex()");
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40128j(true);
    }

    public void resizeScreen(int i10, int i11) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40090c(i10, i11);
        }
        notifyMapObservers(1, 256, null);
    }

    public boolean saveScreenToBuffer() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40019C();
    }

    public GeoPoint scrPtToGeoPoint(int i10, int i11) {
        if (this.mMapController == null) {
            LogUtil.m37974e(TAG, "scrPtToGeoPoint mMapController is null");
            return new GeoPoint();
        }
        LogUtil.m37974e(TAG, "scrPtToGeoPoint --> inX = " + i10 + ", inY = " + i11);
        return this.mMapController.m40098d(i10, i11);
    }

    public boolean set3DCarLogoToMap(String str, String str2) {
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "set3DCarLogoToMap(), filePath = " + str + " configFileName = " + str2);
        }
        boolean z10 = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String str3 = File.separator;
            if (!str.endsWith(str3)) {
                str = str + str3;
            }
            if (!C7294v.m38316c(str + str2)) {
                if (LogUtil.LOGGABLE) {
                    EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "set3DCarLogoToMap config file not exist");
                }
                return false;
            }
            ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
            if (viewOnKeyListenerC7547l != null && viewOnKeyListenerC7547l.m40065a(str, str2)) {
                z10 = true;
            }
            if (LogUtil.LOGGABLE) {
                EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "set3DCarLogoToMap result:" + z10);
            }
        }
        return z10;
    }

    public boolean set3DCarToMap(List<Bitmap> list) {
        if (list == null) {
            return false;
        }
        int size = list.size();
        int i10 = size / 4;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            Bitmap bitmap = list.get((i11 + i10) % size);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int byteCount = (bitmap.getByteCount() * 8) / (width * height);
            byte[] bArrM37817a = C7082d.m37817a(bitmap);
            Bundle bundle = new Bundle();
            bundle.putInt("imageWidth", width);
            bundle.putInt("imageHeight", height);
            bundle.putInt("imageLen", bitmap.getByteCount());
            bundle.putInt("bits", byteCount);
            bundle.putByteArray("imageBytes", bArrM37817a);
            arrayList.add(bundle);
        }
        return this.mMapController.m40068a((List<Bundle>) arrayList);
    }

    public void setACEParkViewMode(int i10) {
        String str = TAG;
        LogUtil.m37974e(str, "setACEParkViewVisible: mMapController --> " + this.mMapController + ", viewMode = " + i10);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(str, "setACEParkViewMode() --> viewMode = " + i10);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40106e(i10);
    }

    public boolean setAnimationGlobalSwitch(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40134l(z10);
        }
        return false;
    }

    public boolean setBarrageInfo(String str, String[] strArr, String[] strArr2) {
        if (!TextUtils.isEmpty(str) && strArr != null && strArr2 != null) {
            Bundle bundle = new Bundle();
            long jUidCodecDecode = JNIGuidanceControl.getInstance().uidCodecDecode(str);
            bundle.putString("eventId", str);
            bundle.putLong("eventLongId", jUidCodecDecode);
            bundle.putStringArray("iconList", strArr);
            bundle.putStringArray("textList", strArr2);
            ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
            if (viewOnKeyListenerC7547l != null) {
                return viewOnKeyListenerC7547l.m40103d(bundle);
            }
        }
        return false;
    }

    public boolean setCameraStatus(int i10, boolean z10) {
        if (this.mMapController == null) {
            return false;
        }
        LogUtil.m37974e(TAG, "setCameraStatus --> type =" + i10 + ", isShow =" + z10);
        return this.mMapController.m40060a(i10, z10);
    }

    public boolean setCarImageToMap(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int byteCount = (bitmap.getByteCount() * 8) / (width * height);
        byte[] bArrBitmap2Bytes = bitmap2Bytes(bitmap);
        if (bArrBitmap2Bytes != null && width > 0 && height > 0 && byteCount > 0) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_GUIDE;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("guide_info", "setCarImageToMap() showCurCarSpeedView()");
            }
            ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
            if (viewOnKeyListenerC7547l != null) {
                return viewOnKeyListenerC7547l.m40057a(width, height, byteCount, bArrBitmap2Bytes);
            }
            return false;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_GUIDE;
        enumC7268i2.m38105a("guide_info", "width=" + width + ", height=" + height + ", bits=" + byteCount);
        if (enumC7268i2.m38114b()) {
            enumC7268i2.m38113b("guide_info", "imageBytes = " + bArrBitmap2Bytes);
        }
        return false;
    }

    public boolean setCarLogoOffset(int i10, int i11, Rect rect) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setCarLogoOffset: " + i10 + "，" + i11 + SystemInfoUtil.COMMA + rect);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40062a(new PointF(i10, i11), rect);
        }
        enumC7268i.m38116c(TAG, "setCarLogoOffset --> mMapController is null");
        return false;
    }

    public boolean setCarLogoOffsetRegion(Rect rect) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38121e("setCarLogoOffsetRegion：" + rect);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40063a(rect);
        }
        enumC7268i.m38116c(TAG, "setCarLogoOffsetRegion --> mMapController is null");
        return false;
    }

    public boolean setCarLogoOffsetXY(int i10, int i11, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setCarLogoOffsetXY: " + i10 + SystemInfoUtil.COMMA + i11 + SystemInfoUtil.COMMA + z10);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.mo39994a(i10, i11, z10);
        }
        enumC7268i.m38116c(TAG, "setCarLogoOffsetXY --> mMapController is null");
        return false;
    }

    public boolean setCarLogoSpeed() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        viewOnKeyListenerC7547l.m40020D();
        return true;
    }

    public boolean setCarLogoTriangle() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        viewOnKeyListenerC7547l.m40021E();
        return true;
    }

    public boolean setCarLogoVisible(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40110e(z10);
        }
        if (!LogUtil.LOGGABLE) {
            return false;
        }
        LogUtil.m37974e(TAG, "setCarLogoVisible,mMapController is null");
        return false;
    }

    public void setCompassVisible(boolean z10) {
        if (this.mMapController == null) {
            LogUtil.m37974e(TAG, "mMapController is null");
            return;
        }
        LogUtil.m37974e(TAG, "setCompassVisible: " + z10);
        this.mMapController.mo39996c(z10);
    }

    public boolean setDIYDataToMap(int i10, String str, String str2) {
        if (LogUtil.LOGGABLE) {
            EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "setDIYDataToMap(), filePath = " + str + " configFileName = " + str2 + ", type:" + i10);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String str3 = File.separator;
        if (!str.endsWith(str3)) {
            str = str + str3;
        }
        if (str2 != null && !C7294v.m38316c(str.concat(str2))) {
            if (LogUtil.LOGGABLE) {
                EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "setDIYDataToMap config file not exist");
            }
            return false;
        }
        boolean zM40059a = this.mMapController.m40059a(i10, str, str2);
        if (!LogUtil.LOGGABLE) {
            return true;
        }
        EnumC7268i.ROUTE_GUIDE.m38122e(TAG, "setDIYDataToMap result:" + zM40059a);
        return true;
    }

    public boolean setDIYImageToMap(List<Bitmap> list, int[] iArr) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40069a(list, iArr);
        }
        return false;
    }

    public void setDpiScale(float f10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.setDpiScale(f10);
    }

    public void setDynamicEffects(boolean z10) {
        if (this.mMapController == null) {
            EnumC7268i.MAP.m38122e(TAG, "setDynamicEffects controller = null");
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setDynamicEffects, show = " + z10);
        }
        this.mMapController.m40139n(z10);
    }

    public void setDynamicWindowShowSize(int i10, int i11, int i12, int i13, int i14) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40033a(i10, i11, i12, i13, i14);
    }

    public void setEndNodeIconVisible(boolean z10) {
        String str = TAG;
        LogUtil.m37974e(str, "setEndNodeIconVisible: mMapController --> " + this.mMapController);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(str, "setEndNodeIconVisible()");
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40141o(z10);
    }

    public void setEndNodeNameVisible(boolean z10) {
        String str = TAG;
        LogUtil.m37974e(str, "setEndNodeNameVisible: mMapController --> " + this.mMapController);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(str, "setEndNodeNameVisible()");
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40143p(z10);
    }

    public boolean setHDDataToMap(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setHDDataToMap(): " + bundle);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40108e(bundle);
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (!enumC7268i2.m38117c()) {
            return false;
        }
        enumC7268i2.m38116c(TAG, "setHDDataToMap mMapController == null");
        return false;
    }

    public void setHighLightAvoidTrafficRoute(int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40107e(2, i10);
        getInstance().updateLayer(10);
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setHighLightAvoidTrafficRoute routeIdx: " + i10 + ",mainRouteIdx: " + selectRouteIdx);
        }
        C7411b.m39083r().m39087a("3.s.a", selectRouteIdx + "", i10 + "", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
    }

    public void setHighLightRoute(int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40107e(1, i10);
        getInstance().updateLayer(10);
        int selectRouteIdx = JNIGuidanceControl.getInstance().getSelectRouteIdx();
        C7411b.m39083r().m39087a("3.s.a", selectRouteIdx + "", i10 + "", "1");
    }

    public boolean setICarScreenMode(int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40114f(i10);
        }
        EnumC7268i.MAP.m38116c(TAG, "setICarScreenMode --> mMapController is null");
        return false;
    }

    public void setLabelBreathing(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "routeId = " + i10 + " isBreathing = " + z10);
        }
        if (i10 < 0) {
            return;
        }
        this.mMapController.m40078b(i10, z10);
    }

    public void setLayerMode(int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        this.mLayerMode = i10;
        switch (i10) {
            case 0:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, false);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, true);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, false);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                break;
            case 1:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, false);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, true);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, false);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                break;
            case 2:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, true);
                this.mMapController.m40137m(3);
                this.mMapController.m40096c(4, true);
                this.mMapController.m40137m(4);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, false);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40096c(14, true);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, false);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                break;
            case 3:
                viewOnKeyListenerC7547l.m40096c(9, true);
                this.mMapController.m40137m(9);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, true);
                this.mMapController.m40137m(10);
                this.mMapController.m40096c(8, true);
                this.mMapController.m40096c(15, true);
                this.mMapController.m40137m(8);
                this.mMapController.m40096c(35, true);
                this.mMapController.m40137m(35);
                this.mMapController.m40096c(14, false);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, false);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                this.mMapController.m40096c(24, true);
                this.mMapController.m40096c(25, true);
                this.mMapController.m40096c(26, true);
                this.mMapController.m40096c(27, true);
                break;
            case 4:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, false);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, true);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, true);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                break;
            case 5:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, true);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, false);
                this.mMapController.m40096c(13, true);
                this.mMapController.m40137m(13);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, true);
                this.mMapController.m40096c(17, true);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                break;
            case 6:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, true);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, false);
                this.mMapController.m40096c(13, true);
                this.mMapController.m40137m(13);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, true);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                break;
            case 7:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, false);
                this.mMapController.m40137m(8);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40137m(35);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, false);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, false);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, true);
                this.mMapController.m40137m(20);
                break;
            case 8:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, false);
                this.mMapController.m40137m(8);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40137m(35);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, false);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40096c(16, false);
                this.mMapController.m40096c(11, false);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40096c(19, true);
                this.mMapController.m40137m(19);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                break;
            case 9:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, true);
                this.mMapController.m40137m(8);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40137m(35);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, false);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40137m(13);
                this.mMapController.m40096c(16, false);
                this.mMapController.m40096c(11, false);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                break;
            case 10:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, false);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, true);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, false);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                break;
            case 11:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, false);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, true);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, false);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, true);
                this.mMapController.m40096c(33, false);
                this.mMapController.m40096c(20, false);
                break;
            case 12:
                viewOnKeyListenerC7547l.m40096c(9, false);
                this.mMapController.m40096c(3, false);
                this.mMapController.m40096c(4, false);
                this.mMapController.m40096c(10, false);
                this.mMapController.m40096c(8, false);
                this.mMapController.m40096c(35, false);
                this.mMapController.m40096c(15, false);
                this.mMapController.m40096c(14, true);
                this.mMapController.m40096c(13, false);
                this.mMapController.m40096c(16, true);
                this.mMapController.m40096c(11, true);
                this.mMapController.m40096c(17, false);
                this.mMapController.m40137m(17);
                this.mMapController.m40096c(19, false);
                this.mMapController.m40096c(31, false);
                this.mMapController.m40096c(32, false);
                this.mMapController.m40096c(33, true);
                this.mMapController.m40096c(20, false);
                break;
        }
        this.mMapController.m40096c(27, true);
        this.mMapController.m40096c(34, true);
    }

    @Deprecated
    public void setLevel(float f10) {
        C7504b mapStatus = getMapStatus();
        if (mapStatus != null) {
            mapStatus.f36056a = f10;
            setMapStatus(mapStatus, ViewOnKeyListenerC7547l.b.eAnimationLevel);
        }
    }

    public void setMap2DLook(boolean z10) {
        if (this.mMapController == null) {
            LogUtil.m37974e(TAG, "mMapController is null");
            return;
        }
        LogUtil.m37974e(TAG, "setMapFuncInfo:" + z10);
        this.mMapController.mo39995b(z10);
    }

    public void setMapElementShow(int i10, boolean z10) {
        if (this.mMapController == null) {
            LogUtil.m37974e(TAG, "setMapElementShow mMapController is null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("bShow", z10);
        LogUtil.m37974e(TAG, "setMapElementShow --> mapElementType = " + i10 + ", bShow = " + z10);
        setMapFuncInfo(i10, bundle);
    }

    public boolean setMapForceSwitchStrategy(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40147r(z10);
        }
        return false;
    }

    public void setMapFuncInfo(int i10, Bundle bundle) {
        if (this.mMapController == null) {
            LogUtil.m37974e(TAG, "mMapController is null");
            return;
        }
        LogUtil.m37974e(TAG, "setMapFuncInfo --> mapElementType = " + i10 + ", mapElementAttr = " + bundle);
        this.mMapController.m40077b(i10, bundle);
    }

    public boolean setMapFuncInfoFastRoute(boolean z10, int i10, int i11, int i12) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40070a(z10, i10, i11, i12);
        }
        if (!LogUtil.LOGGABLE) {
            return false;
        }
        LogUtil.m37974e(TAG, "setMapFuncInfoMapClass,mMapController is null");
        return false;
    }

    public void setMapFuncInfoMapClass(int i10, Bundle bundle) {
        if (this.mMapController == null) {
            LogUtil.m37974e(TAG, "setMapFuncInfoMapClass,mMapController is null");
            return;
        }
        LogUtil.m37974e(TAG, "setMapFuncInfoMapClass --> mapClassType = " + i10 + ", bundle = " + bundle);
        this.mMapController.m40094c(i10, bundle);
    }

    public void setMapFuncInfoMapStrategy(int i10, Bundle bundle) {
        if (this.mMapController == null) {
            LogUtil.m37974e(TAG, "setMapFuncInfoMapStrategy,mMapController is null");
            return;
        }
        LogUtil.m37974e(TAG, "setMapFuncInfoMapStrategy --> mapStrategyType = " + i10 + ", bundle = " + bundle);
        this.mMapController.m40100d(i10, bundle);
    }

    public boolean setMapFuncInfoPartRouteZoom(boolean z10, int i10, int i11, int i12) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40086b(z10, i10, i11, i12);
        }
        return false;
    }

    public void setMapFuncTruckLimitInfo(int[] iArr, boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40052a(iArr, z10);
    }

    public void setMapFuncTruckUgcInfo(int[] iArr, boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40082b(iArr, z10);
    }

    public void setMapPoiScene(boolean z10) {
        if (this.mMapController == null) {
            LogUtil.m37974e(TAG, "mMapController is null");
            return;
        }
        LogUtil.m37974e(TAG, "setMapFuncInfo:" + z10);
        this.mMapController.m40149s(z10);
    }

    public void setMapShowScreenRect(int i10, int i11, int i12, int i13) {
        if (this.mMapController != null) {
            try {
                this.mMapController.m40080b(new Rect(i10, i11, i12, i13));
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(TAG, "setMapShowScreenRect error:" + e10);
                }
            }
        }
    }

    public void setMapStatus(C7504b c7504b, ViewOnKeyListenerC7547l.b bVar) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setMapStatus -> " + c7504b.toString());
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40045a(c7504b, bVar);
        }
    }

    public void setMonitorMode(ViewOnKeyListenerC7547l.d dVar) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            EnumC7268i.MAP.m38116c(TAG, "setMapIndicatorMonitorMode --> mMapController is null");
        } else {
            viewOnKeyListenerC7547l.m40047a(dVar);
        }
    }

    public void setNaviCarPos() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40022F();
    }

    public boolean setNaviMapMode(int i10) {
        if (this.mMapController != null && C5098a.m23421a()) {
            return this.mMapController.m40121h(i10);
        }
        if (!LogUtil.LOGGABLE) {
            return false;
        }
        LogUtil.m37974e(TAG, "setNaviMapMode,mMapController is null");
        return false;
    }

    public boolean setNightMode(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40151t(z10);
        }
        return false;
    }

    public void setOpenOneMapMode(boolean z10) {
        if (this.mMapController == null) {
            EnumC7268i.MAP.m38116c(TAG, "setOpenOneMapMode --> mBaseMap is null");
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setOpenOneMapMode to " + z10);
        }
        this.mMapController.m40153u(z10);
    }

    public void setPageStateToMap(MapParams.PageState.Scene scene, MapParams.PageState.Distance distance, MapParams.PageState.PageTag pageTag, MapParams.PageState.RouteSubPageTag routeSubPageTag, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setPageStateToMap --> scene = " + scene + ", distance = " + distance + ", pageTag = " + pageTag + ", routeSubPageTag = " + routeSubPageTag + ", isNovice = " + z10);
        }
        if (this.mMapController == null) {
            enumC7268i.m38116c(TAG, "setPageStateToMap --> mMapController is null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(C11902a.f67825j, scene.type);
        bundle.putInt("distance", distance.type);
        bundle.putInt("page_tag", pageTag.type);
        bundle.putInt("route_sub_page_tag", routeSubPageTag.type);
        bundle.putBoolean("is_novice", z10);
        this.mMapController.m40112f(bundle);
    }

    public boolean setPreFinishStatus(boolean z10) {
        if (this.mMapController == null) {
            return false;
        }
        LogUtil.m37974e(TAG, "setPreFinishStatus :" + z10);
        return this.mMapController.m40155v(z10);
    }

    public boolean setPreRoutePlanStatus(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40157w(z10);
    }

    public boolean setQuitMossPartZoom(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40159x(z10);
        }
        return false;
    }

    public void setRealGraphInfo(long j10, String str, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setRealGraphInfo(), decodeEventId = " + j10 + " imageUrl = " + str + " text = " + str2);
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40040a(j10, str, str2);
    }

    public boolean setRedLineRender(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40161y(z10);
    }

    public boolean setRouteDetailIndex(int i10) {
        LogUtil.m37974e(TAG, "setRouteDetailIndex: mMapController --> " + this.mMapController + ", index=" + i10);
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40124i(i10);
    }

    public boolean setRouteSearchStatus(boolean z10) {
        if (this.mMapController == null) {
            return false;
        }
        LogUtil.m37974e(TAG, "setRouteSearchStatus(), isHasNearbySearchResult : " + z10);
        return this.mMapController.m40163z(z10);
    }

    public boolean setScreenShotParam(int i10, int i11, int i12, long j10, long j11, int i13) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40055a(i10, i11, i12, j10, j11, i13);
    }

    public boolean setScreenShow(int i10, int i11, int i12, int i13, int i14, int i15) {
        LogUtil.m37974e(TAG, "setScreenShow: mMapController --> " + this.mMapController);
        if (this.mMapController == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("unScreenWidth", i10);
        bundle.putInt("unScreenHeight", i11);
        bundle.putInt("nTopHeight", i12);
        bundle.putInt("nBottomHeight", i13);
        bundle.putInt("nLeftWidth", i14);
        bundle.putInt("nRightWidth", i15);
        return this.mMapController.m40118g(bundle);
    }

    public void setShowOneMap(boolean z10) {
        if (this.mMapController == null) {
            EnumC7268i.MAP.m38116c(TAG, "setShowOneMap --> mBaseMap is null");
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.MAP;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setShowOneMap to " + z10);
        }
        this.mMapController.m40016A(z10);
    }

    public boolean setSimpleModeGuide(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40018B(z10);
    }

    public void setSlightModeZoomToFullView() {
        String str = TAG;
        LogUtil.m37974e(str, "setSlightModeZoomToFullView: mMapController --> " + this.mMapController);
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(str, "setSlightModeZoomToFullView()");
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40023G();
    }

    public boolean setSlightScreenStatus(int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40131k(i10);
        }
        return false;
    }

    public void setStrategyVisible(boolean z10) {
        if (this.mMapController == null) {
            LogUtil.m37974e(TAG, "mMapController is null");
            return;
        }
        LogUtil.m37974e(TAG, "SetStrategyVisible: " + z10);
        this.mMapController.m40113f(z10);
    }

    public boolean setTLCruiseMode(int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40133l(i10);
        }
        EnumC7268i.MAP.m38116c(TAG, "setICarScreenMode --> mMapController is null");
        return false;
    }

    public boolean setUIViewBound(ArrayList<Bundle> arrayList, int i10) {
        if (LogUtil.LOGGABLE) {
            String str = TAG;
            LogUtil.m37974e(str, "setUIViewBound --> dealy = " + i10);
            LogUtil.printList(str, "setUIViewBound", "viewArray", arrayList);
            LogUtil.printCallStack();
        }
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40067a(arrayList, i10);
    }

    public void showCarResultLayer(boolean z10) {
        if (this.mMapController == null) {
            EnumC7268i.MAP.m38104a("showCarResultLayer is null");
            return;
        }
        EnumC7268i.MAP.m38104a("showCarResultLayer " + z10);
        this.mMapController.m40096c(10, z10);
        if (!z10) {
            this.mMapController.m40053a(10);
        }
        this.mMapController.m40137m(10);
        this.mMapController.m40096c(8, z10);
        if (!z10) {
            this.mMapController.m40053a(8);
        }
        this.mMapController.m40137m(8);
        this.mMapController.m40096c(27, z10);
        if (!z10) {
            this.mMapController.m40053a(27);
        }
        this.mMapController.m40137m(27);
        this.mMapController.m40096c(35, z10);
        if (!z10) {
            this.mMapController.m40053a(35);
        }
        this.mMapController.m40137m(35);
    }

    public boolean showLayer(int i10, boolean z10) {
        if (this.mMapController == null) {
            return false;
        }
        LogUtil.m37974e("RGUgcRoadModel", "ugcpopup  showLayer  show: " + z10 + "   layerType " + i10);
        return this.mMapController.m40096c(i10, z10);
    }

    public void showTrafficMap(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40051a(z10, true);
        }
    }

    public boolean updateLayer(int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        viewOnKeyListenerC7547l.m40137m(i10);
        return true;
    }

    public void updateMapViewByBound(Rect rect, Rect rect2, boolean z10, ViewOnKeyListenerC7547l.b bVar, int i10, int i11, boolean z11) {
        float f10;
        int i12;
        Bundle bundle = new Bundle();
        bundle.putLong("left", rect.left);
        bundle.putLong("right", rect.right);
        bundle.putLong("top", rect.top);
        bundle.putLong("bottom", rect.bottom);
        float f11 = rect2.right - rect2.left;
        float f12 = rect2.top - rect2.bottom;
        float fGetZoomToBound = GetZoomToBound(bundle, f11, f12) - 0.35f;
        float f13 = (rect.right + rect.left) / 2;
        float f14 = (rect.top + rect.bottom) / 2;
        int heightPixels = ScreenUtil.getInstance().getHeightPixels();
        int widthPixels = ScreenUtil.getInstance().getWidthPixels();
        int i13 = heightPixels - i11;
        int i14 = rect2.top;
        if (z10) {
            f10 = ((i14 + rect2.bottom) - i13) / 2;
            i12 = ((rect2.right + rect2.left) - widthPixels) / 2;
        } else {
            f10 = ((i14 + rect2.bottom) - widthPixels) / 2;
            i12 = ((rect2.right + rect2.left) - i13) / 2;
        }
        float f15 = i12;
        C7504b mapStatus = getMapStatus();
        if (mapStatus == null) {
            LogUtil.m37974e(TAG, "updateMapView fail st is null");
            return;
        }
        mapStatus.f36065j = (long) f10;
        mapStatus.f36064i = (long) f15;
        mapStatus.f36059d = (int) f13;
        mapStatus.f36060e = (int) f14;
        mapStatus.f36056a = fGetZoomToBound;
        mapStatus.f36057b = LlmConfig.TEMPERATURE_MIN;
        mapStatus.f36058c = 0;
        if (EnumC7268i.MAP.m38120d()) {
            String str = TAG;
            LogUtil.m37974e(str, "updateMapView() --> bundle = " + bundle + ", width = " + f11 + ", height = " + f12 + ", st = " + mapStatus);
            LogUtil.m37974e(str, "updateMapView() --> st._WinRound: left = " + mapStatus.f36062g.f36080a + ", top = " + mapStatus.f36062g.f36082c + ", right = " + mapStatus.f36062g.f36081b + ", bottom = " + mapStatus.f36062g.f36083d);
        }
        setCarLogoOffsetXY((int) f15, (int) f10, true);
        setMapStatus(mapStatus, bVar, i10, z11);
    }

    public void updateReservationMap(ArrayList<GeoPoint> arrayList, Rect rect, boolean z10) {
        float widthPixels;
        int heightPixels;
        int i10;
        LogUtil.m37974e(TAG, "updateReservationMap searchPois size :" + arrayList.size());
        int size = arrayList.size();
        int longitudeE6 = Integer.MAX_VALUE;
        int latitudeE6 = Integer.MAX_VALUE;
        int longitudeE7 = 0;
        int latitudeE7 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            GeoPoint geoPoint = arrayList.get(i11);
            if (geoPoint != null) {
                if (longitudeE6 > geoPoint.getLongitudeE6()) {
                    longitudeE6 = geoPoint.getLongitudeE6();
                }
                if (longitudeE7 < geoPoint.getLongitudeE6()) {
                    longitudeE7 = geoPoint.getLongitudeE6();
                }
                if (latitudeE7 < geoPoint.getLatitudeE6()) {
                    latitudeE7 = geoPoint.getLatitudeE6();
                }
                if (latitudeE6 > geoPoint.getLatitudeE6()) {
                    latitudeE6 = geoPoint.getLatitudeE6();
                }
            }
        }
        Bundle bundleM38262c = C7286r.m38262c(longitudeE7, latitudeE6);
        Bundle bundleM38262c2 = C7286r.m38262c(longitudeE6, latitudeE7);
        int i12 = bundleM38262c.getInt("MCx");
        int i13 = bundleM38262c.getInt("MCy");
        int i14 = bundleM38262c2.getInt("MCx");
        int i15 = bundleM38262c2.getInt("MCy");
        Bundle bundle = new Bundle();
        bundle.putLong("left", i14);
        bundle.putLong("right", i12);
        bundle.putLong("top", i15);
        bundle.putLong("bottom", i13);
        if (z10) {
            widthPixels = (ScreenUtil.getInstance().getWidthPixels() - rect.left) - rect.right;
            heightPixels = ScreenUtil.getInstance().getHeightPixels() - rect.top;
            i10 = rect.bottom;
        } else {
            widthPixels = (ScreenUtil.getInstance().getHeightPixels() - rect.left) - rect.right;
            heightPixels = ScreenUtil.getInstance().getWidthPixels() - rect.top;
            i10 = rect.bottom;
        }
        float f10 = heightPixels - i10;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "updateReservationMap() s.w=" + ScreenUtil.getInstance().getWidthPixels() + ", s.h=" + ScreenUtil.getInstance().getHeightPixels() + ", r.left=" + rect.left + ", r.right=" + rect.right + ", r.top=" + rect.top + ", r.bottom=" + rect.bottom + ", width=" + widthPixels + ", height=" + f10);
        }
        if (widthPixels <= LlmConfig.TEMPERATURE_MIN || f10 <= LlmConfig.TEMPERATURE_MIN) {
            LogUtil.m37974e(TAG, "updateReservationMap() w or h <= 0");
            widthPixels = 0.0f;
            f10 = 0.0f;
        }
        float fGetZoomToBound = GetZoomToBound(bundle, widthPixels, f10) - 0.35f;
        String str = TAG;
        LogUtil.m37974e(str, "updateReservationMap() level=" + fGetZoomToBound);
        float f11 = (float) ((i12 + i14) / 2);
        float f12 = (float) ((i15 + i13) / 2);
        float f13 = (rect.bottom - rect.top) / 2;
        float f14 = (rect.left - rect.right) / 2;
        C7504b mapStatus = getMapStatus();
        if (mapStatus == null) {
            LogUtil.m37974e(str, "updateMapView fail st is null");
            return;
        }
        mapStatus.f36065j = (long) f13;
        mapStatus.f36064i = (long) f14;
        mapStatus.f36059d = (int) f11;
        mapStatus.f36060e = (int) f12;
        mapStatus.f36056a = fGetZoomToBound;
        mapStatus.f36057b = 1.0f;
        mapStatus.f36058c = 0;
        setCarLogoOffsetXY((int) f14, (int) f13, false);
        setMapStatus(mapStatus, ViewOnKeyListenerC7547l.b.eAnimationNone, -1);
    }

    public boolean zoomIn() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        C4591b.m20535f().m20541a(Math.min(viewOnKeyListenerC7547l.m40154v() + 1, 21));
        return this.mMapController.m40026J();
    }

    public boolean zoomOut() {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        C4591b.m20535f().m20541a(Math.max(viewOnKeyListenerC7547l.m40154v() - 1, 4));
        return this.mMapController.m40027K();
    }

    public boolean zoomToBound(Bundle bundle) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40122h(bundle);
        }
        return false;
    }

    public void zoomToFullView(Rect rect, boolean z10, int i10, int i11, boolean z11) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40041a(rect, z10, i10, i11, z11);
        }
    }

    public void zoomToSlightNaviFullView(Bundle bundle, boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40043a(bundle, z10);
        }
    }

    public void setDpiScale(float f10, long j10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40032a(f10, j10);
    }

    public void showTrafficMap(boolean z10, boolean z11) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40051a(z10, z11);
        }
    }

    public float getDpiScale(long j10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        return viewOnKeyListenerC7547l == null ? LlmConfig.TEMPERATURE_MIN : viewOnKeyListenerC7547l.m40087c(j10);
    }

    public C7504b getMapStatus(boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40120h(z10);
        }
        return null;
    }

    public void setMapStatus(C7504b c7504b, ViewOnKeyListenerC7547l.b bVar, int i10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40046a(c7504b, bVar, i10);
        }
    }

    public void setMapStatus(C7504b c7504b, ViewOnKeyListenerC7547l.b bVar, int i10, boolean z10) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.mo39992a(c7504b, bVar, i10, z10);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "俯仰角:" + c7504b.f36058c);
            }
        }
    }

    public boolean setUIViewBound(ArrayList<Bundle> arrayList) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40066a(arrayList);
    }

    public boolean resetRouteDetailIndex(boolean z10) {
        LogUtil.m37974e(TAG, "resetRouteDetailIndex: mMapController --> " + this.mMapController + ", bAnimation=" + z10);
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return false;
        }
        return viewOnKeyListenerC7547l.m40128j(z10);
    }

    public void setHighLightRoute(int i10, int i11) {
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.mMapController;
        if (viewOnKeyListenerC7547l == null) {
            return;
        }
        viewOnKeyListenerC7547l.m40107e(i10, i11);
    }

    public void updateMapViewByBound(Rect rect, Rect rect2, boolean z10, ViewOnKeyListenerC7547l.b bVar, int i10, int i11) {
        updateMapViewByBound(rect, rect2, z10, bVar, i10, i11, false);
    }

    public void updateMapViewByBound(Rect rect, Rect rect2, boolean z10, ViewOnKeyListenerC7547l.b bVar, int i10) {
        updateMapViewByBound(rect, rect2, z10, bVar, i10, 0);
    }
}
