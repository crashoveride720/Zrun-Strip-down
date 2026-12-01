package p640tb;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.offline.StreamKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import kg.AbstractC15348b0;
import kg.AbstractC15407z;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: tb.x1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18863x1 implements InterfaceC18790i {

    /* JADX INFO: renamed from: h */
    public static final C18863x1 f95800h = new c().m91611a();

    /* JADX INFO: renamed from: i */
    public static final InterfaceC18790i.a<C18863x1> f95801i = new InterfaceC18790i.a() { // from class: tb.w1
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18863x1.m91607c(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final String f95802a;

    /* JADX INFO: renamed from: b */
    public final h f95803b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public final i f95804c;

    /* JADX INFO: renamed from: d */
    public final g f95805d;

    /* JADX INFO: renamed from: e */
    public final C18758b2 f95806e;

    /* JADX INFO: renamed from: f */
    public final d f95807f;

    /* JADX INFO: renamed from: g */
    @Deprecated
    public final e f95808g;

    /* JADX INFO: renamed from: tb.x1$b */
    public static final class b {
    }

    /* JADX INFO: renamed from: tb.x1$e */
    @Deprecated
    public static final class e extends d {

        /* JADX INFO: renamed from: h */
        public static final e f95832h = new d.a().m91627g();

        public e(d.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: renamed from: tb.x1$h */
    public static class h {

        /* JADX INFO: renamed from: a */
        public final Uri f95864a;

        /* JADX INFO: renamed from: b */
        public final String f95865b;

        /* JADX INFO: renamed from: c */
        public final f f95866c;

        /* JADX INFO: renamed from: d */
        public final List<StreamKey> f95867d;

        /* JADX INFO: renamed from: e */
        public final String f95868e;

        /* JADX INFO: renamed from: f */
        public final AbstractC15407z<k> f95869f;

        /* JADX INFO: renamed from: g */
        @Deprecated
        public final List<j> f95870g;

        /* JADX INFO: renamed from: h */
        public final Object f95871h;

        public h(Uri uri, String str, f fVar, b bVar, List<StreamKey> list, String str2, AbstractC15407z<k> abstractC15407z, Object obj) {
            this.f95864a = uri;
            this.f95865b = str;
            this.f95866c = fVar;
            this.f95867d = list;
            this.f95868e = str2;
            this.f95869f = abstractC15407z;
            AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
            for (int i10 = 0; i10 < abstractC15407z.size(); i10++) {
                aVarM79731s.mo79454a(abstractC15407z.get(i10).m91654a().m91663i());
            }
            this.f95870g = aVarM79731s.m79747m();
            this.f95871h = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f95864a.equals(hVar.f95864a) && C15703m0.m80620c(this.f95865b, hVar.f95865b) && C15703m0.m80620c(this.f95866c, hVar.f95866c) && C15703m0.m80620c(null, null) && this.f95867d.equals(hVar.f95867d) && C15703m0.m80620c(this.f95868e, hVar.f95868e) && this.f95869f.equals(hVar.f95869f) && C15703m0.m80620c(this.f95871h, hVar.f95871h);
        }

        public int hashCode() {
            int iHashCode = this.f95864a.hashCode() * 31;
            String str = this.f95865b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f95866c;
            int iHashCode3 = (((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 961) + this.f95867d.hashCode()) * 31;
            String str2 = this.f95868e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f95869f.hashCode()) * 31;
            Object obj = this.f95871h;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* JADX INFO: renamed from: tb.x1$i */
    @Deprecated
    public static final class i extends h {
        public i(Uri uri, String str, f fVar, b bVar, List<StreamKey> list, String str2, AbstractC15407z<k> abstractC15407z, Object obj) {
            super(uri, str, fVar, bVar, list, str2, abstractC15407z, obj);
        }
    }

    /* JADX INFO: renamed from: tb.x1$j */
    @Deprecated
    public static final class j extends k {
        public j(k.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: renamed from: tb.x1$k */
    public static class k {

        /* JADX INFO: renamed from: a */
        public final Uri f95872a;

        /* JADX INFO: renamed from: b */
        public final String f95873b;

        /* JADX INFO: renamed from: c */
        public final String f95874c;

        /* JADX INFO: renamed from: d */
        public final int f95875d;

        /* JADX INFO: renamed from: e */
        public final int f95876e;

        /* JADX INFO: renamed from: f */
        public final String f95877f;

        /* JADX INFO: renamed from: g */
        public final String f95878g;

        /* JADX INFO: renamed from: tb.x1$k$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public Uri f95879a;

            /* JADX INFO: renamed from: b */
            public String f95880b;

            /* JADX INFO: renamed from: c */
            public String f95881c;

            /* JADX INFO: renamed from: d */
            public int f95882d;

            /* JADX INFO: renamed from: e */
            public int f95883e;

            /* JADX INFO: renamed from: f */
            public String f95884f;

            /* JADX INFO: renamed from: g */
            public String f95885g;

            public a(k kVar) {
                this.f95879a = kVar.f95872a;
                this.f95880b = kVar.f95873b;
                this.f95881c = kVar.f95874c;
                this.f95882d = kVar.f95875d;
                this.f95883e = kVar.f95876e;
                this.f95884f = kVar.f95877f;
                this.f95885g = kVar.f95878g;
            }

            /* JADX INFO: renamed from: i */
            public final j m91663i() {
                return new j(this);
            }
        }

        public k(a aVar) {
            this.f95872a = aVar.f95879a;
            this.f95873b = aVar.f95880b;
            this.f95874c = aVar.f95881c;
            this.f95875d = aVar.f95882d;
            this.f95876e = aVar.f95883e;
            this.f95877f = aVar.f95884f;
            this.f95878g = aVar.f95885g;
        }

        /* JADX INFO: renamed from: a */
        public a m91654a() {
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
            return this.f95872a.equals(kVar.f95872a) && C15703m0.m80620c(this.f95873b, kVar.f95873b) && C15703m0.m80620c(this.f95874c, kVar.f95874c) && this.f95875d == kVar.f95875d && this.f95876e == kVar.f95876e && C15703m0.m80620c(this.f95877f, kVar.f95877f) && C15703m0.m80620c(this.f95878g, kVar.f95878g);
        }

        public int hashCode() {
            int iHashCode = this.f95872a.hashCode() * 31;
            String str = this.f95873b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f95874c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f95875d) * 31) + this.f95876e) * 31;
            String str3 = this.f95877f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f95878g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    public C18863x1(String str, e eVar, i iVar, g gVar, C18758b2 c18758b2) {
        this.f95802a = str;
        this.f95803b = iVar;
        this.f95804c = iVar;
        this.f95805d = gVar;
        this.f95806e = c18758b2;
        this.f95807f = eVar;
        this.f95808g = eVar;
    }

    /* JADX INFO: renamed from: c */
    public static C18863x1 m91607c(Bundle bundle) {
        String str = (String) C15678a.m80393e(bundle.getString(m91609e(0), ""));
        Bundle bundle2 = bundle.getBundle(m91609e(1));
        g gVar = bundle2 == null ? g.f95852f : (g) g.f95853g.mo76066a(bundle2);
        Bundle bundle3 = bundle.getBundle(m91609e(2));
        C18758b2 c18758b2 = bundle3 == null ? C18758b2.f95212H : (C18758b2) C18758b2.f95213I.mo76066a(bundle3);
        Bundle bundle4 = bundle.getBundle(m91609e(3));
        return new C18863x1(str, bundle4 == null ? e.f95832h : (e) d.f95821g.mo76066a(bundle4), null, gVar, c18758b2);
    }

    /* JADX INFO: renamed from: d */
    public static C18863x1 m91608d(Uri uri) {
        return new c().m91617g(uri).m91611a();
    }

    /* JADX INFO: renamed from: e */
    private static String m91609e(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: b */
    public c m91610b() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18863x1)) {
            return false;
        }
        C18863x1 c18863x1 = (C18863x1) obj;
        return C15703m0.m80620c(this.f95802a, c18863x1.f95802a) && this.f95807f.equals(c18863x1.f95807f) && C15703m0.m80620c(this.f95803b, c18863x1.f95803b) && C15703m0.m80620c(this.f95805d, c18863x1.f95805d) && C15703m0.m80620c(this.f95806e, c18863x1.f95806e);
    }

    public int hashCode() {
        int iHashCode = this.f95802a.hashCode() * 31;
        h hVar = this.f95803b;
        return ((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f95805d.hashCode()) * 31) + this.f95807f.hashCode()) * 31) + this.f95806e.hashCode();
    }

    /* JADX INFO: renamed from: tb.x1$d */
    public static class d implements InterfaceC18790i {

        /* JADX INFO: renamed from: f */
        public static final d f95820f = new a().m91626f();

        /* JADX INFO: renamed from: g */
        public static final InterfaceC18790i.a<e> f95821g = new InterfaceC18790i.a() { // from class: tb.y1
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return new C18863x1.d.a().m91631k(bundle.getLong(C18863x1.d.m91619c(0), 0L)).m91628h(bundle.getLong(C18863x1.d.m91619c(1), Long.MIN_VALUE)).m91630j(bundle.getBoolean(C18863x1.d.m91619c(2), false)).m91629i(bundle.getBoolean(C18863x1.d.m91619c(3), false)).m91632l(bundle.getBoolean(C18863x1.d.m91619c(4), false)).m91627g();
            }
        };

        /* JADX INFO: renamed from: a */
        public final long f95822a;

        /* JADX INFO: renamed from: b */
        public final long f95823b;

        /* JADX INFO: renamed from: c */
        public final boolean f95824c;

        /* JADX INFO: renamed from: d */
        public final boolean f95825d;

        /* JADX INFO: renamed from: e */
        public final boolean f95826e;

        public d(a aVar) {
            this.f95822a = aVar.f95827a;
            this.f95823b = aVar.f95828b;
            this.f95824c = aVar.f95829c;
            this.f95825d = aVar.f95830d;
            this.f95826e = aVar.f95831e;
        }

        /* JADX INFO: renamed from: c */
        private static String m91619c(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: renamed from: b */
        public a m91620b() {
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
            return this.f95822a == dVar.f95822a && this.f95823b == dVar.f95823b && this.f95824c == dVar.f95824c && this.f95825d == dVar.f95825d && this.f95826e == dVar.f95826e;
        }

        public int hashCode() {
            long j10 = this.f95822a;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f95823b;
            return ((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f95824c ? 1 : 0)) * 31) + (this.f95825d ? 1 : 0)) * 31) + (this.f95826e ? 1 : 0);
        }

        /* JADX INFO: renamed from: tb.x1$d$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public long f95827a;

            /* JADX INFO: renamed from: b */
            public long f95828b;

            /* JADX INFO: renamed from: c */
            public boolean f95829c;

            /* JADX INFO: renamed from: d */
            public boolean f95830d;

            /* JADX INFO: renamed from: e */
            public boolean f95831e;

            public a(d dVar) {
                this.f95827a = dVar.f95822a;
                this.f95828b = dVar.f95823b;
                this.f95829c = dVar.f95824c;
                this.f95830d = dVar.f95825d;
                this.f95831e = dVar.f95826e;
            }

            /* JADX INFO: renamed from: f */
            public d m91626f() {
                return m91627g();
            }

            @Deprecated
            /* JADX INFO: renamed from: g */
            public e m91627g() {
                return new e(this);
            }

            /* JADX INFO: renamed from: h */
            public a m91628h(long j10) {
                C15678a.m80389a(j10 == Long.MIN_VALUE || j10 >= 0);
                this.f95828b = j10;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public a m91629i(boolean z10) {
                this.f95830d = z10;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public a m91630j(boolean z10) {
                this.f95829c = z10;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public a m91631k(long j10) {
                C15678a.m80389a(j10 >= 0);
                this.f95827a = j10;
                return this;
            }

            /* JADX INFO: renamed from: l */
            public a m91632l(boolean z10) {
                this.f95831e = z10;
                return this;
            }

            public a() {
                this.f95828b = Long.MIN_VALUE;
            }
        }
    }

    /* JADX INFO: renamed from: tb.x1$g */
    public static final class g implements InterfaceC18790i {

        /* JADX INFO: renamed from: f */
        public static final g f95852f = new a().m91653f();

        /* JADX INFO: renamed from: g */
        public static final InterfaceC18790i.a<g> f95853g = new InterfaceC18790i.a() { // from class: tb.z1
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return C18863x1.g.m91645a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final long f95854a;

        /* JADX INFO: renamed from: b */
        public final long f95855b;

        /* JADX INFO: renamed from: c */
        public final long f95856c;

        /* JADX INFO: renamed from: d */
        public final float f95857d;

        /* JADX INFO: renamed from: e */
        public final float f95858e;

        public g(a aVar) {
            this(aVar.f95859a, aVar.f95860b, aVar.f95861c, aVar.f95862d, aVar.f95863e);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ g m91645a(Bundle bundle) {
            return new g(bundle.getLong(m91646c(0), -9223372036854775807L), bundle.getLong(m91646c(1), -9223372036854775807L), bundle.getLong(m91646c(2), -9223372036854775807L), bundle.getFloat(m91646c(3), -3.4028235E38f), bundle.getFloat(m91646c(4), -3.4028235E38f));
        }

        /* JADX INFO: renamed from: c */
        private static String m91646c(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: renamed from: b */
        public a m91647b() {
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
            return this.f95854a == gVar.f95854a && this.f95855b == gVar.f95855b && this.f95856c == gVar.f95856c && this.f95857d == gVar.f95857d && this.f95858e == gVar.f95858e;
        }

        public int hashCode() {
            long j10 = this.f95854a;
            long j11 = this.f95855b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f95856c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f95857d;
            int iFloatToIntBits = (i11 + (f10 != LlmConfig.TEMPERATURE_MIN ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f95858e;
            return iFloatToIntBits + (f11 != LlmConfig.TEMPERATURE_MIN ? Float.floatToIntBits(f11) : 0);
        }

        /* JADX INFO: renamed from: tb.x1$g$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public long f95859a;

            /* JADX INFO: renamed from: b */
            public long f95860b;

            /* JADX INFO: renamed from: c */
            public long f95861c;

            /* JADX INFO: renamed from: d */
            public float f95862d;

            /* JADX INFO: renamed from: e */
            public float f95863e;

            public a(g gVar) {
                this.f95859a = gVar.f95854a;
                this.f95860b = gVar.f95855b;
                this.f95861c = gVar.f95856c;
                this.f95862d = gVar.f95857d;
                this.f95863e = gVar.f95858e;
            }

            /* JADX INFO: renamed from: f */
            public g m91653f() {
                return new g(this);
            }

            public a() {
                this.f95859a = -9223372036854775807L;
                this.f95860b = -9223372036854775807L;
                this.f95861c = -9223372036854775807L;
                this.f95862d = -3.4028235E38f;
                this.f95863e = -3.4028235E38f;
            }
        }

        @Deprecated
        public g(long j10, long j11, long j12, float f10, float f11) {
            this.f95854a = j10;
            this.f95855b = j11;
            this.f95856c = j12;
            this.f95857d = f10;
            this.f95858e = f11;
        }
    }

    /* JADX INFO: renamed from: tb.x1$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final UUID f95833a;

        /* JADX INFO: renamed from: b */
        @Deprecated
        public final UUID f95834b;

        /* JADX INFO: renamed from: c */
        public final Uri f95835c;

        /* JADX INFO: renamed from: d */
        @Deprecated
        public final AbstractC15348b0<String, String> f95836d;

        /* JADX INFO: renamed from: e */
        public final AbstractC15348b0<String, String> f95837e;

        /* JADX INFO: renamed from: f */
        public final boolean f95838f;

        /* JADX INFO: renamed from: g */
        public final boolean f95839g;

        /* JADX INFO: renamed from: h */
        public final boolean f95840h;

        /* JADX INFO: renamed from: i */
        @Deprecated
        public final AbstractC15407z<Integer> f95841i;

        /* JADX INFO: renamed from: j */
        public final AbstractC15407z<Integer> f95842j;

        /* JADX INFO: renamed from: k */
        public final byte[] f95843k;

        public f(a aVar) {
            C15678a.m80394f((aVar.f95849f && aVar.f95845b == null) ? false : true);
            UUID uuid = (UUID) C15678a.m80393e(aVar.f95844a);
            this.f95833a = uuid;
            this.f95834b = uuid;
            this.f95835c = aVar.f95845b;
            this.f95836d = aVar.f95846c;
            this.f95837e = aVar.f95846c;
            this.f95838f = aVar.f95847d;
            this.f95840h = aVar.f95849f;
            this.f95839g = aVar.f95848e;
            this.f95841i = aVar.f95850g;
            this.f95842j = aVar.f95850g;
            this.f95843k = aVar.f95851h != null ? Arrays.copyOf(aVar.f95851h, aVar.f95851h.length) : null;
        }

        /* JADX INFO: renamed from: b */
        public a m91634b() {
            return new a();
        }

        /* JADX INFO: renamed from: c */
        public byte[] m91635c() {
            byte[] bArr = this.f95843k;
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
            return this.f95833a.equals(fVar.f95833a) && C15703m0.m80620c(this.f95835c, fVar.f95835c) && C15703m0.m80620c(this.f95837e, fVar.f95837e) && this.f95838f == fVar.f95838f && this.f95840h == fVar.f95840h && this.f95839g == fVar.f95839g && this.f95842j.equals(fVar.f95842j) && Arrays.equals(this.f95843k, fVar.f95843k);
        }

        public int hashCode() {
            int iHashCode = this.f95833a.hashCode() * 31;
            Uri uri = this.f95835c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f95837e.hashCode()) * 31) + (this.f95838f ? 1 : 0)) * 31) + (this.f95840h ? 1 : 0)) * 31) + (this.f95839g ? 1 : 0)) * 31) + this.f95842j.hashCode()) * 31) + Arrays.hashCode(this.f95843k);
        }

        /* JADX INFO: renamed from: tb.x1$f$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public UUID f95844a;

            /* JADX INFO: renamed from: b */
            public Uri f95845b;

            /* JADX INFO: renamed from: c */
            public AbstractC15348b0<String, String> f95846c;

            /* JADX INFO: renamed from: d */
            public boolean f95847d;

            /* JADX INFO: renamed from: e */
            public boolean f95848e;

            /* JADX INFO: renamed from: f */
            public boolean f95849f;

            /* JADX INFO: renamed from: g */
            public AbstractC15407z<Integer> f95850g;

            /* JADX INFO: renamed from: h */
            public byte[] f95851h;

            public a(f fVar) {
                this.f95844a = fVar.f95833a;
                this.f95845b = fVar.f95835c;
                this.f95846c = fVar.f95837e;
                this.f95847d = fVar.f95838f;
                this.f95848e = fVar.f95839g;
                this.f95849f = fVar.f95840h;
                this.f95850g = fVar.f95842j;
                this.f95851h = fVar.f95843k;
            }

            /* JADX INFO: renamed from: i */
            public f m91644i() {
                return new f(this);
            }

            @Deprecated
            public a() {
                this.f95846c = AbstractC15348b0.m79337p();
                this.f95850g = AbstractC15407z.m79719C();
            }
        }
    }

    /* JADX INFO: renamed from: tb.x1$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public String f95809a;

        /* JADX INFO: renamed from: b */
        public Uri f95810b;

        /* JADX INFO: renamed from: c */
        public String f95811c;

        /* JADX INFO: renamed from: d */
        public d.a f95812d;

        /* JADX INFO: renamed from: e */
        public f.a f95813e;

        /* JADX INFO: renamed from: f */
        public List<StreamKey> f95814f;

        /* JADX INFO: renamed from: g */
        public String f95815g;

        /* JADX INFO: renamed from: h */
        public AbstractC15407z<k> f95816h;

        /* JADX INFO: renamed from: i */
        public Object f95817i;

        /* JADX INFO: renamed from: j */
        public C18758b2 f95818j;

        /* JADX INFO: renamed from: k */
        public g.a f95819k;

        public c(C18863x1 c18863x1) {
            this();
            this.f95812d = c18863x1.f95807f.m91620b();
            this.f95809a = c18863x1.f95802a;
            this.f95818j = c18863x1.f95806e;
            this.f95819k = c18863x1.f95805d.m91647b();
            h hVar = c18863x1.f95803b;
            if (hVar != null) {
                this.f95815g = hVar.f95868e;
                this.f95811c = hVar.f95865b;
                this.f95810b = hVar.f95864a;
                this.f95814f = hVar.f95867d;
                this.f95816h = hVar.f95869f;
                this.f95817i = hVar.f95871h;
                f fVar = hVar.f95866c;
                this.f95813e = fVar != null ? fVar.m91634b() : new f.a();
            }
        }

        /* JADX INFO: renamed from: a */
        public C18863x1 m91611a() {
            i iVar;
            C15678a.m80394f(this.f95813e.f95845b == null || this.f95813e.f95844a != null);
            Uri uri = this.f95810b;
            if (uri != null) {
                iVar = new i(uri, this.f95811c, this.f95813e.f95844a != null ? this.f95813e.m91644i() : null, null, this.f95814f, this.f95815g, this.f95816h, this.f95817i);
            } else {
                iVar = null;
            }
            String str = this.f95809a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarM91627g = this.f95812d.m91627g();
            g gVarM91653f = this.f95819k.m91653f();
            C18758b2 c18758b2 = this.f95818j;
            if (c18758b2 == null) {
                c18758b2 = C18758b2.f95212H;
            }
            return new C18863x1(str2, eVarM91627g, iVar, gVarM91653f, c18758b2);
        }

        /* JADX INFO: renamed from: b */
        public c m91612b(String str) {
            this.f95815g = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public c m91613c(String str) {
            this.f95809a = (String) C15678a.m80393e(str);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public c m91614d(String str) {
            this.f95811c = str;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public c m91615e(List<StreamKey> list) {
            this.f95814f = (list == null || list.isEmpty()) ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        /* JADX INFO: renamed from: f */
        public c m91616f(Object obj) {
            this.f95817i = obj;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public c m91617g(Uri uri) {
            this.f95810b = uri;
            return this;
        }

        public c() {
            this.f95812d = new d.a();
            this.f95813e = new f.a();
            this.f95814f = Collections.EMPTY_LIST;
            this.f95816h = AbstractC15407z.m79719C();
            this.f95819k = new g.a();
        }
    }
}
