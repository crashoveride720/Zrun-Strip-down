package p571q6;

import java.nio.ByteBuffer;
import p614rp.C18231j;
import p614rp.C18264z0;
import p614rp.InterfaceC18262y0;
import to.C18912h;

/* JADX INFO: renamed from: q6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C17603e {

    /* JADX INFO: renamed from: q6.e$a */
    public static final class a implements InterfaceC18262y0 {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f89999a;

        /* JADX INFO: renamed from: b */
        public final int f90000b;

        public a(ByteBuffer byteBuffer) {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            this.f89999a = byteBufferSlice;
            this.f90000b = byteBufferSlice.capacity();
        }

        @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) {
            if (this.f89999a.position() == this.f90000b) {
                return -1L;
            }
            this.f89999a.limit(C18912h.m91896h((int) (((long) this.f89999a.position()) + j10), this.f90000b));
            return c18231j.write(this.f89999a);
        }

        @Override // p614rp.InterfaceC18262y0
        public C18264z0 timeout() {
            return C18264z0.NONE;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC18262y0 m86004a(ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }
}
