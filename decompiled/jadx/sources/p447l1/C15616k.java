package p447l1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.List;
import p426k1.C15179e;
import p426k1.C15182h;
import p490n6.C16412h0;
import p592r1.C17971g;
import p596r5.C17995a;
import p742y.C20298g0;
import p743y0.C20373k;

/* JADX INFO: renamed from: l1.k */
/* JADX INFO: loaded from: classes.dex */
public class C15616k {

    /* JADX INFO: renamed from: a */
    public static final C15621p f83553a;

    /* JADX INFO: renamed from: b */
    public static final C20373k<String, Typeface> f83554b;

    /* JADX INFO: renamed from: l1.k$a */
    public static class a extends C17971g.c {

        /* JADX INFO: renamed from: a */
        public C15182h.e f83555a;

        public a(C15182h.e eVar) {
            this.f83555a = eVar;
        }

        @Override // p592r1.C17971g.c
        /* JADX INFO: renamed from: a */
        public void mo80172a(int i10) {
            C15182h.e eVar = this.f83555a;
            if (eVar != null) {
                eVar.mo2829f(i10);
            }
        }

        @Override // p592r1.C17971g.c
        /* JADX INFO: renamed from: b */
        public void mo80173b(Typeface typeface) {
            C15182h.e eVar = this.f83555a;
            if (eVar != null) {
                eVar.mo2830g(typeface);
            }
        }
    }

    static {
        C17995a.m87751a("TypefaceCompat static init");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f83553a = new C15620o();
        } else if (i10 >= 28) {
            f83553a = new C15619n();
        } else {
            f83553a = new C15618m();
        }
        f83554b = new C20373k<>(16);
        C17995a.m87752b();
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m80164a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        C16412h0.m82600a("Context cannot be null");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Typeface m80165b(Context context, CancellationSignal cancellationSignal, C17971g.b[] bVarArr, int i10) {
        C17995a.m87751a("TypefaceCompat.createFromFontInfo");
        try {
            return f83553a.mo80179b(context, cancellationSignal, bVarArr, i10);
        } finally {
            C17995a.m87752b();
        }
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m80166c(Context context, CancellationSignal cancellationSignal, List<C17971g.b[]> list, int i10) {
        C17995a.m87751a("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f83553a.mo80180c(context, cancellationSignal, list, i10);
        } finally {
            C17995a.m87752b();
        }
    }

    /* JADX INFO: renamed from: d */
    public static Typeface m80167d(Context context, C15179e.b bVar, Resources resources, int i10, String str, int i11, int i12, C15182h.e eVar, Handler handler, boolean z10) {
        Typeface typefaceMo80178a;
        if (bVar instanceof C15179e.e) {
            C15179e.e eVar2 = (C15179e.e) bVar;
            Typeface typefaceM80171h = m80171h(eVar2.m78387d());
            if (typefaceM80171h != null) {
                if (eVar != null) {
                    eVar.m78419d(typefaceM80171h, handler);
                }
                return typefaceM80171h;
            }
            typefaceMo80178a = C17971g.m87611c(context, eVar2.m78384a() != null ? C20298g0.m95767a(new Object[]{eVar2.m78386c(), eVar2.m78384a()}) : C20298g0.m95767a(new Object[]{eVar2.m78386c()}), i12, !z10 ? eVar != null : eVar2.m78385b() != 0, z10 ? eVar2.m78388e() : -1, C15182h.e.m78417e(handler), new a(eVar));
        } else {
            typefaceMo80178a = f83553a.mo80178a(context, (C15179e.c) bVar, resources, i12);
            if (eVar != null) {
                if (typefaceMo80178a != null) {
                    eVar.m78419d(typefaceMo80178a, handler);
                } else {
                    eVar.m78418c(-3, handler);
                }
            }
        }
        if (typefaceMo80178a != null) {
            f83554b.m96036e(m80169f(resources, i10, str, i11, i12), typefaceMo80178a);
        }
        return typefaceMo80178a;
    }

    /* JADX INFO: renamed from: e */
    public static Typeface m80168e(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceMo80181d = f83553a.mo80181d(context, resources, i10, str, i12);
        if (typefaceMo80181d != null) {
            f83554b.m96036e(m80169f(resources, i10, str, i11, i12), typefaceMo80181d);
        }
        return typefaceMo80181d;
    }

    /* JADX INFO: renamed from: f */
    public static String m80169f(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    /* JADX INFO: renamed from: g */
    public static Typeface m80170g(Resources resources, int i10, String str, int i11, int i12) {
        return f83554b.m96035d(m80169f(resources, i10, str, i11, i12));
    }

    /* JADX INFO: renamed from: h */
    public static Typeface m80171h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
