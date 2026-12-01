package p720x4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicLong;
import p593r2.InterfaceC17979g;
import p631t2.C18643w0;

/* JADX INFO: renamed from: x4.o2 */
/* JADX INFO: loaded from: classes.dex */
public final class C20006o2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17979g.a f99291a;

    /* JADX INFO: renamed from: b */
    public final ByteBuffer f99292b;

    /* JADX INFO: renamed from: c */
    public final AtomicLong f99293c;

    public C20006o2(InterfaceC17979g.a aVar) {
        this.f99291a = aVar;
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(aVar.f92270d * 1024).order(ByteOrder.nativeOrder());
        this.f99292b = byteBufferOrder;
        byteBufferOrder.flip();
        this.f99293c = new AtomicLong();
    }

    /* JADX INFO: renamed from: a */
    public void m94964a(long j10) {
        this.f99293c.addAndGet(((long) this.f99291a.f92270d) * C18643w0.m90356D(j10, this.f99291a.f92267a));
    }

    /* JADX INFO: renamed from: b */
    public ByteBuffer m94965b() {
        long j10 = this.f99293c.get();
        if (!this.f99292b.hasRemaining()) {
            this.f99292b.clear();
            if (j10 < this.f99292b.capacity()) {
                this.f99292b.limit((int) j10);
            }
            this.f99293c.addAndGet(-this.f99292b.remaining());
        }
        return this.f99292b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m94966c() {
        return this.f99292b.hasRemaining() || this.f99293c.get() > 0;
    }
}
