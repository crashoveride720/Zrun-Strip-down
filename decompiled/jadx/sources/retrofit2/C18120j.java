package retrofit2;

import java.util.Objects;

/* JADX INFO: renamed from: retrofit2.j */
/* JADX INFO: loaded from: classes6.dex */
public class C18120j extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final int f93049a;

    /* JADX INFO: renamed from: b */
    public final String f93050b;

    /* JADX INFO: renamed from: c */
    public final transient C18132v<?> f93051c;

    public C18120j(C18132v<?> c18132v) {
        super(m88319a(c18132v));
        this.f93049a = c18132v.m88388b();
        this.f93050b = c18132v.m88390e();
        this.f93051c = c18132v;
    }

    /* JADX INFO: renamed from: a */
    public static String m88319a(C18132v<?> c18132v) {
        Objects.requireNonNull(c18132v, "response == null");
        return "HTTP " + c18132v.m88388b() + " " + c18132v.m88390e();
    }
}
