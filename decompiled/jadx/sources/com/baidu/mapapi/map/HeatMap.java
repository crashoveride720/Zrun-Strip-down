package com.baidu.mapapi.map;

import android.graphics.Color;
import android.os.Bundle;
import android.util.SparseIntArray;
import com.baidu.mapapi.model.LatLng;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p743y0.C20371i;

/* JADX INFO: loaded from: classes2.dex */
public class HeatMap {
    public static final Gradient DEFAULT_GRADIENT;
    public static final int DEFAULT_MAX_HIGH = 0;
    public static final int DEFAULT_MAX_LEVEL = 22;
    public static final int DEFAULT_MIN_LEVEL = 4;
    public static final double DEFAULT_OPACITY = 0.6d;
    public static final int DEFAULT_RADIUS = 12;

    /* JADX INFO: renamed from: a */
    private static final SparseIntArray f18429a;

    /* JADX INFO: renamed from: b */
    private static final int[] f18430b;

    /* JADX INFO: renamed from: c */
    private static final float[] f18431c;

    /* JADX INFO: renamed from: d */
    private static int f18432d;

    /* JADX INFO: renamed from: A */
    private ExecutorService f18433A;

    /* JADX INFO: renamed from: B */
    private HashSet<String> f18434B;

    /* JADX INFO: renamed from: C */
    BaiduMap f18435C;

    /* JADX INFO: renamed from: D */
    private int f18436D;

    /* JADX INFO: renamed from: e */
    private int f18437e;

    /* JADX INFO: renamed from: f */
    private boolean f18438f;

    /* JADX INFO: renamed from: g */
    private int f18439g;

    /* JADX INFO: renamed from: h */
    private int f18440h;

    /* JADX INFO: renamed from: i */
    private C3839e<WeightedLatLng> f18441i;

    /* JADX INFO: renamed from: j */
    private Collection<WeightedLatLng> f18442j;

    /* JADX INFO: renamed from: k */
    private List<List<WeightedLatLng>> f18443k;

    /* JADX INFO: renamed from: l */
    private float f18444l;

    /* JADX INFO: renamed from: m */
    private float f18445m;
    protected boolean mIsSetMaxIntensity;

    /* JADX INFO: renamed from: n */
    private HeatMapAnimation f18446n;

    /* JADX INFO: renamed from: o */
    private HeatMapAnimation f18447o;

    /* JADX INFO: renamed from: p */
    private int f18448p;

    /* JADX INFO: renamed from: q */
    private int f18449q;

    /* JADX INFO: renamed from: r */
    private Gradient f18450r;

    /* JADX INFO: renamed from: s */
    private double f18451s;

    /* JADX INFO: renamed from: t */
    private C3837c f18452t;

    /* JADX INFO: renamed from: u */
    private int[] f18453u;

    /* JADX INFO: renamed from: v */
    private float[] f18454v;

    /* JADX INFO: renamed from: w */
    private double[] f18455w;

    /* JADX INFO: renamed from: x */
    private double[] f18456x;

    /* JADX INFO: renamed from: y */
    private List<double[]> f18457y;

    /* JADX INFO: renamed from: z */
    private HashMap<String, Tile> f18458z;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private Collection<WeightedLatLng> f18459a;

        /* JADX INFO: renamed from: b */
        private List<List<WeightedLatLng>> f18460b;

        /* JADX INFO: renamed from: c */
        private int f18461c = 12;

        /* JADX INFO: renamed from: d */
        private int f18462d = 12;

        /* JADX INFO: renamed from: e */
        private Gradient f18463e = HeatMap.DEFAULT_GRADIENT;

        /* JADX INFO: renamed from: f */
        private double f18464f = 0.6d;

        /* JADX INFO: renamed from: g */
        private int f18465g = 0;

        /* JADX INFO: renamed from: h */
        private boolean f18466h = false;

        /* JADX INFO: renamed from: i */
        private int f18467i = 22;

        /* JADX INFO: renamed from: j */
        private int f18468j = 4;

