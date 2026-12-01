package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmCircle;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class Circle extends Overlay {

    /* JADX INFO: renamed from: B */
    float f18324B;

    /* JADX INFO: renamed from: C */
    float f18325C;

    /* JADX INFO: renamed from: D */
    int f18326D;

    /* JADX INFO: renamed from: E */
    float f18327E;

    /* JADX INFO: renamed from: g */
    LatLng f18328g;

    /* JADX INFO: renamed from: h */
    int f18329h;

    /* JADX INFO: renamed from: i */
    int f18330i;

    /* JADX INFO: renamed from: j */
    Stroke f18331j;

    /* JADX INFO: renamed from: k */
    boolean f18332k;

    /* JADX INFO: renamed from: l */
    List<HoleOptions> f18333l;

    /* JADX INFO: renamed from: m */
    HoleOptions f18334m;

    /* JADX INFO: renamed from: n */
    boolean f18335n;

    /* JADX INFO: renamed from: u */
    int f18342u;

    /* JADX INFO: renamed from: v */
    int f18343v;

    /* JADX INFO: renamed from: y */
    private BmCircle f18346y;

    /* JADX INFO: renamed from: o */
    boolean f18336o = false;

    /* JADX INFO: renamed from: p */
    boolean f18337p = false;

    /* JADX INFO: renamed from: q */
    int f18338q = -1;

    /* JADX INFO: renamed from: r */
    int f18339r = 1;

    /* JADX INFO: renamed from: s */
    int f18340s = PolylineDottedLineType.DOTTED_LINE_SQUARE.ordinal();

    /* JADX INFO: renamed from: t */
    BmSurfaceStyle f18341t = new BmSurfaceStyle();

    /* JADX INFO: renamed from: w */
    float f18344w = 0.5f;

    /* JADX INFO: renamed from: x */
    float f18345x = 0.2f;

    /* JADX INFO: renamed from: z */
    LineBloomType f18347z = LineBloomType.NONE;

    /* JADX INFO: renamed from: A */
    LineBloomDirection f18323A = LineBloomDirection.BloomAround;

    public Circle() {
        this.type = EnumC4085d.circle;
    }

    /* JADX INFO: renamed from: b */
    private void m16741b(Bundle bundle) {
        String str;
        int i10 = this.f18340s;
        if (i10 == 1) {
            str = "CircleDashTexture.png";
        } else {
            str = i10 == 2 ? "lineDash_Rectangle.png" : "lineDashTexture.png";
        }
        BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(str);
        if (bitmapDescriptorFromAsset != null) {
            bundle.putBundle("image_info", bitmapDescriptorFromAsset.m16739a());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m16742c() {
        BmCircle bmCircle = this.f18346y;
        if (bmCircle == null || this.f18760f == null) {
            return;
        }
        bmCircle.m40432c(this.f18335n);
        if (this.f18335n) {
            this.f18346y.m40433d();
            ArrayList arrayList = new ArrayList();
            this.f18346y.m40436e(this.f18345x);
            this.f18346y.m40438f(this.f18344w);
            arrayList.add(Integer.valueOf(this.f18342u));
            arrayList.add(Integer.valueOf(this.f18343v));
            this.f18346y.m40426a(this.f18339r, arrayList);
        }
        this.f18760f.m40484b();
    }

    /* JADX INFO: renamed from: d */
    private void m16743d() {
        if (this.f18346y == null || this.f18760f == null) {
            return;
        }
        List<HoleOptions> list = this.f18333l;
        if (list != null && list.size() != 0) {
            this.f18346y.m40430c();
            List<List<C7591b>> listHoleInfo2BmGeo = Overlay.holeInfo2BmGeo(this.f18333l);
            for (int i10 = 0; i10 < listHoleInfo2BmGeo.size(); i10++) {
                BmGeoElement bmGeoElement = new BmGeoElement();
                bmGeoElement.m40460a(listHoleInfo2BmGeo.get(i10));
                this.f18346y.m40427a(bmGeoElement);
            }
        } else if (this.f18334m != null) {
            this.f18346y.m40430c();
            BmGeoElement bmGeoElement2 = new BmGeoElement();
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f18334m);
            bmGeoElement2.m40460a(Overlay.holeInfo2BmGeo(arrayList).get(0));
            this.f18346y.m40427a(bmGeoElement2);
        }
        this.f18760f.m40484b();
    }

    /* JADX INFO: renamed from: e */
    private void m16744e() {
        if (this.f18331j != null) {
            BmLineStyle bmLineStyle = new BmLineStyle();
            bmLineStyle.m40555d(this.f18331j.strokeWidth);
            bmLineStyle.m40551a(this.f18331j.color);
            if (this.f18332k) {
                setDottedBitmapResource(bmLineStyle, this.f18340s);
                bmLineStyle.m40554c(5);
            } else {
                bmLineStyle.m40553b(0);
            }
            this.f18346y.m40423a(bmLineStyle);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18328g);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        if (this.f18335n) {
            bundle.putInt("m_isGradientCircle", 1);
            Overlay.m16850b(this.f18342u, bundle);
            Overlay.m16852c(this.f18343v, bundle);
            bundle.putFloat("m_color_weight", this.f18345x);
            bundle.putFloat("m_radius_weight", this.f18344w);
        } else {
            bundle.putInt("m_isGradientCircle", 0);
        }
        if (this.f18332k) {
            bundle.putDouble("dotted_stroke_location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("dotted_stroke_location_y", geoPointLl2mc.getLatitudeE6());
            bundle.putInt("has_dotted_stroke", 1);
            m16741b(bundle);
        } else {
            bundle.putInt("has_dotted_stroke", 0);
        }
        bundle.putInt("radius", CoordUtil.getMCDistanceByOneLatLngAndRadius(this.f18328g, this.f18330i));
        Overlay.m16854d(this.f18329h, bundle);
        if (this.f18331j == null) {
            bundle.putInt("has_stroke", 0);
        } else {
            bundle.putInt("has_stroke", 1);
            bundle.putBundle("stroke", this.f18331j.m16873a(new Bundle()));
        }
        List<HoleOptions> list = this.f18333l;
        if (list != null && list.size() != 0) {
            m16745e(this.f18333l, bundle);
            bundle.putInt("holes_count", this.f18333l.size());
        } else if (this.f18334m != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f18334m);
            m16745e(arrayList, bundle);
            bundle.putInt("holes_count", 1);
        } else {
            bundle.putInt("has_holes", 0);
        }
        bundle.putInt("isClickable", this.f18336o ? 1 : 0);
        bundle.putInt("isHoleClickable", this.f18337p ? 1 : 0);
        return bundle;
    }

    public LatLng getCenter() {
        return this.f18328g;
    }

    public int getCenterColor() {
        return this.f18342u;
    }

    public float getColorWeight() {
        return this.f18345x;
    }

    public int getDottedStrokeType() {
        return this.f18340s;
    }

    public int getFillColor() {
        return this.f18329h;
    }

    public int getHoleClickedIndex() {
        return this.f18338q;
    }

    public HoleOptions getHoleOption() {
        return this.f18334m;
    }

    public List<HoleOptions> getHoleOptions() {
        return this.f18333l;
    }

    public int getRadius() {
        return this.f18330i;
    }

    public float getRadiusWeight() {
        return this.f18344w;
    }

    public int getSideColor() {
        return this.f18343v;
    }

    public Stroke getStroke() {
        return this.f18331j;
    }

    public boolean isClickable() {
        return this.f18336o;
    }

    public boolean isDottedStroke() {
        return this.f18332k;
    }

    public boolean isIsGradientCircle() {
        return this.f18335n;
    }

    public void setBloomAlpha(float f10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18324B = f10;
            this.f18346y.m40429b(f10);
            this.f18760f.m40484b();
        }
    }

    public void setBloomBlurTimes(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18326D = i10;
            this.f18346y.m40437e(i10);
            this.f18760f.m40484b();
        }
    }

    public void setBloomGradientASpeed(float f10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18327E = f10;
            this.f18346y.m40431c(f10);
            this.f18760f.m40484b();
        }
    }

    public void setBloomWidth(float f10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18325C = f10;
            this.f18346y.m40434d(f10);
            this.f18760f.m40484b();
        }
    }

    public void setCenter(LatLng latLng) {
        if (latLng == null) {
            C16412h0.m82600a("BDMapSDKException: circle center can not be null");
            return;
        }
        this.f18328g = latLng;
        Overlay.mcLocation = CoordUtil.ll2mc(latLng);
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmCircle bmCircle = this.f18346y;
        if (bmCircle == null || this.f18760f == null) {
            return;
        }
        bmCircle.m40428a(new C7591b(Overlay.mcLocation.getLongitudeE6(), Overlay.mcLocation.getLatitudeE6()));
        this.f18760f.m40484b();
    }

    public void setCenterColor(int i10) {
        this.f18342u = i10;
        if (OverlayUtil.isOverlayUpgrade()) {
            m16742c();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setClickable(boolean z10) {
        this.f18336o = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmCircle bmCircle = this.f18346y;
        if (bmCircle == null || this.f18760f == null) {
            return;
        }
        bmCircle.m40447a(z10);
        this.f18760f.m40484b();
    }

    public void setColorWeight(float f10) {
        if (f10 <= LlmConfig.TEMPERATURE_MIN || f10 >= 1.0f) {
            return;
        }
        this.f18345x = f10;
        if (OverlayUtil.isOverlayUpgrade()) {
            m16742c();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setDottedStroke(boolean z10) {
        this.f18332k = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            if (this.f18346y == null || this.f18760f == null || this.f18341t == null) {
                return;
            }
            m16744e();
            this.f18760f.m40484b();
        }
    }

    public void setDottedStrokeType(CircleDottedStrokeType circleDottedStrokeType) {
        this.f18340s = circleDottedStrokeType.ordinal();
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            if (this.f18346y == null || this.f18760f == null || this.f18341t == null) {
                return;
            }
            m16744e();
            this.f18760f.m40484b();
        }
    }

    public void setFillColor(int i10) {
        BmSurfaceStyle bmSurfaceStyle;
        this.f18329h = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18346y == null || this.f18760f == null || (bmSurfaceStyle = this.f18341t) == null) {
            return;
        }
        bmSurfaceStyle.m40556a(this.f18329h);
        this.f18346y.m40424a(this.f18341t);
        this.f18760f.m40484b();
    }

    public void setHoleClickable(boolean z10) {
        this.f18337p = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmCircle bmCircle = this.f18346y;
        if (bmCircle == null || this.f18760f == null) {
            return;
        }
        bmCircle.m40450b(z10);
        this.f18760f.m40484b();
    }

    public void setHoleOption(HoleOptions holeOptions) {
        if (holeOptions == null) {
            return;
        }
        this.f18334m = holeOptions;
        this.f18333l = null;
        if (OverlayUtil.isOverlayUpgrade()) {
            m16743d();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setHoleOptions(List<HoleOptions> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.f18333l = list;
        this.f18334m = null;
        if (OverlayUtil.isOverlayUpgrade()) {
            m16743d();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setIsGradientCircle(boolean z10) {
        this.f18335n = z10;
        if (OverlayUtil.isOverlayUpgrade()) {
            m16742c();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setLineBloomDirection(LineBloomDirection lineBloomDirection) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18323A = lineBloomDirection;
            this.f18346y.m40439f(lineBloomDirection.ordinal());
            this.f18760f.m40484b();
        }
    }

    public void setLineBloomType(LineBloomType lineBloomType) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18347z = lineBloomType;
            this.f18346y.m40440g(lineBloomType.ordinal());
            this.f18760f.m40484b();
        }
    }

    public void setRadius(int i10) {
        this.f18330i = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18346y == null || this.f18760f == null || this.f18341t == null) {
            return;
        }
        this.f18346y.m40425a(CoordUtil.getMCDistanceByOneLatLngAndRadius(this.f18328g, this.f18330i));
        this.f18760f.m40484b();
    }

    public void setRadiusWeight(float f10) {
        if (f10 <= LlmConfig.TEMPERATURE_MIN || f10 >= 1.0f) {
            return;
        }
        this.f18344w = f10;
        if (OverlayUtil.isOverlayUpgrade()) {
            m16742c();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setSideColor(int i10) {
        this.f18343v = i10;
        if (OverlayUtil.isOverlayUpgrade()) {
            m16742c();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setStroke(Stroke stroke) {
        this.f18331j = stroke;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            if (this.f18346y == null || this.f18760f == null || this.f18341t == null) {
                return;
            }
            m16744e();
            this.f18760f.m40484b();
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmCircle bmCircle = new BmCircle();
        this.f18346y = bmCircle;
        bmCircle.m40422a(this);
        setDrawItem(this.f18346y);
        super.toDrawItem();
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18328g);
        Overlay.mcLocation = geoPointLl2mc;
        this.f18346y.m40428a(new C7591b(geoPointLl2mc.getLongitudeE6(), Overlay.mcLocation.getLatitudeE6()));
        this.f18346y.m40425a(CoordUtil.getMCDistanceByOneLatLngAndRadius(this.f18328g, this.f18330i));
        if (this.f18331j != null) {
            BmLineStyle bmLineStyle = new BmLineStyle();
            bmLineStyle.m40555d(this.f18331j.strokeWidth);
            bmLineStyle.m40551a(this.f18331j.color);
            if (this.f18332k) {
                setDottedBitmapResource(bmLineStyle, this.f18340s);
                bmLineStyle.m40554c(5);
            } else {
                bmLineStyle.m40553b(0);
            }
            this.f18346y.m40423a(bmLineStyle);
            this.f18346y.m40429b(this.f18324B);
            this.f18346y.m40434d(this.f18325C);
            this.f18346y.m40440g(this.f18347z.ordinal());
            this.f18346y.m40431c(this.f18327E);
            this.f18346y.m40439f(this.f18323A.ordinal());
        }
        this.f18341t.m40556a(this.f18329h);
        this.f18346y.m40424a(this.f18341t);
        List<HoleOptions> list = this.f18333l;
        if (list != null && list.size() != 0) {
            List<List<C7591b>> listHoleInfo2BmGeo = Overlay.holeInfo2BmGeo(this.f18333l);
            for (int i10 = 0; i10 < listHoleInfo2BmGeo.size(); i10++) {
                BmGeoElement bmGeoElement = new BmGeoElement();
                bmGeoElement.m40460a(listHoleInfo2BmGeo.get(i10));
                this.f18346y.m40427a(bmGeoElement);
            }
        } else if (this.f18334m != null) {
            BmGeoElement bmGeoElement2 = new BmGeoElement();
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f18334m);
            bmGeoElement2.m40460a(Overlay.holeInfo2BmGeo(arrayList).get(0));
            this.f18346y.m40427a(bmGeoElement2);
        }
        this.f18346y.m40450b(this.f18337p);
        this.f18346y.m40447a(this.f18336o);
        this.f18346y.m40432c(this.f18335n);
        if (this.f18335n) {
            ArrayList arrayList2 = new ArrayList();
            this.f18346y.m40436e(this.f18345x);
            this.f18346y.m40438f(this.f18344w);
            arrayList2.add(Integer.valueOf(this.f18342u));
            arrayList2.add(Integer.valueOf(this.f18343v));
            this.f18346y.m40426a(this.f18339r, arrayList2);
        }
        return this.f18346y;
    }

    /* JADX INFO: renamed from: e */
    private void m16745e(List<HoleOptions> list, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        boolean zM16851b = Overlay.m16851b(list, bundle2);
        bundle.putInt("has_holes", zM16851b ? 1 : 0);
        if (zM16851b) {
            bundle.putBundle("holes", bundle2);
        }
    }
}
