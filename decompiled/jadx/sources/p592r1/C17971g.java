package p592r1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import p447l1.C15616k;
import p490n6.C16412h0;
import p630t1.C18595i;
import p742y.C20298g0;

/* JADX INFO: renamed from: r1.g */
/* JADX INFO: loaded from: classes.dex */
public class C17971g {

    /* JADX INFO: renamed from: r1.g$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final Uri f92229a;

        /* JADX INFO: renamed from: b */
        public final int f92230b;

        /* JADX INFO: renamed from: c */
        public final int f92231c;

        /* JADX INFO: renamed from: d */
        public final boolean f92232d;

        /* JADX INFO: renamed from: e */
        public final int f92233e;

        @Deprecated
        public b(Uri uri, int i10, int i11, boolean z10, int i12) {
            this.f92229a = (Uri) C18595i.m90007g(uri);
            this.f92230b = i10;
            this.f92231c = i11;
            this.f92232d = z10;
            this.f92233e = i12;
        }

        /* JADX INFO: renamed from: a */
        public static b m87618a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        /* JADX INFO: renamed from: b */
        public int m87619b() {
            return this.f92233e;
        }

        /* JADX INFO: renamed from: c */
        public int m87620c() {
            return this.f92230b;
        }

        /* JADX INFO: renamed from: d */
        public Uri m87621d() {
            return this.f92229a;
        }

        /* JADX INFO: renamed from: e */
        public int m87622e() {
            return this.f92231c;
        }

        /* JADX INFO: renamed from: f */
        public boolean m87623f() {
            return this.f92232d;
        }
    }

    /* JADX INFO: renamed from: r1.g$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public void mo80172a(int i10) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public void mo80173b(Typeface typeface) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m87609a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return C15616k.m80165b(context, cancellationSignal, bVarArr, 0);
    }

    /* JADX INFO: renamed from: b */
    public static a m87610b(Context context, CancellationSignal cancellationSignal, C17969e c17969e) throws PackageManager.NameNotFoundException {
        return C17968d.m87587e(context, C20298g0.m95767a(new Object[]{c17969e}), cancellationSignal);
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m87611c(Context context, List<C17969e> list, int i10, boolean z10, int i11, Handler handler, c cVar) {
        C17965a c17965a = new C17965a(cVar, C17972h.m87625b(handler));
        if (!z10) {
            return C17970f.m87602d(context, list, i10, null, c17965a);
        }
        if (list.size() <= 1) {
            return C17970f.m87603e(context, list.get(0), c17965a, i10, i11);
        }
        C16412h0.m82600a("Fallbacks with blocking fetches are not supported for performance reasons");
        return null;
    }

    /* JADX INFO: renamed from: r1.g$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f92227a;

        /* JADX INFO: renamed from: b */
        public final List<b[]> f92228b;

        @Deprecated
        public a(int i10, b[] bVarArr) {
            this.f92227a = i10;
            this.f92228b = Collections.singletonList(bVarArr);
        }

        /* JADX INFO: renamed from: a */
        public static a m87612a(int i10, List<b[]> list) {
            return new a(i10, list);
        }

        /* JADX INFO: renamed from: b */
        public static a m87613b(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        /* JADX INFO: renamed from: c */
        public b[] m87614c() {
            return this.f92228b.get(0);
        }

        /* JADX INFO: renamed from: d */
        public List<b[]> m87615d() {
            return this.f92228b;
        }

        /* JADX INFO: renamed from: e */
        public int m87616e() {
            return this.f92227a;
        }

        /* JADX INFO: renamed from: f */
        public boolean m87617f() {
            return this.f92228b.size() > 1;
        }

        public a(int i10, List<b[]> list) {
            this.f92227a = i10;
            this.f92228b = list;
        }
    }
}
