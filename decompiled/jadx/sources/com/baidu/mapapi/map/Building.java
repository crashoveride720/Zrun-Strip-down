package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.BuildingInfo;
import com.baidu.mapsdkplatform.comapi.map.C4101t;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmPrism;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Building extends Prism {

    /* JADX INFO: renamed from: p */
    BuildingInfo f18301p;

    /* JADX INFO: renamed from: s */
    int f18304s;

    /* JADX INFO: renamed from: v */
    BitmapDescriptor f18307v;

    /* JADX INFO: renamed from: x */
    int f18309x;

    /* JADX INFO: renamed from: y */
    boolean f18310y;

    /* JADX INFO: renamed from: q */
    float f18302q = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: r */
    float f18303r = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: t */
    int f18305t = 0;

    /* JADX INFO: renamed from: u */
    boolean f18306u = false;

    /* JADX INFO: renamed from: w */
    Prism.AnimateType f18308w = Prism.AnimateType.AnimateNormal;

    /* JADX INFO: renamed from: z */
    boolean f18311z = false;

    /* JADX INFO: renamed from: A */
    float f18300A = 5.0f;

    public enum AnimateType {
        AnimateSlow,
        AnimateNormal,
        AnimateFast
    }

    public Building() {
        this.type = EnumC4085d.prism;
    }

    @Override // com.baidu.mapapi.map.Prism, com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        BuildingInfo buildingInfo = this.f18301p;
        if (buildingInfo != null) {
            bundle.putDouble("m_height", buildingInfo.getHeight());
            bundle.putString("encodedPoints", this.f18301p.getGeom());
            bundle.putInt("encodePointType", EncodePointType.BUILDINGINFO.ordinal());
            bundle.putInt("m_showLevel", this.f18309x);
            bundle.putInt("m_isAnimation", this.f18310y ? 1 : 0);
            bundle.putInt("m_has_floor", this.f18306u ? 1 : 0);
            bundle.putFloat("m_floor_height", this.f18302q);
            bundle.putFloat("m_last_floor_height", this.f18303r);
            Overlay.m16848a(this.f18305t, bundle);
            if (this.f18307v != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putBundle("image_info", this.f18307v.m16739a());
                bundle.putBundle("m_floor_image", bundle2);
            }
            bundle.putInt("m_buildingFloorAnimateType", this.f18308w.ordinal());
            bundle.putInt("m_isRoundedCorner", this.f18311z ? 1 : 0);
            bundle.putFloat("m_roundedCornerRadius", this.f18300A);
        }
        bundle.putInt("m_isBuilding", this.f18301p != null ? 1 : 0);
        int iHashCode = hashCode();
        this.f18304s = iHashCode;
        bundle.putInt("buildingId", iHashCode);
        return bundle;
    }

    public Prism.AnimateType getBuildingFloorAnimateType() {
        return this.f18308w;
    }

    public int getBuildingId() {
        return this.f18304s;
    }

    public BuildingInfo getBuildingInfo() {
        return this.f18301p;
    }

    public int getFloorColor() {
        return this.f18305t;
    }

    public float getFloorHeight() {
        return this.f18302q;
    }

    public BitmapDescriptor getFloorSideTextureImage() {
        return this.f18307v;
    }

    @Override // com.baidu.mapapi.map.Prism
    public float getHeight() {
        return this.f18894g;
    }

    @Override // com.baidu.mapapi.map.Prism
    public List<LatLng> getPoints() {
        return this.f18897j;
    }

    public float getRoundedCornerRadius() {
        return this.f18300A;
    }

    public int getShowLevel() {
        return this.f18309x;
    }

    @Override // com.baidu.mapapi.map.Prism
    public int getSideFaceColor() {
        return this.f18900m;
    }

    @Override // com.baidu.mapapi.map.Prism
    public int getTopFaceColor() {
        return this.f18899l;
    }

    public boolean isAnimation() {
        return this.f18310y;
    }

    public boolean isRoundedCorner() {
        return this.f18311z;
    }

    public void setAnimation(boolean z10) {
        BmPrism bmPrism;
        this.f18310y = z10;
        if (!OverlayUtil.isOverlayUpgrade() || (bmPrism = this.f18902o) == null || this.f18760f == null) {
            return;
        }
        bmPrism.m40522c(z10);
        this.f18760f.m40484b();
    }

    public void setBuildingFloorAnimateType(Prism.AnimateType animateType) {
        this.f18308w = animateType;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmPrism bmPrism = this.f18902o;
        if (bmPrism == null || this.f18760f == null) {
            return;
        }
        bmPrism.m40529f(this.f18308w.ordinal());
        this.f18760f.m40484b();
    }

    public void setBuildingInfo(BuildingInfo buildingInfo) {
        if (buildingInfo == null) {
            return;
        }
        this.f18301p = buildingInfo;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmPrism bmPrism = this.f18902o;
        if (bmPrism == null || this.f18760f == null) {
            return;
        }
        bmPrism.m40520c();
        float height = this.f18301p.getHeight();
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = new C4101t().m17785d(this.f18301p.getGeom()).iterator();
        while (it.hasNext()) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(it.next());
            arrayList.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        this.f18898k.m40460a(arrayList);
        this.f18902o.m40515a(this.f18898k);
        this.f18902o.m40521c(height);
        this.f18760f.m40484b();
    }

    public void setFloorColor(int i10) {
        this.f18306u = true;
        this.f18305t = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18902o == null || this.f18760f == null) {
            return;
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        BmSurfaceStyle bmSurfaceStyle2 = new BmSurfaceStyle();
        bmSurfaceStyle.m40556a(this.f18305t);
        bmSurfaceStyle2.m40556a(this.f18305t);
        if (this.f18307v != null) {
            bmSurfaceStyle.m40557a(new BmBitmapResource(this.f18307v.getBitmap()));
        }
        this.f18902o.m40528e(this.f18306u);
        this.f18902o.m40517b(bmSurfaceStyle2);
        this.f18902o.m40514a(bmSurfaceStyle);
        this.f18760f.m40484b();
    }

    public void setFloorHeight(float f10) {
        BuildingInfo buildingInfo = this.f18301p;
        if (buildingInfo == null) {
            return;
        }
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            this.f18303r = this.f18302q;
            this.f18302q = LlmConfig.TEMPERATURE_MIN;
            return;
        }
        float height = buildingInfo.getHeight();
        float f11 = this.f18302q;
        if (f10 > height) {
            this.f18303r = f11;
            this.f18302q = this.f18301p.getHeight();
            return;
        }
        this.f18303r = f11;
        this.f18302q = f10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmPrism bmPrism = this.f18902o;
        if (bmPrism == null || this.f18760f == null) {
            return;
        }
        bmPrism.m40518b(this.f18302q);
        this.f18902o.m40524d(this.f18303r);
        this.f18760f.m40484b();
    }

    public void setFloorSideTextureImage(BitmapDescriptor bitmapDescriptor) {
        this.f18307v = bitmapDescriptor;
        this.f18306u = true;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18902o == null || this.f18760f == null) {
            return;
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        bmSurfaceStyle.m40556a(this.f18305t);
        if (this.f18307v != null) {
            bmSurfaceStyle.m40557a(new BmBitmapResource(this.f18307v.getBitmap()));
        }
        this.f18902o.m40514a(bmSurfaceStyle);
        this.f18902o.m40528e(this.f18306u);
        this.f18760f.m40484b();
    }

    public void setRoundedCornerEnable(boolean z10) {
        this.f18311z = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmPrism bmPrism = this.f18902o;
        if (bmPrism == null || this.f18760f == null) {
            return;
        }
        bmPrism.m40530f(z10);
        this.f18760f.m40484b();
    }

    public void setRoundedCornerRadius(float f10) {
        float f11 = LlmConfig.TEMPERATURE_MIN;
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            f11 = f10;
        }
        this.f18300A = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmPrism bmPrism = this.f18902o;
        if (bmPrism == null || this.f18760f == null) {
            return;
        }
        bmPrism.m40526e(f10);
        this.f18760f.m40484b();
    }

    public void setShowLevel(int i10) {
        this.f18309x = i10;
    }

    @Override // com.baidu.mapapi.map.Prism, com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmPrism bmPrism = new BmPrism();
        this.f18902o = bmPrism;
        bmPrism.m40513a(this);
        setDrawItem(this.f18902o);
        super.toDrawItem();
        this.f18898k = new BmGeoElement();
        BuildingInfo buildingInfo = this.f18301p;
        if (buildingInfo != null) {
            this.f18902o.m40521c(buildingInfo.getHeight());
            this.f18902o.m40525d(true);
            this.f18902o.m40522c(this.f18310y);
            this.f18902o.m40449b(this.f18309x);
            BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
            BmSurfaceStyle bmSurfaceStyle2 = new BmSurfaceStyle();
            if (this.f18307v != null) {
                bmSurfaceStyle.m40557a(new BmBitmapResource(this.f18307v.getBitmap()));
            }
            bmSurfaceStyle.m40556a(this.f18305t);
            bmSurfaceStyle2.m40556a(this.f18305t);
            this.f18902o.m40528e(this.f18306u);
            this.f18902o.m40524d(this.f18303r);
            this.f18902o.m40514a(bmSurfaceStyle);
            this.f18902o.m40517b(bmSurfaceStyle2);
            this.f18902o.m40518b(this.f18302q);
            this.f18902o.m40529f(this.f18308w.ordinal());
            this.f18902o.m40527e(1);
            ArrayList arrayList = new ArrayList();
            Iterator<LatLng> it = new C4101t().m17785d(this.f18301p.getGeom()).iterator();
            while (it.hasNext()) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(it.next());
                arrayList.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            }
            this.f18898k.m40460a(arrayList);
            this.f18902o.m40515a(this.f18898k);
            this.f18902o.m40530f(this.f18311z);
            this.f18902o.m40526e(this.f18300A);
        }
        int iHashCode = hashCode();
        this.f18304s = iHashCode;
        this.f18902o.m40516a(String.valueOf(iHashCode));
        return this.f18902o;
    }
}
