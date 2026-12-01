package p567q2;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.os.Build;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C17550b {

    /* JADX INFO: renamed from: h */
    public static final C17550b f89404h = new e().m85634a();

    /* JADX INFO: renamed from: i */
    public static final String f89405i = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: j */
    public static final String f89406j = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: k */
    public static final String f89407k = C18643w0.m90449t0(2);

    /* JADX INFO: renamed from: l */
    public static final String f89408l = C18643w0.m90449t0(3);

    /* JADX INFO: renamed from: m */
    public static final String f89409m = C18643w0.m90449t0(4);

    /* JADX INFO: renamed from: n */
    public static final String f89410n = C18643w0.m90449t0(5);

    /* JADX INFO: renamed from: a */
    public final int f89411a;

    /* JADX INFO: renamed from: b */
    public final int f89412b;

    /* JADX INFO: renamed from: c */
    public final int f89413c;

    /* JADX INFO: renamed from: d */
    public final int f89414d;

    /* JADX INFO: renamed from: e */
    public final int f89415e;

    /* JADX INFO: renamed from: f */
    public final boolean f89416f;

    /* JADX INFO: renamed from: g */
    public d f89417g;

    /* JADX INFO: renamed from: q2.b$b */
    public static final class b {
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: a */
        public static void m85631a(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    /* JADX INFO: renamed from: q2.b$c */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static void m85632a(AudioAttributes.Builder builder, boolean z10) {
            builder.setIsContentSpatialized(z10);
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: b */
        public static void m85633b(AudioAttributes.Builder builder, int i10) {
            builder.setSpatializationBehavior(i10);
        }
    }

    /* JADX INFO: renamed from: q2.b$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final AudioAttributes f89418a;

        public d(C17550b c17550b) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c17550b.f89411a).setFlags(c17550b.f89412b).setUsage(c17550b.f89413c);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 29) {
                b.m85631a(usage, c17550b.f89414d);
            }
            if (i10 >= 32) {
                c.m85633b(usage, c17550b.f89415e);
                c.m85632a(usage, c17550b.f89416f);
            }
            this.f89418a = usage.build();
        }
    }

    /* JADX INFO: renamed from: q2.b$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public int f89419a = 0;

        /* JADX INFO: renamed from: b */
        public int f89420b = 0;

        /* JADX INFO: renamed from: c */
        public int f89421c = 1;

        /* JADX INFO: renamed from: d */
        public int f89422d = 1;

        /* JADX INFO: renamed from: e */
        public int f89423e = 0;

        /* JADX INFO: renamed from: f */
        public boolean f89424f = false;

        /* JADX INFO: renamed from: a */
        public C17550b m85634a() {
            return new C17550b(this.f89419a, this.f89420b, this.f89421c, this.f89422d, this.f89423e, this.f89424f);
        }

        /* JADX INFO: renamed from: b */
        public e m85635b(int i10) {
            this.f89419a = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public e m85636c(int i10) {
            this.f89421c = i10;
            return this;
        }
    }

    public C17550b(int i10, int i11, int i12, int i13, int i14, boolean z10) {
        this.f89411a = i10;
        this.f89412b = i11;
        this.f89413c = i12;
        this.f89414d = i13;
        this.f89415e = i14;
        this.f89416f = z10;
    }

    /* JADX INFO: renamed from: a */
    public d m85629a() {
        if (this.f89417g == null) {
            this.f89417g = new d();
        }
        return this.f89417g;
    }

    /* JADX INFO: renamed from: b */
    public int m85630b() {
        if ((this.f89412b & 1) == 1) {
            return 1;
        }
        switch (this.f89413c) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 12:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C17550b.class == obj.getClass()) {
            C17550b c17550b = (C17550b) obj;
            if (this.f89411a == c17550b.f89411a && this.f89412b == c17550b.f89412b && this.f89413c == c17550b.f89413c && this.f89414d == c17550b.f89414d && this.f89415e == c17550b.f89415e && this.f89416f == c17550b.f89416f) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((527 + this.f89411a) * 31) + this.f89412b) * 31) + this.f89413c) * 31) + this.f89414d) * 31) + this.f89415e) * 31) + (this.f89416f ? 1 : 0);
    }
}
