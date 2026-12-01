package p025b3;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p671v2.C19189m;

/* JADX INFO: renamed from: b3.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1499n0 extends IOException {

    /* JADX INFO: renamed from: a */
    public final C19189m f6961a;

    /* JADX INFO: renamed from: b */
    public final Uri f6962b;

    /* JADX INFO: renamed from: c */
    public final Map<String, List<String>> f6963c;

    /* JADX INFO: renamed from: d */
    public final long f6964d;

    public C1499n0(C19189m c19189m, Uri uri, Map<String, List<String>> map, long j10, Throwable th2) {
        super(th2);
        this.f6961a = c19189m;
        this.f6962b = uri;
        this.f6963c = map;
        this.f6964d = j10;
    }
}
