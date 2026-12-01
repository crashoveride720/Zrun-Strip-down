package com.baidu.mapapi.map;

import android.graphics.Point;
import android.view.ViewGroup;
import com.baidu.mapapi.model.LatLng;
import com.zijun.voicelib.llm.LlmConfig;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class MapViewLayoutParams extends ViewGroup.LayoutParams {
    public static final int ALIGN_BOTTOM = 16;
    public static final int ALIGN_CENTER_HORIZONTAL = 4;
    public static final int ALIGN_CENTER_VERTICAL = 32;
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_RIGHT = 2;
    public static final int ALIGN_TOP = 8;

    /* JADX INFO: renamed from: a */
    LatLng f18619a;

    /* JADX INFO: renamed from: b */
    Point f18620b;

    /* JADX INFO: renamed from: c */
    ELayoutMode f18621c;

    /* JADX INFO: renamed from: d */
    float f18622d;

    /* JADX INFO: renamed from: e */
    float f18623e;

    /* JADX INFO: renamed from: f */
    int f18624f;

    /* JADX INFO: renamed from: g */
    int f18625g;

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private int f18626a;

        /* JADX INFO: renamed from: b */
        private int f18627b;

        /* JADX INFO: renamed from: c */
        private LatLng f18628c;

        /* JADX INFO: renamed from: d */
        private Point f18629d;

        /* JADX INFO: renamed from: e */
        private ELayoutMode f18630e = ELayoutMode.absoluteMode;

        /* JADX INFO: renamed from: f */
        private int f18631f = 4;

        /* JADX INFO: renamed from: g */
        private int f18632g = 16;

        /* JADX INFO: renamed from: h */
        private int f18633h;

        /* JADX INFO: renamed from: i */
        private int f18634i;

        public Builder align(int i10, int i11) {
            if (i10 == 1 || i10 == 2 || i10 == 4) {
                this.f18631f = i10;
            }
            if (i11 != 8 && i11 != 16 && i11 != 32) {
                return this;
            }
            this.f18632g = i11;
            return this;
        }

        public MapViewLayoutParams build() {
            ELayoutMode eLayoutMode = this.f18630e;
            if (eLayoutMode != ELayoutMode.mapMode ? !(eLayoutMode == ELayoutMode.absoluteMode && this.f18629d == null) : this.f18628c != null) {
                return new MapViewLayoutParams(this.f18626a, this.f18627b, this.f18628c, this.f18629d, this.f18630e, this.f18631f, this.f18632g, this.f18633h, this.f18634i);
            }
            C18248r0.m88772a("BDMapSDKException: if it is map mode, you must supply position info; else if it is absolute mode, you must supply the point info");
            return null;
        }

        public Builder height(int i10) {
            this.f18627b = i10;
            return this;
        }

        public Builder layoutMode(ELayoutMode eLayoutMode) {
            this.f18630e = eLayoutMode;
            return this;
        }

        public Builder point(Point point) {
            this.f18629d = point;
            return this;
        }

        public Builder position(LatLng latLng) {
            this.f18628c = latLng;
            return this;
        }

        public Builder width(int i10) {
            this.f18626a = i10;
            return this;
        }

        public Builder xOffset(int i10) {
            this.f18634i = i10;
            return this;
        }

        public Builder yOffset(int i10) {
            this.f18633h = i10;
            return this;
        }
    }

    public enum ELayoutMode {
        mapMode,
        absoluteMode
    }

    public MapViewLayoutParams(int i10, int i11, LatLng latLng, Point point, ELayoutMode eLayoutMode, int i12, int i13, int i14, int i15) {
        super(i10, i11);
        this.f18619a = latLng;
        this.f18620b = point;
        this.f18621c = eLayoutMode;
        if (i12 == 1) {
            this.f18622d = LlmConfig.TEMPERATURE_MIN;
        } else if (i12 == 2) {
            this.f18622d = 1.0f;
        } else if (i12 != 4) {
            this.f18622d = 0.5f;
        } else {
            this.f18622d = 0.5f;
        }
        if (i13 == 8) {
            this.f18623e = LlmConfig.TEMPERATURE_MIN;
        } else if (i13 == 16 || i13 != 32) {
            this.f18623e = 1.0f;
        } else {
            this.f18623e = 0.5f;
        }
        this.f18624f = i14;
        this.f18625g = i15;
    }
}
