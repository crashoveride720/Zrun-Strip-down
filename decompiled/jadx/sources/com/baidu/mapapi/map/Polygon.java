package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C4101t;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmPolygon;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class Polygon extends Overlay {

    /* JADX INFO: renamed from: A */
    BmPolygon f18767A;

    /* JADX INFO: renamed from: D */
    float f18770D;

    /* JADX INFO: renamed from: E */
    float f18771E;

    /* JADX INFO: renamed from: F */
    int f18772F;

    /* JADX INFO: renamed from: G */
    float f18773G;

    /* JADX INFO: renamed from: g */
    Stroke f18774g;

    /* JADX INFO: renamed from: i */
    BmGeoElement f18776i;

    /* JADX INFO: renamed from: j */
    String f18777j;

    /* JADX INFO: renamed from: k */
    BmSurfaceStyle f18778k;

    /* JADX INFO: renamed from: l */
    BmLineStyle f18779l;

    /* JADX INFO: renamed from: n */
    BmGeoElement f18781n;

    /* JADX INFO: renamed from: p */
    int f18783p;

    /* JADX INFO: renamed from: q */
    List<LatLng> f18784q;

    /* JADX INFO: renamed from: r */
    List<HoleOptions> f18785r;

    /* JADX INFO: renamed from: s */
    HoleOptions f18786s;

    /* JADX INFO: renamed from: t */
    boolean f18787t;

    /* JADX INFO: renamed from: x */
    boolean f18791x;

    /* JADX INFO: renamed from: y */
    ThinAndSmoothAlgorithm f18792y;

    /* JADX INFO: renamed from: z */
    float f18793z;

    /* JADX INFO: renamed from: h */
    boolean f18775h = false;

    /* JADX INFO: renamed from: m */
    int f18780m = PolylineDottedLineType.DOTTED_LINE_SQUARE.ordinal();

    /* JADX INFO: renamed from: o */
    List<BmGeoElement> f18782o = new ArrayList();

    /* JADX INFO: renamed from: u */
    boolean f18788u = false;

    /* JADX INFO: renamed from: v */
    boolean f18789v = false;

    /* JADX INFO: renamed from: w */
    int f18790w = -1;

    /* JADX INFO: renamed from: B */
    LineBloomType f18768B = LineBloomType.NONE;

    /* JADX INFO: renamed from: C */
    LineBloomDirection f18769C = LineBloomDirection.BloomAround;

    public Polygon() {
        this.type = EnumC4085d.polygon;
    }

    /* JADX INFO: renamed from: e */
    private void m16861e(List<HoleOptions> list, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        boolean zM16851b = Overlay.m16851b(list, bundle2);
        bundle.putInt("has_holes", zM16851b ? 1 : 0);
        if (zM16851b) {
            bundle.putBundle("holes", bundle2);
        }
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        if (this.f18787t) {
            bundle.putInt("has_dotted_stroke", 1);
            m16860b(bundle);
        } else {
            bundle.putInt("has_dotted_stroke", 0);
        }
        String str = this.f18777j;
        if (str == null || str.length() <= 0 || this.f18756b == null) {
            List<LatLng> list = this.f18784q;
            if (list != null) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(0));
                bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
                bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
                Overlay.m16853c(this.f18784q, bundle);
                if (this.f18787t) {
                    bundle.putDouble("dotted_stroke_location_x", geoPointLl2mc.getLongitudeE6());
                    bundle.putDouble("dotted_stroke_location_y", geoPointLl2mc.getLatitudeE6());
                }
            }
        } else {
            bundle.putString("encodedPoints", this.f18777j);
            bundle.putInt("encodePointType", this.f18756b.ordinal());
        }
        Overlay.m16854d(this.f18783p, bundle);
        if (this.f18774g == null) {
            bundle.putInt("has_stroke", 0);
        } else {
            bundle.putInt("has_stroke", 1);
            bundle.putBundle("stroke", this.f18774g.m16873a(new Bundle()));
        }
        List<HoleOptions> list2 = this.f18785r;
        if (list2 != null && list2.size() != 0) {
            m16861e(this.f18785r, bundle);
            bundle.putInt("holes_count", this.f18785r.size());
        } else if (this.f18786s != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f18786s);
            m16861e(arrayList, bundle);
            bundle.putInt("holes_count", 1);
        } else {
            bundle.putInt("has_holes", 0);
        }
        bundle.putInt("isClickable", this.f18788u ? 1 : 0);
        bundle.putInt("isHoleClickable", this.f18789v ? 1 : 0);
        bundle.putInt("isThined", this.f18791x ? 1 : 0);
        return bundle;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: b */
    public BmDrawItem mo16859b() {
        BmLineStyle bmLineStyle;
        if (this.f18776i == null || this.f18767A == null) {
            return this.f18767A;
        }
        super.mo16859b();
        this.f18767A.m40503c();
        Stroke stroke = this.f18774g;
        if (stroke != null && (bmLineStyle = this.f18779l) != null) {
            bmLineStyle.m40555d(stroke.strokeWidth);
            this.f18779l.m40551a(this.f18774g.color);
            boolean z10 = this.f18787t;
            BmLineStyle bmLineStyle2 = this.f18779l;
            if (z10) {
                setDottedBitmapResource(bmLineStyle2, this.f18780m);
                this.f18779l.m40554c(5);
            } else {
                bmLineStyle2.m40553b(0);
            }
            this.f18776i.m40457a(this.f18779l);
        }
        ArrayList arrayList = new ArrayList();
        String str = this.f18777j;
        if (str == null || str.length() <= 0 || this.f18756b == null) {
            List<LatLng> list = this.f18784q;
            if (list != null) {
                Overlay.mcLocation = CoordUtil.ll2mc(list.get(0));
                Iterator<LatLng> it = this.f18784q.iterator();
                while (it.hasNext()) {
                    GeoPoint geoPointLl2mc = CoordUtil.ll2mc(it.next());
                    arrayList.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
                }
                this.f18776i.m40460a(arrayList);
            }
        } else {
            Iterator<LatLng> it2 = new C4101t().m17785d(this.f18777j).iterator();
            while (it2.hasNext()) {
                GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(it2.next());
                arrayList.add(new C7591b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
            }
            this.f18776i.m40460a(arrayList);
        }
        this.f18767A.m40500a(this.f18776i);
        List<HoleOptions> list2 = this.f18785r;
        if (list2 != null && list2.size() != 0) {
            List<List<C7591b>> listHoleInfo2BmGeo = Overlay.holeInfo2BmGeo(this.f18785r);
            for (int i10 = 0; i10 < listHoleInfo2BmGeo.size(); i10++) {
                BmGeoElement bmGeoElement = new BmGeoElement();
                bmGeoElement.m40460a(listHoleInfo2BmGeo.get(i10));
                this.f18782o.add(bmGeoElement);
                this.f18767A.m40502b(bmGeoElement);
            }
        } else if (this.f18786s != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(this.f18786s);
            List<C7591b> list3 = Overlay.holeInfo2BmGeo(arrayList2).get(0);
            BmGeoElement bmGeoElement2 = new BmGeoElement();
            this.f18781n = bmGeoElement2;
            bmGeoElement2.m40460a(list3);
            this.f18767A.m40502b(this.f18781n);
        }
        BmSurfaceStyle bmSurfaceStyle = this.f18778k;
        if (bmSurfaceStyle != null) {
            bmSurfaceStyle.m40556a(this.f18783p);
            this.f18767A.m40499a(this.f18778k);
        }
        this.f18767A.m40509f(4096);
        this.f18767A.m40447a(this.f18788u);
        this.f18767A.m40450b(this.f18789v);
        this.f18760f.m40484b();
        return this.f18767A;
    }

    public String getEncodedPoint() {
        return this.f18777j;
    }

    public int getFillColor() {
        return this.f18783p;
    }

    public int getHoleClickedIndex() {
        return this.f18790w;
    }

    public HoleOptions getHoleOption() {
        return this.f18786s;
    }

    public List<HoleOptions> getHoleOptions() {
        return this.f18785r;
    }

    public EncodePointType getPointType() {
        return this.f18756b;
    }

    public List<LatLng> getPoints() {
        return this.f18784q;
    }

    public Stroke getStroke() {
        return this.f18774g;
    }

    public boolean isClickable() {
        return this.f18788u;
    }

    public boolean isThined() {
        return this.f18791x;
    }

    public void setBloomAlpha(float f10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18770D = f10;
            this.f18767A.m40501b(f10);
            this.f18760f.m40484b();
        }
    }

    public void setBloomBlurTimes(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18772F = i10;
            this.f18767A.m40508e(i10);
            this.f18760f.m40484b();
        }
    }

    public void setBloomGradientASpeed(float f10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18773G = f10;
            this.f18767A.m40504c(f10);
            this.f18760f.m40484b();
        }
    }

    public void setBloomWidth(float f10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18771E = f10;
            this.f18767A.m40506d(f10);
            this.f18760f.m40484b();
        }
    }

    public void setClickable(boolean z10) {
        this.f18788u = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmPolygon bmPolygon = this.f18767A;
        if (bmPolygon == null || this.f18760f == null) {
            return;
        }
        bmPolygon.m40447a(z10);
        this.f18760f.m40484b();
    }

    public void setEncodeInfo(String str, EncodePointType encodePointType) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f18777j = str;
        this.f18756b = encodePointType;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo16859b();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setFillColor(int i10) {
        this.f18783p = i10;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo16859b();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setHoleClickable(boolean z10) {
        this.f18789v = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmPolygon bmPolygon = this.f18767A;
        if (bmPolygon == null || this.f18760f == null) {
            return;
        }
        bmPolygon.m40450b(z10);
        this.f18760f.m40484b();
    }

    public void setHoleOption(HoleOptions holeOptions) {
        if (holeOptions == null) {
            return;
        }
        this.f18786s = holeOptions;
        this.f18785r = null;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo16859b();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setHoleOptions(List<HoleOptions> list) {
        this.f18785r = list;
        this.f18786s = null;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo16859b();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setLineBloomDirection(LineBloomDirection lineBloomDirection) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18769C = lineBloomDirection;
            this.f18767A.m40510g(lineBloomDirection.ordinal());
            this.f18760f.m40484b();
        }
    }

    public void setLineBloomType(LineBloomType lineBloomType) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18768B = lineBloomType;
            this.f18767A.m40511h(lineBloomType.ordinal());
            this.f18760f.m40484b();
        }
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: points list can not be null");
            return;
        }
        if (list.size() <= 2) {
            C16412h0.m82600a("BDMapSDKException: points count can not less than three");
            return;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: points list can not contains null");
            return;
        }
        int i10 = 0;
        while (i10 < list.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < list.size(); i12++) {
                if (list.get(i10) == list.get(i12)) {
                    C16412h0.m82600a("BDMapSDKException: points list can not has same points");
                    return;
                }
            }
            i10 = i11;
        }
        this.f18784q = list;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo16859b();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setStroke(Stroke stroke) {
        this.f18774g = stroke;
        this.f18775h = true;
        if (OverlayUtil.isOverlayUpgrade()) {
            mo16859b();
        } else {
            this.listener.mo16699c(this);
        }
    }

    public void setThinAlgorithm(ThinAndSmoothAlgorithm thinAndSmoothAlgorithm) {
        this.f18792y = thinAndSmoothAlgorithm;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18767A.m40512i(this.f18792y.getValue());
            this.f18760f.m40484b();
        }
    }

    public void setThinFactor(float f10) {
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            this.f18793z = f10;
        }
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18767A.m40507e(this.f18793z);
            this.f18760f.m40484b();
        }
    }

    public void setThined(boolean z10) {
        this.f18791x = z10;
        this.listener.mo16699c(this);
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmPolygon bmPolygon = new BmPolygon();
        this.f18767A = bmPolygon;
        bmPolygon.m40498a(this);
        setDrawItem(this.f18767A);
        super.toDrawItem();
        this.f18776i = new BmGeoElement();
        BmLineStyle bmLineStyle = new BmLineStyle();
        this.f18779l = bmLineStyle;
        Stroke stroke = this.f18774g;
        if (stroke != null) {
            bmLineStyle.m40555d(stroke.strokeWidth);
            this.f18779l.m40551a(this.f18774g.color);
            boolean z10 = this.f18787t;
            BmLineStyle bmLineStyle2 = this.f18779l;
            if (z10) {
                setDottedBitmapResource(bmLineStyle2, this.f18780m);
                this.f18779l.m40554c(5);
            } else {
                bmLineStyle2.m40553b(0);
            }
            this.f18767A.m40511h(this.f18768B.ordinal());
            this.f18767A.m40510g(this.f18769C.ordinal());
            this.f18767A.m40501b(this.f18770D);
            this.f18767A.m40506d(this.f18771E);
            this.f18767A.m40504c(this.f18773G);
            this.f18767A.m40508e(this.f18772F);
        }
        this.f18776i.m40457a(this.f18779l);
        ArrayList arrayList = new ArrayList();
        String str = this.f18777j;
        if (str == null || str.length() <= 0 || this.f18756b == null) {
            List<LatLng> list = this.f18784q;
            if (list != null) {
                Overlay.mcLocation = CoordUtil.ll2mc(list.get(0));
                Iterator<LatLng> it = this.f18784q.iterator();
                while (it.hasNext()) {
                    GeoPoint geoPointLl2mc = CoordUtil.ll2mc(it.next());
                    arrayList.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
                }
                this.f18776i.m40460a(arrayList);
            }
        } else {
            Iterator<LatLng> it2 = new C4101t().m17785d(this.f18777j).iterator();
            while (it2.hasNext()) {
                GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(it2.next());
                arrayList.add(new C7591b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
            }
            this.f18776i.m40460a(arrayList);
        }
        this.f18767A.m40500a(this.f18776i);
        List<HoleOptions> list2 = this.f18785r;
        if (list2 != null && list2.size() != 0) {
            List<List<C7591b>> listHoleInfo2BmGeo = Overlay.holeInfo2BmGeo(this.f18785r);
            for (int i10 = 0; i10 < listHoleInfo2BmGeo.size(); i10++) {
                BmGeoElement bmGeoElement = new BmGeoElement();
                bmGeoElement.m40460a(listHoleInfo2BmGeo.get(i10));
                this.f18782o.add(bmGeoElement);
                this.f18767A.m40502b(bmGeoElement);
            }
        } else if (this.f18786s != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(this.f18786s);
            List<C7591b> list3 = Overlay.holeInfo2BmGeo(arrayList2).get(0);
            BmGeoElement bmGeoElement2 = new BmGeoElement();
            this.f18781n = bmGeoElement2;
            bmGeoElement2.m40460a(list3);
            this.f18767A.m40502b(this.f18781n);
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        this.f18778k = bmSurfaceStyle;
        bmSurfaceStyle.m40556a(this.f18783p);
        this.f18767A.m40499a(this.f18778k);
        this.f18767A.m40509f(4096);
        this.f18767A.m40447a(this.f18788u);
        this.f18767A.m40450b(this.f18789v);
        if (this.f18791x) {
            this.f18767A.m40512i(this.f18792y.getValue());
            float f10 = this.f18793z;
            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                this.f18767A.m40507e(f10);
            }
        }
        return this.f18767A;
    }

    /* JADX INFO: renamed from: b */
    private void m16860b(Bundle bundle) {
        String str;
        int i10 = this.f18780m;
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
}
