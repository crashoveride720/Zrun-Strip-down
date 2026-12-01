package com.baidu.mapapi.map;

import android.graphics.Color;

/* JADX INFO: loaded from: classes2.dex */
public class MyLocationConfiguration {

    /* JADX INFO: renamed from: a */
    private boolean f18733a;
    public int accuracyCircleFillColor;
    public int accuracyCircleStrokeColor;

    /* JADX INFO: renamed from: b */
    private boolean f18734b;

    /* JADX INFO: renamed from: c */
    private BitmapDescriptor f18735c;

    /* JADX INFO: renamed from: d */
    private float f18736d;

    /* JADX INFO: renamed from: e */
    private BitmapDescriptor f18737e;
    public boolean enableArrow;
    public boolean enableDirection;

    /* JADX INFO: renamed from: f */
    private String f18738f;

    /* JADX INFO: renamed from: g */
    private float f18739g;

    /* JADX INFO: renamed from: h */
    private boolean f18740h;
    public final LocationMode locationMode;
    public int width;

    public enum LocationMode {
        NORMAL,
        FOLLOWING,
        COMPASS
    }

    private MyLocationConfiguration(Builder builder) {
        this.enableDirection = true;
        this.f18733a = false;
        this.f18734b = true;
        this.f18736d = 1.0f;
        this.f18739g = 1.0f;
        this.f18740h = true;
        this.accuracyCircleFillColor = 4521984;
        this.accuracyCircleStrokeColor = 4653056;
        this.width = 0;
        this.locationMode = builder.locationMode;
        boolean z10 = builder.enableArrow;
        this.enableArrow = z10;
        this.f18734b = true;
        if (z10) {
            this.f18733a = builder.f18741a;
            if (builder.f18742b == null) {
                builder.setArrow(BitmapDescriptorFactory.fromAsset("icon_arrow.png"));
            }
            this.f18735c = builder.f18742b;
            this.f18737e = builder.f18743c;
            String str = builder.f18744d;
            this.f18738f = str;
            if (this.f18737e == null && str == null) {
                this.f18737e = BitmapDescriptorFactory.fromAsset("icon_blue.png");
            }
            this.f18739g = builder.f18745e;
            this.f18736d = builder.f18746f;
            this.f18740h = builder.f18747g;
        } else {
            this.f18733a = builder.f18741a;
            this.f18738f = builder.f18744d;
            this.f18737e = builder.f18743c;
            this.f18739g = builder.f18745e;
            if (this.f18738f == null && this.f18737e == null) {
                this.f18737e = BitmapDescriptorFactory.fromAsset("icon_blue.png");
            }
            this.f18740h = builder.f18747g;
        }
        this.accuracyCircleFillColor = builder.accuracyCircleFillColor;
        this.accuracyCircleStrokeColor = builder.accuracyCircleStrokeColor;
    }

    /* JADX INFO: renamed from: a */
    private int m16839a(int i10) {
        return Color.argb(((-16777216) & i10) >> 24, i10 & 255, (65280 & i10) >> 8, (16711680 & i10) >> 16);
    }

    public BitmapDescriptor getArrow() {
        return this.f18735c;
    }

    public float getArrowSize() {
        return this.f18736d;
    }

    public BitmapDescriptor getCustomMarker() {
        return this.f18737e;
    }

    public String getGifMarker() {
        return this.f18738f;
    }

    public float getMarkerSize() {
        return this.f18739g;
    }

    public boolean isEnableCustom() {
        return this.f18734b;
    }

    public boolean isEnableRotation() {
        return this.f18733a;
    }

    public boolean isNeedAnimation() {
        return this.f18740h;
    }

    public void setAnimation(boolean z10) {
        this.f18740h = z10;
    }

    public void setArrow(BitmapDescriptor bitmapDescriptor) {
        this.f18735c = bitmapDescriptor;
    }

    public void setArrowSize(float f10) {
        this.f18736d = f10;
    }

    public void setCustomMarker(BitmapDescriptor bitmapDescriptor) {
        this.f18737e = bitmapDescriptor;
    }

    public void setGifMarker(String str) {
        this.f18738f = str;
    }

    public void setMarkerRotation(boolean z10) {
        this.f18733a = z10;
    }

    public void setMarkerSize(float f10) {
        this.f18739g = f10;
    }

    public static class Builder {

        /* JADX INFO: renamed from: d */
        private String f18744d;
        public boolean enableArrow;
        public LocationMode locationMode;
        public boolean enableDirection = true;

        /* JADX INFO: renamed from: a */
        private boolean f18741a = false;

