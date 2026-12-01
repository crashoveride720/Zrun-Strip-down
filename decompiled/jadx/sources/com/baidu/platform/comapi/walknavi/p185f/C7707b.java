package com.baidu.platform.comapi.walknavi.p185f;

import android.content.Context;
import android.os.Bundle;
import com.baidu.mapapi.common.EnvironmentUtilities;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapTextureView;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.baidu.platform.comapi.wnplatform.walkmap.WNaviBaiduMap;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.f.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7707b {

    /* JADX INFO: renamed from: a */
    private static MapController f37389a;

    /* JADX INFO: renamed from: b */
    private MapTextureView f37390b;

    public C7707b(Context context) {
        this.f37390b = null;
        this.f37390b = new MapTextureView(context);
        if (f37389a == null) {
            MapController mapController = new MapController();
            f37389a = mapController;
            mapController.createByDuplicateAppBaseMap(WNaviBaiduMap.getId());
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, 18.0d);
        bundle.putDouble("centerptx", 1.295815798E7d);
        bundle.putDouble("centerpty", 4825999.74d);
        bundle.putDouble("centerptz", 0.0d);
        bundle.putInt("left", 0);
        bundle.putInt("top", 0);
        int screenHeight = SysOSUtil.getInstance().getScreenHeight();
        bundle.putInt("right", SysOSUtil.getInstance().getScreenWidth());
        bundle.putInt("bottom", screenHeight);
        bundle.putString("modulePath", SysOSUtil.getInstance().getOutputDirPath());
        bundle.putString("appSdcardPath", SysOSUtil.getInstance().getExternalFilesDir());
        bundle.putString("appCachePath", SysOSUtil.getInstance().getOutputCache());
        bundle.putString("appSecondCachePath", SysOSUtil.getInstance().getOutputCache());
        bundle.putInt("mapTmpMax", EnvironmentUtilities.getMapTmpStgMax());
        bundle.putInt("domTmpMax", EnvironmentUtilities.getDomTmpStgMax());
        bundle.putInt("itsTmpMax", EnvironmentUtilities.getItsTmpStgMax());
        bundle.putInt("ssgTmpMax", EnvironmentUtilities.getSsgTmpStgMax());
        MapController mapController2 = f37389a;
        if (mapController2 != null) {
            mapController2.initMapResources(bundle);
            this.f37390b.attachBaseMapController(f37389a);
        }
    }

    /* JADX INFO: renamed from: a */
    public MapTextureView m41166a() {
        return this.f37390b;
    }

    /* JADX INFO: renamed from: b */
    public void m41167b() {
        MapController mapController = f37389a;
        if (mapController == null || mapController.getBaseMap() == null) {
            return;
        }
        f37389a.getBaseMap().ResetImageRes();
    }
}
