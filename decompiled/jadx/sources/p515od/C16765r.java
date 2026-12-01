package p515od;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: od.r */
/* JADX INFO: loaded from: classes3.dex */
public class C16765r {

    /* JADX INFO: renamed from: g */
    public static final List f87036g = Arrays.asList("MA", "T", "PG", "G");

    /* JADX INFO: renamed from: a */
    public final EnumC16758k f87037a;

    /* JADX INFO: renamed from: b */
    public final int f87038b;

    /* JADX INFO: renamed from: c */
    public final int f87039c;

    /* JADX INFO: renamed from: d */
    public final String f87040d;

    /* JADX INFO: renamed from: e */
    public final List f87041e;

    /* JADX INFO: renamed from: f */
    public final b f87042f;

    /* JADX INFO: renamed from: od.r$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public EnumC16758k f87043a = null;

        /* JADX INFO: renamed from: b */
        public int f87044b = -1;

        /* JADX INFO: renamed from: c */
        public int f87045c = -1;

        /* JADX INFO: renamed from: d */
        public String f87046d = null;

        /* JADX INFO: renamed from: e */
        public final List f87047e = new ArrayList();

        /* JADX INFO: renamed from: f */
        public b f87048f = b.DEFAULT;

        /* JADX INFO: renamed from: a */
        public C16765r m83926a() {
            return new C16765r(this.f87043a, this.f87044b, this.f87045c, this.f87046d, this.f87047e, this.f87048f, null);
        }
    }

    /* JADX INFO: renamed from: od.r$b */
    public enum b {
        DEFAULT(0),
        ENABLED(1),
        DISABLED(2);


        /* JADX INFO: renamed from: a */
        public final int f87053a;

        b(int i10) {
            this.f87053a = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m83927a() {
            return this.f87053a;
        }
    }

    public /* synthetic */ C16765r(EnumC16758k enumC16758k, int i10, int i11, String str, List list, b bVar, byte[] bArr) {
        this.f87037a = enumC16758k;
        this.f87038b = i10;
        this.f87039c = i11;
        this.f87040d = str;
        this.f87041e = list;
        this.f87042f = bVar;
    }

    /* JADX INFO: renamed from: a */
    public String m83920a() {
        String str = this.f87040d;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: b */
    public b m83921b() {
        return this.f87042f;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public int m83922c() {
        return this.f87038b;
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public int m83923d() {
        return this.f87039c;
    }

    /* JADX INFO: renamed from: e */
    public List<String> m83924e() {
        return new ArrayList(this.f87041e);
    }

    /* JADX INFO: renamed from: f */
    public final EnumC16758k m83925f() {
        return this.f87037a;
    }
}
