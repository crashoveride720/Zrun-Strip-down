package com.baidu.mapapi.map;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: com.baidu.mapapi.map.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3836b<T> extends BaseBackgroundDrawLayer {
    protected MapController mController;
    protected T mEntity;

    public AbstractC3836b(Context context) {
        super(context);
    }

    public final void toScreenLocation(int i10, int i11, Point point) {
        if (point == null) {
            return;
        }
        MapController mapController = this.mController;
        if (mapController == null) {
            point.setTo(-1.0d, -1.0d);
            return;
        }
        AppBaseMap baseMap = mapController.getBaseMap();
        if (baseMap == null) {
            point.setTo(-1.0d, -1.0d);
            return;
        }
        String strGeoPtToScrPoint = baseMap.GeoPtToScrPoint(i10, i11);
        if (TextUtils.isEmpty(strGeoPtToScrPoint)) {
            point.setTo(-1.0d, -1.0d);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strGeoPtToScrPoint);
            point.setIntX(jSONObject.optInt("scrx", -1));
            point.setIntY(jSONObject.optInt("scry", -1));
        } catch (JSONException unused) {
            point.setTo(-1.0d, -1.0d);
        }
    }

    public void updateEntity(T t10) {
        this.mEntity = t10;
    }

    public final void updateMapController(MapController mapController) {
        this.mController = mapController;
    }

    public AbstractC3836b(Context context, int i10) {
        super(context, i10);
    }

    public final void toScreenLocation(LatLng latLng, Point point) {
        if (latLng == null) {
            return;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        toScreenLocation((int) geoPointLl2mc.getLongitude(), (int) geoPointLl2mc.getLatitude(), point);
    }
}
