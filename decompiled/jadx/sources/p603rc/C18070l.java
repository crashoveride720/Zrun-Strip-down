package p603rc;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import p438kd.C15321r;

/* JADX INFO: renamed from: rc.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C18070l {

    /* JADX INFO: renamed from: h */
    public static final AtomicLong f92903h = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final long f92904a;

    /* JADX INFO: renamed from: b */
    public final C15321r f92905b;

    /* JADX INFO: renamed from: c */
    public final Uri f92906c;

    /* JADX INFO: renamed from: d */
    public final Map<String, List<String>> f92907d;

    /* JADX INFO: renamed from: e */
    public final long f92908e;

    /* JADX INFO: renamed from: f */
    public final long f92909f;

    /* JADX INFO: renamed from: g */
    public final long f92910g;

    public C18070l(long j10, C15321r c15321r, Uri uri, Map<String, List<String>> map, long j11, long j12, long j13) {
        this.f92904a = j10;
        this.f92905b = c15321r;
        this.f92906c = uri;
        this.f92907d = map;
        this.f92908e = j11;
        this.f92909f = j12;
        this.f92910g = j13;
    }

    /* JADX INFO: renamed from: a */
    public static long m88185a() {
        return f92903h.getAndIncrement();
    }

    public C18070l(long j10, C15321r c15321r, long j11) {
        this(j10, c15321r, c15321r.f82795a, Collections.EMPTY_MAP, j11, 0L, 0L);
    }
}
