package ma;

import okhttp3.MediaType;

/* JADX INFO: renamed from: ma.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C15936c {

    /* JADX INFO: renamed from: a */
    public static final C15936c f84447a = new C15936c();

    /* JADX INFO: renamed from: b */
    public static final MediaType f84448b;

    /* JADX INFO: renamed from: c */
    public static final MediaType f84449c;

    /* JADX INFO: renamed from: d */
    public static final MediaType f84450d;

    /* JADX INFO: renamed from: e */
    public static final MediaType f84451e;

    /* JADX INFO: renamed from: f */
    public static final MediaType f84452f;

    /* JADX INFO: renamed from: g */
    public static final MediaType f84453g;

    /* JADX INFO: renamed from: h */
    public static final MediaType f84454h;

    /* JADX INFO: renamed from: i */
    public static final MediaType f84455i;

    /* JADX INFO: renamed from: j */
    public static final MediaType f84456j;

    /* JADX INFO: renamed from: k */
    public static final MediaType f84457k;

    /* JADX INFO: renamed from: l */
    public static final MediaType f84458l;

    /* JADX INFO: renamed from: m */
    public static final MediaType f84459m;

    static {
        MediaType.Companion companion = MediaType.Companion;
        f84448b = companion.get("image/*");
        f84449c = companion.get("image/gif");
        f84450d = companion.get("image/jpeg");
        f84451e = companion.get("image/png");
        f84452f = companion.get("video/mpeg");
        f84453g = companion.get("text/plain");
        f84454h = companion.get("application/json; charset=utf-8");
        f84455i = companion.get("application/xml");
        f84456j = companion.get("text/html");
        f84457k = companion.get("multipart/form-data");
        f84458l = companion.get("application/octet-stream");
        f84459m = companion.get("application/x-www-form-urlencoded");
    }

    /* JADX INFO: renamed from: a */
    public final MediaType m81418a() {
        return f84457k;
    }

    /* JADX INFO: renamed from: b */
    public final MediaType m81419b() {
        return f84454h;
    }

    /* JADX INFO: renamed from: c */
    public final MediaType m81420c() {
        return f84458l;
    }
}
