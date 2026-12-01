package p526on;

import com.qix.library.bean.BadgeInfoReturn;
import kotlin.jvm.internal.C15509j;
import p585ql.C17762r;

/* JADX INFO: renamed from: on.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C16996a {

    /* JADX INFO: renamed from: f */
    public static final a f87554f = new a(null);

    /* JADX INFO: renamed from: a */
    public final float f87555a;

    /* JADX INFO: renamed from: b */
    public final float f87556b;

    /* JADX INFO: renamed from: c */
    public final float f87557c;

    /* JADX INFO: renamed from: d */
    public final int f87558d;

    /* JADX INFO: renamed from: e */
    public final int f87559e;

    public C16996a(float f10, float f11, float f12, int i10, int i11) {
        this.f87555a = f10;
        this.f87556b = f11;
        this.f87557c = f12;
        this.f87558d = i10;
        this.f87559e = i11;
    }

    /* JADX INFO: renamed from: a */
    public final float m84458a() {
        return this.f87555a;
    }

    /* JADX INFO: renamed from: b */
    public final float m84459b() {
        return this.f87556b;
    }

    /* JADX INFO: renamed from: c */
    public final int m84460c() {
        return Math.min(this.f87558d, this.f87559e);
    }

    /* JADX INFO: renamed from: d */
    public final float m84461d() {
        return this.f87557c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16996a)) {
            return false;
        }
        C16996a c16996a = (C16996a) obj;
        return Float.compare(this.f87555a, c16996a.f87555a) == 0 && Float.compare(this.f87556b, c16996a.f87556b) == 0 && Float.compare(this.f87557c, c16996a.f87557c) == 0 && this.f87558d == c16996a.f87558d && this.f87559e == c16996a.f87559e;
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.f87555a) * 31) + Float.hashCode(this.f87556b)) * 31) + Float.hashCode(this.f87557c)) * 31) + Integer.hashCode(this.f87558d)) * 31) + Integer.hashCode(this.f87559e);
    }

    public String toString() {
        return "CircleParams(centerX=" + this.f87555a + ", centerY=" + this.f87556b + ", radius=" + this.f87557c + ", deviceWidth=" + this.f87558d + ", deviceHeight=" + this.f87559e + ")";
    }

    /* JADX INFO: renamed from: on.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C16996a m84462a(int i10, int i11) {
            int i12;
            int pictureHeigh;
            BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
            int i13 = 368;
            if (value != null) {
                int pictureWidth = value.getPictureWidth();
                if (pictureWidth <= 0) {
                    pictureWidth = 368;
                }
                i12 = pictureWidth;
            } else {
                i12 = 368;
            }
            if (value != null && (pictureHeigh = value.getPictureHeigh()) > 0) {
                i13 = pictureHeigh;
            }
            int i14 = i13;
            Math.min(i12, i14);
            return new C16996a(i10 / 2.0f, i11 / 2.0f, Math.min(i10, i11) * 0.35f, i12, i14);
        }

        public a() {
        }
    }
}
