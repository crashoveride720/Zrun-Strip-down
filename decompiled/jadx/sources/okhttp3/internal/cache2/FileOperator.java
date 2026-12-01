package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import p614rp.C18231j;

/* JADX INFO: loaded from: classes5.dex */
public final class FileOperator {
    private final FileChannel fileChannel;

    public FileOperator(FileChannel fileChannel) {
        fileChannel.getClass();
        this.fileChannel = fileChannel;
    }

    public final void read(long j10, C18231j c18231j, long j11) throws IOException {
        c18231j.getClass();
        if (j11 < 0) {
            throw new IndexOutOfBoundsException();
        }
        long j12 = j10;
        long j13 = j11;
        while (j13 > 0) {
            long jTransferTo = this.fileChannel.transferTo(j12, j13, c18231j);
            j12 += jTransferTo;
            j13 -= jTransferTo;
        }
    }

    public final void write(long j10, C18231j c18231j, long j11) throws IOException {
        c18231j.getClass();
        if (j11 < 0 || j11 > c18231j.size()) {
            throw new IndexOutOfBoundsException();
        }
        long j12 = j10;
        long j13 = j11;
        while (j13 > 0) {
            long jTransferFrom = this.fileChannel.transferFrom(c18231j, j12, j13);
            j12 += jTransferFrom;
            j13 -= jTransferFrom;
        }
    }
}
