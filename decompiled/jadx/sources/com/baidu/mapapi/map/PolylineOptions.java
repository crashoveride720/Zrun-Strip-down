package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class PolylineOptions extends OverlayOptions {

    /* JADX INFO: renamed from: C */
    private int f18860C;

    /* JADX INFO: renamed from: D */
    private int f18861D;

    /* JADX INFO: renamed from: F */
    private boolean f18863F;

    /* JADX INFO: renamed from: b */
    private List<LatLng> f18865b;

    /* JADX INFO: renamed from: c */
    private List<Integer> f18866c;

    /* JADX INFO: renamed from: d */
    private List<Integer> f18867d;

    /* JADX INFO: renamed from: f */
    private BitmapDescriptor f18869f;

    /* JADX INFO: renamed from: g */
    private List<BitmapDescriptor> f18870g;

    /* JADX INFO: renamed from: j */
    int f18873j;

    /* JADX INFO: renamed from: n */
    Bundle f18877n;

    /* JADX INFO: renamed from: a */
    private int f18864a = -16777216;

    /* JADX INFO: renamed from: e */
    private int f18868e = 5;

    /* JADX INFO: renamed from: h */
    private boolean f18871h = true;

    /* JADX INFO: renamed from: i */
    private boolean f18872i = false;

    /* JADX INFO: renamed from: k */
    boolean f18874k = true;

    /* JADX INFO: renamed from: l */
    private boolean f18875l = false;

    /* JADX INFO: renamed from: m */
    private boolean f18876m = true;

    /* JADX INFO: renamed from: o */
    private int f18878o = 0;

    /* JADX INFO: renamed from: p */
    private LineJoinType f18879p = LineJoinType.LineJoinRound;

    /* JADX INFO: renamed from: q */
    private LineCapType f18880q = LineCapType.LineCapButt;

    /* JADX INFO: renamed from: r */
    private boolean f18881r = true;

    /* JADX INFO: renamed from: s */
    private ThinAndSmoothAlgorithm f18882s = ThinAndSmoothAlgorithm.DOUGLAS_PEUCKER;

    /* JADX INFO: renamed from: t */
    private float f18883t = 4.0f;

    /* JADX INFO: renamed from: u */
    private ThinAndSmoothAlgorithm f18884u = ThinAndSmoothAlgorithm.BEZIER_SMOOTH;

    /* JADX INFO: renamed from: v */
    private float f18885v = 16.0f;

    /* JADX INFO: renamed from: w */
    private boolean f18886w = false;

    /* JADX INFO: renamed from: x */
    private boolean f18887x = false;

    /* JADX INFO: renamed from: y */
    private LineDirectionCross180 f18888y = LineDirectionCross180.NONE;

    /* JADX INFO: renamed from: z */
    private LineBloomType f18889z = LineBloomType.NONE;

    /* JADX INFO: renamed from: A */
    private float f18858A = 5.0f;

    /* JADX INFO: renamed from: B */
    private int f18859B = 1;

    /* JADX INFO: renamed from: E */
    private LineBloomDirection f18862E = LineBloomDirection.BloomAround;

    public enum LineBloomType {
        NONE,
        GradientA,
        BLUR
    }

    public enum LineCapType {
        LineCapButt,
        LineCapRound
    }

    public enum LineDirectionCross180 {
        NONE,
        FROM_EAST_TO_WEST,
        FROM_WEST_TO_EAST
    }

    public enum LineJoinType {
        LineJoinBevel,
        LineJoinMiter,
        LineJoinRound,
        LineJoinBerzier
    }

    /* JADX INFO: renamed from: a */
    private Polyline m16872a(Polyline polyline) {
        polyline.f18758d = this.f18874k;
        polyline.f18833Q = this.f18888y;
        polyline.f18836h = this.f18865b;
        polyline.f18840l = this.f18868e;
        polyline.f18818B = this.f18887x;
        List<Integer> list = this.f18867d;
        if (list == null || list.size() == 0) {
            C18248r0.m88772a("BDMapSDKException: colors array can not be null");
            return null;
        }
        List<LatLng> list2 = this.f18865b;
        if (list2 == null || list2.size() == 0) {
            C18248r0.m88772a("BDMapSDKException: mPoints array can not be null");
            return null;
        }
        int[] iArr = new int[this.f18867d.size()];
        Iterator<Integer> it = this.f18867d.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            iArr[i10] = it.next().intValue();
            i10++;
        }
        polyline.f18838j = iArr;
        return polyline;
    }

    public PolylineOptions bloomAlpha(int i10) {
        if (i10 > 255 || i10 < 0) {
            i10 = 255;
        }
        this.f18861D = i10;
        return this;
    }

    public PolylineOptions bloomType(LineBloomType lineBloomType) {
        this.f18889z = lineBloomType;
        return this;
    }

    public PolylineOptions bloomWidth(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f18860C = i10;
        return this;
    }

    public PolylineOptions clickable(boolean z10) {
        this.f18876m = z10;
        return this;
    }

    public PolylineOptions color(int i10) {
        this.f18864a = i10;
        return this;
    }

    public PolylineOptions colorsValues(List<Integer> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: colors list can not be null");
            return null;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: colors list can not contains null");
            return null;
        }
        this.f18867d = list;
        return this;
    }

    public PolylineOptions customTexture(BitmapDescriptor bitmapDescriptor) {
        this.f18869f = bitmapDescriptor;
        return this;
    }

    public PolylineOptions customTextureList(List<BitmapDescriptor> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: customTexture list can not be null");
            return null;
        }
        if (list.size() == 0) {
            Log.e("baidumapsdk", "custom texture list is empty,the texture will not work");
        }
        Iterator<BitmapDescriptor> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                Log.e("baidumapsdk", "the custom texture item is null,it will be discard");
            }
        }
        this.f18870g = list;
        return this;
    }

    public PolylineOptions dottedLine(boolean z10) {
        this.f18875l = z10;
        return this;
    }

    public PolylineOptions dottedLineType(PolylineDottedLineType polylineDottedLineType) {
        this.f18878o = polylineDottedLineType.ordinal();
        return this;
    }

    public PolylineOptions extraInfo(Bundle bundle) {
        this.f18877n = bundle;
        return this;
    }

    public PolylineOptions focus(boolean z10) {
        this.f18871h = z10;
        return this;
    }

    public int getColor() {
        return this.f18864a;
    }

    public BitmapDescriptor getCustomTexture() {
        return this.f18869f;
    }

    public List<BitmapDescriptor> getCustomTextureList() {
        return this.f18870g;
    }

    public Bundle getExtraInfo() {
        return this.f18877n;
    }

    public LineBloomDirection getLineBloomDirection() {
        return this.f18862E;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        BitmapDescriptor bitmapDescriptor;
        Polyline polyline = new Polyline();
        List<LatLng> list = this.f18865b;
        if (list == null || list.size() < 2) {
            C18248r0.m88772a("BDMapSDKException: when you add polyline, you must at least supply 2 points");
            return null;
        }
        polyline.f18834R = this.f18889z;
        polyline.f18824H = this.f18862E;
        polyline.f18819C = this.f18860C;
        polyline.f18820D = this.f18861D;
        polyline.f18821E = this.f18858A;
        polyline.f18822F = this.f18859B;
        if (this.f18887x) {
            polyline.type = EnumC4085d.gradientLine;
            return m16872a(polyline);
        }
        polyline.f18758d = this.f18874k;
        polyline.f18841m = this.f18875l;
        polyline.f18757c = this.f18873j;
        polyline.f18759e = this.f18877n;
        polyline.f18836h = this.f18865b;
        polyline.f18835g = this.f18864a;
        polyline.f18840l = this.f18868e;
        polyline.f18845q = this.f18869f;
        if (OverlayUtil.isOverlayUpgrade() && (bitmapDescriptor = this.f18869f) != null) {
            polyline.f18846r = new BmBitmapResource(bitmapDescriptor.getBitmap());
        }
        polyline.f18847s = this.f18870g;
        int i10 = 0;
        if (OverlayUtil.isOverlayUpgrade() && this.f18870g != null) {
            polyline.f18848t = new ArrayList();
            for (int i11 = 0; i11 < this.f18870g.size(); i11++) {
                polyline.f18848t.add(new BmBitmapResource(this.f18870g.get(i11).getBitmap()));
            }
        }
        polyline.f18842n = this.f18871h;
        polyline.f18843o = this.f18872i;
        polyline.f18844p = this.f18876m;
        polyline.f18850v = this.f18881r;
        polyline.f18851w = this.f18882s;
        polyline.f18852x = this.f18883t;
        polyline.f18853y = this.f18884u;
        polyline.f18854z = this.f18885v;
        polyline.f18817A = this.f18886w;
        polyline.f18818B = this.f18887x;
        polyline.f18849u = this.f18878o;
        polyline.f18832P = this.f18879p;
        polyline.f18831O = this.f18880q;
        polyline.f18833Q = this.f18888y;
        List<Integer> list2 = this.f18866c;
        if (list2 != null && list2.size() < this.f18865b.size() - 1) {
            ArrayList arrayList = new ArrayList((this.f18865b.size() - 1) - this.f18866c.size());
            List<Integer> list3 = this.f18866c;
            list3.addAll(list3.size(), arrayList);
        }
        List<Integer> list4 = this.f18866c;
        if (list4 != null && list4.size() > 0) {
            int[] iArr = new int[this.f18866c.size()];
            Iterator<Integer> it = this.f18866c.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                iArr[i12] = it.next().intValue();
                i12++;
            }
            polyline.f18837i = iArr;
        }
        List<Integer> list5 = this.f18867d;
        if (list5 != null && list5.size() < this.f18865b.size() - 1) {
            ArrayList arrayList2 = new ArrayList((this.f18865b.size() - 1) - this.f18867d.size());
            List<Integer> list6 = this.f18867d;
            list6.addAll(list6.size(), arrayList2);
        }
        List<Integer> list7 = this.f18867d;
        if (list7 != null && list7.size() > 0) {
            int[] iArr2 = new int[this.f18867d.size()];
            Iterator<Integer> it2 = this.f18867d.iterator();
            while (it2.hasNext()) {
                iArr2[i10] = it2.next().intValue();
                i10++;
            }
            polyline.f18838j = iArr2;
        }
        polyline.f18823G = this.f18863F;
        return polyline;
    }

    public List<LatLng> getPoints() {
        return this.f18865b;
    }

    public List<Integer> getTextureIndexs() {
        return this.f18866c;
    }

    public int getWidth() {
        return this.f18868e;
    }

    public int getZIndex() {
        return this.f18873j;
    }

    public boolean isDottedLine() {
        return this.f18875l;
    }

    public boolean isFocus() {
        return this.f18871h;
    }

    public PolylineOptions isGeodesic(boolean z10) {
        this.f18886w = z10;
        return this;
    }

    public PolylineOptions isGradient(boolean z10) {
        this.f18887x = z10;
        return this;
    }

    public PolylineOptions isThined(boolean z10) {
        this.f18881r = z10;
        return this;
    }

    public boolean isVisible() {
        return this.f18874k;
    }

    public PolylineOptions keepScale(boolean z10) {
        this.f18872i = z10;
        return this;
    }

    public PolylineOptions lineBloomDirection(LineBloomDirection lineBloomDirection) {
        this.f18862E = lineBloomDirection;
        return this;
    }

    public PolylineOptions lineCapType(LineCapType lineCapType) {
        this.f18880q = lineCapType;
        return this;
    }

    public PolylineOptions lineDirectionCross180(LineDirectionCross180 lineDirectionCross180) {
        this.f18888y = lineDirectionCross180;
        return this;
    }

    public PolylineOptions lineJoinType(LineJoinType lineJoinType) {
        this.f18879p = lineJoinType;
        return this;
    }

    public PolylineOptions points(List<LatLng> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: points list can not be null");
            return null;
        }
        if (list.size() < 2) {
            C16412h0.m82600a("BDMapSDKException: points count can not less than 2");
            return null;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: points list can not contains null");
            return null;
        }
        this.f18865b = list;
        return this;
    }

    public PolylineOptions setBloomBlurTimes(int i10) {
        if (i10 < 1) {
            i10 = 1;
        }
        if (i10 > 10) {
            i10 = 10;
        }
        this.f18859B = i10;
        return this;
    }

    public PolylineOptions setBloomGradientASpeed(float f10) {
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        if (f10 > 10.0f) {
            f10 = 10.0f;
        }
        this.f18858A = f10;
        return this;
    }

    public PolylineOptions setHighPrecision(boolean z10) {
        this.f18863F = z10;
        return this;
    }

    public PolylineOptions smoothAlgorithm(ThinAndSmoothAlgorithm thinAndSmoothAlgorithm) {
        this.f18884u = thinAndSmoothAlgorithm;
        return this;
    }

    public PolylineOptions smoothFactor(float f10) {
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            this.f18885v = f10;
        }
        return this;
    }

    public PolylineOptions textureIndex(List<Integer> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: indexs list can not be null");
            return null;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: index list can not contains null");
            return null;
        }
        this.f18866c = list;
        return this;
    }

    public PolylineOptions thinAlgorithm(ThinAndSmoothAlgorithm thinAndSmoothAlgorithm) {
        this.f18882s = thinAndSmoothAlgorithm;
        return this;
    }

    public PolylineOptions thinFactor(float f10) {
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            this.f18883t = f10;
        }
        return this;
    }

    public PolylineOptions visible(boolean z10) {
        this.f18874k = z10;
        return this;
    }

    public PolylineOptions width(int i10) {
        if (i10 > 0) {
            this.f18868e = i10;
        }
        return this;
    }

    public PolylineOptions zIndex(int i10) {
        this.f18873j = i10;
        return this;
    }
}
