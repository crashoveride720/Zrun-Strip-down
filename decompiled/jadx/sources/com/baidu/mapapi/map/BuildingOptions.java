package com.baidu.mapapi.map;

import com.baidu.mapapi.search.core.BuildingInfo;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class BuildingOptions extends PrismOptions {

    /* JADX INFO: renamed from: k */
    private int f18315k;

    /* JADX INFO: renamed from: l */
    private BitmapDescriptor f18316l;

    /* JADX INFO: renamed from: n */
    private BuildingInfo f18318n;

    /* JADX INFO: renamed from: i */
    private float f18313i = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: j */
    private boolean f18314j = false;

    /* JADX INFO: renamed from: m */
    private Prism.AnimateType f18317m = Prism.AnimateType.AnimateNormal;

    /* JADX INFO: renamed from: o */
    private boolean f18319o = true;

    /* JADX INFO: renamed from: p */
    boolean f18320p = true;

    /* JADX INFO: renamed from: q */
    private boolean f18321q = false;

    /* JADX INFO: renamed from: r */
    private float f18322r = 5.0f;

    public Prism.AnimateType getBuildingFloorAnimateType() {
        return this.f18317m;
    }

    public BuildingInfo getBuildingInfo() {
        return this.f18318n;
    }

    public int getFloorColor() {
        return this.f18315k;
    }

    public float getFloorHeight() {
        return this.f18313i;
    }

    public BitmapDescriptor getFloorSideTextureImage() {
        return this.f18316l;
    }

    @Override // com.baidu.mapapi.map.PrismOptions, com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Building building = new Building();
        building.f18757c = getZIndex();
        building.f18758d = this.f18320p;
        building.f18901n = getCustomSideImage();
        building.f18894g = getHeight();
        building.f18900m = getSideFaceColor();
        building.f18899l = getTopFaceColor();
        building.f18310y = this.f18319o;
        building.f18309x = this.f18911h;
        BuildingInfo buildingInfo = this.f18318n;
        building.f18301p = buildingInfo;
        if (buildingInfo != null) {
            building.f18895h = buildingInfo.getGeom();
            building.f18896i = EncodePointType.BUILDINGINFO.ordinal();
        }
        building.f18306u = this.f18314j;
        building.f18302q = this.f18313i;
        building.f18305t = this.f18315k;
        building.f18307v = this.f18316l;
        building.f18308w = this.f18317m;
        building.f18311z = this.f18321q;
        building.f18300A = this.f18322r;
        return building;
    }

    public float getRoundedCornerRadius() {
        return this.f18322r;
    }

    public boolean isAnimation() {
        return this.f18319o;
    }

    public boolean isRoundedCorner() {
        return this.f18321q;
    }

    public BuildingOptions setAnimation(boolean z10) {
        this.f18319o = z10;
        return this;
    }

    public BuildingOptions setBuildingFloorAnimateType(Prism.AnimateType animateType) {
        this.f18317m = animateType;
        return this;
    }

    public BuildingOptions setBuildingInfo(BuildingInfo buildingInfo) {
        this.f18318n = buildingInfo;
        return this;
    }

    public BuildingOptions setFloorColor(int i10) {
        this.f18314j = true;
        this.f18315k = i10;
        return this;
    }

    public BuildingOptions setFloorHeight(float f10) {
        BuildingInfo buildingInfo = this.f18318n;
        if (buildingInfo == null) {
            return this;
        }
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            this.f18313i = LlmConfig.TEMPERATURE_MIN;
            return this;
        }
        if (f10 > buildingInfo.getHeight()) {
            this.f18313i = this.f18318n.getHeight();
            return this;
        }
        this.f18313i = f10;
        return this;
    }

    public BuildingOptions setFloorSideTextureImage(BitmapDescriptor bitmapDescriptor) {
        this.f18314j = true;
        this.f18316l = bitmapDescriptor;
        return this;
    }

    public BuildingOptions setRoundedCornerEnable(boolean z10) {
        this.f18321q = z10;
        return this;
    }

    public BuildingOptions setRoundedCornerRadius(float f10) {
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            f10 = 0.0f;
        }
        this.f18322r = f10;
        return this;
    }
}