        /* JADX INFO: renamed from: k */
        private float f18469k = 1.0f;

        /* JADX INFO: renamed from: l */
        private float f18470l = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: m */
        private boolean f18471m = false;

        /* JADX INFO: renamed from: n */
        private HeatMapAnimation f18472n;

        /* JADX INFO: renamed from: o */
        private HeatMapAnimation f18473o;

        public Builder() {
            HeatMapAnimation.AnimationType animationType = HeatMapAnimation.AnimationType.Linear;
            this.f18472n = new HeatMapAnimation(false, 100, animationType);
            this.f18473o = new HeatMapAnimation(false, 100, animationType);
        }

        public HeatMap build() {
            if (this.f18459a != null || this.f18460b != null) {
                return new HeatMap(this, null);
            }
            C18248r0.m88772a("BDMapSDKException: No input data: you must use either .data or .weightedData before building");
            return null;
        }

        public Builder data(Collection<LatLng> collection) {
            if (collection == null || collection.isEmpty()) {
                C16412h0.m82600a("BDMapSDKException: No input points.");
                return null;
            }
            if (!collection.contains(null)) {
                return weightedData(HeatMap.m16768d(collection));
            }
            C16412h0.m82600a("BDMapSDKException: input points can not contain null.");
            return null;
        }

        public Builder datas(List<List<LatLng>> list) {
            if (list == null || list.isEmpty()) {
                C16412h0.m82600a("BDMapSDKException: No input datas.");
                return null;
            }
            if (!list.contains(null)) {
                return weightedDatas(HeatMap.m16765b(list));
            }
            C16412h0.m82600a("BDMapSDKException: input points can not contain null.");
            return null;
        }

        public Builder frameAnimation(HeatMapAnimation heatMapAnimation) {
            this.f18473o = heatMapAnimation;
            return this;
        }

        public Builder gradient(Gradient gradient) {
            if (gradient != null) {
                this.f18463e = gradient;
                return this;
            }
            C16412h0.m82600a("BDMapSDKException: gradient can not be null");
            return null;
        }

        public Builder initAnimation(HeatMapAnimation heatMapAnimation) {
            this.f18472n = heatMapAnimation;
            return this;
        }

        public Builder isRadiusMeter(boolean z10) {
            this.f18466h = z10;
            return this;
        }

        public Builder maxHigh(int i10) {
            if (i10 < 0) {
                return this;
            }
            if (i10 > 200) {
                this.f18465g = 200;
                return this;
            }
            this.f18465g = i10;
            return this;
        }