        /* JADX INFO: renamed from: b */
        private BitmapDescriptor f18742b = null;

        /* JADX INFO: renamed from: c */
        private BitmapDescriptor f18743c = null;

        /* JADX INFO: renamed from: e */
        private float f18745e = 1.0f;

        /* JADX INFO: renamed from: f */
        private float f18746f = 1.0f;

        /* JADX INFO: renamed from: g */
        private boolean f18747g = true;
        public int accuracyCircleStrokeColor = 4653056;
        public int accuracyCircleFillColor = 4521984;

        public Builder(LocationMode locationMode, boolean z10) {
            this.locationMode = locationMode;
            this.enableArrow = z10;
        }

        /* JADX INFO: renamed from: a */
        private int m16840a(int i10) {
            return Color.argb(((-16777216) & i10) >> 24, i10 & 255, (65280 & i10) >> 8, (16711680 & i10) >> 16);
        }

        public MyLocationConfiguration build() {
            return new MyLocationConfiguration(this);
        }

        public Builder setAccuracyCircleFillColor(int i10) {
            this.accuracyCircleFillColor = m16840a(i10);
            return this;
        }

        public Builder setAccuracyCircleStrokeColor(int i10) {
            this.accuracyCircleStrokeColor = m16840a(i10);
            return this;
        }

        public Builder setAnimation(boolean z10) {
            this.f18747g = z10;
            return this;
        }

        public Builder setArrow(BitmapDescriptor bitmapDescriptor) {
            this.f18742b = bitmapDescriptor;
            return this;
        }

        public Builder setArrowSize(float f10) {
            this.f18746f = f10;
            return this;
        }

        public Builder setCustomMarker(BitmapDescriptor bitmapDescriptor) {
            this.f18743c = bitmapDescriptor;
            return this;
        }

        public Builder setGifMarker(String str) {
            this.f18744d = str;
            return this;
        }

        public Builder setMarkerRotation(boolean z10) {
            this.f18741a = z10;
            return this;
        }

        public Builder setMarkerSize(float f10) {
            this.f18745e = f10;
            return this;
        }
    }

    public MyLocationConfiguration(LocationMode locationMode, boolean z10, BitmapDescriptor bitmapDescriptor, int i10, int i11) {
        this.enableDirection = true;
        this.f18733a = false;
        this.f18734b = true;
        this.f18736d = 1.0f;
        this.f18739g = 1.0f;
        this.f18740h = true;
        this.accuracyCircleFillColor = 4521984;
        this.accuracyCircleStrokeColor = 4653056;
        this.width = 0;
        this.locationMode = locationMode == null ? LocationMode.NORMAL : locationMode;
        this.f18734b = false;
        this.enableDirection = z10;
        this.f18737e = bitmapDescriptor;
        this.accuracyCircleFillColor = m16839a(i10);
        this.accuracyCircleStrokeColor = m16839a(i11);
    }

    public MyLocationConfiguration(LocationMode locationMode, boolean z10, BitmapDescriptor bitmapDescriptor, int i10, int i11, int i12) {
        this.enableDirection = true;
        this.f18733a = false;
        this.f18734b = true;
        this.f18736d = 1.0f;
        this.f18739g = 1.0f;
        this.f18740h = true;
        this.accuracyCircleFillColor = 4521984;
        this.accuracyCircleStrokeColor = 4653056;
        this.width = 0;
        this.locationMode = locationMode == null ? LocationMode.NORMAL : locationMode;
        this.enableDirection = z10;
        this.f18737e = bitmapDescriptor;
        this.accuracyCircleFillColor = m16839a(i10);
        this.accuracyCircleStrokeColor = m16839a(i11);
        this.width = i12;
    }

    public MyLocationConfiguration(LocationMode locationMode, boolean z10, BitmapDescriptor bitmapDescriptor) {
        this.enableDirection = true;
        this.f18733a = false;
        this.f18734b = true;
        this.f18736d = 1.0f;
        this.f18739g = 1.0f;
        this.f18740h = true;
        this.accuracyCircleFillColor = 4521984;
        this.accuracyCircleStrokeColor = 4653056;
        this.width = 0;
        this.locationMode = locationMode == null ? LocationMode.NORMAL : locationMode;
        this.f18734b = false;
        this.enableDirection = z10;
        this.f18737e = bitmapDescriptor;
        this.accuracyCircleFillColor = m16839a(4521984);
        this.accuracyCircleStrokeColor = m16839a(this.accuracyCircleStrokeColor);
    }
}
