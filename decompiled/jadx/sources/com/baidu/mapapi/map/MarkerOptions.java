package com.baidu.mapapi.map;

import android.graphics.Point;
import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class MarkerOptions extends OverlayOptions {

    /* JADX INFO: renamed from: G */
    int f18685G;

    /* JADX INFO: renamed from: I */
    Bundle f18687I;

    /* JADX INFO: renamed from: a */
    private LatLng f18688a;

    /* JADX INFO: renamed from: b */
    private BitmapDescriptor f18689b;

    /* JADX INFO: renamed from: c */
    private BmBitmapResource f18690c;

    /* JADX INFO: renamed from: i */
    private float f18696i;

    /* JADX INFO: renamed from: j */
    private TitleOptions f18697j;

    /* JADX INFO: renamed from: k */
    private String f18698k;

    /* JADX INFO: renamed from: l */
    private int f18699l;

    /* JADX INFO: renamed from: m */
    private int f18700m;

    /* JADX INFO: renamed from: o */
    private ArrayList<BitmapDescriptor> f18702o;

    /* JADX INFO: renamed from: x */
    private Point f18711x;

    /* JADX INFO: renamed from: z */
    private InfoWindow f18713z;

    /* JADX INFO: renamed from: d */
    private float f18691d = 0.5f;

    /* JADX INFO: renamed from: e */
    private int f18692e = 2;

    /* JADX INFO: renamed from: f */
    private float f18693f = 1.0f;

    /* JADX INFO: renamed from: g */
    private boolean f18694g = true;

    /* JADX INFO: renamed from: h */
    private boolean f18695h = false;

    /* JADX INFO: renamed from: n */
    private boolean f18701n = false;

    /* JADX INFO: renamed from: p */
    private int f18703p = 20;

    /* JADX INFO: renamed from: q */
    private int f18704q = 160;

    /* JADX INFO: renamed from: r */
    private float f18705r = 1.0f;

    /* JADX INFO: renamed from: s */
    private float f18706s = 1.0f;

    /* JADX INFO: renamed from: t */
    private float f18707t = 1.0f;

    /* JADX INFO: renamed from: u */
    private int f18708u = 0;

    /* JADX INFO: renamed from: v */
    private int f18709v = MarkerAnimateType.none.ordinal();

    /* JADX INFO: renamed from: w */
    private boolean f18710w = false;

    /* JADX INFO: renamed from: y */
    private boolean f18712y = true;

    /* JADX INFO: renamed from: A */
    private int f18679A = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: B */
    private boolean f18680B = false;

    /* JADX INFO: renamed from: C */
    private int f18681C = 4;

    /* JADX INFO: renamed from: D */
    private int f18682D = 22;

    /* JADX INFO: renamed from: E */
    private boolean f18683E = false;

    /* JADX INFO: renamed from: F */
    private boolean f18684F = false;

    /* JADX INFO: renamed from: H */
    boolean f18686H = true;

    public enum MarkerAnimateType {
        none,
        drop,
        grow,
        jump
    }

    public MarkerOptions alpha(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0f) {
            this.f18707t = 1.0f;
            return this;
        }
        this.f18707t = f10;
        return this;
    }

    public MarkerOptions anchor(float f10, float f11) {
        if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 <= 1.0f && f11 >= LlmConfig.TEMPERATURE_MIN && f11 <= 1.0f) {
            this.f18691d = f10;
            this.f18693f = f11;
        }
        return this;
    }

    public MarkerOptions animateType(MarkerAnimateType markerAnimateType) {
        if (markerAnimateType == null) {
            markerAnimateType = MarkerAnimateType.none;
        }
        this.f18709v = markerAnimateType.ordinal();
        return this;
    }

    public MarkerOptions bitmapResource(BmBitmapResource bmBitmapResource) {
        this.f18690c = bmBitmapResource;
        return this;
    }

    public MarkerOptions clickable(boolean z10) {
        this.f18712y = z10;
        return this;
    }

    public MarkerOptions draggable(boolean z10) {
        this.f18695h = z10;
        return this;
    }

    public MarkerOptions endLevel(int i10) {
        this.f18682D = i10;
        return this;
    }

    public MarkerOptions extraInfo(Bundle bundle) {
        this.f18687I = bundle;
        return this;
    }

    public MarkerOptions fixedScreenPosition(Point point) {
        this.f18711x = point;
        this.f18710w = true;
        return this;
    }

    public MarkerOptions flat(boolean z10) {
        this.f18701n = z10;
        return this;
    }

    public float getAlpha() {
        return this.f18707t;
    }

    public float getAnchorX() {
        return this.f18691d;
    }

    public float getAnchorY() {
        return this.f18693f;
    }

    public MarkerAnimateType getAnimateType() {
        int i10 = this.f18709v;
        if (i10 == 1) {
            return MarkerAnimateType.drop;
        }
        if (i10 != 2) {
            return i10 != 3 ? MarkerAnimateType.none : MarkerAnimateType.jump;
        }
        return MarkerAnimateType.grow;
    }

    public BmBitmapResource getBmBitmapResource() {
        return this.f18690c;
    }

    public int getEndLevel() {
        return this.f18682D;
    }

    public Bundle getExtraInfo() {
        return this.f18687I;
    }

    public boolean getForceDisPlay() {
        return this.f18680B;
    }

    public int getHeight() {
        return this.f18708u;
    }

    public BitmapDescriptor getIcon() {
        return this.f18689b;
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        return this.f18702o;
    }

    public int getInterval() {
        return this.f18704q;
    }

    public boolean getIsClickable() {
        return this.f18712y;
    }

    public boolean getJoinCollision() {
        return this.f18683E;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Marker marker = new Marker();
        marker.f18758d = this.f18686H;
        marker.f18757c = this.f18685G;
        marker.f18759e = this.f18687I;
        LatLng latLng = this.f18688a;
        if (latLng == null) {
            C18248r0.m88772a("BDMapSDKException: when you add marker, you must set the position");
            return null;
        }
        marker.f18659g = latLng;
        BitmapDescriptor bitmapDescriptor = this.f18689b;
        if (bitmapDescriptor == null && this.f18702o == null && this.f18690c == null) {
            C18248r0.m88772a("BDMapSDKException: when you add marker, you must set the icon or icons");
            return null;
        }
        marker.f18660h = bitmapDescriptor;
        marker.f18661i = this.f18690c;
        marker.f18664l = this.f18691d;
        marker.f18665m = this.f18693f;
        marker.f18663k = this.f18692e;
        marker.f18666n = this.f18694g;
        marker.f18667o = this.f18695h;
        marker.f18668p = this.f18696i;
        marker.f18670r = this.f18697j;
        marker.f18672t = this.f18699l;
        marker.f18673u = this.f18700m;
        marker.f18674v = this.f18701n;
        marker.f18641G = this.f18702o;
        marker.f18644J = this.f18703p;
        marker.f18640F = this.f18704q;
        marker.f18676x = this.f18707t;
        marker.f18639E = this.f18708u;
        marker.f18646L = this.f18705r;
        marker.f18647M = this.f18706s;
        marker.f18677y = this.f18709v;
        marker.f18678z = this.f18710w;
        marker.f18650P = this.f18713z;
        marker.f18635A = this.f18712y;
        marker.f18653S = this.f18679A;
        marker.f18638D = this.f18680B;
        marker.f18655U = this.f18681C;
        marker.f18656V = this.f18682D;
        marker.f18636B = this.f18683E;
        marker.f18637C = this.f18684F;
        Point point = this.f18711x;
        if (point != null) {
            marker.f18649O = point;
        }
        return marker;
    }

    public int getPeriod() {
        return this.f18703p;
    }

    public LatLng getPosition() {
        return this.f18688a;
    }

    public int getPriority() {
        return this.f18679A;
    }

    public float getRotate() {
        return this.f18696i;
    }

    public int getStartLevel() {
        return this.f18681C;
    }

    @Deprecated
    public String getTitle() {
        return this.f18698k;
    }

    public TitleOptions getTitleOptions() {
        return this.f18697j;
    }

    public int getZIndex() {
        return this.f18685G;
    }

    public MarkerOptions height(int i10) {
        if (i10 < 0) {
            this.f18708u = 0;
            return this;
        }
        this.f18708u = i10;
        return this;
    }

    public MarkerOptions icon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            this.f18689b = bitmapDescriptor;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: marker's icon can not be null");
        return null;
    }

    public MarkerOptions icons(ArrayList<BitmapDescriptor> arrayList) {
        if (arrayList == null) {
            C16412h0.m82600a("BDMapSDKException: marker's icons can not be null");
            return null;
        }
        if (!arrayList.isEmpty()) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (arrayList.get(i10) != null && arrayList.get(i10).f18297a != null) {
                }
            }
            this.f18702o = arrayList;
            return this;
        }
        return this;
    }

    public MarkerOptions infoWindow(InfoWindow infoWindow) {
        this.f18713z = infoWindow;
        return this;
    }

    public MarkerOptions interval(int i10) {
        if (i10 > 0) {
            this.f18704q = i10;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: marker's interval must be greater than zero ");
        return null;
    }

    public boolean isDraggable() {
        return this.f18695h;
    }

    public boolean isFlat() {
        return this.f18701n;
    }

    public MarkerOptions isForceDisPlay(boolean z10) {
        this.f18680B = z10;
        return this;
    }

    public MarkerOptions isJoinCollision(boolean z10) {
        this.f18683E = z10;
        return this;
    }

    public boolean isPerspective() {
        return this.f18694g;
    }

    public boolean isPoiCollided() {
        return this.f18684F;
    }

    public boolean isVisible() {
        return this.f18686H;
    }

    public MarkerOptions period(int i10) {
        if (i10 > 0) {
            this.f18703p = i10;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: marker's period must be greater than zero ");
        return null;
    }

    public MarkerOptions perspective(boolean z10) {
        this.f18694g = z10;
        return this;
    }

    public MarkerOptions poiCollided(boolean z10) {
        this.f18684F = z10;
        return this;
    }

    public MarkerOptions position(LatLng latLng) {
        if (latLng != null) {
            this.f18688a = latLng;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: marker's position can not be null");
        return null;
    }

    public MarkerOptions priority(int i10) {
        this.f18679A = i10;
        return this;
    }

    public MarkerOptions rotate(float f10) {
        while (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 += 360.0f;
        }
        this.f18696i = f10 % 360.0f;
        return this;
    }

    public MarkerOptions scaleX(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            return this;
        }
        this.f18705r = f10;
        return this;
    }

    public MarkerOptions scaleY(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            return this;
        }
        this.f18706s = f10;
        return this;
    }

    public MarkerOptions startLevel(int i10) {
        this.f18681C = i10;
        return this;
    }

    public MarkerOptions title(String str) {
        this.f18698k = str;
        return this;
    }

    public MarkerOptions titleOptions(TitleOptions titleOptions) {
        this.f18697j = titleOptions;
        return this;
    }

    public MarkerOptions visible(boolean z10) {
        this.f18686H = z10;
        return this;
    }

    public MarkerOptions xOffset(int i10) {
        this.f18700m = i10;
        return this;
    }

    public MarkerOptions yOffset(int i10) {
        this.f18699l = i10;
        return this;
    }

    public MarkerOptions zIndex(int i10) {
        this.f18685G = i10;
        return this;
    }
}
