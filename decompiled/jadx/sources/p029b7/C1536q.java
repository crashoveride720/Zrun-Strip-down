package p029b7;

import android.content.Context;
import kotlin.jvm.internal.C15526s;
import p045c7.C2144i;
import p045c7.EnumC2138c;
import p045c7.EnumC2141f;
import p490n6.C16418l;
import p614rp.AbstractC18249s;

/* JADX INFO: renamed from: b7.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1536q {

    /* JADX INFO: renamed from: a */
    public final Context f7117a;

    /* JADX INFO: renamed from: b */
    public final C2144i f7118b;

    /* JADX INFO: renamed from: c */
    public final EnumC2141f f7119c;

    /* JADX INFO: renamed from: d */
    public final EnumC2138c f7120d;

    /* JADX INFO: renamed from: e */
    public final String f7121e;

    /* JADX INFO: renamed from: f */
    public final AbstractC18249s f7122f;

    /* JADX INFO: renamed from: g */
    public final EnumC1522c f7123g;

    /* JADX INFO: renamed from: h */
    public final EnumC1522c f7124h;

    /* JADX INFO: renamed from: i */
    public final EnumC1522c f7125i;

    /* JADX INFO: renamed from: j */
    public final C16418l f7126j;

    public C1536q(Context context, C2144i c2144i, EnumC2141f enumC2141f, EnumC2138c enumC2138c, String str, AbstractC18249s abstractC18249s, EnumC1522c enumC1522c, EnumC1522c enumC1522c2, EnumC1522c enumC1522c3, C16418l c16418l) {
        this.f7117a = context;
        this.f7118b = c2144i;
        this.f7119c = enumC2141f;
        this.f7120d = enumC2138c;
        this.f7121e = str;
        this.f7122f = abstractC18249s;
        this.f7123g = enumC1522c;
        this.f7124h = enumC1522c2;
        this.f7125i = enumC1522c3;
        this.f7126j = c16418l;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C1536q m8119b(C1536q c1536q, Context context, C2144i c2144i, EnumC2141f enumC2141f, EnumC2138c enumC2138c, String str, AbstractC18249s abstractC18249s, EnumC1522c enumC1522c, EnumC1522c enumC1522c2, EnumC1522c enumC1522c3, C16418l c16418l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = c1536q.f7117a;
        }
        if ((i10 & 2) != 0) {
            c2144i = c1536q.f7118b;
        }
        if ((i10 & 4) != 0) {
            enumC2141f = c1536q.f7119c;
        }
        if ((i10 & 8) != 0) {
            enumC2138c = c1536q.f7120d;
        }
        if ((i10 & 16) != 0) {
            str = c1536q.f7121e;
        }
        if ((i10 & 32) != 0) {
            abstractC18249s = c1536q.f7122f;
        }
        if ((i10 & 64) != 0) {
            enumC1522c = c1536q.f7123g;
        }
        if ((i10 & 128) != 0) {
            enumC1522c2 = c1536q.f7124h;
        }
        if ((i10 & 256) != 0) {
            enumC1522c3 = c1536q.f7125i;
        }
        if ((i10 & 512) != 0) {
            c16418l = c1536q.f7126j;
        }
        EnumC1522c enumC1522c4 = enumC1522c3;
        C16418l c16418l2 = c16418l;
        EnumC1522c enumC1522c5 = enumC1522c;
        EnumC1522c enumC1522c6 = enumC1522c2;
        String str2 = str;
        AbstractC18249s abstractC18249s2 = abstractC18249s;
        return c1536q.m8120a(context, c2144i, enumC2141f, enumC2138c, str2, abstractC18249s2, enumC1522c5, enumC1522c6, enumC1522c4, c16418l2);
    }

    /* JADX INFO: renamed from: a */
    public final C1536q m8120a(Context context, C2144i c2144i, EnumC2141f enumC2141f, EnumC2138c enumC2138c, String str, AbstractC18249s abstractC18249s, EnumC1522c enumC1522c, EnumC1522c enumC1522c2, EnumC1522c enumC1522c3, C16418l c16418l) {
        return new C1536q(context, c2144i, enumC2141f, enumC2138c, str, abstractC18249s, enumC1522c, enumC1522c2, enumC1522c3, c16418l);
    }

    /* JADX INFO: renamed from: c */
    public final Context m8121c() {
        return this.f7117a;
    }

    /* JADX INFO: renamed from: d */
    public final String m8122d() {
        return this.f7121e;
    }

    /* JADX INFO: renamed from: e */
    public final EnumC1522c m8123e() {
        return this.f7124h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1536q)) {
            return false;
        }
        C1536q c1536q = (C1536q) obj;
        return C15526s.m79938b(this.f7117a, c1536q.f7117a) && C15526s.m79938b(this.f7118b, c1536q.f7118b) && this.f7119c == c1536q.f7119c && this.f7120d == c1536q.f7120d && C15526s.m79938b(this.f7121e, c1536q.f7121e) && C15526s.m79938b(this.f7122f, c1536q.f7122f) && this.f7123g == c1536q.f7123g && this.f7124h == c1536q.f7124h && this.f7125i == c1536q.f7125i && C15526s.m79938b(this.f7126j, c1536q.f7126j);
    }

    /* JADX INFO: renamed from: f */
    public final C16418l m8124f() {
        return this.f7126j;
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC18249s m8125g() {
        return this.f7122f;
    }

    /* JADX INFO: renamed from: h */
    public final EnumC1522c m8126h() {
        return this.f7125i;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f7117a.hashCode() * 31) + this.f7118b.hashCode()) * 31) + this.f7119c.hashCode()) * 31) + this.f7120d.hashCode()) * 31;
        String str = this.f7121e;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f7122f.hashCode()) * 31) + this.f7123g.hashCode()) * 31) + this.f7124h.hashCode()) * 31) + this.f7125i.hashCode()) * 31) + this.f7126j.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final EnumC2138c m8127i() {
        return this.f7120d;
    }

    /* JADX INFO: renamed from: j */
    public final EnumC2141f m8128j() {
        return this.f7119c;
    }

    /* JADX INFO: renamed from: k */
    public final C2144i m8129k() {
        return this.f7118b;
    }

    public String toString() {
        return "Options(context=" + this.f7117a + ", size=" + this.f7118b + ", scale=" + this.f7119c + ", precision=" + this.f7120d + ", diskCacheKey=" + this.f7121e + ", fileSystem=" + this.f7122f + ", memoryCachePolicy=" + this.f7123g + ", diskCachePolicy=" + this.f7124h + ", networkCachePolicy=" + this.f7125i + ", extras=" + this.f7126j + ')';
    }
}
