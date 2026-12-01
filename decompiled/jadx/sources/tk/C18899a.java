package tk;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: tk.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C18899a implements Closeable {

    /* JADX INFO: renamed from: a */
    public final File f96029a;

    /* JADX INFO: renamed from: b */
    public final FileInputStream f96030b;

    public C18899a(File file) {
        file.getClass();
        this.f96029a = file;
        this.f96030b = new FileInputStream(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f96030b.close();
    }

    public final int read(byte[] bArr) {
        bArr.getClass();
        return this.f96030b.read(bArr);
    }
}
