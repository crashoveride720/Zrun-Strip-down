package p671v2;

import android.net.Uri;
import com.umeng.analytics.pro.C11759a0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p567q2.C17591x;
import p631t2.C18598a;

/* JADX INFO: renamed from: v2.m */
/* JADX INFO: loaded from: classes.dex */
public final class C19189m {

    /* JADX INFO: renamed from: a */
    public final Uri f97022a;

    /* JADX INFO: renamed from: b */
    public final long f97023b;

    /* JADX INFO: renamed from: c */
    public final int f97024c;

    /* JADX INFO: renamed from: d */
    public final byte[] f97025d;

    /* JADX INFO: renamed from: e */
    public final Map<String, String> f97026e;

    /* JADX INFO: renamed from: f */
    @Deprecated
    public final long f97027f;

    /* JADX INFO: renamed from: g */
    public final long f97028g;

    /* JADX INFO: renamed from: h */
    public final long f97029h;

    /* JADX INFO: renamed from: i */
    public final String f97030i;

    /* JADX INFO: renamed from: j */
    public final int f97031j;

    /* JADX INFO: renamed from: k */
    public final Object f97032k;

    static {
        C17591x.m85906a("media3.datasource");
    }

    public C19189m(Uri uri, long j10, int i10, byte[] bArr, Map<String, String> map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        C18598a.m90012a(j13 >= 0);
        C18598a.m90012a(j11 >= 0);
        C18598a.m90012a(j12 > 0 || j12 == -1);
        this.f97022a = (Uri) C18598a.m90016e(uri);
        this.f97023b = j10;
        this.f97024c = i10;
        this.f97025d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f97026e = Collections.unmodifiableMap(new HashMap(map));
        this.f97028g = j11;
        this.f97027f = j13;
        this.f97029h = j12;
        this.f97030i = str;
        this.f97031j = i11;
        this.f97032k = obj;
    }

    /* JADX INFO: renamed from: c */
    public static String m92687c(int i10) {
        if (i10 == 1) {
            return "GET";
        }
        if (i10 == 2) {
            return "POST";
        }
        if (i10 == 3) {
            return "HEAD";
        }
        C11759a0.m64510a();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public b m92688a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public final String m92689b() {
        return m92687c(this.f97024c);
    }

    /* JADX INFO: renamed from: d */
    public boolean m92690d(int i10) {
        return (this.f97031j & i10) == i10;
    }

    public String toString() {
        return "DataSpec[" + m92689b() + " " + this.f97022a + ", " + this.f97028g + ", " + this.f97029h + ", " + this.f97030i + ", " + this.f97031j + "]";
    }

    /* JADX INFO: renamed from: v2.m$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Uri f97033a;

        /* JADX INFO: renamed from: b */
        public long f97034b;

        /* JADX INFO: renamed from: c */
        public int f97035c;

        /* JADX INFO: renamed from: d */
        public byte[] f97036d;

        /* JADX INFO: renamed from: e */
        public Map<String, String> f97037e;

        /* JADX INFO: renamed from: f */
        public long f97038f;

        /* JADX INFO: renamed from: g */
        public long f97039g;

        /* JADX INFO: renamed from: h */
        public String f97040h;

        /* JADX INFO: renamed from: i */
        public int f97041i;

        /* JADX INFO: renamed from: j */
        public Object f97042j;

        public b(C19189m c19189m) {
            this.f97033a = c19189m.f97022a;
            this.f97034b = c19189m.f97023b;
            this.f97035c = c19189m.f97024c;
            this.f97036d = c19189m.f97025d;
            this.f97037e = c19189m.f97026e;
            this.f97038f = c19189m.f97028g;
            this.f97039g = c19189m.f97029h;
            this.f97040h = c19189m.f97030i;
            this.f97041i = c19189m.f97031j;
            this.f97042j = c19189m.f97032k;
        }

        /* JADX INFO: renamed from: a */
        public C19189m m92691a() {
            C18598a.m90021j(this.f97033a, "The uri must be set.");
            return new C19189m(this.f97033a, this.f97034b, this.f97035c, this.f97036d, this.f97037e, this.f97038f, this.f97039g, this.f97040h, this.f97041i, this.f97042j);
        }

        /* JADX INFO: renamed from: b */
        public b m92692b(int i10) {
            this.f97041i = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m92693c(byte[] bArr) {
            this.f97036d = bArr;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m92694d(int i10) {
            this.f97035c = i10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m92695e(Map<String, String> map) {
            this.f97037e = map;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m92696f(String str) {
            this.f97040h = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m92697g(long j10) {
            this.f97038f = j10;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m92698h(Uri uri) {
            this.f97033a = uri;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m92699i(String str) {
            this.f97033a = Uri.parse(str);
            return this;
        }

        public b() {
            this.f97035c = 1;
            this.f97037e = Collections.EMPTY_MAP;
            this.f97039g = -1L;
        }
    }

    public C19189m(Uri uri) {
        this(uri, 0L, -1L);
    }

    public C19189m(Uri uri, long j10, long j11) {
        this(uri, j10, j11, null);
    }

    @Deprecated
    public C19189m(Uri uri, long j10, long j11, String str) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j10, j11, str, 0, null);
    }
}
