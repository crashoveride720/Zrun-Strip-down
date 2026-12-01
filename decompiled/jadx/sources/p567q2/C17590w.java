package p567q2;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.StreamKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import kg.AbstractC15348b0;
import kg.AbstractC15407z;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.w */
/* JADX INFO: loaded from: classes.dex */
public final class C17590w {

    /* JADX INFO: renamed from: i */
    public static final C17590w f89728i = new c().m85843a();

    /* JADX INFO: renamed from: j */
    public static final String f89729j = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: k */
    public static final String f89730k = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: l */
    public static final String f89731l = C18643w0.m90449t0(2);

    /* JADX INFO: renamed from: m */
    public static final String f89732m = C18643w0.m90449t0(3);

    /* JADX INFO: renamed from: n */
    public static final String f89733n = C18643w0.m90449t0(4);

    /* JADX INFO: renamed from: o */
    public static final String f89734o = C18643w0.m90449t0(5);

    /* JADX INFO: renamed from: a */
    public final String f89735a;

    /* JADX INFO: renamed from: b */
    public final h f89736b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public final h f89737c;

    /* JADX INFO: renamed from: d */
    public final g f89738d;

    /* JADX INFO: renamed from: e */
    public final C17592y f89739e;

    /* JADX INFO: renamed from: f */
    public final d f89740f;

    /* JADX INFO: renamed from: g */
    @Deprecated
    public final e f89741g;

    /* JADX INFO: renamed from: h */
    public final i f89742h;

    /* JADX INFO: renamed from: q2.w$b */
    public static final class b {
    }

    /* JADX INFO: renamed from: q2.w$e */
    @Deprecated
    public static final class e extends d {

        /* JADX INFO: renamed from: r */
        public static final e f89779r = new d.a().m85862h();

