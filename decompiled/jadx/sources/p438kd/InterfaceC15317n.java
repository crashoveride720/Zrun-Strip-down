package p438kd;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kd.n */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC15317n extends InterfaceC15314l {

    /* JADX INFO: renamed from: kd.n$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC15317n mo79147a();
    }

    /* JADX INFO: renamed from: c */
    default Map<String, List<String>> mo79212c() {
        return Collections.EMPTY_MAP;
    }

    void close() throws IOException;

    Uri getUri();

    /* JADX INFO: renamed from: l */
    long mo79138l(C15321r c15321r) throws IOException;

    /* JADX INFO: renamed from: m */
    void mo79196m(InterfaceC15313k0 interfaceC15313k0);
}
