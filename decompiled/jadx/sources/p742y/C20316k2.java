package p742y;

import android.util.Rational;
import p630t1.C18595i;

/* JADX INFO: renamed from: y.k2 */
/* JADX INFO: loaded from: classes.dex */
public final class C20316k2 {

    /* JADX INFO: renamed from: a */
    public int f100213a;

    /* JADX INFO: renamed from: b */
    public Rational f100214b;

    /* JADX INFO: renamed from: c */
    public int f100215c;

    /* JADX INFO: renamed from: d */
    public int f100216d;

    /* JADX INFO: renamed from: y.k2$a */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public final Rational f100218b;

        /* JADX INFO: renamed from: c */
        public final int f100219c;

        /* JADX INFO: renamed from: a */
        public int f100217a = 1;

        /* JADX INFO: renamed from: d */
        public int f100220d = 0;

        public a(Rational rational, int i10) {
            this.f100218b = rational;
            this.f100219c = i10;
        }

        /* JADX INFO: renamed from: a */
        public C20316k2 m95880a() {
            C18595i.m90008h(this.f100218b, "The crop aspect ratio must be set.");
            return new C20316k2(this.f100217a, this.f100218b, this.f100219c, this.f100220d);
        }

        /* JADX INFO: renamed from: b */
        public a m95881b(int i10) {
            this.f100220d = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m95882c(int i10) {
            this.f100217a = i10;
            return this;
        }
    }

    public C20316k2(int i10, Rational rational, int i11, int i12) {
        this.f100213a = i10;
        this.f100214b = rational;
        this.f100215c = i11;
        this.f100216d = i12;
    }

    /* JADX INFO: renamed from: a */
    public Rational m95876a() {
        return this.f100214b;
    }

    /* JADX INFO: renamed from: b */
    public int m95877b() {
        return this.f100216d;
    }

    /* JADX INFO: renamed from: c */
    public int m95878c() {
        return this.f100215c;
    }

    /* JADX INFO: renamed from: d */
    public int m95879d() {
        return this.f100213a;
    }
}
