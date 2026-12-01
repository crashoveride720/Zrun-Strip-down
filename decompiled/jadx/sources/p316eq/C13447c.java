package p316eq;

import aq.C1332b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import p614rp.C18219e0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18262y0;
import p792zp.C21381b;

/* JADX INFO: renamed from: eq.c */
/* JADX INFO: loaded from: classes6.dex */
public class C13447c extends RequestBody {

    /* JADX INFO: renamed from: a */
    public final File f75353a;

    /* JADX INFO: renamed from: b */
    public final long f75354b;

    /* JADX INFO: renamed from: c */
    public final MediaType f75355c;

    public C13447c(File file, long j10, MediaType mediaType) {
        this.f75353a = file;
        if (j10 < 0) {
            C1332b.m7157a("skipSize >= 0 required but it was ", j10);
            throw null;
        }
        if (j10 <= file.length()) {
            this.f75354b = j10;
            this.f75355c = mediaType;
            return;
        }
        throw new IllegalArgumentException("skipSize cannot be larger than the file length. The file length is " + file.length() + ", but it was " + j10);
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        return this.f75353a.length() - this.f75354b;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.f75355c;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(InterfaceC18233k interfaceC18233k) throws Throwable {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(this.f75353a);
            try {
                long j10 = this.f75354b;
                if (j10 > 0) {
                    long jSkip = fileInputStream.skip(j10);
                    if (jSkip != this.f75354b) {
                        throw new IllegalArgumentException("Expected to skip " + this.f75354b + " bytes, actually skipped " + jSkip + " bytes");
                    }
                }
                InterfaceC18262y0 interfaceC18262y0M88570m = C18219e0.m88570m(fileInputStream);
                interfaceC18233k.mo88658r0(interfaceC18262y0M88570m);
                C21381b.m99593b(interfaceC18262y0M88570m, fileInputStream);
            } catch (Throwable th2) {
                th = th2;
                C21381b.m99593b(null, fileInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }
}
