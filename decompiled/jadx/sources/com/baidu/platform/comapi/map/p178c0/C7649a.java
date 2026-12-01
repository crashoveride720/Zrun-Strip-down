package com.baidu.platform.comapi.map.p178c0;

import android.view.MotionEvent;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7649a {

    /* JADX INFO: renamed from: a */
    public static final a f37008a = new a(new b(0.0d, 0.0d), new b(1.0d, 0.0d));

    /* JADX INFO: renamed from: b */
    public static final a f37009b = new a(new b(0.0d, 0.0d), new b(0.0d, 1.0d));

    /* JADX INFO: renamed from: c */
    public static final a f37010c = new a(new b(0.0d, 1.0d), new b(0.0d, 0.0d));

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public double f37013a;

        /* JADX INFO: renamed from: b */
        public double f37014b;

        public b(double d10, double d11) {
            this.f37013a = d10;
            this.f37014b = d11;
        }

        public String toString() {
            return b.class.getSimpleName() + " x : " + this.f37013a + " y : " + this.f37014b;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.a$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final double f37015a;

        /* JADX INFO: renamed from: b */
        public final double f37016b;

        /* JADX INFO: renamed from: c */
        public final d f37017c;

        public c(a aVar, a aVar2) {
            this.f37017c = new d(aVar.m40786a(), aVar2.m40786a());
            this.f37016b = aVar2.m40787b() / aVar.m40787b();
            this.f37015a = d.m40789a(aVar.m40788c(), aVar2.m40788c());
        }

        public String toString() {
            return c.class.getSimpleName() + " rotate : " + this.f37015a + " scale : " + (this.f37016b * 100.0d) + " move : " + this.f37017c.toString();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.a$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public double f37018a;

        /* JADX INFO: renamed from: b */
        public double f37019b;

        public d(b bVar, b bVar2) {
            this.f37018a = bVar2.f37013a - bVar.f37013a;
            this.f37019b = bVar2.f37014b - bVar.f37014b;
        }

        /* JADX INFO: renamed from: a */
        public static double m40789a(d dVar, d dVar2) {
            double dAtan2 = Math.atan2(dVar.f37019b, dVar.f37018a) - Math.atan2(dVar2.f37019b, dVar2.f37018a);
            if (dAtan2 > 3.141592653589793d) {
                dAtan2 -= 6.283185307179586d;
            } else if (dAtan2 < -3.141592653589793d) {
                dAtan2 += 6.283185307179586d;
            }
            return (dAtan2 * 180.0d) / 3.141592653589793d;
        }

        public String toString() {
            return d.class.getSimpleName() + " x : " + this.f37018a + " y : " + this.f37019b;
        }

        public d(double d10, double d11) {
            this.f37018a = d10;
            this.f37019b = d11;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public b f37011a;

        /* JADX INFO: renamed from: b */
        public b f37012b;

        public a(b bVar, b bVar2) {
            this.f37011a = bVar;
            this.f37012b = bVar2;
        }

        /* JADX INFO: renamed from: a */
        public static a m40785a(MotionEvent motionEvent) {
            return new a(new b(motionEvent.getX(0), motionEvent.getY(0)), new b(motionEvent.getX(1), motionEvent.getY(1)));
        }

        /* JADX INFO: renamed from: b */
        public double m40787b() {
            b bVar = this.f37011a;
            double d10 = bVar.f37013a;
            b bVar2 = this.f37012b;
            double d11 = d10 - bVar2.f37013a;
            double d12 = bVar.f37014b - bVar2.f37014b;
            return Math.sqrt((d11 * d11) + (d12 * d12));
        }

        /* JADX INFO: renamed from: c */
        public d m40788c() {
            b bVar = this.f37012b;
            double d10 = bVar.f37013a;
            b bVar2 = this.f37011a;
            return new d(d10 - bVar2.f37013a, bVar.f37014b - bVar2.f37014b);
        }

        public String toString() {
            return a.class.getSimpleName() + "  a : " + this.f37011a.toString() + " b : " + this.f37012b.toString();
        }

        /* JADX INFO: renamed from: a */
        public b m40786a() {
            b bVar = this.f37011a;
            double d10 = bVar.f37013a;
            b bVar2 = this.f37012b;
            return new b((d10 + bVar2.f37013a) / 2.0d, (bVar.f37014b + bVar2.f37014b) / 2.0d);
        }
    }
}
