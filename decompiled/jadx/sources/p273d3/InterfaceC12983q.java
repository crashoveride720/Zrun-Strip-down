package p273d3;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.media3.common.C1072a;
import java.io.IOException;
import java.nio.ByteBuffer;
import p692w2.C19649c;

/* JADX INFO: renamed from: d3.q */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC12983q {

    /* JADX INFO: renamed from: d3.q$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C12988t f73439a;

        /* JADX INFO: renamed from: b */
        public final MediaFormat f73440b;

        /* JADX INFO: renamed from: c */
        public final C1072a f73441c;

        /* JADX INFO: renamed from: d */
        public final Surface f73442d;

        /* JADX INFO: renamed from: e */
        public final MediaCrypto f73443e;

        /* JADX INFO: renamed from: f */
        public final C12979o f73444f;

        public a(C12988t c12988t, MediaFormat mediaFormat, C1072a c1072a, Surface surface, MediaCrypto mediaCrypto, C12979o c12979o) {
            this.f73439a = c12988t;
            this.f73440b = mediaFormat;
            this.f73441c = c1072a;
            this.f73442d = surface;
            this.f73443e = mediaCrypto;
            this.f73444f = c12979o;
        }

        /* JADX INFO: renamed from: a */
        public static a m70076a(C12988t c12988t, MediaFormat mediaFormat, C1072a c1072a, MediaCrypto mediaCrypto, C12979o c12979o) {
            return new a(c12988t, mediaFormat, c1072a, null, mediaCrypto, c12979o);
        }

        /* JADX INFO: renamed from: b */
        public static a m70077b(C12988t c12988t, MediaFormat mediaFormat, C1072a c1072a, Surface surface, MediaCrypto mediaCrypto) {
            return new a(c12988t, mediaFormat, c1072a, surface, mediaCrypto, null);
        }
    }

    /* JADX INFO: renamed from: d3.q$b */
    public interface b {

        /* JADX INFO: renamed from: a */
        @Deprecated
        public static final b f73445a = new C12969j();

        /* JADX INFO: renamed from: a */
        static b m70078a(Context context) {
            return new C12969j(context);
        }

        /* JADX INFO: renamed from: b */
        InterfaceC12983q mo69978b(a aVar) throws IOException;
    }

    /* JADX INFO: renamed from: d3.q$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        default void mo69948a() {
        }

        /* JADX INFO: renamed from: b */
        default void mo69949b() {
        }
    }

    /* JADX INFO: renamed from: d3.q$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo70079a(InterfaceC12983q interfaceC12983q, long j10, long j11);
    }

    /* JADX INFO: renamed from: b */
    MediaFormat mo69958b();

    /* JADX INFO: renamed from: c */
    void mo69959c(int i10, int i11, int i12, long j10, int i13);

    /* JADX INFO: renamed from: d */
    void mo69960d(Bundle bundle);

    /* JADX INFO: renamed from: e */
    void mo69961e(int i10);

    /* JADX INFO: renamed from: f */
    ByteBuffer mo69962f(int i10);

    void flush();

    /* JADX INFO: renamed from: g */
    void mo69963g(Surface surface);

    /* JADX INFO: renamed from: h */
    void mo69964h(int i10, int i11, C19649c c19649c, long j10, int i12);

    /* JADX INFO: renamed from: i */
    boolean mo69965i();

    /* JADX INFO: renamed from: j */
    void mo69966j(int i10, long j10);

    /* JADX INFO: renamed from: k */
    int mo69967k();

    /* JADX INFO: renamed from: l */
    int mo69968l(MediaCodec.BufferInfo bufferInfo);

    /* JADX INFO: renamed from: m */
    void mo69969m(int i10, boolean z10);

    /* JADX INFO: renamed from: n */
    ByteBuffer mo69970n(int i10);

    /* JADX INFO: renamed from: o */
    void mo69971o();

    /* JADX INFO: renamed from: p */
    default boolean mo69972p(c cVar) {
        return false;
    }

    /* JADX INFO: renamed from: q */
    void mo69973q(d dVar, Handler handler);

    void release();
}
