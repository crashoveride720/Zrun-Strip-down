package p321f3;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import p671v2.C19189m;

/* JADX INFO: renamed from: f3.x */
/* JADX INFO: loaded from: classes.dex */
public final class C13556x {

    /* JADX INFO: renamed from: h */
    public static final AtomicLong f75922h = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final long f75923a;

    /* JADX INFO: renamed from: b */
    public final C19189m f75924b;

    /* JADX INFO: renamed from: c */
    public final Uri f75925c;

    /* JADX INFO: renamed from: d */
    public final Map<String, List<String>> f75926d;

    /* JADX INFO: renamed from: e */
    public final long f75927e;

    /* JADX INFO: renamed from: f */
    public final long f75928f;

    /* JADX INFO: renamed from: g */
    public final long f75929g;

    public C13556x(long j10, C19189m c19189m, Uri uri, Map<String, List<String>> map, long j11, long j12, long j13) {
        this.f75923a = j10;
        this.f75924b = c19189m;
        this.f75925c = uri;
        this.f75926d = map;
        this.f75927e = j11;
        this.f75928f = j12;
        this.f75929g = j13;
    }

    /* JADX INFO: renamed from: a */
    public static long m72555a() {
        return f75922h.getAndIncrement();
    }

    public C13556x(long j10, C19189m c19189m, long j11) {
        this(j10, c19189m, c19189m.f97022a, Collections.EMPTY_MAP, j11, 0L, 0L);
    }
}