        public Builder maxIntensity(float f10) {
            if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 > this.f18470l) {
                this.f18469k = f10;
                this.f18471m = true;
            }
            return this;
        }

        public Builder maxShowLevel(int i10) {
            if (i10 < this.f18468j) {
                return this;
            }
            if (i10 > 22) {
                this.f18467i = 22;
            }
            this.f18467i = i10;
            return this;
        }

        public Builder minIntensity(float f10) {
            if (f10 < LlmConfig.TEMPERATURE_MIN) {
                this.f18470l = LlmConfig.TEMPERATURE_MIN;
                return this;
            }
            if (f10 >= this.f18469k) {
                return this;
            }
            this.f18470l = f10;
            return this;
        }

        public Builder minShowLevel(int i10) {
            if (i10 < 4) {
                this.f18468j = 4;
                return this;
            }
            if (i10 > this.f18467i) {
                return this;
            }
            this.f18468j = i10;
            return this;
        }

        public Builder opacity(double d10) {
            if (d10 < 0.0d) {
                this.f18464f = 0.0d;
                return this;
            }
            if (d10 > 1.0d) {
                this.f18464f = 1.0d;
                return this;
            }
            this.f18464f = d10;
            return this;
        }

        public Builder radius(int i10) {
            if (i10 < 10) {
                this.f18461c = 10;
                return this;
            }
            if (i10 > 50) {
                this.f18461c = 50;
                return this;
            }
            this.f18461c = i10;
            return this;
        }

        public Builder radiusMeter(int i10) {
            if (i10 < 10) {
                this.f18462d = 10;
                return this;
            }
            if (i10 > 50) {
                this.f18462d = 50;
                return this;
            }
            this.f18462d = i10;
            return this;
        }

        public Builder weightedData(Collection<WeightedLatLng> collection) {
            if (collection == null || collection.isEmpty()) {
                C16412h0.m82600a("BDMapSDKException: No input points.");
                return null;
            }
            if (collection.contains(null)) {
                C16412h0.m82600a("BDMapSDKException: input points can not contain null.");
                return null;
            }
            this.f18459a = collection;
            return this;
        }

        public Builder weightedDatas(List<List<WeightedLatLng>> list) {
            if (list == null || list.isEmpty()) {
                C16412h0.m82600a("BDMapSDKException: No input points.");
                return null;
            }
            if (list.contains(null)) {
                C16412h0.m82600a("BDMapSDKException: input points can not contain null.");
                return null;
            }
            this.f18460b = list;
            return this;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f18429a = sparseIntArray;
        sparseIntArray.put(3, BmLocated.ALIGN_RIGHT);
        sparseIntArray.put(4, BmLocated.ALIGN_LEFT);
        sparseIntArray.put(5, BmLocated.ALIGN_BOTTOM);
        sparseIntArray.put(6, 1048576);
        sparseIntArray.put(7, 524288);
        sparseIntArray.put(8, RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
        sparseIntArray.put(9, 131072);
        sparseIntArray.put(10, 65536);
        sparseIntArray.put(11, 32768);
        sparseIntArray.put(12, 16384);
        sparseIntArray.put(13, 8192);
        sparseIntArray.put(14, 4096);
        sparseIntArray.put(15, 2048);
        sparseIntArray.put(16, 1024);
        sparseIntArray.put(17, 512);
        sparseIntArray.put(18, 256);
        sparseIntArray.put(19, 128);
        sparseIntArray.put(20, 64);
        int[] iArr = {Color.rgb(0, 0, 200), Color.rgb(0, 225, 0), Color.rgb(255, 0, 0)};
        f18430b = iArr;
        float[] fArr = {0.08f, 0.4f, 1.0f};
        f18431c = fArr;
        DEFAULT_GRADIENT = new Gradient(iArr, fArr);
        f18432d = 0;
    }

    private HeatMap(Builder builder) {
        this.f18437e = 200;
        this.f18438f = false;
        this.f18439g = 22;
        this.f18440h = 4;
        this.f18436D = SysOSUtil.getInstance().getScreenWidth() / 2;
        this.f18458z = new HashMap<>();
        this.f18433A = Executors.newFixedThreadPool(1);
        this.f18434B = new HashSet<>();
        this.f18443k = builder.f18460b;
        this.f18448p = builder.f18461c;
        this.f18449q = builder.f18462d;
        this.f18438f = builder.f18466h;
        this.f18439g = builder.f18467i;
        this.f18440h = builder.f18468j;
        boolean z10 = builder.f18471m;
        this.mIsSetMaxIntensity = z10;
        if (!z10 && this.f18443k != null) {
            this.f18457y = new ArrayList();
            for (int i10 = 0; i10 < this.f18443k.size(); i10++) {
                List<WeightedLatLng> list = this.f18443k.get(i10);
                this.f18442j = list;
                this.f18452t = m16764b(list);
                this.f18457y.add(m16761a(this.f18448p));
            }
        }
        Collection<WeightedLatLng> collection = builder.f18459a;
        this.f18442j = collection;
        if (!this.mIsSetMaxIntensity && collection != null) {
            m16767c(collection);
        }
        this.f18447o = builder.f18472n;
        this.f18446n = builder.f18473o;
        this.f18437e = builder.f18465g;
        this.f18444l = builder.f18469k;
        this.f18445m = builder.f18470l;
        this.f18450r = builder.f18463e;
        this.f18451s = builder.f18464f;
        int i11 = this.f18448p;
        this.f18455w = m16762a(i11, ((double) i11) / 3.0d);
        m16760a(this.f18450r);
    }

    /* JADX INFO: renamed from: a */
    private static double m16756a(Collection<WeightedLatLng> collection, C3837c c3837c, int i10, int i11) {
        double d10 = c3837c.f19187a;
        double d11 = c3837c.f19189c;
        double d12 = c3837c.f19188b;
        double d13 = d11 - d10;
        double d14 = c3837c.f19190d - d12;
        if (d13 <= d14) {
            d13 = d14;
        }
        double d15 = ((double) ((int) (((double) (i11 / (i10 * 2))) + 0.5d))) / d13;
        C20371i c20371i = new C20371i();
        double d16 = 0.0d;
        for (WeightedLatLng weightedLatLng : collection) {
            double d17 = weightedLatLng.getPoint().x;
            int i12 = (int) ((((double) weightedLatLng.getPoint().y) - d12) * d15);
            long j10 = (int) ((d17 - d10) * d15);
            C20371i c20371i2 = (C20371i) c20371i.m96024d(j10);
            if (c20371i2 == null) {
                c20371i2 = new C20371i();
                c20371i.m96028i(j10, c20371i2);
            }
            long j11 = i12;
            Double dValueOf = (Double) c20371i2.m96024d(j11);
            if (dValueOf == null) {
                dValueOf = Double.valueOf(0.0d);
            }
            c20371i = c20371i;
            double d18 = d10;
            double dDoubleValue = dValueOf.doubleValue() + weightedLatLng.intensity;
            c20371i2.m96028i(j11, Double.valueOf(dDoubleValue));
            if (dDoubleValue > d16) {
                d16 = dDoubleValue;
            }
            d10 = d18;
        }
        return d16;
    }

    /* JADX INFO: renamed from: b */
    private static C3837c m16764b(Collection<WeightedLatLng> collection) {
        Iterator<WeightedLatLng> it = collection.iterator();
        WeightedLatLng next = it.next();
        double d10 = next.getPoint().x;
        double d11 = d10;
        double d12 = next.getPoint().x;
        double d13 = next.getPoint().y;
        double d14 = next.getPoint().y;
        while (it.hasNext()) {
            WeightedLatLng next2 = it.next();
            double d15 = next2.getPoint().x;
            double d16 = next2.getPoint().y;
            if (d15 < d11) {
                d11 = d15;
            }
            if (d15 > d12) {
                d12 = d15;
            }
            if (d16 < d13) {
                d13 = d16;
            }
            if (d16 > d14) {
                d14 = d16;
            }
        }
        return new C3837c(d11, d12, d13, d14);
    }

    /* JADX INFO: renamed from: c */
    private void m16767c(Collection<WeightedLatLng> collection) {
        this.f18442j = collection;
        if (collection.isEmpty()) {
            C16412h0.m82600a("BDMapSDKException: No input points.");
            return;
        }
        C3837c c3837cM16764b = m16764b(this.f18442j);
        this.f18452t = c3837cM16764b;
        this.f18441i = new C3839e<>(c3837cM16764b);
        Iterator<WeightedLatLng> it = this.f18442j.iterator();
        while (it.hasNext()) {
            this.f18441i.m16962a(it.next());
        }
        this.f18456x = m16761a(this.f18448p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static Collection<WeightedLatLng> m16768d(Collection<LatLng> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new WeightedLatLng(it.next()));
        }
        return arrayList;
    }

    public HeatMapData getData(int i10, int i11) {
        List<List<WeightedLatLng>> list;
        if (i11 > 23 || i11 < 4 || ((list = this.f18443k) == null && this.f18442j == null)) {
            return null;
        }
        if (list != null) {
            return m16757a(i10, i11);
        }
        if (this.f18442j != null) {
            return m16763b(i10, i11);
        }
        return null;
    }

    public int getMaxHigh() {
        return this.f18437e;
    }

    public boolean isFrameAnimation() {
        HeatMapAnimation heatMapAnimation = this.f18446n;
        if (heatMapAnimation == null) {
            return false;
        }
        return heatMapAnimation.getIsAnimation();
    }

    public boolean isInitAnimation() {
        HeatMapAnimation heatMapAnimation = this.f18447o;
        if (heatMapAnimation == null) {
            return false;
        }
        return heatMapAnimation.getIsAnimation();
    }

    public void removeHeatMap() {
        BaiduMap baiduMap = this.f18435C;
        if (baiduMap != null) {
            baiduMap.m16691a(this);
        }
        List<List<WeightedLatLng>> list = this.f18443k;
        if (list != null) {
            list.clear();
        }
        Collection<WeightedLatLng> collection = this.f18442j;
        if (collection != null) {
            collection.clear();
        }
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("grid_size", this.f18436D);
        bundle.putFloat("point_size_meter", this.f18449q * 2);
        bundle.putFloat("point_size", this.f18448p * 2);
        bundle.putFloat("max_hight", this.f18437e);
        bundle.putFloat("alpha", (float) this.f18451s);
        List<List<WeightedLatLng>> list = this.f18443k;
        if (list != null) {
            bundle.putInt("frame_count", list.size());
        } else if (this.f18442j != null) {
            bundle.putInt("frame_count", 1);
        }
        bundle.putIntArray("color_array", this.f18453u);
        bundle.putFloatArray("color_start_points", this.f18454v);
        bundle.putBoolean("is_need_init_animation", this.f18447o.getIsAnimation());
        bundle.putBoolean("is_need_frame_animation", this.f18446n.getIsAnimation());
        bundle.putBoolean("point_size_is_meter", this.f18438f);
        bundle.putInt("init_animation_duration", this.f18447o.getDuration());
        bundle.putInt("init_animation_type", this.f18447o.getAnimationType());
        bundle.putInt("frame_animation_duration", this.f18446n.getDuration());
        bundle.putInt("frame_animation_type", this.f18446n.getAnimationType());
        bundle.putFloat("max_intentity", this.f18444l);
        bundle.putFloat("min_intentity", this.f18445m);
        bundle.putFloat("max_show_level", this.f18439g);
        bundle.putFloat("min_show_level", this.f18440h);
        return bundle;
    }

    public void updateData(Collection<LatLng> collection) {
        if (collection == null || collection.isEmpty()) {
            C16412h0.m82600a("BDMapSDKException: No input points.");
        } else if (collection.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: input points can not contain null.");
        } else {
            updateWeightedData(m16768d(collection));
        }
    }

    public void updateDatas(List<List<LatLng>> list) {
        if (list == null || list.isEmpty()) {
            C16412h0.m82600a("BDMapSDKException: No input datas.");
        } else if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: input points can not contain null.");
        } else {
            updateWeightedDatas(m16765b(list));
        }
    }

    public void updateFrameAnimation(HeatMapAnimation heatMapAnimation) {
        this.f18446n = heatMapAnimation;
    }

    public void updateGradient(Gradient gradient) {
        if (gradient == null) {
            C16412h0.m82600a("BDMapSDKException: gradient can not be null");
        } else {
            this.f18450r = gradient;
            m16760a(gradient);
        }
    }

    public void updateIsRadiusMeter(boolean z10) {
        this.f18438f = z10;
    }

    public void updateMaxHigh(int i10) {
        if (i10 < 0) {
            return;
        }
        if (i10 > 200) {
            this.f18437e = 200;
        } else {
            this.f18437e = i10;
        }
    }

    public void updateMaxIntensity(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN || f10 <= this.f18445m) {
            return;
        }
        this.f18444l = f10;
    }

    public void updateMaxShowLevel(int i10) {
        if (i10 < this.f18440h) {
            return;
        }
        if (i10 > 22) {
            this.f18439g = 22;
        } else {
            this.f18439g = i10;
        }
    }

    public void updateMinIntensity(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            this.f18445m = LlmConfig.TEMPERATURE_MIN;
        } else {
            if (f10 >= this.f18444l) {
                return;
            }
            this.f18445m = f10;
        }
    }

    public void updateMinShowLevel(int i10) {
        if (i10 < 4) {
            this.f18440h = 4;
        } else {
            if (i10 > this.f18439g) {
                return;
            }
            this.f18440h = i10;
        }
    }

    public void updateOpacity(double d10) {
        if (d10 < 0.0d) {
            this.f18451s = 0.0d;
        } else if (d10 > 1.0d) {
            this.f18451s = 1.0d;
        } else {
            this.f18451s = d10;
        }
    }

    public void updateRadius(int i10) {
        if (i10 < 10) {
            this.f18448p = 10;
        } else if (i10 > 50) {
            this.f18448p = 50;
        } else {
            this.f18448p = i10;
        }
    }

    public void updateRadiusMeter(int i10) {
        if (i10 < 10) {
            this.f18449q = 10;
        } else if (i10 > 50) {
            this.f18449q = 50;
        } else {
            this.f18449q = i10;
        }
    }

    public void updateWeightedData(Collection<WeightedLatLng> collection) {
        if (collection == null || collection.isEmpty()) {
            C16412h0.m82600a("BDMapSDKException: No input points.");
        } else if (collection.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: input points can not contain null.");
        } else {
            this.f18442j = collection;
        }
    }

    public void updateWeightedDatas(List<List<WeightedLatLng>> list) {
        if (list == null || list.isEmpty()) {
            C16412h0.m82600a("BDMapSDKException: No input points.");
        } else if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: input points can not contain null.");
        } else {
            this.f18443k = list;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m16770c() {
        this.f18433A.shutdownNow();
    }

    /* JADX INFO: renamed from: b */
    private HeatMapData m16763b(int i10, int i11) {
        Collection<WeightedLatLng> collection = this.f18442j;
        if (collection == null) {
            return null;
        }
        double[] dArr = this.f18456x;
        return new HeatMapData(collection, dArr != null ? (float) dArr[i11] : LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m16766b() {
        this.f18458z.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static List<List<WeightedLatLng>> m16765b(List<List<LatLng>> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<List<LatLng>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((List) m16768d(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private HeatMapData m16757a(int i10, int i11) {
        List<List<WeightedLatLng>> list = this.f18443k;
        if (list == null || i10 >= list.size()) {
            return null;
        }
        List<WeightedLatLng> list2 = this.f18443k.get(i10);
        List<double[]> list3 = this.f18457y;
        return new HeatMapData(list2, (list3 == null || list3.size() <= i10) ? LlmConfig.TEMPERATURE_MIN : (float) this.f18457y.get(i10)[i11]);
    }

    /* JADX INFO: renamed from: a */
    public void m16769a() {
        m16766b();
    }

    /* JADX INFO: renamed from: a */
    private void m16760a(Gradient gradient) {
        this.f18450r = gradient;
        this.f18453u = gradient.m16748a(this.f18451s);
        this.f18454v = gradient.m16749b();
    }

    /* JADX INFO: renamed from: a */
    private double[] m16761a(int i10) {
        int i11;
        double[] dArr = new double[23];
        int i12 = 4;
        while (true) {
            if (i12 >= 11) {
                break;
            }
            dArr[i12] = m16756a(this.f18442j, this.f18452t, i10, (int) (Math.pow(2.0d, i12 - 3) * 1280.0d));
            if (i12 == 4) {
                for (int i13 = 0; i13 < i12; i13++) {
                    dArr[i13] = dArr[i12];
                }
            }
            i12++;
        }
        for (i11 = 11; i11 < 23; i11++) {
            dArr[i11] = dArr[10];
        }
        return dArr;
    }

    /* JADX INFO: renamed from: a */
    private static double[] m16762a(int i10, double d10) {
        double[] dArr = new double[(i10 * 2) + 1];
        for (int i11 = -i10; i11 <= i10; i11++) {
            dArr[i11 + i10] = Math.exp(((double) ((-i11) * i11)) / ((2.0d * d10) * d10));
        }
        return dArr;
    }

    public /* synthetic */ HeatMap(Builder builder, RunnableC3838d runnableC3838d) {
        this(builder);
    }
}
