package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class PolygonOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private Stroke f18795a;

    /* JADX INFO: renamed from: c */
    private List<LatLng> f18797c;

    /* JADX INFO: renamed from: d */
    private List<HoleOptions> f18798d;

    /* JADX INFO: renamed from: e */
    private HoleOptions f18799e;

    /* JADX INFO: renamed from: g */
    private String f18801g;

    /* JADX INFO: renamed from: h */
    private EncodePointType f18802h;

    /* JADX INFO: renamed from: n */
    private int f18808n;

    /* JADX INFO: renamed from: o */
    private int f18809o;

    /* JADX INFO: renamed from: t */
    int f18814t;

    /* JADX INFO: renamed from: v */
    Bundle f18816v;

    /* JADX INFO: renamed from: b */
    private int f18796b = -16777216;

    /* JADX INFO: renamed from: f */
    private boolean f18800f = false;

    /* JADX INFO: renamed from: i */
    private int f18803i = 0;

    /* JADX INFO: renamed from: j */
    private boolean f18804j = false;

    /* JADX INFO: renamed from: k */
    private LineBloomType f18805k = LineBloomType.NONE;

    /* JADX INFO: renamed from: l */
    private float f18806l = 5.0f;

    /* JADX INFO: renamed from: m */
    private int f18807m = 1;

    /* JADX INFO: renamed from: p */
    private LineBloomDirection f18810p = LineBloomDirection.BloomAround;

    /* JADX INFO: renamed from: q */
    private boolean f18811q = true;

    /* JADX INFO: renamed from: r */
    private ThinAndSmoothAlgorithm f18812r = ThinAndSmoothAlgorithm.DOUGLAS_PEUCKER;

    /* JADX INFO: renamed from: s */
    private float f18813s = 4.0f;

    /* JADX INFO: renamed from: u */
    boolean f18815u = true;

    public PolygonOptions addHoleOption(HoleOptions holeOptions) {
        this.f18799e = holeOptions;
        return this;
    }

    public PolygonOptions addHoleOptions(List<HoleOptions> list) {
        this.f18798d = list;
        return this;
    }

    public PolygonOptions bloomAlpha(int i10) {
        if (i10 > 255 || i10 < 0) {
            i10 = 255;
        }
        this.f18809o = i10;
        return this;
    }

    public PolygonOptions bloomType(LineBloomType lineBloomType) {
        this.f18805k = lineBloomType;
        return this;
    }

    public PolygonOptions bloomWidth(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f18808n = i10;
        return this;
    }

    public PolygonOptions dottedStroke(boolean z10) {
        this.f18800f = z10;
        return this;
    }

    public PolygonOptions dottedStrokeType(PolylineDottedLineType polylineDottedLineType) {
        this.f18803i = polylineDottedLineType.ordinal();
        return this;
    }

    public PolygonOptions extraInfo(Bundle bundle) {
        this.f18816v = bundle;
        return this;
    }

    public PolygonOptions fillColor(int i10) {
        this.f18796b = i10;
        return this;
    }

    public Bundle getExtraInfo() {
        return this.f18816v;
    }

    public int getFillColor() {
        return this.f18796b;
    }

    public LineBloomDirection getLineBloomDirection() {
        return this.f18810p;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Polygon polygon = new Polygon();
        polygon.f18758d = this.f18815u;
        polygon.f18757c = this.f18814t;
        polygon.f18759e = this.f18816v;
        List<LatLng> list = this.f18797c;
        if (list == null || list.size() < 2) {
            String str = this.f18801g;
            if (str == null || str.length() <= 0) {
                C18248r0.m88772a("BDMapSDKException: when you add polyline, you must at least supply 2 points");
                return null;
            }
            polygon.f18777j = this.f18801g;
            polygon.f18756b = this.f18802h;
        }
        polygon.f18784q = this.f18797c;
        polygon.f18783p = this.f18796b;
        polygon.f18774g = this.f18795a;
        polygon.f18785r = this.f18798d;
        polygon.f18786s = this.f18799e;
        polygon.f18787t = this.f18800f;
        polygon.f18780m = this.f18803i;
        polygon.f18788u = this.f18804j;
        polygon.f18768B = this.f18805k;
        polygon.f18769C = this.f18810p;
        polygon.f18771E = this.f18808n;
        polygon.f18770D = this.f18809o;
        polygon.f18773G = this.f18806l;
        polygon.f18772F = this.f18807m;
        polygon.f18791x = this.f18811q;
        polygon.f18792y = this.f18812r;
        polygon.f18793z = this.f18813s;
        return polygon;
    }

    public List<LatLng> getPoints() {
        return this.f18797c;
    }

    public Stroke getStroke() {
        return this.f18795a;
    }

    public int getZIndex() {
        return this.f18814t;
    }

    public PolygonOptions isThined(boolean z10) {
        this.f18811q = z10;
        return this;
    }

    public boolean isVisible() {
        return this.f18815u;
    }

    public PolygonOptions lineBloomDirection(LineBloomDirection lineBloomDirection) {
        this.f18810p = lineBloomDirection;
        return this;
    }

    public PolygonOptions points(List<LatLng> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: points list can not be null");
            return null;
        }
        if (list.size() <= 2) {
            C16412h0.m82600a("BDMapSDKException: points count can not less than three");
            return null;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: points list can not contains null");
            return null;
        }
        int i10 = 0;
        while (i10 < list.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < list.size(); i12++) {
                if (list.get(i10) == list.get(i12)) {
                    C16412h0.m82600a("BDMapSDKException: points list can not has same points");
                    return null;
                }
            }
            i10 = i11;
        }
        this.f18797c = list;
        return this;
    }

    public PolygonOptions setBloomBlurTimes(int i10) {
        if (i10 < 1) {
            i10 = 1;
        }
        if (i10 > 10) {
            i10 = 10;
        }
        this.f18807m = i10;
        return this;
    }

    public PolygonOptions setBloomGradientASpeed(float f10) {
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        if (f10 > 10.0f) {
            f10 = 10.0f;
        }
        this.f18806l = f10;
        return this;
    }

    public PolygonOptions setClickable(boolean z10) {
        this.f18804j = z10;
        return this;
    }

    public PolygonOptions stroke(Stroke stroke) {
        this.f18795a = stroke;
        return this;
    }

    public PolygonOptions thinAlgorithm(ThinAndSmoothAlgorithm thinAndSmoothAlgorithm) {
        this.f18812r = thinAndSmoothAlgorithm;
        return this;
    }

    public PolygonOptions thinFactor(float f10) {
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            this.f18813s = f10;
        }
        return this;
    }

    public PolygonOptions visible(boolean z10) {
        this.f18815u = z10;
        return this;
    }

    public PolygonOptions zIndex(int i10) {
        this.f18814t = i10;
        return this;
    }

    public PolygonOptions points(String str, EncodePointType encodePointType) {
        this.f18801g = str;
        this.f18802h = encodePointType;
        return this;
    }
}
