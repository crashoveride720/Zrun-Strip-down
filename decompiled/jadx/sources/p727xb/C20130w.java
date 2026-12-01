package p727xb;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p438kd.C15321r;

/* JADX INFO: renamed from: xb.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C20130w extends IOException {

    /* JADX INFO: renamed from: a */
    public final C15321r f99746a;

    /* JADX INFO: renamed from: b */
    public final Uri f99747b;

    /* JADX INFO: renamed from: c */
    public final Map<String, List<String>> f99748c;

    /* JADX INFO: renamed from: d */
    public final long f99749d;

    public C20130w(C15321r c15321r, Uri uri, Map<String, List<String>> map, long j10, Throwable th2) {
        super(th2);
        this.f99746a = c15321r;
        this.f99747b = uri;
        this.f99748c = map;
        this.f99749d = j10;
    }
}
