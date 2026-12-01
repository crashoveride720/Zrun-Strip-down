package p572q7;

import android.graphics.Paint;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import java.util.List;
import p432k7.C15264t;
import p432k7.InterfaceC15247c;
import p554p7.C17400a;
import p554p7.C17401b;
import p554p7.C17403d;
import p598r7.AbstractC18014b;

/* JADX INFO: renamed from: q7.s */
/* JADX INFO: loaded from: classes.dex */
public class C17634s implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final String f90134a;

    /* JADX INFO: renamed from: b */
    public final C17401b f90135b;

    /* JADX INFO: renamed from: c */
    public final List<C17401b> f90136c;

    /* JADX INFO: renamed from: d */
    public final C17400a f90137d;

    /* JADX INFO: renamed from: e */
    public final C17403d f90138e;

    /* JADX INFO: renamed from: f */
    public final C17401b f90139f;

    /* JADX INFO: renamed from: g */
    public final a f90140g;

    /* JADX INFO: renamed from: h */
    public final b f90141h;

    /* JADX INFO: renamed from: i */
    public final float f90142i;

    /* JADX INFO: renamed from: j */
    public final boolean f90143j;

    /* JADX INFO: renamed from: q7.s$a */
    public enum a {
        BUTT,
        ROUND,
        UNKNOWN;

        /* JADX INFO: renamed from: b */
        public Paint.Cap m86126b() {
            int iOrdinal = ordinal();
            if (iOrdinal != 0) {
                return iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: renamed from: q7.s$b */
    public enum b {
        MITER,
        ROUND,
        BEVEL;

        /* JADX INFO: renamed from: b */
        public Paint.Join m86128b() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return Paint.Join.MITER;
            }
            if (iOrdinal == 1) {
                return Paint.Join.ROUND;
            }
            if (iOrdinal != 2) {
                return null;
            }
            return Paint.Join.BEVEL;
        }
    }

    public C17634s(String str, C17401b c17401b, List<C17401b> list, C17400a c17400a, C17403d c17403d, C17401b c17401b2, a aVar, b bVar, float f10, boolean z10) {
        this.f90134a = str;
        this.f90135b = c17401b;
        this.f90136c = list;
        this.f90137d = c17400a;
        this.f90138e = c17403d;
        this.f90139f = c17401b2;
        this.f90140g = aVar;
        this.f90141h = bVar;
        this.f90142i = f10;
        this.f90143j = z10;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        return new C15264t(c2546i0, abstractC18014b, this);
    }

    /* JADX INFO: renamed from: b */
    public a m86115b() {
        return this.f90140g;
    }

    /* JADX INFO: renamed from: c */
    public C17400a m86116c() {
        return this.f90137d;
    }

    /* JADX INFO: renamed from: d */
    public C17401b m86117d() {
        return this.f90135b;
    }

    /* JADX INFO: renamed from: e */
    public b m86118e() {
        return this.f90141h;
    }

    /* JADX INFO: renamed from: f */
    public List<C17401b> m86119f() {
        return this.f90136c;
    }

    /* JADX INFO: renamed from: g */
    public float m86120g() {
        return this.f90142i;
    }

    /* JADX INFO: renamed from: h */
    public String m86121h() {
        return this.f90134a;
    }

    /* JADX INFO: renamed from: i */
    public C17403d m86122i() {
        return this.f90138e;
    }

    /* JADX INFO: renamed from: j */
    public C17401b m86123j() {
        return this.f90139f;
    }

    /* JADX INFO: renamed from: k */
    public boolean m86124k() {
        return this.f90143j;
    }
}
