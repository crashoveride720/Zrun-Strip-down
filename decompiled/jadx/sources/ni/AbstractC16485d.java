package ni;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: ni.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC16485d implements InterfaceC16486e {

    /* JADX INFO: renamed from: a */
    public InputStream f85968a;

    @Override // ni.InterfaceC16486e
    /* JADX INFO: renamed from: a */
    public InputStream mo82823a() throws IOException {
        close();
        InputStream inputStreamMo82824c = mo82824c();
        this.f85968a = inputStreamMo82824c;
        return inputStreamMo82824c;
    }

    /* JADX INFO: renamed from: c */
    public abstract InputStream mo82824c() throws IOException;

    @Override // ni.InterfaceC16486e
    public void close() {
        InputStream inputStream = this.f85968a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            } finally {
                this.f85968a = null;
            }
        }
    }
}
