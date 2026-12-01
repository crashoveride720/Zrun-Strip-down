package p692w2;

import androidx.media3.common.C1072a;
import com.artillery.ctc.uitls.MemoryConstants;
import java.nio.ByteBuffer;
import p567q2.C17591x;

/* JADX INFO: renamed from: w2.f */
/* JADX INFO: loaded from: classes.dex */
public class C19652f extends AbstractC19647a {

    /* JADX INFO: renamed from: b */
    public C1072a f98243b;

    /* JADX INFO: renamed from: c */
    public final C19649c f98244c;

    /* JADX INFO: renamed from: d */
    public ByteBuffer f98245d;

    /* JADX INFO: renamed from: e */
    public boolean f98246e;

    /* JADX INFO: renamed from: f */
    public long f98247f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f98248g;

    /* JADX INFO: renamed from: h */
    public final int f98249h;

    /* JADX INFO: renamed from: i */
    public final int f98250i;

    /* JADX INFO: renamed from: w2.f$a */
    public static final class a extends IllegalStateException {

        /* JADX INFO: renamed from: a */
        public final int f98251a;

        /* JADX INFO: renamed from: b */
        public final int f98252b;

        public a(int i10, int i11) {
            super("Buffer too small (" + i10 + " < " + i11 + ")");
            this.f98251a = i10;
            this.f98252b = i11;
        }
    }

    static {
        C17591x.m85906a("media3.decoder");
    }

    public C19652f(int i10, int i11) {
        this.f98244c = new C19649c();
        this.f98249h = i10;
        this.f98250i = i11;
    }

    /* JADX INFO: renamed from: w */
    public static C19652f m94055w() {
        return new C19652f(0);
    }

    @Override // p692w2.AbstractC19647a
    /* JADX INFO: renamed from: f */
    public void mo9047f() {
        super.mo9047f();
        ByteBuffer byteBuffer = this.f98245d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f98248g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f98246e = false;
    }

    /* JADX INFO: renamed from: s */
    public final ByteBuffer m94056s(int i10) {
        int i11 = this.f98249h;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f98245d;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    /* JADX INFO: renamed from: t */
    public void m94057t(int i10) {
        int i11 = i10 + this.f98250i;
        ByteBuffer byteBuffer = this.f98245d;
        if (byteBuffer == null) {
            this.f98245d = m94056s(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f98245d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferM94056s = m94056s(i12);
        byteBufferM94056s.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferM94056s.put(byteBuffer);
        }
        this.f98245d = byteBufferM94056s;
    }

    /* JADX INFO: renamed from: u */
    public final void m94058u() {
        ByteBuffer byteBuffer = this.f98245d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f98248g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m94059v() {
        return m94042g(MemoryConstants.f12967GB);
    }

    /* JADX INFO: renamed from: x */
    public void m94060x(int i10) {
        ByteBuffer byteBuffer = this.f98248g;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f98248g = ByteBuffer.allocate(i10);
        } else {
            this.f98248g.clear();
        }
    }

    public C19652f(int i10) {
        this(i10, 0);
    }
}
