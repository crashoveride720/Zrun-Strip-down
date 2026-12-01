package p323f5;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: f5.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13574c {

    /* JADX INFO: renamed from: a */
    public final String f76050a;

    /* JADX INFO: renamed from: b */
    public FileChannel f76051b;

    public C13574c(String str) {
        str.getClass();
        this.f76050a = str + ".lck";
    }

    /* JADX INFO: renamed from: a */
    public final void m72668a() throws IOException {
        if (this.f76051b != null) {
            return;
        }
        try {
            File file = new File(this.f76050a);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f76051b = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th2) {
            FileChannel fileChannel = this.f76051b;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f76051b = null;
            throw new IllegalStateException("Unable to lock file: '" + this.f76050a + "'.", th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72669b() {
        FileChannel fileChannel = this.f76051b;
        if (fileChannel == null) {
            return;
        }
        try {
            fileChannel.close();
        } finally {
            this.f76051b = null;
        }
    }
}
