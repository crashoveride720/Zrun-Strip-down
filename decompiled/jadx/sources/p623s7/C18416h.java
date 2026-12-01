package p623s7;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.C2547j;
import com.airbnb.lottie.C2562q0;
import com.airbnb.lottie.C2563r;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import p676v7.C19220e;

/* JADX INFO: renamed from: s7.h */
/* JADX INFO: loaded from: classes.dex */
public class C18416h {

    /* JADX INFO: renamed from: a */
    public final C18415g f93955a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18414f f93956b;

    /* JADX INFO: renamed from: s7.h$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f93957a;

        static {
            int[] iArr = new int[EnumC18411c.values().length];
            f93957a = iArr;
            try {
                iArr[EnumC18411c.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93957a[EnumC18411c.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C18416h(C18415g c18415g, InterfaceC18414f interfaceC18414f) {
        this.f93955a = c18415g;
        this.f93956b = interfaceC18414f;
    }

    /* JADX INFO: renamed from: a */
    public final C2547j m89359a(Context context, String str, String str2) {
        C18415g c18415g;
        Pair<EnumC18411c, InputStream> pairM89354b;
        C2562q0<C2547j> c2562q0M10875D;
        if (str2 == null || (c18415g = this.f93955a) == null || (pairM89354b = c18415g.m89354b(str)) == null) {
            return null;
        }
        EnumC18411c enumC18411c = (EnumC18411c) pairM89354b.first;
        InputStream inputStream = (InputStream) pairM89354b.second;
        int i10 = a.f93957a[enumC18411c.ordinal()];
        if (i10 == 1) {
            c2562q0M10875D = C2563r.m10875D(context, new ZipInputStream(inputStream), str2);
        } else if (i10 != 2) {
            c2562q0M10875D = C2563r.m10901r(inputStream, str2);
        } else {
            try {
                c2562q0M10875D = C2563r.m10901r(new GZIPInputStream(inputStream), str2);
            } catch (IOException e10) {
                c2562q0M10875D = new C2562q0<>(e10);
            }
        }
        if (c2562q0M10875D.m10871b() != null) {
            return c2562q0M10875D.m10871b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final C2562q0<C2547j> m89360b(Context context, String str, String str2) {
        C2562q0<C2547j> c2562q0;
        C19220e.m92796a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                InterfaceC18412d interfaceC18412dMo89348a = this.f93956b.mo89348a(str);
                if (interfaceC18412dMo89348a.isSuccessful()) {
                    c2562q0 = m89363e(context, str, interfaceC18412dMo89348a.mo89346S(), interfaceC18412dMo89348a.mo89345N(), str2);
                    StringBuilder sb2 = new StringBuilder("Completed fetch from network. Success: ");
                    sb2.append(c2562q0.m10871b() != null);
                    C19220e.m92796a(sb2.toString());
                } else {
                    c2562q0 = new C2562q0<>(new IllegalArgumentException(interfaceC18412dMo89348a.error()));
                }
                try {
                    interfaceC18412dMo89348a.close();
                    return c2562q0;
                } catch (IOException e10) {
                    C19220e.m92799d("LottieFetchResult close failed ", e10);
                    return c2562q0;
                }
            } catch (Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                try {
                    closeable.close();
                    throw th2;
                } catch (IOException e11) {
                    C19220e.m92799d("LottieFetchResult close failed ", e11);
                    throw th2;
                }
            }
        } catch (Exception e12) {
            C2562q0<C2547j> c2562q1 = new C2562q0<>(e12);
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e13) {
                    C19220e.m92799d("LottieFetchResult close failed ", e13);
                }
            }
            return c2562q1;
        }
    }

    /* JADX INFO: renamed from: c */
    public C2562q0<C2547j> m89361c(Context context, String str, String str2) {
        C2547j c2547jM89359a = m89359a(context, str, str2);
        if (c2547jM89359a != null) {
            return new C2562q0<>(c2547jM89359a);
        }
        C19220e.m92796a("Animation for " + str + " not found in cache. Fetching from network.");
        return m89360b(context, str, str2);
    }

    /* JADX INFO: renamed from: d */
    public final C2562q0<C2547j> m89362d(String str, InputStream inputStream, String str2) throws IOException {
        C18415g c18415g;
        return (str2 == null || (c18415g = this.f93955a) == null) ? C2563r.m10901r(new GZIPInputStream(inputStream), null) : C2563r.m10901r(new GZIPInputStream(new FileInputStream(c18415g.m89358h(str, inputStream, EnumC18411c.GZIP))), str);
    }

    /* JADX INFO: renamed from: e */
    public final C2562q0<C2547j> m89363e(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        C2562q0<C2547j> c2562q0M89365g;
        EnumC18411c enumC18411c;
        C18415g c18415g;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            C19220e.m92796a("Handling zip response.");
            EnumC18411c enumC18411c2 = EnumC18411c.ZIP;
            c2562q0M89365g = m89365g(context, str, inputStream, str3);
            enumC18411c = enumC18411c2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            C19220e.m92796a("Handling gzip response.");
            enumC18411c = EnumC18411c.GZIP;
            c2562q0M89365g = m89362d(str, inputStream, str3);
        } else {
            C19220e.m92796a("Received json response.");
            enumC18411c = EnumC18411c.JSON;
            c2562q0M89365g = m89364f(str, inputStream, str3);
        }
        if (str3 != null && c2562q0M89365g.m10871b() != null && (c18415g = this.f93955a) != null) {
            c18415g.m89357g(str, enumC18411c);
        }
        return c2562q0M89365g;
    }

    /* JADX INFO: renamed from: f */
    public final C2562q0<C2547j> m89364f(String str, InputStream inputStream, String str2) throws IOException {
        C18415g c18415g;
        return (str2 == null || (c18415g = this.f93955a) == null) ? C2563r.m10901r(inputStream, null) : C2563r.m10901r(new FileInputStream(c18415g.m89358h(str, inputStream, EnumC18411c.JSON).getAbsolutePath()), str);
    }

    /* JADX INFO: renamed from: g */
    public final C2562q0<C2547j> m89365g(Context context, String str, InputStream inputStream, String str2) throws IOException {
        C18415g c18415g;
        return (str2 == null || (c18415g = this.f93955a) == null) ? C2563r.m10875D(context, new ZipInputStream(inputStream), null) : C2563r.m10875D(context, new ZipInputStream(new FileInputStream(c18415g.m89358h(str, inputStream, EnumC18411c.ZIP))), str);
    }
}
