package com.baidu.platform.comapi.map;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class InnerOverlay extends Overlay {

    /* JADX INFO: renamed from: a */
    protected String f36807a;

    /* JADX INFO: renamed from: b */
    protected Bundle f36808b;

    /* JADX INFO: renamed from: c */
    private boolean f36809c;
    public AppBaseMap mBaseMap;

    public InnerOverlay(int i10, AppBaseMap appBaseMap) {
        this.mBaseMap = null;
        this.f36807a = null;
        this.f36808b = null;
        this.f36809c = true;
        setType(i10);
        this.mBaseMap = appBaseMap;
    }

    public boolean IsOverlayShow() {
        AppBaseMap appBaseMap;
        return (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0 || !this.mBaseMap.LayersIsShow(this.mLayerID)) ? false : true;
    }

    public void SetMapParam(long j10, AppBaseMap appBaseMap) {
        this.mLayerID = j10;
        this.mBaseMap = appBaseMap;
    }

    public void SetOverlayShow(boolean z10) {
        AppBaseMap appBaseMap;
        if (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0) {
            return;
        }
        long jCurrentTimeMillis = C7666k.f37197a ? System.currentTimeMillis() : 0L;
        this.mBaseMap.ShowLayers(this.mLayerID, z10);
        if (C7666k.f37197a) {
            C7666k.m40909a("InnerOverlay", "ShowLayer:" + this.mLayerID + SystemInfoUtil.COLON + z10 + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public void UpdateOverlay() {
        AppBaseMap appBaseMap;
        if (this.mLayerID == 0 || (appBaseMap = this.mBaseMap) == null || appBaseMap.GetId() == 0) {
            return;
        }
        long jCurrentTimeMillis = C7666k.f37197a ? System.currentTimeMillis() : 0L;
        this.mBaseMap.UpdateLayers(this.mLayerID);
        if (C7666k.f37197a) {
            C7666k.m40909a("InnerOverlay", "UpdateLayer:" + this.mLayerID + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public boolean addedToMapView() {
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap != null && appBaseMap.GetId() != 0) {
            long jCurrentTimeMillis = C7666k.f37197a ? System.currentTimeMillis() : 0L;
            this.mLayerID = this.mBaseMap.AddLayer(getUpdateType(), getUpdateTimeInterval(), getLayerTag());
            if (C7666k.f37197a) {
                C7666k.m40909a("InnerOverlay", "AddLayer:" + this.mLayerID + " type:" + this.mType + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
            }
            long j10 = this.mLayerID;
            if (j10 != 0) {
                this.mBaseMap.SetLayersClickable(j10, this.f36809c);
                SetOverlayShow(getDefaultShowStatus());
                return true;
            }
        }
        return false;
    }

    public void clear() {
        long jCurrentTimeMillis = C7666k.f37197a ? System.currentTimeMillis() : 0L;
        if (!TextUtils.isEmpty(this.f36807a)) {
            this.f36807a = null;
            AppBaseMap appBaseMap = this.mBaseMap;
            if (appBaseMap != null) {
                appBaseMap.ClearLayer(this.mLayerID);
            }
        }
        if (C7666k.f37197a) {
            C7666k.m40909a("InnerOverlay", "ClearLayer:" + this.mLayerID + " tag:" + getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms]");
        }
    }

    public String getData() {
        return this.f36807a;
    }

    public boolean getDefaultShowStatus() {
        return false;
    }

    public String getLayerTag() {
        return "default";
    }

    public Bundle getParam() {
        return this.f36808b;
    }

    public int getType() {
        return this.mType;
    }

    public int getUpdateTimeInterval() {
        return 0;
    }

    public int getUpdateType() {
        return 0;
    }

    public void setClickAble(boolean z10) {
        this.f36809c = z10;
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap == null || appBaseMap.GetId() == 0) {
            return;
        }
        long j10 = this.mLayerID;
        if (j10 != 0) {
            this.mBaseMap.SetLayersClickable(j10, z10);
        }
    }

    public void setData(String str) {
        if (str != null) {
            this.f36807a = str;
        }
    }

    public void setFocus(int i10, boolean z10, String str) {
        AppBaseMap appBaseMap = this.mBaseMap;
        if (appBaseMap == null || appBaseMap.GetId() == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("uid", str);
        }
        this.mBaseMap.SetFocus(this.mLayerID, i10, z10, bundle);
    }

    public void setParam(Bundle bundle) {
        this.f36808b = bundle;
    }

    public void setType(int i10) {
        this.mType = i10;
    }

    public InnerOverlay(int i10) {
        this.mBaseMap = null;
        this.f36807a = null;
        this.f36808b = null;
        this.f36809c = true;
        setType(i10);
    }

    public InnerOverlay() {
        this.mBaseMap = null;
        this.f36807a = null;
        this.f36808b = null;
        this.f36809c = true;
    }

    public void setFocus(int i10, boolean z10) {
        setFocus(i10, z10, null);
    }
}
