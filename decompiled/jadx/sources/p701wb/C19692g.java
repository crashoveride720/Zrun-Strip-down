package p701wb;

import com.artillery.ctc.uitls.MemoryConstants;
import java.nio.ByteBuffer;
import p640tb.C18807l1;

/* JADX INFO: renamed from: wb.g */
/* JADX INFO: loaded from: classes3.dex */
public class C19692g extends AbstractC19686a {

    /* JADX INFO: renamed from: b */
    public final C19688c f98370b;

    /* JADX INFO: renamed from: c */
    public ByteBuffer f98371c;

    /* JADX INFO: renamed from: d */
    public boolean f98372d;

    /* JADX INFO: renamed from: e */
    public long f98373e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f98374f;

    /* JADX INFO: renamed from: g */
    public final int f98375g;

    /* JADX INFO: renamed from: h */
    public final int f98376h;

    /* JADX INFO: renamed from: wb.g$a */
    public static final class a extends IllegalStateException {

        /* JADX INFO: renamed from: a */
        public final int f98377a;

        /* JADX INFO: renamed from: b */
        public final int f98378b;

        public a(int i10, int i11) {
            StringBuilder sb2 = new StringBuilder(44);
            sb2.append("Buffer too small (");
            sb2.append(i10);
            sb2.append(" < ");
            sb2.append(i11);
            sb2.append(")");
            super(sb2.toString());
            this.f98377a = i10;
            this.f98378b = i11;
        }
    }

    static {
        C18807l1.m91339a("goog.exo.decoder");
    }

    public C19692g(int i10, int i11) {
        this.f98370b = new C19688c();
        this.f98375g = i10;
        this.f98376h = i11;
    }

    /* JADX INFO: renamed from: v */
    public static C19692g m94188v() {
        return new C19692g(0);
    }

    @Override // p701wb.AbstractC19686a
    /* JADX INFO: renamed from: f */
    public void mo76911f() {
        super.mo76911f();
        ByteBuffer byteBuffer = this.f98371c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f98374f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f98372d = false;
    }

    /* JADX INFO: renamed from: r */
    public final ByteBuffer m94189r(int i10) {
        int i11 = this.f98375g;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f98371c;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    /* JADX INFO: renamed from: s */
    public void m94190s(int i10) {
        int i11 = i10 + this.f98376h;
        ByteBuffer byteBuffer = this.f98371c;
        if (byteBuffer == null) {
            this.f98371c = m94189r(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f98371c = byteBuffer;
            return;
        }
        ByteBuffer byteBufferM94189r = m94189r(i12);
        byteBufferM94189r.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferM94189r.put(byteBuffer);
        }
        this.f98371c = byteBufferM94189r;
    }

    /* JADX INFO: renamed from: t */
    public final void m94191t() {
        ByteBuffer byteBuffer = this.f98371c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f98374f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m94192u() {
        return m94171h(MemoryConstants.f12967GB);
    }

    /* JADX INFO: renamed from: w */
    public void m94193w(int i10) {
        ByteBuffer byteBuffer = this.f98374f;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f98374f = ByteBuffer.allocate(i10);
        } else {
            this.f98374f.clear();
        }
    }

    public C19692g(int i10) {
        this(i10, 0);
    }
}
