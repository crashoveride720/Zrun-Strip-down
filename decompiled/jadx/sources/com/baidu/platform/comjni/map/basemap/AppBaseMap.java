package com.baidu.platform.comjni.map.basemap;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface;
import com.baidu.platform.comapi.map.C7664i;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class AppBaseMap {

    /* JADX INFO: renamed from: b */
    private NABaseMap f38348b;

    /* JADX INFO: renamed from: a */
    private long f38347a = 0;

    /* JADX INFO: renamed from: c */
    private final ReadWriteLock f38349c = new ReentrantReadWriteLock(true);

    public AppBaseMap() {
        this.f38348b = null;
        this.f38348b = new NABaseMap();
    }

    public static void renderClearShaderCache(String str) {
        NABaseMap.renderClearShaderCache(str);
    }

    public void AddItemData(Bundle bundle, boolean z10) {
        this.f38348b.addItemData(bundle, z10);
    }

    public long AddLayer(int i10, int i11, String str) {
        return this.f38348b.addLayer(i10, i11, str);
    }

    public void AddPopupData(Bundle bundle) {
        this.f38348b.addPopupData(bundle);
    }

    public void AddRtPopData(Bundle bundle) {
        this.f38348b.addRtPopData(bundle);
    }

    public void AddStreetCustomMarker(Bundle bundle, Bitmap bitmap) {
        if (this.f38347a != 0) {
            this.f38348b.addStreetCustomMarker(bundle, bitmap);
        }
    }

    public void BeginLocationLayerAnimation() {
        this.f38348b.beginLocationLayerAnimation();
    }

    public void ClearLayer(long j10) {
        this.f38348b.clearLayer(j10);
    }

    public void ClearLocationLayerData(Bundle bundle) {
        this.f38348b.clearLocationLayerData(bundle);
    }

    public void ClearMistmapLayer() {
        this.f38348b.clearMistmapLayer();
    }

    public void ClearSDKLayer(long j10) {
        this.f38348b.clearSDKLayer(j10);
    }

    public boolean CloseCache() {
        return this.f38348b.closeCache();
    }

    public boolean Create() {
        try {
            this.f38349c.writeLock().lock();
            this.f38347a = this.f38348b.create();
            return true;
        } finally {
            this.f38349c.writeLock().unlock();
        }
    }

    public boolean CreateByDuplicate(long j10) {
        long jCreateByDuplicate = this.f38348b.createByDuplicate(j10);
        this.f38347a = jCreateByDuplicate;
        return jCreateByDuplicate != 0;
    }

    public long CreateDuplicate() {
        return this.f38348b.createDuplicate();
    }

    public int Draw() {
        if (this.f38347a != 0) {
            return this.f38348b.draw();
        }
        return 0;
    }

    public String GeoPtToScrPoint(int i10, int i11) {
        return this.f38348b.geoPtToScrPoint(i10, i11);
    }

    public float GetAdapterZoomUnitsEx() {
        return this.f38348b.getAdapterZoomUnitsEx();
    }

    public int GetCacheSize(int i10) {
        return this.f38348b.getCacheSize(i10);
    }

    public String GetCityInfoByID(int i10) {
        return this.f38348b.getCityInfoByID(i10);
    }

    public Bundle GetDrawingMapStatus() {
        return this.f38348b.getDrawingMapStatus();
    }

    public float GetFZoomToBoundF(Bundle bundle, Bundle bundle2) {
        return this.f38348b.getFZoomToBoundF(bundle, bundle2);
    }

    public String GetFocusedBaseIndoorMapInfo() {
        if (this.f38347a != 0) {
            return this.f38348b.getFocusedBaseIndoorMapInfo();
        }
        return null;
    }

    public long GetId() {
        return this.f38347a;
    }

    public int GetMapRenderType() {
        return this.f38348b.getMapRenderType();
    }

    public Bundle GetMapStatus() {
        return this.f38348b.getMapStatus(true);
    }

    public String GetNearlyObjID(long j10, int i10, int i11, int i12) {
        return this.f38348b.getNearlyObjID(j10, i10, i11, i12);
    }

    public int GetVMPMapCityInfo(Bundle bundle) {
        return this.f38348b.getVMPMapCityInfo(bundle);
    }

    public float GetZoomToBound(Bundle bundle, int i10, int i11) {
        return this.f38348b.getZoomToBound(bundle, i10, i11);
    }

    public float GetZoomToBoundF(Bundle bundle) {
        return this.f38348b.getZoomToBoundF(bundle);
    }

    @Deprecated
    public boolean Init(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10, boolean z11) {
        return this.f38347a != 0 && this.f38348b.init(str, str2, str3, str4, str5, str6, str7, i10, i11, i12, i13, i14, i15, i16, z10, z11);
    }

    public boolean IsBaseIndoorMapMode() {
        return this.f38347a != 0 && this.f38348b.isBaseIndoorMapMode();
    }

    public boolean IsPointInFocusBarBorder(double d10, double d11, double d12) {
        return this.f38347a != 0 && this.f38348b.isPointInFocusBarBorder(d10, d11, d12);
    }

    public boolean IsPointInFocusIDRBorder(double d10, double d11) {
        return this.f38347a != 0 && this.f38348b.isPointInFocusIDRBorder(d10, d11);
    }

    public boolean IsStreetArrowShown() {
        return this.f38348b.isStreetArrowShown();
    }

    public boolean IsStreetCustomMarkerShown() {
        return this.f38348b.isStreetCustomMarkerShown();
    }

    public boolean IsStreetPOIMarkerShown() {
        return this.f38347a != 0 && this.f38348b.isStreetPOIMarkerShown();
    }

    public boolean IsStreetRoadClickable() {
        return this.f38348b.isStreetRoadClickable();
    }

    public boolean LayersIsShow(long j10) {
        return this.f38348b.layersIsShow(j10);
    }

    public void MoveToScrPoint(int i10, int i11) {
        this.f38348b.moveToScrPoint(i10, i11);
    }

    public void OnBackground() {
        try {
            this.f38349c.readLock().lock();
            if (this.f38347a != 0) {
                this.f38348b.onBackground();
            }
        } finally {
            this.f38349c.readLock().unlock();
        }
    }

    public void OnForeground() {
        try {
            this.f38349c.readLock().lock();
            if (this.f38347a != 0) {
                this.f38348b.onForeground();
            }
        } finally {
            this.f38349c.readLock().unlock();
        }
    }

    public String OnHotcityGet() {
        return this.f38348b.onHotcityGet();
    }

    public void OnPause() {
        try {
            this.f38349c.readLock().lock();
            if (this.f38347a != 0) {
                this.f38348b.onPause();
            }
        } finally {
            this.f38349c.readLock().unlock();
        }
    }

    public boolean OnRecordAdd(int i10) {
        return this.f38348b.onRecordAdd(i10);
    }

    public String OnRecordGetAll() {
        return this.f38348b.onRecordGetAll();
    }

    public String OnRecordGetAt(int i10) {
        return this.f38348b.onRecordGetAt(i10);
    }

    public boolean OnRecordImport(boolean z10, boolean z11) {
        return this.f38348b.onRecordImport(z10, z11);
    }

    public boolean OnRecordReload(int i10, boolean z10) {
        return this.f38348b.onRecordReload(i10, z10);
    }

    public boolean OnRecordRemove(int i10, boolean z10) {
        return this.f38348b.onRecordRemove(i10, z10);
    }

    public boolean OnRecordStart(int i10, boolean z10, int i11) {
        return this.f38348b.onRecordStart(i10, z10, i11);
    }

    public boolean OnRecordSuspend(int i10, boolean z10, int i11) {
        return this.f38348b.onRecordSuspend(i10, z10, i11);
    }

    public void OnResume() {
        try {
            this.f38349c.readLock().lock();
            if (this.f38347a != 0) {
                this.f38348b.onResume();
            }
        } finally {
            this.f38349c.readLock().unlock();
        }
    }

    public String OnSchcityGet(String str) {
        return this.f38348b.onSchcityGet(str);
    }

    public boolean OnUsrcityMsgInterval(int i10) {
        return this.f38348b.onUsrcityMsgInterval(i10);
    }

    public int OnWifiRecordAdd(int i10) {
        return this.f38348b.onWifiRecordAdd(i10);
    }

    public boolean Release() {
        ReadWriteLock readWriteLock;
        Lock lockWriteLock;
        try {
            this.f38349c.writeLock().lock();
            long j10 = this.f38347a;
            if (j10 == 0) {
                return false;
            }
            BaseMapCallback.release(j10);
            this.f38348b.dispose();
            this.f38347a = 0L;
            return true;
        } finally {
            this.f38349c.writeLock().unlock();
        }
    }

    public void Remo() {
    }

    public boolean RemoveItemData(Bundle bundle) {
        return this.f38348b.removeItemData(bundle);
    }

    public void RemoveLayer(long j10) {
        this.f38348b.removeLayer(j10);
    }

    public void RemoveStreetAllCustomMarker() {
        this.f38348b.removeStreetAllCustomMarker();
    }

    public void RemoveStreetCustomMaker(String str) {
        this.f38348b.removeStreetCustomMaker(str);
    }

    public void ResetImageRes() {
        if (this.f38347a != 0) {
            this.f38348b.resetImageRes();
        }
    }

    public boolean ResumeCache() {
        return this.f38348b.resumeCache();
    }

    public boolean SaveCache() {
        try {
            return this.f38348b.saveCache();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void SaveScreenToLocal(String str, String str2) {
        this.f38348b.saveScreenToLocal(str, str2);
    }

    public String ScrPtToGeoPoint(int i10, int i11) {
        return this.f38348b.scrPtToGeoPoint(i10, i11);
    }

    public void SetAllStreetCustomMarkerVisibility(boolean z10) {
        if (this.f38347a != 0) {
            this.f38348b.setAllStreetCustomMarkerVisibility(z10);
        }
    }

    public boolean SetCallback(InterfaceC7897a interfaceC7897a) {
        if (interfaceC7897a == null) {
            return false;
        }
        long j10 = this.f38347a;
        return j10 != 0 && BaseMapCallback.setMapCallback(j10, interfaceC7897a);
    }

    public void SetFocus(long j10, long j11, boolean z10, Bundle bundle) {
        this.f38348b.setFocus(j10, j11, z10, bundle);
    }

    public boolean SetItsPreTime(int i10, int i11, int i12) {
        return this.f38348b.setItsPreTime(i10, i11, i12);
    }

    public boolean SetLayerSceneMode(long j10, int i10) {
        return this.f38348b.setLayerSceneMode(j10, i10);
    }

    public void SetLayersClickable(long j10, boolean z10) {
        this.f38348b.setLayersClickable(j10, z10);
    }

    public void SetLocationLayerData(Bundle bundle) {
        this.f38348b.setLocationLayerData(bundle);
    }

    public int SetMapControlMode(int i10) {
        return this.f38348b.setMapControlMode(i10);
    }

    public void SetMapStatus(Bundle bundle) {
        this.f38348b.setMapStatus(bundle);
    }

    public void SetNewMapStatus(Bundle bundle) {
        this.f38348b.setNewMapStatus(bundle);
    }

    public boolean SetSDKLayerCallback(MapSDKLayerDataInterface mapSDKLayerDataInterface) {
        if (mapSDKLayerDataInterface == null) {
            return false;
        }
        long j10 = this.f38347a;
        return j10 != 0 && BaseMapCallback.setMapSDKCallback(j10, mapSDKLayerDataInterface);
    }

    public void SetStreetArrowShow(boolean z10) {
        this.f38348b.setStreetArrowShow(z10);
    }

    public void SetStreetMarkerClickable(String str, boolean z10) {
        this.f38348b.setStreetMarkerClickable(str, z10);
    }

    public void SetStreetRoadClickable(boolean z10) {
        this.f38348b.setStreetRoadClickable(z10);
    }

    public void SetStyleMode(int i10) {
        this.f38348b.setStyleMode(i10);
    }

    public void SetTargetStreetCustomMarkerVisibility(boolean z10, String str) {
        if (this.f38347a != 0) {
            this.f38348b.setTargetStreetCustomMarkerVisibility(z10, str);
        }
    }

    public void ShowBaseIndoorMap(boolean z10) {
        this.f38348b.showBaseIndoorMap(z10);
    }

    public void ShowHotMap(boolean z10, int i10) {
        this.f38348b.showHotMap(z10, i10);
    }

    public void ShowLayers(long j10, boolean z10) {
        if (this.f38347a != 0) {
            this.f38348b.showLayers(j10, z10);
        }
    }

    public void ShowMistMap(boolean z10, String str) {
        this.f38348b.showMistMap(z10, str);
    }

    public void ShowSatelliteMap(boolean z10) {
        this.f38348b.showSatelliteMap(z10);
    }

    public void ShowStreetPOIMarker(boolean z10) {
        if (this.f38347a != 0) {
            this.f38348b.showStreetPOIMarker(z10);
        }
    }

    public void ShowStreetRoadMap(boolean z10) {
        this.f38348b.showStreetRoadMap(z10);
    }

    public void ShowTrafficMap(boolean z10) {
        this.f38348b.showTrafficMap(z10);
    }

    public void StartIndoorAnimation() {
        this.f38348b.startIndoorAnimation();
    }

    public boolean SwitchBaseIndoorMapFloor(String str, String str2) {
        return this.f38348b.switchBaseIndoorMapFloor(str, str2);
    }

    public boolean SwitchLayer(long j10, long j11) {
        return this.f38348b.switchLayer(j10, j11);
    }

    public void UpdateLayers(long j10) {
        this.f38348b.updateLayers(j10);
    }

    public void add3DModelIDForFilterList(String str) {
        this.f38348b.add3DModelIDForFilterList(str);
    }

    public boolean addBmLayerBelow(long j10, long j11, int i10, int i11) {
        return this.f38348b.addBmLayerBelow(j10, j11, i10, i11);
    }

    public void addHexagonMapData(long j10, Bundle bundle) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.addHexagonMapData(j10, bundle);
    }

    public void addOneOverlayItem(Bundle bundle) {
        this.f38348b.addOneOverlayItem(bundle);
    }

    public void addOverlayItems(Bundle[] bundleArr, int i10) {
        this.f38348b.addOverlayItems(bundleArr, i10);
    }

    public boolean addSDKTileData(Bundle bundle) {
        return this.f38348b.nativeAddTileOverlay(this.f38347a, bundle);
    }

    public void cancelPreload(int i10) {
        this.f38348b.cancelPreload(i10);
    }

    public boolean cleanCache(int i10, boolean z10) {
        return this.f38348b.cleanCache(i10, z10);
    }

    public boolean cleanSDKTileDataCache(long j10) {
        return this.f38348b.nativeCleanSDKTileDataCache(this.f38347a, j10);
    }

    public void clearFullscreenMaskColor() {
        this.f38348b.clearFullscreenMaskColor();
    }

    public void clearHeatMapLayerCache(long j10) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.clearHeatMapLayerCache(j10);
    }

    public void clearHexagonLayerCache(long j10) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.clearHexagonLayerCache(j10);
    }

    public void clearParticleSystemMemory() {
        this.f38348b.clearParticleSystemMemory();
    }

    public void clearUniversalLayer() {
        this.f38348b.clearUniversalLayer();
    }

    public void closeParticleEffect(String str) {
        this.f38348b.closeParticleEffect(str);
    }

    public void closeParticleEffectByType(int i10) {
        this.f38348b.closeParticleEffectByType(i10);
    }

    public boolean customParticleEffectByType(int i10, Bundle bundle) {
        return this.f38348b.customParticleEffectByType(i10, bundle);
    }

    public void enablePOIAnimation(boolean z10) {
        try {
            this.f38349c.readLock().lock();
            this.f38348b.enablePOIAnimation(z10);
        } finally {
            this.f38349c.readLock().unlock();
        }
    }

    public void entryFeedTopic(int i10, String str, String str2) {
        this.f38348b.entrySearchTopic(i10, str, str2);
    }

    public void entrySearchTopic(int i10) {
        this.f38348b.entrySearchTopic(i10, "", "");
    }

    public void exitSearchTopic() {
        this.f38348b.exitSearchTopic();
    }

    public void focusTrafficUGCLabel() {
        this.f38348b.focusTrafficUGCLabel();
    }

    public String geoPt3ToScrPoint(int i10, int i11, int i12) {
        return this.f38348b.geoPt3ToScrPoint(i10, i11, i12);
    }

    public boolean get3DModelEnable() {
        return this.f38348b.get3DModelEnable();
    }

    public Bundle getBaseRoadData() {
        NABaseMap nABaseMap;
        if (isSupBackgroundDraw() && (nABaseMap = this.f38348b) != null) {
            return nABaseMap.getBaseRoadData();
        }
        return null;
    }

    public boolean getCityInfoByBound(Bundle bundle) {
        return this.f38348b.getCityInfoByBound(bundle);
    }

    public String getCurDrawPoiInfo(int i10) {
        return this.f38348b.getCurDrawPoiInfo(i10);
    }

    public boolean getCustomTrafficColorEnable() {
        return this.f38348b.getCustomTrafficColorEnable();
    }

    public boolean getDEMEnable() {
        return this.f38348b.getDEMEnable();
    }

    public float getDpiScale() {
        return this.f38348b.getDpiScale();
    }

    public boolean getDrawHouseHeightEnable() {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return false;
        }
        return nABaseMap.getDrawHouseHeightEnable();
    }

    public int getFontSizeLevel() {
        return this.f38348b.getFontSizeLevel();
    }

    public int getHouseSmoothLevel() {
        return this.f38348b.getHouseSmoothLevel();
    }

    public int getIndoorMapShowMode(String str) {
        return this.f38348b.getIndoorMapShowMode(str);
    }

    public long getLayerIDByTag(String str) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return 0L;
        }
        return nABaseMap.getLayerIDByTag(str);
    }

    public boolean getMapBarData(Bundle bundle) {
        return this.f38348b.getMapBarData(bundle);
    }

    public int getMapLanguage() {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return 0;
        }
        return nABaseMap.getMapLanguage();
    }

    public int getMapScene() {
        return this.f38348b.getMapScene();
    }

    public int getMapSceneAttr() {
        return this.f38348b.getMapSceneAttr();
    }

    public Bundle getMapStatusLimits() {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return null;
        }
        return nABaseMap.getMapStatusLimits();
    }

    public boolean getMapStatusLimitsLevel(int[] iArr) {
        return this.f38348b.getMapStatusLimitsLevel(iArr);
    }

    public int getMapTheme() {
        return this.f38348b.getMapTheme();
    }

    public String getPoiMarkData(int i10, int i11, int i12, int i13, boolean z10) {
        return this.f38348b.getPoiMarkData(i10, i11, i12, i13, z10);
    }

    public boolean getPoiTagEnable(int i10) {
        return this.f38348b.getPoiTagEnable(i10);
    }

    public float[] getProjectionMatrix() {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return null;
        }
        float[] fArr = new float[16];
        nABaseMap.getProjectMatrix(fArr);
        return fArr;
    }

    public String getProjectionPt(String str) {
        return this.f38348b.getProjectionPt(str);
    }

    public int getScaleLevel(int i10, int i11) {
        return this.f38348b.getScaleLevel(i10, i11);
    }

    public int getSkyboxStyle() {
        return this.f38348b.getSkyboxStyle();
    }

    public String getStreetRoadNearPointFromCenter(double d10, double d11, int i10) {
        return this.f38348b.getStreetRoadNearPointFromCenter(d10, d11, i10);
    }

    public float[] getViewMatrix() {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return null;
        }
        float[] fArr = new float[16];
        nABaseMap.getViewMatrix(fArr);
        return fArr;
    }

    public boolean getVirtualPoiShowEnable() {
        return this.f38348b.getVirtualPoiShowEnable();
    }

    public boolean importMapTheme(int i10) {
        return this.f38348b.importMapTheme(i10);
    }

    public boolean initCustomStyle(String str, String str2) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return false;
        }
        return nABaseMap.initCustomStyle(str, str2);
    }

    public void initHeatMapData(long j10, Bundle bundle) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.initHeatMapData(j10, bundle);
    }

    public boolean initWithOptions(Bundle bundle, boolean z10) {
        return this.f38347a != 0 && this.f38348b.initWithOptions(bundle, z10);
    }

    public void interruptDraw(boolean z10) {
        this.f38348b.interruptDraw(z10);
    }

    public boolean isAnimationRunning() {
        return this.f38348b.isAnimationRunning();
    }

    public boolean isBaseIndoorMapShow() {
        return this.f38347a != 0 && this.f38348b.isBaseIndoorMapShow();
    }

    public boolean isEnableIndoor3D() {
        return this.f38348b.isEnableIndoor3D();
    }

    public boolean isNaviMode() {
        return this.f38348b.isNaviMode();
    }

    public boolean isSupBackgroundDraw() {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return false;
        }
        return nABaseMap.isSupBackgroundDraw();
    }

    public boolean moveLayerBelow(long j10, String str) {
        return this.f38348b.moveLayerBelow(j10, str);
    }

    public boolean moveLayerBelowTo(long j10, int i10) {
        return this.f38348b.moveLayerBelowTo(j10, i10);
    }

    public boolean performAction(String str) {
        return this.f38348b.performAction(str);
    }

    public boolean preLoad(int i10, List<C7664i> list) {
        return this.f38348b.preLoad(i10, list);
    }

    public void preLoadParticleFile(String str) {
        this.f38348b.preLoadParticleFile(str);
    }

    public byte[] readMapResData(String str) {
        return this.f38348b.readMapResData(str);
    }

    public void recycleMemory(int i10) {
        this.f38348b.recycleMemory(i10);
    }

    public boolean releaseFromOfflineMap() {
        ReadWriteLock readWriteLock;
        Lock lockWriteLock;
        try {
            this.f38349c.writeLock().lock();
            if (this.f38347a == 0) {
                return false;
            }
            this.f38348b.dispose();
            this.f38347a = 0L;
            return true;
        } finally {
            this.f38349c.writeLock().unlock();
        }
    }

    public void remove3DModelIDForFilterList(String str) {
        this.f38348b.remove3DModelIDForFilterList(str);
    }

    public void removeBmLayer(long j10) {
        this.f38348b.removeBmLayer(j10);
    }

    public void removeOneOverlayItem(Bundle bundle) {
        this.f38348b.removeOneOverlayItem(bundle);
    }

    public void removeOverlayItems(Bundle[] bundleArr) {
        this.f38348b.removeOneOverlayItems(bundleArr);
    }

    public void renderDone() {
        try {
            this.f38349c.readLock().lock();
            this.f38348b.renderDone();
        } finally {
            this.f38349c.readLock().unlock();
        }
    }

    public void renderInit(int i10, int i11, Surface surface, int i12) {
        try {
            this.f38349c.readLock().lock();
            this.f38348b.renderInit(i10, i11, surface, i12);
        } finally {
            this.f38349c.readLock().unlock();
        }
    }

    public int renderRender() {
        try {
            this.f38349c.readLock().lock();
            return this.f38348b.renderRender();
        } finally {
            this.f38349c.readLock().unlock();
        }
    }

    public void renderResize(int i10, int i11) {
        try {
            this.f38349c.readLock().lock();
            this.f38348b.renderResize(i10, i11);
        } finally {
            this.f38349c.readLock().unlock();
        }
    }

    public void resize(int i10, int i11) {
        if (this.f38347a != 0) {
            this.f38348b.renderResize(i10, i11);
        }
    }

    public void set3DModelEnable(boolean z10) {
        this.f38348b.set3DModelEnable(z10);
    }

    public void setAutoEnter3DByZoomIn(boolean z10) {
        this.f38348b.setAutoEnter3DByZoomIn(z10);
    }

    public void setBackgroundColor(int i10) {
        this.f38348b.setBackgroundColor(i10);
    }

    public void setCustomStyleEnable(boolean z10) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setCustomStyleEnable(z10);
    }

    public void setCustomTrafficColor(int i10, int i11, int i12, int i13, boolean z10) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setCustomTrafficColorEnable(z10);
        this.f38348b.setCustomTrafficColor(i10, i11, i12, i13);
    }

    public void setCustomTrafficColorEnable(boolean z10) {
        this.f38348b.setCustomTrafficColorEnable(z10);
    }

    public void setDEMEnable(boolean z10) {
        this.f38348b.setDEMEnable(z10);
    }

    public void setDpiScale(float f10) {
        this.f38348b.setDpiScale(f10);
    }

    public void setDrawHouseHeightEnable(boolean z10) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setDrawHouseHeightEnable(z10);
    }

    public void setEnableIndoor3D(boolean z10) {
        this.f38348b.setEnableIndoor3D(z10);
    }

    public void setFeatureConfig(String str) throws JSONException {
        this.f38348b.setFeatureConfig(str);
    }

    public void setFontSizeLevel(int i10) {
        this.f38348b.setFontSizeLevel(i10);
    }

    public void setFullscreenMaskColor(int i10) {
        this.f38348b.setFullscreenMaskColor(i10);
    }

    public void setGlobalLightEnable(boolean z10) {
        this.f38348b.setGlobalLightEnable(z10);
    }

    public void setHeatMapFrameAnimationIndex(long j10, int i10) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setHeatMapFrameAnimationIndex(j10, i10);
    }

    public void setHouseSmoothLevel(int i10) {
        this.f38348b.setHouseSmoothLevel(i10);
    }

    public void setIndoorMapShowMode(String str, int i10) {
        this.f38348b.setIndoorMapShowMode(str, i10);
    }

    public void setLittle3DEnable(boolean z10) {
        this.f38348b.setLittle3DEnable(z10);
    }

    public void setMapBackgroundImage(Bundle bundle) {
        this.f38348b.setMapBackgroundImage(bundle);
    }

    public void setMapLanguage(int i10, boolean z10) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMapLanguage(i10, z10);
    }

    public void setMapScene(int i10) {
        this.f38348b.setMapScene(i10);
    }

    public boolean setMapSceneAttr(int i10) {
        return this.f38348b.setMapSceneAttr(i10);
    }

    public void setMapStatusLimits(Bundle bundle) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMapStatusLimits(bundle);
    }

    public boolean setMapStatusLimitsLevel(int i10, int i11) {
        return this.f38348b.setMapStatusLimitsLevel(i10, i11);
    }

    public boolean setMapTheme(int i10, Bundle bundle) {
        return this.f38348b.setMapTheme(i10, bundle);
    }

    public boolean setMapThemeScene(int i10, int i11, Bundle bundle) {
        return this.f38348b.setMapThemeScene(i10, i11, bundle);
    }

    public void setMaxAndMinZoomLevel(Bundle bundle) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setMaxAndMinZoomLevel(bundle);
    }

    public void setPoiTagEnable(int i10, boolean z10) {
        this.f38348b.setPoiTagEnable(i10, z10);
    }

    public void setRecommendPOIScene(int i10) {
        this.f38348b.setRecommendPOIScene(i10);
    }

    public void setSkyboxStyle(int i10) {
        this.f38348b.setSkyboxStyle(i10);
    }

    public void setStreetLayerNewDesignFlag(boolean z10) {
        this.f38348b.setStreetLayerNewDesignFlag(z10);
    }

    public void setSupBackgroundDraw(boolean z10) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.setSupBackgroundDraw(z10);
    }

    public boolean setTestSwitch(boolean z10) {
        return this.f38348b.setTestSwitch(z10);
    }

    public void setTrafficUGCData(String str) {
        this.f38348b.setTrafficUGCData(str);
    }

    public void setUniversalFilter(String str) {
        this.f38348b.setUniversalFilter(str);
    }

    public void setVirtualPoiShowEnable(boolean z10) {
        this.f38348b.setVirtualPoiShowEnable(z10);
    }

    public void showFootMarkGrid(boolean z10, String str) {
        this.f38348b.showFootMarkGrid(z10, str);
    }

    public void showOperatorDataByType(boolean z10, int i10) {
        this.f38348b.showOperatorDataByType(z10, i10);
    }

    public boolean showParticleEffect(int i10) {
        return this.f38348b.showParticleEffect(i10);
    }

    public boolean showParticleEffectByFileName(String str) {
        return this.f38348b.showParticleEffectByFileName(str);
    }

    public boolean showParticleEffectByFilenameAndPos(String str, float f10, float f11, float f12) {
        return this.f38348b.showParticleEffectByFilenameAndPos(str, f10, f11, f12);
    }

    public boolean showParticleEffectByName(String str, boolean z10) {
        return this.f38348b.showParticleEffectByName(str, z10);
    }

    public boolean showParticleEffectByType(int i10) {
        return this.f38348b.showParticleEffectByType(i10);
    }

    public boolean showParticleEffectByTypeAndPos(int i10, float f10, float f11, float f12) {
        return this.f38348b.showParticleEffectByTypeAndPos(i10, f10, f11, f12);
    }

    public boolean showParticleEffectByTypeAndStyleID(int i10, int i11) {
        return this.f38348b.showParticleEffectByTypeAndStyleID(i10, i11);
    }

    public void showStreetPopup(boolean z10) {
        this.f38348b.showStreetPopup(z10);
    }

    public void showTopicPOI(String str, boolean z10, String str2, boolean z11) {
        this.f38348b.showTopicPOI(str, z10, str2, z11);
    }

    public void showTrafficUGCMap(boolean z10) {
        this.f38348b.showTrafficUGCMap(z10);
    }

    public void showUniversalLayer(Bundle bundle) {
        this.f38348b.showUniversalLayer(bundle);
    }

    public void startHeatMapFrameAnimation(long j10) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.startHeatMapFrameAnimation(j10);
    }

    public void stopHeatMapFrameAnimation(long j10) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.stopHeatMapFrameAnimation(j10);
    }

    public void surfaceDestroyed(Surface surface) {
        try {
            this.f38349c.readLock().lock();
            this.f38348b.surfaceDestroyed(surface);
        } finally {
            this.f38349c.readLock().unlock();
        }
    }

    public void switchDayOrDarkTheme(int i10, boolean z10) {
        this.f38348b.switchDayOrDarkTheme(i10, z10);
    }

    public void unFocusTrafficUGCLabel() {
        this.f38348b.unFocusTrafficUGCLabel();
    }

    public void updateBaseLayers() {
        this.f38348b.updateBaseLayers();
    }

    public void updateDrawFPS() {
        this.f38348b.updateDrawFPS();
    }

    public void updateFootMarkGrid() {
        this.f38348b.updateFootMarkGrid();
    }

    public void updateHeatMapData(long j10, Bundle bundle) {
        NABaseMap nABaseMap = this.f38348b;
        if (nABaseMap == null) {
            return;
        }
        nABaseMap.updateHeatMapData(j10, bundle);
    }

    public void updateOneOverlayItem(Bundle bundle) {
        this.f38348b.updateOneOverlayItem(bundle);
    }

    public boolean updateSDKTile(Bundle bundle) {
        return this.f38348b.nativeUpdateSDKTile(this.f38347a, bundle);
    }

    public String worldPointToScreenPoint(float f10, float f11, float f12) {
        return this.f38348b.worldPointToScreenPoint(f10, f11, f12);
    }

    public void AddItemData(Bundle bundle) {
        AddItemData(bundle, false);
    }

    public void ShowHotMap(boolean z10, int i10, String str) {
        this.f38348b.showHotMap(z10, i10, str);
    }

    public Bundle GetMapStatus(boolean z10) {
        return this.f38348b.getMapStatus(z10);
    }

    public void setCustomTrafficColor(int i10, int i11, int i12, int i13) {
        this.f38348b.setCustomTrafficColor(i10, i11, i12, i13);
    }
}
