package p022b0;

import com.baidu.p057b.C3582i;
import java.util.List;
import p614rp.C18248r0;
import p742y.C20286d0;

/* JADX INFO: renamed from: b0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1371h extends C1398n2.f {

    /* JADX INFO: renamed from: a */
    public final AbstractC1440y0 f6324a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC1440y0> f6325b;

    /* JADX INFO: renamed from: c */
    public final String f6326c;

    /* JADX INFO: renamed from: d */
    public final int f6327d;

    /* JADX INFO: renamed from: e */
    public final int f6328e;

    /* JADX INFO: renamed from: f */
    public final C20286d0 f6329f;

    /* JADX INFO: renamed from: b0.h$b */
    public static final class b extends C1398n2.f.a {

        /* JADX INFO: renamed from: a */
        public AbstractC1440y0 f6330a;

        /* JADX INFO: renamed from: b */
        public List<AbstractC1440y0> f6331b;

        /* JADX INFO: renamed from: c */
        public String f6332c;

        /* JADX INFO: renamed from: d */
        public Integer f6333d;

        /* JADX INFO: renamed from: e */
        public Integer f6334e;

        /* JADX INFO: renamed from: f */
        public C20286d0 f6335f;

        @Override // p022b0.C1398n2.f.a
        /* JADX INFO: renamed from: a */
        public C1398n2.f mo7318a() {
            String strConcat = this.f6330a == null ? " surface" : "";
            if (this.f6331b == null) {
                strConcat = strConcat.concat(" sharedSurfaces");
            }
            if (this.f6333d == null) {
                strConcat = strConcat.concat(" mirrorMode");
            }
            if (this.f6334e == null) {
                strConcat = strConcat.concat(" surfaceGroupId");
            }
            if (this.f6335f == null) {
                strConcat = strConcat.concat(" dynamicRange");
            }
            if (strConcat.isEmpty()) {
                return new C1371h(this.f6330a, this.f6331b, this.f6332c, this.f6333d.intValue(), this.f6334e.intValue(), this.f6335f);
            }
            C18248r0.m88772a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // p022b0.C1398n2.f.a
        /* JADX INFO: renamed from: b */
        public C1398n2.f.a mo7319b(C20286d0 c20286d0) {
            if (c20286d0 != null) {
                this.f6335f = c20286d0;
                return this;
            }
            C3582i.m15514a("Null dynamicRange");
            return null;
        }

        @Override // p022b0.C1398n2.f.a
        /* JADX INFO: renamed from: c */
        public C1398n2.f.a mo7320c(int i10) {
            this.f6333d = Integer.valueOf(i10);
            return this;
        }

        @Override // p022b0.C1398n2.f.a
        /* JADX INFO: renamed from: d */
        public C1398n2.f.a mo7321d(String str) {
            this.f6332c = str;
            return this;
        }

        @Override // p022b0.C1398n2.f.a
        /* JADX INFO: renamed from: e */
        public C1398n2.f.a mo7322e(List<AbstractC1440y0> list) {
            if (list != null) {
                this.f6331b = list;
                return this;
            }
            C3582i.m15514a("Null sharedSurfaces");
            return null;
        }

        @Override // p022b0.C1398n2.f.a
        /* JADX INFO: renamed from: f */
        public C1398n2.f.a mo7323f(int i10) {
            this.f6334e = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public C1398n2.f.a m7324g(AbstractC1440y0 abstractC1440y0) {
            if (abstractC1440y0 != null) {
                this.f6330a = abstractC1440y0;
                return this;
            }
            C3582i.m15514a("Null surface");
            return null;
        }
    }

    public C1371h(AbstractC1440y0 abstractC1440y0, List<AbstractC1440y0> list, String str, int i10, int i11, C20286d0 c20286d0) {
        this.f6324a = abstractC1440y0;
        this.f6325b = list;
        this.f6326c = str;
        this.f6327d = i10;
        this.f6328e = i11;
        this.f6329f = c20286d0;
    }

    @Override // p022b0.C1398n2.f
    /* JADX INFO: renamed from: b */
    public C20286d0 mo7312b() {
        return this.f6329f;
    }

    @Override // p022b0.C1398n2.f
    /* JADX INFO: renamed from: c */
    public int mo7313c() {
        return this.f6327d;
    }

    @Override // p022b0.C1398n2.f
    /* JADX INFO: renamed from: d */
    public String mo7314d() {
        return this.f6326c;
    }

    @Override // p022b0.C1398n2.f
    /* JADX INFO: renamed from: e */
    public List<AbstractC1440y0> mo7315e() {
        return this.f6325b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1398n2.f) {
            C1398n2.f fVar = (C1398n2.f) obj;
            if (this.f6324a.equals(fVar.mo7316f()) && this.f6325b.equals(fVar.mo7315e()) && ((str = this.f6326c) != null ? str.equals(fVar.mo7314d()) : fVar.mo7314d() == null) && this.f6327d == fVar.mo7313c() && this.f6328e == fVar.mo7317g() && this.f6329f.equals(fVar.mo7312b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p022b0.C1398n2.f
    /* JADX INFO: renamed from: f */
    public AbstractC1440y0 mo7316f() {
        return this.f6324a;
    }

    @Override // p022b0.C1398n2.f
    /* JADX INFO: renamed from: g */
    public int mo7317g() {
        return this.f6328e;
    }

    public int hashCode() {
        int iHashCode = (((this.f6324a.hashCode() ^ 1000003) * 1000003) ^ this.f6325b.hashCode()) * 1000003;
        String str = this.f6326c;
        return ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f6327d) * 1000003) ^ this.f6328e) * 1000003) ^ this.f6329f.hashCode();
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f6324a + ", sharedSurfaces=" + this.f6325b + ", physicalCameraId=" + this.f6326c + ", mirrorMode=" + this.f6327d + ", surfaceGroupId=" + this.f6328e + ", dynamicRange=" + this.f6329f + "}";
    }
}
