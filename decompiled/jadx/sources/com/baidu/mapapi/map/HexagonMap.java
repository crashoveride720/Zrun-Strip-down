package com.baidu.mapapi.map;

import android.graphics.Color;
import android.os.Bundle;
import androidx.recyclerview.widget.C1167l;
import com.baidu.mapapi.model.LatLng;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class HexagonMap {
    public static final Gradient DEFAULT_GRADIENT;
    public static final int DEFAULT_MAX_HIGH = 0;
    public static final int DEFAULT_MAX_LEVEL = 22;
    public static final int DEFAULT_MIN_LEVEL = 4;

    /* JADX INFO: renamed from: a */
    private static final int[] f18482a;

    /* JADX INFO: renamed from: b */
    private static final float[] f18483b;

    /* JADX INFO: renamed from: c */
    private Collection<WeightedLatLng> f18484c;

    /* JADX INFO: renamed from: d */
    private float f18485d;

    /* JADX INFO: renamed from: e */
    private float f18486e;

    /* JADX INFO: renamed from: f */
    private HexagonType f18487f;

    /* JADX INFO: renamed from: g */
    private float f18488g;

    /* JADX INFO: renamed from: h */
    private float f18489h;
    protected InterfaceC3803b hexagonMapLayerListener;

    /* JADX INFO: renamed from: i */
    private float f18490i;

    /* JADX INFO: renamed from: j */
    private Gradient f18491j;

    /* JADX INFO: renamed from: k */
    private int f18492k;

    /* JADX INFO: renamed from: l */
    private int f18493l;

    /* JADX INFO: renamed from: m */
    private int[] f18494m;

    /* JADX INFO: renamed from: n */
    private float[] f18495n;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private Collection<WeightedLatLng> f18496a;

        /* JADX INFO: renamed from: b */
        private float f18497b = 200.0f;

        /* JADX INFO: renamed from: c */
        private HexagonType f18498c = HexagonType.VERTEX_UP;

        /* JADX INFO: renamed from: d */
        private float f18499d = 5.0f;

        /* JADX INFO: renamed from: e */
        private Gradient f18500e = HexagonMap.DEFAULT_GRADIENT;

        /* JADX INFO: renamed from: f */
        private float f18501f = 1.0f;

        /* JADX INFO: renamed from: g */
        private int f18502g = 0;

        /* JADX INFO: renamed from: h */
        private int f18503h = 22;

        /* JADX INFO: renamed from: i */
        private int f18504i = 4;

        /* JADX INFO: renamed from: j */
        private float f18505j = 1.0f;

        /* JADX INFO: renamed from: k */
        private float f18506k = LlmConfig.TEMPERATURE_MIN;

        public HexagonMap build() {
            if (this.f18496a != null) {
                return new HexagonMap(this);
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
                return weightedData(HexagonMap.m16788b(collection));
            }
            C16412h0.m82600a("BDMapSDKException: input points can not contain null.");
            return null;
        }

        public Builder gap(float f10) {
            if (f10 < LlmConfig.TEMPERATURE_MIN) {
                this.f18499d = LlmConfig.TEMPERATURE_MIN;
                return this;
            }
            this.f18499d = f10;
            return this;
        }

        public Builder gradient(Gradient gradient) {
            if (gradient != null) {
                this.f18500e = gradient;
                return this;
            }
            C16412h0.m82600a("BDMapSDKException: gradient can not be null");
            return null;
        }

        public Builder hexagonType(HexagonType hexagonType) {
            this.f18498c = hexagonType;
            return this;
        }

        public Builder maxIntensity(float f10) {
            if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 > this.f18506k) {
                this.f18505j = f10;
            }
            return this;
        }

        public Builder maxShowLevel(int i10) {
            if (i10 < this.f18504i) {
                return this;
            }
            if (i10 > 22) {
                this.f18503h = 22;
            }
            this.f18503h = i10;
            return this;
        }

        public Builder minIntensity(float f10) {
            if (f10 < LlmConfig.TEMPERATURE_MIN) {
                this.f18506k = LlmConfig.TEMPERATURE_MIN;
                return this;
            }
            if (f10 >= this.f18505j) {
                return this;
            }
            this.f18506k = f10;
            return this;
        }

        public Builder minShowLevel(int i10) {
            if (i10 < 4) {
                this.f18504i = 4;
                return this;
            }
            if (i10 > this.f18503h) {
                return this;
            }
            this.f18504i = i10;
            return this;
        }

        public Builder opacity(float f10) {
            if (f10 < LlmConfig.TEMPERATURE_MIN) {
                this.f18501f = LlmConfig.TEMPERATURE_MIN;
                return this;
            }
            if (f10 > 1.0f) {
                this.f18501f = 1.0f;
                return this;
            }
            this.f18501f = f10;
            return this;
        }

        public Builder radius(int i10) {
            if (i10 < 0) {
                return this;
            }
            this.f18497b = i10;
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
            this.f18496a = collection;
            return this;
        }
    }

    public enum HexagonType {
        VERTEX_UP,
        EDGE_UP
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.HexagonMap$b */
    public interface InterfaceC3803b {
        /* JADX INFO: renamed from: a */
        void mo16695a(HexagonMap hexagonMap);

        /* JADX INFO: renamed from: a */
        void mo16696a(HexagonMap hexagonMap, boolean z10);
    }

    static {
        int[] iArr = {Color.rgb(0, 0, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION), Color.rgb(0, 225, 0), Color.rgb(255, 0, 0)};
        f18482a = iArr;
        float[] fArr = {LlmConfig.TEMPERATURE_MIN, 0.5f, 1.0f};
        f18483b = fArr;
        DEFAULT_GRADIENT = new Gradient(iArr, fArr);
    }

    private HexagonMap(Builder builder) {
        this.f18484c = builder.f18496a;
        this.f18485d = builder.f18497b;
        this.f18486e = builder.f18499d;
        this.f18487f = builder.f18498c;
        this.f18491j = builder.f18500e;
        this.f18492k = builder.f18503h;
        this.f18493l = builder.f18504i;
        this.f18489h = builder.f18505j;
        this.f18490i = builder.f18506k;
        this.f18488g = builder.f18501f;
        m16787a(this.f18491j);
    }

    /* JADX INFO: renamed from: a */
    private void m16787a(Gradient gradient) {
        this.f18491j = gradient;
        this.f18494m = gradient.m16748a(this.f18488g);
        this.f18495n = gradient.m16749b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static Collection<WeightedLatLng> m16788b(Collection<LatLng> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new WeightedLatLng(it.next()));
        }
        return arrayList;
    }

    public void remove() {
        Collection<WeightedLatLng> collection = this.f18484c;
        if (collection != null) {
            collection.clear();
        }
        this.hexagonMapLayerListener.mo16695a(this);
    }

    public void setShow(boolean z10) {
        this.hexagonMapLayerListener.mo16696a(this, z10);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat("radius", this.f18485d);
        bundle.putFloat("gap", this.f18486e);
        bundle.putFloat("alpha", this.f18488g);
        new HexagonMapData(this.f18484c, this.f18489h).toBundle(bundle);
        bundle.putIntArray("color_array", this.f18494m);
        bundle.putInt("hexagon_type", this.f18487f.ordinal());
        bundle.putFloatArray("color_start_points", this.f18495n);
        bundle.putFloat("max_intentity", this.f18489h);
        bundle.putFloat("min_intentity", this.f18490i);
        bundle.putFloat("max_show_level", this.f18492k);
        bundle.putFloat("min_show_level", this.f18493l);
        return bundle;
    }
}
