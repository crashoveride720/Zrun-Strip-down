package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C4087f;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmBaseLine;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmGradientLine;
import com.baidu.platform.comapi.bmsdk.BmPolyline;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyleOption;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class Polyline extends Overlay {

    /* JADX INFO: renamed from: C */
    int f18819C;

    /* JADX INFO: renamed from: D */
    int f18820D;

    /* JADX INFO: renamed from: I */
    private BmBaseLine f18825I;

    /* JADX INFO: renamed from: J */
    private BmLineStyle f18826J;

    /* JADX INFO: renamed from: K */
    private BmGeoElement f18827K;

    /* JADX INFO: renamed from: N */
    Animation f18830N;

    /* JADX INFO: renamed from: g */
    int f18835g;

    /* JADX INFO: renamed from: h */
    List<LatLng> f18836h;

    /* JADX INFO: renamed from: i */
    int[] f18837i;

    /* JADX INFO: renamed from: j */
    int[] f18838j;

    /* JADX INFO: renamed from: k */
    List<Integer> f18839k;

    /* JADX INFO: renamed from: q */
    BitmapDescriptor f18845q;

    /* JADX INFO: renamed from: r */
    BmBitmapResource f18846r;

    /* JADX INFO: renamed from: s */
    List<BitmapDescriptor> f18847s;

    /* JADX INFO: renamed from: t */
    List<BmBitmapResource> f18848t;

    /* JADX INFO: renamed from: l */
    int f18840l = 5;

    /* JADX INFO: renamed from: m */
    boolean f18841m = false;

    /* JADX INFO: renamed from: n */
    boolean f18842n = false;

    /* JADX INFO: renamed from: o */
    boolean f18843o = true;

    /* JADX INFO: renamed from: p */
    boolean f18844p = true;

    /* JADX INFO: renamed from: u */
    int f18849u = 0;

    /* JADX INFO: renamed from: v */
    boolean f18850v = true;

    /* JADX INFO: renamed from: w */
    ThinAndSmoothAlgorithm f18851w = ThinAndSmoothAlgorithm.DOUGLAS_PEUCKER;

    /* JADX INFO: renamed from: x */
    float f18852x = 4.0f;

    /* JADX INFO: renamed from: y */
    ThinAndSmoothAlgorithm f18853y = ThinAndSmoothAlgorithm.BEZIER_SMOOTH;

    /* JADX INFO: renamed from: z */
    float f18854z = 16.0f;

    /* JADX INFO: renamed from: A */
    boolean f18817A = false;

    /* JADX INFO: renamed from: B */
    boolean f18818B = false;

    /* JADX INFO: renamed from: E */
    float f18821E = 5.0f;

    /* JADX INFO: renamed from: F */
    int f18822F = 1;

    /* JADX INFO: renamed from: G */
    boolean f18823G = false;

    /* JADX INFO: renamed from: H */
    LineBloomDirection f18824H = LineBloomDirection.BloomAround;

    /* JADX INFO: renamed from: L */
    private List<BmGeoElement> f18828L = null;

    /* JADX INFO: renamed from: M */
    private List<BmLineStyle> f18829M = null;

    /* JADX INFO: renamed from: O */
    PolylineOptions.LineCapType f18831O = PolylineOptions.LineCapType.LineCapButt;

    /* JADX INFO: renamed from: P */
    PolylineOptions.LineJoinType f18832P = PolylineOptions.LineJoinType.LineJoinRound;

    /* JADX INFO: renamed from: Q */
    PolylineOptions.LineDirectionCross180 f18833Q = PolylineOptions.LineDirectionCross180.NONE;

    /* JADX INFO: renamed from: R */
    PolylineOptions.LineBloomType f18834R = PolylineOptions.LineBloomType.NONE;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.Polyline$a */
    public static /* synthetic */ class C3814a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f18855a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f18856b;

        static {
            int[] iArr = new int[PolylineOptions.LineCapType.values().length];
            f18856b = iArr;
            try {
                iArr[PolylineOptions.LineCapType.LineCapButt.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18856b[PolylineOptions.LineCapType.LineCapRound.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[PolylineOptions.LineJoinType.values().length];
            f18855a = iArr2;
            try {
                iArr2[PolylineOptions.LineJoinType.LineJoinBevel.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18855a[PolylineOptions.LineJoinType.LineJoinMiter.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18855a[PolylineOptions.LineJoinType.LineJoinRound.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public Polyline() {
        this.type = EnumC4085d.polyline;
    }

    /* JADX INFO: renamed from: b */
    private Bundle m16868b(boolean z10, String str) {
        if (z10) {
            Bundle bundle = new Bundle();
            bundle.putInt("total", 1);
            int i10 = this.f18849u;
            String str2 = i10 == 1 ? "CircleDashTexture.png" : i10 == 2 ? "lineDash_Rectangle.png" : "lineDashTexture.png";
            if (str == null) {
                str = str2;
            }
            BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(str);
            if (bitmapDescriptorFromAsset != null) {
                bundle.putBundle("texture_0", bitmapDescriptorFromAsset.m16739a());
            }
            return bundle;
        }
        Bundle bundle2 = new Bundle();
        int i11 = 0;
        for (int i12 = 0; i12 < this.f18847s.size(); i12++) {
            if (this.f18847s.get(i12) != null) {
                bundle2.putBundle("texture_" + String.valueOf(i11), this.f18847s.get(i12).m16739a());
                i11++;
            }
        }
        bundle2.putInt("total", i11);
        return bundle2;
    }

    /* JADX INFO: renamed from: c */
    private static void m16870c(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_indexs", iArr);
    }

    /* JADX INFO: renamed from: d */
    private static void m16871d(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("traffic_array", iArr);
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        List<LatLng> list = this.f18836h;
        if (list == null || list.size() < 2) {
            C18248r0.m88772a("BDMapSDKException: when you add Polyline, you must at least supply 2 points");
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18836h.get(0));
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("width", this.f18840l);
        bundle.putInt("isClickable", this.f18844p ? 1 : 0);
        bundle.putInt("lineBloomType", this.f18834R.ordinal());
        bundle.putInt("lineBloomWidth", this.f18819C);
        bundle.putInt("lineBloomAlpha", this.f18820D);
        bundle.putFloat("lineBloomGradientASPeed", this.f18821E);
        bundle.putInt("lineBloomBlurTimes", this.f18822F);
        bundle.putInt("isHighPrecision", this.f18823G ? 1 : 0);
        if (this.f18818B) {
            return m16867b(bundle);
        }
        if (this.f18817A && this.f18836h.size() == 2) {
            this.f18836h = C4087f.m17741b(this.f18836h.get(0), this.f18836h.get(1));
        }
        m16865a(this.f18836h, this.f18833Q, bundle);
        Overlay.m16854d(this.f18835g, bundle);
        m16871d(this.f18837i, bundle);
        m16866a(this.f18838j, bundle);
        int[] iArr = this.f18837i;
        if (iArr != null && iArr.length > 0 && iArr.length > this.f18836h.size() - 1) {
            Log.e("baidumapsdk", "the size of textureIndexs is larger than the size of points");
        }
        bundle.putInt("dotline", this.f18841m ? 1 : 0);
        bundle.putInt("focus", this.f18842n ? 1 : 0);
        if (this.f18817A) {
            this.f18850v = false;
            this.f18818B = false;
        }
        bundle.putInt("isThined", this.f18850v ? 1 : 0);
        bundle.putInt("isGradient", this.f18818B ? 1 : 0);
        bundle.putInt("lineJoinType", this.f18832P.ordinal());
        bundle.putInt("lineCapType", this.f18831O.ordinal());
        bundle.putInt("lineDirectionCross180", this.f18833Q.ordinal());
        try {
            String str = "line_texture.png";
            if (this.f18845q != null) {
                bundle.putInt("custom", 1);
                bundle.putBundle("image_info", m16864a(false, (String) null));
            } else {
                if (this.f18841m) {
                    bundle.putBundle("image_info", m16864a(true, (String) null));
                    bundle.putInt("dotted_line_type", this.f18849u);
                } else {
                    bundle.putBundle("image_info", m16864a(true, "line_texture.png"));
                }
                bundle.putInt("custom", 0);
            }
            if (this.f18847s != null) {
                bundle.putInt("customlist", 1);
                bundle.putBundle("image_info_list", m16868b(false, (String) null));
                bundle.putInt("dotline", 0);
            } else {
                if (this.f18841m) {
                    str = null;
                }
                int[] iArr2 = this.f18838j;
                if (iArr2 == null || iArr2.length <= 0) {
                    BitmapDescriptor bitmapDescriptor = this.f18845q;
                    if (bitmapDescriptor != null) {
                        bundle.putBundle("image_info", bitmapDescriptor.m16739a());
                        bundle.putInt("dotline", 0);
                    } else {
                        bundle.putBundle("image_info", m16864a(true, str));
                    }
                } else {
                    bundle.putBundle("image_info_list", m16868b(true, str));
                }
                bundle.putInt("customlist", 0);
            }
            bundle.putInt("keep", this.f18843o ? 1 : 0);
            return bundle;
        } catch (Exception unused) {
            Log.e("baidumapsdk", "load texture resource failed!");
            bundle.putInt("dotline", 0);
            return bundle;
        }
    }

    public void cancelAnimation() {
        if (this.f18830N == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18830N.bmAnimation.cancel();
        this.f18760f.m40484b();
    }

    public int getBloomAlpha() {
        return this.f18820D;
    }

    public int getBloomBlurTimes() {
        return this.f18822F;
    }

    public float getBloomGradientASpeed() {
        return this.f18821E;
    }

    public int getBloomWidth() {
        int i10 = this.f18819C;
        return i10 == 0 ? this.f18840l * 2 : i10;
    }

    public int getColor() {
        return this.f18835g;
    }

    public int[] getColorList() {
        return this.f18838j;
    }

    public int getDottedLineType() {
        return this.f18849u;
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem getDrawItem() {
        return this.f18825I;
    }

    public PolylineOptions.LineBloomType getLineBloomType() {
        return this.f18834R;
    }

    public PolylineOptions.LineCapType getLineCapType() {
        return this.f18831O;
    }

    public PolylineOptions.LineDirectionCross180 getLineDirectionCross180() {
        return this.f18833Q;
    }

    public PolylineOptions.LineJoinType getLineJoinType() {
        return this.f18832P;
    }

    public List<LatLng> getPoints() {
        return this.f18836h;
    }

    public BitmapDescriptor getTexture() {
        return this.f18845q;
    }

    public int getWidth() {
        return this.f18840l;
    }

    public boolean isClickable() {
        return this.f18844p;
    }

    public boolean isDottedLine() {
        return this.f18841m;
    }

    public boolean isFocus() {
        return this.f18842n;
    }

    public boolean isGeodesic() {
        return this.f18817A;
    }

    public boolean isGradient() {
        return this.f18818B;
    }

    public boolean isIsKeepScale() {
        return this.f18843o;
    }

    public boolean isThined() {
        return this.f18850v;
    }

    public void pauseAnimation() {
        if (this.f18830N == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18830N.bmAnimation.pause();
        this.f18760f.m40484b();
    }

    public void resumeAnimation() {
        if (this.f18830N == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18830N.bmAnimation.resume();
        this.f18760f.m40484b();
    }

    public void setAnimation(Animation animation) {
        BmAnimation bmAnimation;
        if (animation == null) {
            return;
        }
        this.f18830N = animation;
        if (!OverlayUtil.isOverlayUpgrade() || (bmAnimation = this.f18830N.bmAnimation) == null) {
            return;
        }
        this.f18825I.m40446a(bmAnimation);
        this.f18760f.m40484b();
    }

    public void setBloomAlpha(int i10) {
        if (i10 > 255 || i10 < 0) {
            i10 = 255;
        }
        this.f18820D = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            this.f18825I.m40382b(i10);
            this.f18760f.m40484b();
        }
    }

    public void setBloomBlurTimes(int i10) {
        if (i10 > 10) {
            i10 = 10;
        }
        if (i10 < 1) {
            i10 = 1;
        }
        this.f18822F = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            this.f18825I.m40388e(i10);
            this.f18760f.m40484b();
        }
    }

    public void setBloomGradientASpeed(float f10) {
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        if (f10 > 10.0f) {
            f10 = 10.0f;
        }
        this.f18821E = f10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            this.f18825I.m40384c(f10);
            this.f18760f.m40484b();
        }
    }

    public void setBloomWidth(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f18819C = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            this.f18825I.m40386d(i10);
            this.f18760f.m40484b();
        }
    }

    public void setClickable(boolean z10) {
        this.f18844p = z10;
        this.listener.mo16699c(this);
    }

    public void setColor(int i10) {
        this.f18835g = i10;
        this.listener.mo16699c(this);
    }

    public void setColorList(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            C16412h0.m82600a("BDMapSDKException: colorList can not empty");
        } else {
            this.f18838j = iArr;
        }
    }

    public void setDottedLine(boolean z10) {
        this.f18841m = z10;
        this.listener.mo16699c(this);
    }

    public void setDottedLineType(PolylineDottedLineType polylineDottedLineType) {
        this.f18849u = polylineDottedLineType.ordinal();
        this.listener.mo16699c(this);
    }

    public void setFocus(boolean z10) {
        this.f18842n = z10;
        this.listener.mo16699c(this);
    }

    public void setGeodesic(boolean z10) {
        this.f18817A = z10;
        this.listener.mo16699c(this);
    }

    public void setGradient(boolean z10) {
        this.f18818B = z10;
        this.listener.mo16699c(this);
    }

    public void setIndexs(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            C16412h0.m82600a("BDMapSDKException: indexList can not empty");
        } else {
            this.f18837i = iArr;
        }
    }

    public void setIsKeepScale(boolean z10) {
        this.f18843o = z10;
    }

    public void setLineBloomDirection(LineBloomDirection lineBloomDirection) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18824H = lineBloomDirection;
            this.f18825I.m40392h(lineBloomDirection.ordinal());
            this.f18760f.m40484b();
        }
    }

    public void setLineBloomType(PolylineOptions.LineBloomType lineBloomType) {
        this.f18834R = lineBloomType;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            this.f18825I.m40393i(lineBloomType.ordinal());
            this.f18760f.m40484b();
        }
    }

    public void setLineCapType(PolylineOptions.LineCapType lineCapType) {
        this.f18831O = lineCapType;
        this.listener.mo16699c(this);
    }

    public void setLineDirectionCross180(PolylineOptions.LineDirectionCross180 lineDirectionCross180) {
        this.f18833Q = lineDirectionCross180;
    }

    public void setLineJoinType(PolylineOptions.LineJoinType lineJoinType) {
        this.f18832P = lineJoinType;
        this.listener.mo16699c(this);
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: points list can not be null");
            return;
        }
        if (list.size() < 2) {
            C16412h0.m82600a("BDMapSDKException: points count can not less than 2 or more than 10000");
        } else if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: points list can not contains null");
        } else {
            this.f18836h = list;
            this.listener.mo16699c(this);
        }
    }

    public void setSmoothAlgorithm(ThinAndSmoothAlgorithm thinAndSmoothAlgorithm) {
        this.f18853y = thinAndSmoothAlgorithm;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18825I.m40395k(this.f18853y.getValue());
            this.f18760f.m40484b();
        }
    }

    public void setSmoothFactor(float f10) {
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            this.f18854z = f10;
        }
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18825I.m40387e(this.f18854z);
            this.f18760f.m40484b();
        }
    }

    public void setTexture(BitmapDescriptor bitmapDescriptor) {
        this.f18845q = bitmapDescriptor;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18846r = new BmBitmapResource(bitmapDescriptor.getBitmap());
        }
        this.listener.mo16699c(this);
    }

    public void setTextureList(List<BitmapDescriptor> list) {
        if (list == null || list.isEmpty()) {
            C16412h0.m82600a("BDMapSDKException: textureList can not empty");
            return;
        }
        this.f18847s = list;
        if (OverlayUtil.isOverlayUpgrade()) {
            for (int i10 = 0; i10 < this.f18847s.size(); i10++) {
                if (this.f18848t == null) {
                    this.f18848t = new ArrayList();
                }
                this.f18848t.add(new BmBitmapResource(this.f18847s.get(i10).getBitmap()));
            }
        }
    }

    public void setThinAlgorithm(ThinAndSmoothAlgorithm thinAndSmoothAlgorithm) {
        this.f18851w = thinAndSmoothAlgorithm;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18825I.m40397m(this.f18851w.getValue());
            this.f18760f.m40484b();
        }
    }

    public void setThinFactor(float f10) {
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            this.f18852x = f10;
        }
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18825I.m40389f(this.f18852x);
            this.f18760f.m40484b();
        }
    }

    public void setThined(boolean z10) {
        this.f18850v = z10;
        this.listener.mo16699c(this);
    }

    public void setTrackBackwardStyle(LineStyle lineStyle) {
        if (lineStyle != null && OverlayUtil.isOverlayUpgrade()) {
            this.f18827K.m40458a(new BmLineStyleOption(256, lineStyle.f18530a));
            this.f18760f.m40484b();
        }
    }

    public void setTrackBackwardStyles(List<LineStyle> list) {
        if (list == null || list.isEmpty() || !OverlayUtil.isOverlayUpgrade() || this.f18828L == null || list.size() != this.f18828L.size()) {
            return;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f18828L.get(i10).m40458a(new BmLineStyleOption(256, list.get(i10).f18530a));
        }
        this.f18760f.m40484b();
    }

    public void setTrackForwardStyle(LineStyle lineStyle) {
        if (lineStyle != null && OverlayUtil.isOverlayUpgrade()) {
            this.f18827K.m40458a(new BmLineStyleOption(128, lineStyle.f18530a));
            this.f18760f.m40484b();
        }
    }

    public void setTrackForwardStyles(List<LineStyle> list) {
        if (list == null || list.isEmpty() || !OverlayUtil.isOverlayUpgrade() || this.f18828L == null || list.size() != this.f18828L.size()) {
            return;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f18828L.get(i10).m40458a(new BmLineStyleOption(128, list.get(i10).f18530a));
        }
        this.f18760f.m40484b();
    }

    public void setWidth(int i10) {
        if (i10 > 0) {
            this.f18840l = i10;
            this.listener.mo16699c(this);
        }
    }

    public void startAnimation() {
        if (this.f18830N == null || !OverlayUtil.isOverlayUpgrade()) {
            return;
        }
        this.f18830N.bmAnimation.start();
        this.f18760f.m40484b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        List<Integer> list;
        int[] iArr;
        List<Integer> list2;
        if (this.f18818B) {
            this.f18825I = new BmGradientLine();
        } else {
            this.f18825I = new BmPolyline();
        }
        this.f18825I.m40380a(this);
        setDrawItem(this.f18825I);
        super.toDrawItem();
        List<LatLng> list3 = this.f18836h;
        if (list3 == null || list3.size() < 2) {
            C18248r0.m88772a("BDMapSDKException: when you add Polyline, you must at least supply 2 points");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        List<LatLng> listM17741b = (this.f18817A && this.f18836h.size() == 2) ? C4087f.m17741b(this.f18836h.get(0), this.f18836h.get(1)) : this.f18836h;
        Bundle bundle = new Bundle();
        m16865a(listM17741b, this.f18833Q, bundle);
        if (bundle.containsKey("x_array") && bundle.containsKey("y_array")) {
            double[] doubleArray = bundle.getDoubleArray("x_array");
            double[] doubleArray2 = bundle.getDoubleArray("y_array");
            for (int i11 = 0; i11 < doubleArray.length; i11++) {
                arrayList.add(new C7591b(doubleArray[i11], doubleArray2[i11]));
            }
        }
        BmGeoElement bmGeoElement = new BmGeoElement(0);
        this.f18827K = bmGeoElement;
        bmGeoElement.m40460a(arrayList);
        BmLineStyle bmLineStyle = new BmLineStyle();
        this.f18826J = bmLineStyle;
        bmLineStyle.m40555d(this.f18840l);
        this.f18825I.m40385c(this.f18823G);
        this.f18825I.m40391g(m16863a(this.f18832P));
        this.f18825I.m40396l(m16862a(this.f18831O));
        this.f18825I.m40390f(m16862a(this.f18831O));
        this.f18825I.m40393i(this.f18834R.ordinal());
        this.f18825I.m40386d(this.f18819C / 2.0f);
        this.f18825I.m40392h(this.f18824H.ordinal());
        this.f18825I.m40386d(this.f18819C / 2);
        this.f18825I.m40382b(this.f18820D);
        this.f18825I.m40388e(this.f18822F);
        this.f18825I.m40384c(this.f18821E);
        this.f18825I.m40394j(this.f18833Q.ordinal());
        this.f18825I.m40447a(this.f18844p);
        this.f18839k = new ArrayList();
        if (this.f18818B && (iArr = this.f18838j) != null && iArr.length > 0) {
            while (true) {
                int[] iArr2 = this.f18838j;
                int length = iArr2.length;
                list2 = this.f18839k;
                if (i10 >= length) {
                    break;
                }
                list2.add(Integer.valueOf(iArr2[i10]));
                i10++;
            }
            for (int size = list2.size(); size < this.f18836h.size(); size++) {
                List<Integer> list4 = this.f18839k;
                list4.add(list4.get(list4.size() - 1));
            }
            this.f18827K.m40456a(1, this.f18839k);
            this.f18827K.m40457a(this.f18826J);
            this.f18825I.m40381a(this.f18827K);
            return this.f18825I;
        }
        if (this.f18817A) {
            this.f18850v = false;
            this.f18818B = false;
        }
        if (this.f18850v) {
            this.f18825I.m40397m(this.f18851w.getValue());
            float f10 = this.f18852x;
            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                this.f18825I.m40389f(f10);
            }
            if (this.f18834R == PolylineOptions.LineBloomType.NONE) {
                this.f18825I.m40395k(this.f18853y.getValue());
                this.f18825I.m40387e(this.f18854z);
            }
        }
        boolean z10 = this.f18841m;
        BmLineStyle bmLineStyle2 = this.f18826J;
        if (z10) {
            setDottedBitmapResource(bmLineStyle2, this.f18849u);
            this.f18826J.m40554c(5);
        } else {
            bmLineStyle2.m40553b(0);
        }
        List<BmBitmapResource> list5 = this.f18848t;
        if (list5 != null && !list5.isEmpty()) {
            this.f18828L = new ArrayList();
            this.f18829M = new ArrayList();
            int[] iArr3 = this.f18837i;
            if (iArr3 == null || iArr3.length == 0 || iArr3.length != this.f18836h.size() - 1) {
                this.f18826J.m40552a(this.f18848t.get(0));
                this.f18826J.m40555d(this.f18840l);
                this.f18827K.m40457a(this.f18826J);
                this.f18825I.m40381a(this.f18827K);
            } else {
                int i12 = this.f18837i[0];
                while (i10 < this.f18837i.length) {
                    int i13 = i10;
                    while (true) {
                        int[] iArr4 = this.f18837i;
                        if (i13 >= iArr4.length || i12 != iArr4[i13]) {
                            break;
                        }
                        i13++;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (int i14 = i10; i14 <= i13; i14++) {
                        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18836h.get(i14));
                        arrayList2.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
                    }
                    BmGeoElement bmGeoElement2 = new BmGeoElement();
                    BmLineStyle bmLineStyle3 = new BmLineStyle();
                    bmLineStyle3.m40555d(this.f18840l);
                    bmLineStyle3.m40552a(this.f18848t.get(this.f18837i[i10]));
                    bmGeoElement2.m40457a(bmLineStyle3);
                    bmGeoElement2.m40460a(arrayList2);
                    this.f18828L.add(bmGeoElement2);
                    this.f18825I.m40381a(bmGeoElement2);
                    this.f18829M.add(bmLineStyle3);
                    int[] iArr5 = this.f18837i;
                    if (i13 < iArr5.length) {
                        i12 = iArr5[i13];
                    }
                    i10 = i13;
                }
            }
        } else if (this.f18838j != null) {
            int i15 = 0;
            while (true) {
                int[] iArr6 = this.f18838j;
                int length2 = iArr6.length;
                list = this.f18839k;
                if (i15 >= length2) {
                    break;
                }
                list.add(Integer.valueOf(iArr6[i15]));
                i15++;
            }
            for (int size2 = list.size(); size2 < this.f18836h.size(); size2++) {
                List<Integer> list6 = this.f18839k;
                list6.add(list6.get(list6.size() - 1));
            }
            ArrayList arrayList3 = new ArrayList();
            this.f18828L = new ArrayList();
            this.f18829M = new ArrayList();
            for (int i16 = 1; i16 < this.f18836h.size(); i16++) {
                ArrayList arrayList4 = new ArrayList();
                GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f18836h.get(i16 - 1));
                GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(this.f18836h.get(i16));
                C7591b c7591b = new C7591b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6());
                C7591b c7591b2 = new C7591b(geoPointLl2mc3.getLongitudeE6(), geoPointLl2mc3.getLatitudeE6());
                arrayList4.add(c7591b);
                arrayList4.add(c7591b2);
                arrayList3.add(arrayList4);
            }
            while (i10 < arrayList3.size()) {
                BmGeoElement bmGeoElement3 = new BmGeoElement();
                BmLineStyle bmLineStyle4 = new BmLineStyle();
                bmLineStyle4.m40555d(this.f18840l);
                if (this.f18841m) {
                    setDottedBitmapResource(bmLineStyle4, this.f18849u);
                    bmLineStyle4.m40554c(5);
                }
                bmLineStyle4.m40551a(this.f18839k.get(i10).intValue());
                bmGeoElement3.m40457a(bmLineStyle4);
                bmGeoElement3.m40460a((List<C7591b>) arrayList3.get(i10));
                this.f18828L.add(bmGeoElement3);
                this.f18829M.add(bmLineStyle4);
                this.f18825I.m40381a(bmGeoElement3);
                i10++;
            }
        } else {
            BitmapDescriptor bitmapDescriptor = this.f18845q;
            BmLineStyle bmLineStyle5 = this.f18826J;
            if (bitmapDescriptor != null) {
                bmLineStyle5.m40552a(this.f18846r);
            } else {
                bmLineStyle5.m40555d(this.f18840l);
                this.f18826J.m40551a(this.f18835g);
            }
            this.f18827K.m40457a(this.f18826J);
            this.f18825I.m40381a(this.f18827K);
        }
        return this.f18825I;
    }

    /* JADX INFO: renamed from: b */
    private Bundle m16867b(Bundle bundle) {
        int[] iArr = this.f18838j;
        if (iArr != null) {
            if (iArr.length != 0) {
                m16869b(iArr, bundle);
                m16865a(this.f18836h, this.f18833Q, bundle);
                int length = this.f18838j.length;
                int[] iArr2 = new int[length];
                for (int i10 = 0; i10 < length; i10++) {
                    iArr2[i10] = i10;
                }
                int size = this.f18836h.size();
                int[] iArr3 = this.f18838j;
                if (size == iArr3.length) {
                    iArr2[iArr3.length - 1] = iArr3.length - 2;
                }
                m16870c(iArr2, bundle);
                return bundle;
            }
            C18248r0.m88772a("BDMapSDKException: colors array size can not be Equal to zero");
            return null;
        }
        C18248r0.m88772a("BDMapSDKException: colors array can not be null");
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static void m16869b(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_array", iArr);
    }

    /* JADX INFO: renamed from: a */
    private static int m16863a(PolylineOptions.LineJoinType lineJoinType) {
        int i10 = C3814a.f18855a[lineJoinType.ordinal()];
        if (i10 == 1) {
            return 2048;
        }
        if (i10 != 2) {
            return i10 != 3 ? 2048 : 4096;
        }
        return 8192;
    }

    /* JADX INFO: renamed from: a */
    private static int m16862a(PolylineOptions.LineCapType lineCapType) {
        int i10 = C3814a.f18856b[lineCapType.ordinal()];
        return (i10 == 1 || i10 != 2) ? 2 : 4;
    }

    /* JADX INFO: renamed from: a */
    private static void m16866a(int[] iArr, Bundle bundle) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        bundle.putIntArray("color_array", iArr);
        bundle.putInt("total", 1);
    }

    /* JADX INFO: renamed from: a */
    private Bundle m16864a(boolean z10, String str) {
        String str2;
        if (z10) {
            int i10 = this.f18849u;
            if (i10 == 1) {
                str2 = "CircleDashTexture.png";
            } else {
                str2 = i10 == 2 ? "lineDash_Rectangle.png" : "lineDashTexture.png";
            }
            if (str == null) {
                str = str2;
            }
            BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(str);
            if (bitmapDescriptorFromAsset != null) {
                return bitmapDescriptorFromAsset.m16739a();
            }
        }
        return this.f18845q.m16739a();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x003f A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private static void m16865a(List<LatLng> list, PolylineOptions.LineDirectionCross180 lineDirectionCross180, Bundle bundle) {
        double d10;
        LatLng latLng;
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            LatLng latLng2 = list.get(i10);
            if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_EAST_TO_WEST) {
                double d11 = latLng2.longitude;
                if (d11 < 0.0d) {
                    latLng = new LatLng(latLng2.latitude, d11 + 360.0d);
                } else if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_WEST_TO_EAST) {
                    d10 = latLng2.longitude;
                    if (d10 > 0.0d) {
                        latLng = new LatLng(latLng2.latitude, d10 - 360.0d);
                    }
                }
                latLng2 = latLng;
            } else if (lineDirectionCross180 == PolylineOptions.LineDirectionCross180.FROM_WEST_TO_EAST) {
                d10 = latLng2.longitude;
                if (d10 > 0.0d) {
                    latLng = new LatLng(latLng2.latitude, d10 - 360.0d);
                    latLng2 = latLng;
                }
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng2);
            dArr[i10] = geoPointLl2mc.getLongitudeE6();
            dArr2[i10] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }
}
