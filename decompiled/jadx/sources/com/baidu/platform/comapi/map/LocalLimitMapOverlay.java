package com.baidu.platform.comapi.map;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.umeng.ccg.C11902a;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class LocalLimitMapOverlay extends InnerOverlay {
    private byte[] extData;
    private boolean isAccShow;
    private boolean isHasClearLayer;
    private float level;
    private List<byte[]> mLimitList;
    private int scene;

    /* JADX INFO: renamed from: x */
    private double f36820x;

    /* JADX INFO: renamed from: y */
    private double f36821y;

    public LocalLimitMapOverlay(AppBaseMap appBaseMap) {
        super(37, appBaseMap);
        this.isAccShow = false;
        this.isHasClearLayer = false;
    }

    private String generateJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ud", "");
            jSONObject.put(MapBundleKey.MapObjKey.OBJ_LEVEL, this.level);
            jSONObject.put(C11902a.f67825j, this.scene);
            jSONObject.put("x", this.f36820x);
            jSONObject.put("y", this.f36821y);
            jSONObject.put("rs_add", 0);
            jSONObject.put("show_force", this.isAccShow ? 1 : 0);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void clear() {
        if (TextUtils.isEmpty(getData()) && this.extData != null) {
            setData("{}");
        }
        this.isHasClearLayer = true;
        super.clear();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getData() {
        byte[] bArr;
        List<byte[]> list = this.mLimitList;
        return ((list == null || list.size() <= 0) && ((bArr = this.extData) == null || bArr.length <= 0)) ? "" : generateJson();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getLayerTag() {
        return MapController.LOCAL_LIMIT_MAP_LAYER_TAG;
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public Bundle getParam() {
        Bundle bundle = new Bundle();
        if (this.isHasClearLayer) {
            this.mLimitList = null;
            this.extData = null;
        }
        List<byte[]> list = this.mLimitList;
        if (list == null || list.size() <= 0) {
            byte[] bArr = this.extData;
            if (bArr != null && bArr.length > 1) {
                Bundle bundle2 = new Bundle();
                bundle2.putByteArray("data", this.extData);
                bundle2.putInt("len", this.extData.length);
                bundle.putParcelableArray("imge_ext", new Bundle[]{bundle2});
                this.extData = null;
            }
            return bundle;
        }
        int size = this.mLimitList.size();
        Bundle[] bundleArr = new Bundle[size];
        for (int i10 = 0; i10 < size; i10++) {
            byte[] bArr2 = this.mLimitList.get(i10);
            this.extData = bArr2;
            if (bArr2 != null && bArr2.length > 1) {
                Bundle bundle3 = new Bundle();
                bundle3.putByteArray("data", this.extData);
                bundle3.putInt("len", this.extData.length);
                bundleArr[i10] = bundle3;
                this.extData = null;
            }
        }
        bundle.putParcelableArray("imge_ext", bundleArr);
        this.mLimitList = null;
        return bundle;
    }

    public void setIsAccShow(boolean z10) {
        this.isAccShow = z10;
    }

    public void setLevel(float f10) {
        this.level = f10;
    }

    public void setLimitList(List<byte[]> list) {
        this.mLimitList = list;
        this.isHasClearLayer = false;
    }

    public void setRouteExtData(byte[] bArr) {
        this.extData = bArr;
        this.isHasClearLayer = false;
    }

    public void setScene(int i10) {
        this.scene = i10;
    }

    public void setX(double d10) {
        this.f36820x = d10;
    }

    public void setY(double d10) {
        this.f36821y = d10;
    }
}
