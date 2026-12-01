package p603rc;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p438kd.InterfaceC15314l;
import p655ub.C19027o1;
import p754yb.C20603v;
import p754yb.InterfaceC20591j;

/* JADX INFO: renamed from: rc.y */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC18090y {

    /* JADX INFO: renamed from: rc.y$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC18090y mo88103a(C19027o1 c19027o1);
    }

    /* JADX INFO: renamed from: a */
    void mo88001a(long j10, long j11);

    /* JADX INFO: renamed from: b */
    void mo88002b();

    /* JADX INFO: renamed from: c */
    long mo88003c();

    /* JADX INFO: renamed from: d */
    void mo88004d(InterfaceC15314l interfaceC15314l, Uri uri, Map<String, List<String>> map, long j10, long j11, InterfaceC20591j interfaceC20591j) throws IOException;

    /* JADX INFO: renamed from: e */
    int mo88005e(C20603v c20603v) throws IOException;

    void release();
}
