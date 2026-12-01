package p438kd;

import android.net.Uri;
import com.umeng.analytics.pro.C11759a0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p456ld.C15678a;
import p640tb.C18807l1;

/* JADX INFO: renamed from: kd.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C15321r {

    /* JADX INFO: renamed from: a */
    public final Uri f82795a;

    /* JADX INFO: renamed from: b */
    public final long f82796b;

    /* JADX INFO: renamed from: c */
    public final int f82797c;

    /* JADX INFO: renamed from: d */
    public final byte[] f82798d;

    /* JADX INFO: renamed from: e */
    public final Map<String, String> f82799e;

    /* JADX INFO: renamed from: f */
    @Deprecated
    public final long f82800f;

    /* JADX INFO: renamed from: g */
    public final long f82801g;

    /* JADX INFO: renamed from: h */
    public final long f82802h;

    /* JADX INFO: renamed from: i */
    public final String f82803i;

    /* JADX INFO: renamed from: j */
    public final int f82804j;

    /* JADX INFO: renamed from: k */
    public final Object f82805k;

    static {
        C18807l1.m91339a("goog.exo.datasource");
    }

    public C15321r(Uri uri, long j10, int i10, byte[] bArr, Map<String, String> map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        C15678a.m80389a(j13 >= 0);
        C15678a.m80389a(j11 >= 0);
        C15678a.m80389a(j12 > 0 || j12 == -1);
        this.f82795a = uri;
        this.f82796b = j10;
        this.f82797c = i10;
        this.f82798d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f82799e = Collections.unmodifiableMap(new HashMap(map));
        this.f82801g = j11;
        this.f82800f = j13;
        this.f82802h = j12;
        this.f82803i = str;
        this.f82804j = i11;
        this.f82805k = obj;
    }

    /* JADX INFO: renamed from: c */
    public static String m79224c(int i10) {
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
    public b m79225a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public final String m79226b() {
        return m79224c(this.f82797c);
    }

    /* JADX INFO: renamed from: d */
    public boolean m79227d(int i10) {
        return (this.f82804j & i10) == i10;
    }

    public String toString() {
        String strM79226b = m79226b();
        String strValueOf = String.valueOf(this.f82795a);
        long j10 = this.f82801g;
        long j11 = this.f82802h;
        String str = this.f82803i;
        int i10 = this.f82804j;
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM79226b).length() + 70 + strValueOf.length() + String.valueOf(str).length());
        sb2.append("DataSpec[");
        sb2.append(strM79226b);
        sb2.append(" ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(j10);
        sb2.append(", ");
        sb2.append(j11);
        sb2.append(", ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: kd.r$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Uri f82806a;

        /* JADX INFO: renamed from: b */
        public long f82807b;

        /* JADX INFO: renamed from: c */
        public int f82808c;

        /* JADX INFO: renamed from: d */
        public byte[] f82809d;

        /* JADX INFO: renamed from: e */
        public Map<String, String> f82810e;

        /* JADX INFO: renamed from: f */
        public long f82811f;

        /* JADX INFO: renamed from: g */
        public long f82812g;

        /* JADX INFO: renamed from: h */
        public String f82813h;

        /* JADX INFO: renamed from: i */
        public int f82814i;

        /* JADX INFO: renamed from: j */
        public Object f82815j;

        public b(C15321r c15321r) {
            this.f82806a = c15321r.f82795a;
            this.f82807b = c15321r.f82796b;
            this.f82808c = c15321r.f82797c;
            this.f82809d = c15321r.f82798d;
            this.f82810e = c15321r.f82799e;
            this.f82811f = c15321r.f82801g;
            this.f82812g = c15321r.f82802h;
            this.f82813h = c15321r.f82803i;
            this.f82814i = c15321r.f82804j;
            this.f82815j = c15321r.f82805k;
        }

        /* JADX INFO: renamed from: a */
        public C15321r m79228a() {
            C15678a.m80397i(this.f82806a, "The uri must be set.");
            return new C15321r(this.f82806a, this.f82807b, this.f82808c, this.f82809d, this.f82810e, this.f82811f, this.f82812g, this.f82813h, this.f82814i, this.f82815j);
        }

        /* JADX INFO: renamed from: b */
        public b m79229b(int i10) {
            this.f82814i = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m79230c(byte[] bArr) {
            this.f82809d = bArr;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m79231d(int i10) {
            this.f82808c = i10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m79232e(Map<String, String> map) {
            this.f82810e = map;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m79233f(String str) {
            this.f82813h = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m79234g(long j10) {
            this.f82811f = j10;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m79235h(Uri uri) {
            this.f82806a = uri;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m79236i(String str) {
            this.f82806a = Uri.parse(str);
            return this;
        }

        public b() {
            this.f82808c = 1;
            this.f82810e = Collections.EMPTY_MAP;
            this.f82812g = -1L;
        }
    }
}
