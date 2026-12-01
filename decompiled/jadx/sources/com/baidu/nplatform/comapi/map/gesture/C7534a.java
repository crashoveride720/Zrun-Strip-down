package com.baidu.nplatform.comapi.map.gesture;

import android.view.MotionEvent;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7534a {

    /* JADX INFO: renamed from: a */
    public static final a f36241a = new a(new b(0.0d, 0.0d), new b(1.0d, 0.0d));

    /* JADX INFO: renamed from: b */
    public static final a f36242b = new a(new b(0.0d, 0.0d), new b(0.0d, 1.0d));

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public double f36245a;

        /* JADX INFO: renamed from: b */
        public double f36246b;

        public b(double d10, double d11) {
            this.f36245a = d10;
            this.f36246b = d11;
        }

        public String toString() {
            return b.class.getSimpleName() + " x : " + this.f36245a + " y : " + this.f36246b;
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.a$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final double f36247a;

        /* JADX INFO: renamed from: b */
        public final double f36248b;

        /* JADX INFO: renamed from: c */
        public final d f36249c;

        public c(a aVar, a aVar2) {
            this.f36249c = new d(aVar.m39957a(), aVar2.m39957a());
            double dM39958b = aVar.m39958b();
            if (dM39958b > 1.0E-7d || dM39958b < -1.0E-7d) {
                this.f36248b = aVar2.m39958b() / dM39958b;
            } else {
                this.f36248b = 0.0d;
            }
            this.f36247a = d.m39960a(aVar.m39959c(), aVar2.m39959c());
        }

        public String toString() {
            return c.class.getSimpleName() + " rotate : " + this.f36247a + " scale : " + (this.f36248b * 100.0d) + " move : " + this.f36249c.toString();
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.a$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public double f36250a;

        /* JADX INFO: renamed from: b */
        public double f36251b;

        public d(b bVar, b bVar2) {
            this.f36250a = bVar2.f36245a - bVar.f36245a;
            this.f36251b = bVar2.f36246b - bVar.f36246b;
        }

        /* JADX INFO: renamed from: a */
        public static double m39960a(d dVar, d dVar2) {
            return ((Math.atan2(dVar.f36251b, dVar.f36250a) - Math.atan2(dVar2.f36251b, dVar2.f36250a)) * 180.0d) / 3.141592653589793d;
        }

        public String toString() {
            return d.class.getSimpleName() + " x : " + this.f36250a + " y : " + this.f36251b;
        }

        public d(double d10, double d11) {
            this.f36250a = d10;
            this.f36251b = d11;
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public b f36243a;

        /* JADX INFO: renamed from: b */
        public b f36244b;

        public a(b bVar, b bVar2) {
            this.f36243a = bVar;
            this.f36244b = bVar2;
        }

        /* JADX INFO: renamed from: a */
        public static a m39956a(MotionEvent motionEvent) {
            return new a(new b(motionEvent.getX(0), motionEvent.getY(0)), new b(motionEvent.getX(1), motionEvent.getY(1)));
        }

        /* JADX INFO: renamed from: b */
        public double m39958b() {
            b bVar = this.f36243a;
            double d10 = bVar.f36245a;
            b bVar2 = this.f36244b;
            double d11 = d10 - bVar2.f36245a;
            double d12 = bVar.f36246b - bVar2.f36246b;
            return Math.sqrt((d11 * d11) + (d12 * d12));
        }

        /* JADX INFO: renamed from: c */
        public d m39959c() {
            b bVar = this.f36244b;
            double d10 = bVar.f36245a;
            b bVar2 = this.f36243a;
            return new d(d10 - bVar2.f36245a, bVar.f36246b - bVar2.f36246b);
        }

        public String toString() {
            return a.class.getSimpleName() + "  a : " + this.f36243a.toString() + " b : " + this.f36244b.toString();
        }

        /* JADX INFO: renamed from: a */
        public b m39957a() {
            b bVar = this.f36243a;
            double d10 = bVar.f36245a;
            b bVar2 = this.f36244b;
            return new b((d10 + bVar2.f36245a) / 2.0d, (bVar.f36246b + bVar2.f36246b) / 2.0d);
        }
    }
}
