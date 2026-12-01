package p671v2;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p567q2.InterfaceC17566j;

/* JADX INFO: renamed from: v2.f */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC19182f extends InterfaceC17566j {

    /* JADX INFO: renamed from: v2.f$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC19182f mo92679a();
    }

    /* JADX INFO: renamed from: c */
    default Map<String, List<String>> mo72530c() {
        return Collections.EMPTY_MAP;
    }

    void close() throws IOException;

    Uri getUri();

    /* JADX INFO: renamed from: l */
    long mo72531l(C19189m c19189m) throws IOException;

    /* JADX INFO: renamed from: n */
    void mo72532n(InterfaceC19176a0 interfaceC19176a0);
}
