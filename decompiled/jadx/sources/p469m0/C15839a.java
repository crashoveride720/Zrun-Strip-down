package p469m0;

import com.baidu.p057b.C3582i;
import p614rp.C18248r0;

/* JADX INFO: renamed from: m0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15839a extends AbstractC15843e {

    /* JADX INFO: renamed from: a */
    public final String f84072a;

    /* JADX INFO: renamed from: b */
    public final String f84073b;

    /* JADX INFO: renamed from: c */
    public final String f84074c;

    /* JADX INFO: renamed from: d */
    public final String f84075d;

    /* JADX INFO: renamed from: m0.a$b */
    public static final class b extends AbstractC15843e.a {

        /* JADX INFO: renamed from: a */
        public String f84076a;

        /* JADX INFO: renamed from: b */
        public String f84077b;

        /* JADX INFO: renamed from: c */
        public String f84078c;

        /* JADX INFO: renamed from: d */
        public String f84079d;

        @Override // p469m0.AbstractC15843e.a
        /* JADX INFO: renamed from: a */
        public AbstractC15843e mo80988a() {
            String strConcat = this.f84076a == null ? " glVersion" : "";
            if (this.f84077b == null) {
                strConcat = strConcat.concat(" eglVersion");
            }
            if (this.f84078c == null) {
                strConcat = strConcat.concat(" glExtensions");
            }
            if (this.f84079d == null) {
                strConcat = strConcat.concat(" eglExtensions");
            }
            if (strConcat.isEmpty()) {
                return new C15839a(this.f84076a, this.f84077b, this.f84078c, this.f84079d);
            }
            C18248r0.m88772a("Missing required properties:".concat(strConcat));
            return null;
        }

        @Override // p469m0.AbstractC15843e.a
        /* JADX INFO: renamed from: b */
        public AbstractC15843e.a mo80989b(String str) {
            if (str != null) {
                this.f84079d = str;
                return this;
            }
            C3582i.m15514a("Null eglExtensions");
            return null;
        }

        @Override // p469m0.AbstractC15843e.a
        /* JADX INFO: renamed from: c */
        public AbstractC15843e.a mo80990c(String str) {
            if (str != null) {
                this.f84077b = str;
                return this;
            }
            C3582i.m15514a("Null eglVersion");
            return null;
        }

        @Override // p469m0.AbstractC15843e.a
        /* JADX INFO: renamed from: d */
        public AbstractC15843e.a mo80991d(String str) {
            if (str != null) {
                this.f84078c = str;
                return this;
            }
            C3582i.m15514a("Null glExtensions");
            return null;
        }

        @Override // p469m0.AbstractC15843e.a
        /* JADX INFO: renamed from: e */
        public AbstractC15843e.a mo80992e(String str) {
            if (str != null) {
                this.f84076a = str;
                return this;
            }
            C3582i.m15514a("Null glVersion");
            return null;
        }
    }

    public C15839a(String str, String str2, String str3, String str4) {
        this.f84072a = str;
        this.f84073b = str2;
        this.f84074c = str3;
        this.f84075d = str4;
    }

    @Override // p469m0.AbstractC15843e
    /* JADX INFO: renamed from: b */
    public String mo80984b() {
        return this.f84075d;
    }

    @Override // p469m0.AbstractC15843e
    /* JADX INFO: renamed from: c */
    public String mo80985c() {
        return this.f84073b;
    }

    @Override // p469m0.AbstractC15843e
    /* JADX INFO: renamed from: d */
    public String mo80986d() {
        return this.f84074c;
    }

    @Override // p469m0.AbstractC15843e
    /* JADX INFO: renamed from: e */
    public String mo80987e() {
        return this.f84072a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC15843e) {
            AbstractC15843e abstractC15843e = (AbstractC15843e) obj;
            if (this.f84072a.equals(abstractC15843e.mo80987e()) && this.f84073b.equals(abstractC15843e.mo80985c()) && this.f84074c.equals(abstractC15843e.mo80986d()) && this.f84075d.equals(abstractC15843e.mo80984b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f84072a.hashCode() ^ 1000003) * 1000003) ^ this.f84073b.hashCode()) * 1000003) ^ this.f84074c.hashCode()) * 1000003) ^ this.f84075d.hashCode();
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.f84072a + ", eglVersion=" + this.f84073b + ", glExtensions=" + this.f84074c + ", eglExtensions=" + this.f84075d + "}";
    }
}
