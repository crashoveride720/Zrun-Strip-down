package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes2.dex */
public class MyLocationData {
    public final float accuracy;
    public final float direction;
    public final double latitude;
    public final double longitude;
    public final int satellitesNum;
    public final float speed;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private double f18749a;

        /* JADX INFO: renamed from: b */
        private double f18750b;

        /* JADX INFO: renamed from: c */
        private float f18751c;

        /* JADX INFO: renamed from: d */
        private float f18752d;

        /* JADX INFO: renamed from: e */
        private float f18753e;

        /* JADX INFO: renamed from: f */
        private int f18754f;

        public Builder accuracy(float f10) {
            this.f18753e = f10;
            return this;
        }

        public MyLocationData build() {
            return new MyLocationData(this.f18749a, this.f18750b, this.f18751c, this.f18752d, this.f18753e, this.f18754f);
        }

        public Builder direction(float f10) {
            this.f18752d = f10;
            return this;
        }

        public Builder latitude(double d10) {
            this.f18749a = d10;
            return this;
        }

        public Builder longitude(double d10) {
            this.f18750b = d10;
            return this;
        }

        public Builder satellitesNum(int i10) {
            this.f18754f = i10;
            return this;
        }

        public Builder speed(float f10) {
            this.f18751c = f10;
            return this;
        }
    }

    public MyLocationData(double d10, double d11, float f10, float f11, float f12, int i10) {
        this.latitude = d10;
        this.longitude = d11;
        this.speed = f10;
        this.direction = f11;
        this.accuracy = f12;
        this.satellitesNum = i10;
    }
}