        public e(d.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: renamed from: q2.w$h */
    public static final class h {

        /* JADX INFO: renamed from: j */
        public static final String f89823j = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: k */
        public static final String f89824k = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: l */
        public static final String f89825l = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: m */
        public static final String f89826m = C18643w0.m90449t0(3);

        /* JADX INFO: renamed from: n */
        public static final String f89827n = C18643w0.m90449t0(4);

        /* JADX INFO: renamed from: o */
        public static final String f89828o = C18643w0.m90449t0(5);

        /* JADX INFO: renamed from: p */
        public static final String f89829p = C18643w0.m90449t0(6);

        /* JADX INFO: renamed from: q */
        public static final String f89830q = C18643w0.m90449t0(7);

        /* JADX INFO: renamed from: a */
        public final Uri f89831a;

        /* JADX INFO: renamed from: b */
        public final String f89832b;

        /* JADX INFO: renamed from: c */
        public final f f89833c;

        /* JADX INFO: renamed from: d */
        public final List<StreamKey> f89834d;

        /* JADX INFO: renamed from: e */
        public final String f89835e;

        /* JADX INFO: renamed from: f */
        public final AbstractC15407z<k> f89836f;

        /* JADX INFO: renamed from: g */
        @Deprecated
        public final List<j> f89837g;

        /* JADX INFO: renamed from: h */
        public final Object f89838h;

        /* JADX INFO: renamed from: i */
        public final long f89839i;

        public h(Uri uri, String str, f fVar, b bVar, List<StreamKey> list, String str2, AbstractC15407z<k> abstractC15407z, Object obj, long j10) {
            this.f89831a = uri;
            this.f89832b = C17549a0.m85627p(str);
            this.f89833c = fVar;
            this.f89834d = list;
            this.f89835e = str2;
            this.f89836f = abstractC15407z;
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (int i10 = 0; i10 < abstractC15407z.size(); i10++) {
                aVarM79731s.mo79454a(abstractC15407z.get(i10).m85896a().m85905i());
            }
            this.f89837g = aVarM79731s.m79747m();
            this.f89838h = obj;
            this.f89839i = j10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f89831a.equals(hVar.f89831a) && Objects.equals(this.f89832b, hVar.f89832b) && Objects.equals(this.f89833c, hVar.f89833c) && this.f89834d.equals(hVar.f89834d) && Objects.equals(this.f89835e, hVar.f89835e) && this.f89836f.equals(hVar.f89836f) && Objects.equals(this.f89838h, hVar.f89838h) && this.f89839i == hVar.f89839i;
        }

        public int hashCode() {
            int iHashCode = this.f89831a.hashCode() * 31;
            String str = this.f89832b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f89833c;
            int iHashCode3 = (((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 961) + this.f89834d.hashCode()) * 31;
            String str2 = this.f89835e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f89836f.hashCode()) * 31;
            Object obj = this.f89838h;
            return (int) ((((long) (iHashCode4 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f89839i);
        }
    }

    /* JADX INFO: renamed from: q2.w$i */
    public static final class i {

        /* JADX INFO: renamed from: d */
        public static final i f89840d = new a().m85895d();

        /* JADX INFO: renamed from: e */
        public static final String f89841e = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: f */
        public static final String f89842f = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: g */
        public static final String f89843g = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: a */
        public final Uri f89844a;

        /* JADX INFO: renamed from: b */
        public final String f89845b;

        /* JADX INFO: renamed from: c */
        public final Bundle f89846c;

        /* JADX INFO: renamed from: q2.w$i$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public Uri f89847a;

            /* JADX INFO: renamed from: b */
            public String f89848b;

            /* JADX INFO: renamed from: c */
            public Bundle f89849c;

            /* JADX INFO: renamed from: d */
            public i m85895d() {
                return new i(this);
            }
        }

        public i(a aVar) {
            this.f89844a = aVar.f89847a;
            this.f89845b = aVar.f89848b;
            this.f89846c = aVar.f89849c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Objects.equals(this.f89844a, iVar.f89844a) && Objects.equals(this.f89845b, iVar.f89845b)) {
                if ((this.f89846c == null) == (iVar.f89846c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f89844a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f89845b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f89846c != null ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: q2.w$j */
    @Deprecated
    public static final class j extends k {
        public j(k.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: renamed from: q2.w$k */
    public static class k {

        /* JADX INFO: renamed from: h */
        public static final String f89850h = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: i */
        public static final String f89851i = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: j */
        public static final String f89852j = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: k */
        public static final String f89853k = C18643w0.m90449t0(3);

        /* JADX INFO: renamed from: l */
        public static final String f89854l = C18643w0.m90449t0(4);

        /* JADX INFO: renamed from: m */
        public static final String f89855m = C18643w0.m90449t0(5);

        /* JADX INFO: renamed from: n */
        public static final String f89856n = C18643w0.m90449t0(6);

        /* JADX INFO: renamed from: a */
        public final Uri f89857a;

        /* JADX INFO: renamed from: b */
        public final String f89858b;

        /* JADX INFO: renamed from: c */
        public final String f89859c;

        /* JADX INFO: renamed from: d */
        public final int f89860d;

        /* JADX INFO: renamed from: e */
        public final int f89861e;

        /* JADX INFO: renamed from: f */
        public final String f89862f;

        /* JADX INFO: renamed from: g */
        public final String f89863g;

        /* JADX INFO: renamed from: q2.w$k$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public Uri f89864a;

            /* JADX INFO: renamed from: b */
            public String f89865b;

            /* JADX INFO: renamed from: c */
            public String f89866c;

            /* JADX INFO: renamed from: d */
            public int f89867d;

            /* JADX INFO: renamed from: e */
            public int f89868e;

            /* JADX INFO: renamed from: f */
            public String f89869f;

            /* JADX INFO: renamed from: g */
            public String f89870g;

            public a(k kVar) {
                this.f89864a = kVar.f89857a;
                this.f89865b = kVar.f89858b;
                this.f89866c = kVar.f89859c;
                this.f89867d = kVar.f89860d;
                this.f89868e = kVar.f89861e;
                this.f89869f = kVar.f89862f;
                this.f89870g = kVar.f89863g;
            }

            /* JADX INFO: renamed from: i */
            public final j m85905i() {
                return new j(this);
            }
        }

        public k(a aVar) {
            this.f89857a = aVar.f89864a;
            this.f89858b = aVar.f89865b;
            this.f89859c = aVar.f89866c;
            this.f89860d = aVar.f89867d;
            this.f89861e = aVar.f89868e;
            this.f89862f = aVar.f89869f;
            this.f89863g = aVar.f89870g;
        }

        /* JADX INFO: renamed from: a */
        public a m85896a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.f89857a.equals(kVar.f89857a) && Objects.equals(this.f89858b, kVar.f89858b) && Objects.equals(this.f89859c, kVar.f89859c) && this.f89860d == kVar.f89860d && this.f89861e == kVar.f89861e && Objects.equals(this.f89862f, kVar.f89862f) && Objects.equals(this.f89863g, kVar.f89863g);
        }

        public int hashCode() {
            int iHashCode = this.f89857a.hashCode() * 31;
            String str = this.f89858b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f89859c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f89860d) * 31) + this.f89861e) * 31;
            String str3 = this.f89862f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f89863g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    public C17590w(String str, e eVar, h hVar, g gVar, C17592y c17592y, i iVar) {
        this.f89735a = str;
        this.f89736b = hVar;
        this.f89737c = hVar;
        this.f89738d = gVar;
        this.f89739e = c17592y;
        this.f89740f = eVar;
        this.f89741g = eVar;
        this.f89742h = iVar;
    }

    /* JADX INFO: renamed from: b */
    public static C17590w m85841b(String str) {
        return new c().m85853k(str).m85843a();
    }

    /* JADX INFO: renamed from: a */
    public c m85842a() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17590w)) {
            return false;
        }
        C17590w c17590w = (C17590w) obj;
        return Objects.equals(this.f89735a, c17590w.f89735a) && this.f89740f.equals(c17590w.f89740f) && Objects.equals(this.f89736b, c17590w.f89736b) && Objects.equals(this.f89738d, c17590w.f89738d) && Objects.equals(this.f89739e, c17590w.f89739e) && Objects.equals(this.f89742h, c17590w.f89742h);
    }

    public int hashCode() {
        int iHashCode = this.f89735a.hashCode() * 31;
        h hVar = this.f89736b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f89738d.hashCode()) * 31) + this.f89740f.hashCode()) * 31) + this.f89739e.hashCode()) * 31) + this.f89742h.hashCode();
    }

    /* JADX INFO: renamed from: q2.w$g */
    public static final class g {

        /* JADX INFO: renamed from: f */
        public static final g f89807f = new a().m85886f();

        /* JADX INFO: renamed from: g */
        public static final String f89808g = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: h */
        public static final String f89809h = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: i */
        public static final String f89810i = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: j */
        public static final String f89811j = C18643w0.m90449t0(3);

        /* JADX INFO: renamed from: k */
        public static final String f89812k = C18643w0.m90449t0(4);

        /* JADX INFO: renamed from: a */
        public final long f89813a;

        /* JADX INFO: renamed from: b */
        public final long f89814b;

        /* JADX INFO: renamed from: c */
        public final long f89815c;

        /* JADX INFO: renamed from: d */
        public final float f89816d;

        /* JADX INFO: renamed from: e */
        public final float f89817e;

        public g(a aVar) {
            this(aVar.f89818a, aVar.f89819b, aVar.f89820c, aVar.f89821d, aVar.f89822e);
        }

        /* JADX INFO: renamed from: a */
        public a m85880a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f89813a == gVar.f89813a && this.f89814b == gVar.f89814b && this.f89815c == gVar.f89815c && this.f89816d == gVar.f89816d && this.f89817e == gVar.f89817e;
        }

        public int hashCode() {
            long j10 = this.f89813a;
            long j11 = this.f89814b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f89815c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f89816d;
            int iFloatToIntBits = (i11 + (f10 != LlmConfig.TEMPERATURE_MIN ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f89817e;
            return iFloatToIntBits + (f11 != LlmConfig.TEMPERATURE_MIN ? Float.floatToIntBits(f11) : 0);
        }

        /* JADX INFO: renamed from: q2.w$g$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public long f89818a;

            /* JADX INFO: renamed from: b */
            public long f89819b;

            /* JADX INFO: renamed from: c */
            public long f89820c;

            /* JADX INFO: renamed from: d */
            public float f89821d;

            /* JADX INFO: renamed from: e */
            public float f89822e;

            public a(g gVar) {
                this.f89818a = gVar.f89813a;
                this.f89819b = gVar.f89814b;
                this.f89820c = gVar.f89815c;
                this.f89821d = gVar.f89816d;
                this.f89822e = gVar.f89817e;
            }

            /* JADX INFO: renamed from: f */
            public g m85886f() {
                return new g(this);
            }

            /* JADX INFO: renamed from: g */
            public a m85887g(long j10) {
                this.f89820c = j10;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public a m85888h(float f10) {
                this.f89822e = f10;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public a m85889i(long j10) {
                this.f89819b = j10;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public a m85890j(float f10) {
                this.f89821d = f10;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public a m85891k(long j10) {
                this.f89818a = j10;
                return this;
            }

            public a() {
                this.f89818a = -9223372036854775807L;
                this.f89819b = -9223372036854775807L;
                this.f89820c = -9223372036854775807L;
                this.f89821d = -3.4028235E38f;
                this.f89822e = -3.4028235E38f;
            }
        }

        @Deprecated
        public g(long j10, long j11, long j12, float f10, float f11) {
            this.f89813a = j10;
            this.f89814b = j11;
            this.f89815c = j12;
            this.f89816d = f10;
            this.f89817e = f11;
        }
    }

    /* JADX INFO: renamed from: q2.w$d */
    public static class d {

        /* JADX INFO: renamed from: i */
        public static final d f89756i = new a().m85861g();

        /* JADX INFO: renamed from: j */
        public static final String f89757j = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: k */
        public static final String f89758k = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: l */
        public static final String f89759l = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: m */
        public static final String f89760m = C18643w0.m90449t0(3);

        /* JADX INFO: renamed from: n */
        public static final String f89761n = C18643w0.m90449t0(4);

        /* JADX INFO: renamed from: o */
        public static final String f89762o = C18643w0.m90449t0(5);

        /* JADX INFO: renamed from: p */
        public static final String f89763p = C18643w0.m90449t0(6);

        /* JADX INFO: renamed from: q */
        public static final String f89764q = C18643w0.m90449t0(7);

        /* JADX INFO: renamed from: a */
        public final long f89765a;

        /* JADX INFO: renamed from: b */
        public final long f89766b;

        /* JADX INFO: renamed from: c */
        public final long f89767c;

        /* JADX INFO: renamed from: d */
        public final long f89768d;

        /* JADX INFO: renamed from: e */
        public final boolean f89769e;

        /* JADX INFO: renamed from: f */
        public final boolean f89770f;

        /* JADX INFO: renamed from: g */
        public final boolean f89771g;

        /* JADX INFO: renamed from: h */
        public final boolean f89772h;

        public d(a aVar) {
            this.f89765a = C18643w0.m90425h1(aVar.f89773a);
            this.f89767c = C18643w0.m90425h1(aVar.f89774b);
            this.f89766b = aVar.f89773a;
            this.f89768d = aVar.f89774b;
            this.f89769e = aVar.f89775c;
            this.f89770f = aVar.f89776d;
            this.f89771g = aVar.f89777e;
            this.f89772h = aVar.f89778f;
        }

        /* JADX INFO: renamed from: a */
        public a m85854a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f89766b == dVar.f89766b && this.f89768d == dVar.f89768d && this.f89769e == dVar.f89769e && this.f89770f == dVar.f89770f && this.f89771g == dVar.f89771g && this.f89772h == dVar.f89772h;
        }

        public int hashCode() {
            long j10 = this.f89766b;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f89768d;
            return ((((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f89769e ? 1 : 0)) * 31) + (this.f89770f ? 1 : 0)) * 31) + (this.f89771g ? 1 : 0)) * 31) + (this.f89772h ? 1 : 0);
        }

        /* JADX INFO: renamed from: q2.w$d$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public long f89773a;

            /* JADX INFO: renamed from: b */
            public long f89774b;

            /* JADX INFO: renamed from: c */
            public boolean f89775c;

            /* JADX INFO: renamed from: d */
            public boolean f89776d;

            /* JADX INFO: renamed from: e */
            public boolean f89777e;

            /* JADX INFO: renamed from: f */
            public boolean f89778f;

            public a(d dVar) {
                this.f89773a = dVar.f89766b;
                this.f89774b = dVar.f89768d;
                this.f89775c = dVar.f89769e;
                this.f89776d = dVar.f89770f;
                this.f89777e = dVar.f89771g;
                this.f89778f = dVar.f89772h;
            }

            /* JADX INFO: renamed from: g */
            public d m85861g() {
                return new d(this);
            }

            @Deprecated
            /* JADX INFO: renamed from: h */
            public e m85862h() {
                return new e(this);
            }

            /* JADX INFO: renamed from: i */
            public a m85863i(long j10) {
                return m85864j(C18643w0.m90371K0(j10));
            }

            /* JADX INFO: renamed from: j */
            public a m85864j(long j10) {
                C18598a.m90012a(j10 == Long.MIN_VALUE || j10 >= 0);
                this.f89774b = j10;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public a m85865k(long j10) {
                return m85866l(C18643w0.m90371K0(j10));
            }

            /* JADX INFO: renamed from: l */
            public a m85866l(long j10) {
                C18598a.m90012a(j10 >= 0);
                this.f89773a = j10;
                return this;
            }

            /* JADX INFO: renamed from: m */
            public a m85867m(boolean z10) {
                this.f89777e = z10;
                return this;
            }

            public a() {
                this.f89774b = Long.MIN_VALUE;
            }
        }
    }

    /* JADX INFO: renamed from: q2.w$f */
    public static final class f {

        /* JADX INFO: renamed from: l */
        public static final String f89780l = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: m */
        public static final String f89781m = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: n */
        public static final String f89782n = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: o */
        public static final String f89783o = C18643w0.m90449t0(3);

        /* JADX INFO: renamed from: p */
        public static final String f89784p = C18643w0.m90449t0(4);

        /* JADX INFO: renamed from: q */
        public static final String f89785q = C18643w0.m90449t0(5);

        /* JADX INFO: renamed from: r */
        public static final String f89786r = C18643w0.m90449t0(6);

        /* JADX INFO: renamed from: s */
        public static final String f89787s = C18643w0.m90449t0(7);

        /* JADX INFO: renamed from: a */
        public final UUID f89788a;

        /* JADX INFO: renamed from: b */
        @Deprecated
        public final UUID f89789b;

        /* JADX INFO: renamed from: c */
        public final Uri f89790c;

        /* JADX INFO: renamed from: d */
        @Deprecated
        public final AbstractC15348b0<String, String> f89791d;

        /* JADX INFO: renamed from: e */
        public final AbstractC15348b0<String, String> f89792e;

        /* JADX INFO: renamed from: f */
        public final boolean f89793f;

        /* JADX INFO: renamed from: g */
        public final boolean f89794g;

        /* JADX INFO: renamed from: h */
        public final boolean f89795h;

        /* JADX INFO: renamed from: i */
        @Deprecated
        public final AbstractC15407z<Integer> f89796i;

        /* JADX INFO: renamed from: j */
        public final AbstractC15407z<Integer> f89797j;

        /* JADX INFO: renamed from: k */
        public final byte[] f89798k;

        public f(a aVar) {
            C18598a.m90018g((aVar.f89804f && aVar.f89800b == null) ? false : true);
            UUID uuid = (UUID) C18598a.m90016e(aVar.f89799a);
            this.f89788a = uuid;
            this.f89789b = uuid;
            this.f89790c = aVar.f89800b;
            this.f89791d = aVar.f89801c;
            this.f89792e = aVar.f89801c;
            this.f89793f = aVar.f89802d;
            this.f89795h = aVar.f89804f;
            this.f89794g = aVar.f89803e;
            this.f89796i = aVar.f89805g;
            this.f89797j = aVar.f89805g;
            this.f89798k = aVar.f89806h != null ? Arrays.copyOf(aVar.f89806h, aVar.f89806h.length) : null;
        }

        /* JADX INFO: renamed from: b */
        public a m85869b() {
            return new a();
        }

        /* JADX INFO: renamed from: c */
        public byte[] m85870c() {
            byte[] bArr = this.f89798k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f89788a.equals(fVar.f89788a) && Objects.equals(this.f89790c, fVar.f89790c) && Objects.equals(this.f89792e, fVar.f89792e) && this.f89793f == fVar.f89793f && this.f89795h == fVar.f89795h && this.f89794g == fVar.f89794g && this.f89797j.equals(fVar.f89797j) && Arrays.equals(this.f89798k, fVar.f89798k);
        }

        public int hashCode() {
            int iHashCode = this.f89788a.hashCode() * 31;
            Uri uri = this.f89790c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f89792e.hashCode()) * 31) + (this.f89793f ? 1 : 0)) * 31) + (this.f89795h ? 1 : 0)) * 31) + (this.f89794g ? 1 : 0)) * 31) + this.f89797j.hashCode()) * 31) + Arrays.hashCode(this.f89798k);
        }

        /* JADX INFO: renamed from: q2.w$f$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public UUID f89799a;

            /* JADX INFO: renamed from: b */
            public Uri f89800b;

            /* JADX INFO: renamed from: c */
            public AbstractC15348b0<String, String> f89801c;

            /* JADX INFO: renamed from: d */
            public boolean f89802d;

            /* JADX INFO: renamed from: e */
            public boolean f89803e;

            /* JADX INFO: renamed from: f */
            public boolean f89804f;

            /* JADX INFO: renamed from: g */
            public AbstractC15407z<Integer> f89805g;

            /* JADX INFO: renamed from: h */
            public byte[] f89806h;

            public a(f fVar) {
                this.f89799a = fVar.f89788a;
                this.f89800b = fVar.f89790c;
                this.f89801c = fVar.f89792e;
                this.f89802d = fVar.f89793f;
                this.f89803e = fVar.f89794g;
                this.f89804f = fVar.f89795h;
                this.f89805g = fVar.f89797j;
                this.f89806h = fVar.f89798k;
            }

            /* JADX INFO: renamed from: i */
            public f m85879i() {
                return new f(this);
            }

            @Deprecated
            public a() {
                this.f89801c = AbstractC15348b0.m79337p();
                this.f89803e = true;
                this.f89805g = AbstractC15407z.m79719C();
            }
        }
    }

    /* JADX INFO: renamed from: q2.w$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public String f89743a;

        /* JADX INFO: renamed from: b */
        public Uri f89744b;

        /* JADX INFO: renamed from: c */
        public String f89745c;

        /* JADX INFO: renamed from: d */
        public d.a f89746d;

        /* JADX INFO: renamed from: e */
        public f.a f89747e;

        /* JADX INFO: renamed from: f */
        public List<StreamKey> f89748f;

        /* JADX INFO: renamed from: g */
        public String f89749g;

        /* JADX INFO: renamed from: h */
        public AbstractC15407z<k> f89750h;

        /* JADX INFO: renamed from: i */
        public Object f89751i;

        /* JADX INFO: renamed from: j */
        public long f89752j;

        /* JADX INFO: renamed from: k */
        public C17592y f89753k;

        /* JADX INFO: renamed from: l */
        public g.a f89754l;

        /* JADX INFO: renamed from: m */
        public i f89755m;

        public c(C17590w c17590w) {
            this();
            this.f89746d = c17590w.f89740f.m85854a();
            this.f89743a = c17590w.f89735a;
            this.f89753k = c17590w.f89739e;
            this.f89754l = c17590w.f89738d.m85880a();
            this.f89755m = c17590w.f89742h;
            h hVar = c17590w.f89736b;
            if (hVar != null) {
                this.f89749g = hVar.f89835e;
                this.f89745c = hVar.f89832b;
                this.f89744b = hVar.f89831a;
                this.f89748f = hVar.f89834d;
                this.f89750h = hVar.f89836f;
                this.f89751i = hVar.f89838h;
                f fVar = hVar.f89833c;
                this.f89747e = fVar != null ? fVar.m85869b() : new f.a();
                this.f89752j = hVar.f89839i;
            }
        }

        /* JADX INFO: renamed from: a */
        public C17590w m85843a() {
            h hVar;
            C18598a.m90018g(this.f89747e.f89800b == null || this.f89747e.f89799a != null);
            Uri uri = this.f89744b;
            if (uri != null) {
                hVar = new h(uri, this.f89745c, this.f89747e.f89799a != null ? this.f89747e.m85879i() : null, null, this.f89748f, this.f89749g, this.f89750h, this.f89751i, this.f89752j);
            } else {
                hVar = null;
            }
            String str = this.f89743a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarM85862h = this.f89746d.m85862h();
            g gVarM85886f = this.f89754l.m85886f();
            C17592y c17592y = this.f89753k;
            if (c17592y == null) {
                c17592y = C17592y.f89873I;
            }
            return new C17590w(str2, eVarM85862h, hVar, gVarM85886f, c17592y, this.f89755m);
        }

        /* JADX INFO: renamed from: b */
        public c m85844b(d dVar) {
            this.f89746d = dVar.m85854a();
            return this;
        }

        /* JADX INFO: renamed from: c */
        public c m85845c(String str) {
            this.f89749g = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public c m85846d(g gVar) {
            this.f89754l = gVar.m85880a();
            return this;
        }

        /* JADX INFO: renamed from: e */
        public c m85847e(String str) {
            this.f89743a = (String) C18598a.m90016e(str);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public c m85848f(String str) {
            this.f89745c = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public c m85849g(List<StreamKey> list) {
            this.f89748f = (list == null || list.isEmpty()) ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        /* JADX INFO: renamed from: h */
        public c m85850h(List<k> list) {
            this.f89750h = AbstractC15407z.m79735w(list);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public c m85851i(Object obj) {
            this.f89751i = obj;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public c m85852j(Uri uri) {
            this.f89744b = uri;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public c m85853k(String str) {
            return m85852j(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f89746d = new d.a();
            this.f89747e = new f.a();
            this.f89748f = Collections.EMPTY_LIST;
            this.f89750h = AbstractC15407z.m79719C();
            this.f89754l = new g.a();
            this.f89755m = i.f89840d;
            this.f89752j = -9223372036854775807L;
        }
    }
}
