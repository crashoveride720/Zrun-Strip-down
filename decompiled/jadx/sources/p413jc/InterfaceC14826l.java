package p413jc;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import p640tb.C18822o1;
import p701wb.C19688c;

/* JADX INFO: renamed from: jc.l */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC14826l {

    /* JADX INFO: renamed from: jc.l$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C14828n f80780a;

        /* JADX INFO: renamed from: b */
        public final MediaFormat f80781b;

        /* JADX INFO: renamed from: c */
        public final C18822o1 f80782c;

        /* JADX INFO: renamed from: d */
        public final Surface f80783d;

        /* JADX INFO: renamed from: e */
        public final MediaCrypto f80784e;

        /* JADX INFO: renamed from: f */
        public final int f80785f;

        public a(C14828n c14828n, MediaFormat mediaFormat, C18822o1 c18822o1, Surface surface, MediaCrypto mediaCrypto, int i10) {
            this.f80780a = c14828n;
            this.f80781b = mediaFormat;
            this.f80782c = c18822o1;
            this.f80783d = surface;
            this.f80784e = mediaCrypto;
            this.f80785f = i10;
        }

        /* JADX INFO: renamed from: a */
        public static a m76924a(C14828n c14828n, MediaFormat mediaFormat, C18822o1 c18822o1, MediaCrypto mediaCrypto) {
            return new a(c14828n, mediaFormat, c18822o1, null, mediaCrypto, 0);
        }

        /* JADX INFO: renamed from: b */
        public static a m76925b(C14828n c14828n, MediaFormat mediaFormat, C18822o1 c18822o1, Surface surface, MediaCrypto mediaCrypto) {
            return new a(c14828n, mediaFormat, c18822o1, surface, mediaCrypto, 0);
        }
    }

    /* JADX INFO: renamed from: jc.l$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        InterfaceC14826l mo76871a(a aVar) throws IOException;
    }

    /* JADX INFO: renamed from: jc.l$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo76926a(InterfaceC14826l interfaceC14826l, long j10, long j11);
    }

    /* JADX INFO: renamed from: a */
    void mo76853a(c cVar, Handler handler);

    /* JADX INFO: renamed from: b */
    MediaFormat mo76854b();

    /* JADX INFO: renamed from: c */
    void mo76855c(int i10, int i11, int i12, long j10, int i13);

    /* JADX INFO: renamed from: d */
    void mo76856d(Bundle bundle);

    /* JADX INFO: renamed from: e */
    void mo76857e(int i10);

    /* JADX INFO: renamed from: f */
    ByteBuffer mo76858f(int i10);

    void flush();

    /* JADX INFO: renamed from: g */
    void mo76859g(Surface surface);

    /* JADX INFO: renamed from: h */
    void mo76860h(int i10, int i11, C19688c c19688c, long j10, int i12);

    /* JADX INFO: renamed from: i */
    boolean mo76861i();

    /* JADX INFO: renamed from: j */
    void mo76862j(int i10, long j10);

    /* JADX INFO: renamed from: k */
    int mo76863k();

    /* JADX INFO: renamed from: l */
    int mo76864l(MediaCodec.BufferInfo bufferInfo);

    /* JADX INFO: renamed from: m */
    void mo76865m(int i10, boolean z10);

    /* JADX INFO: renamed from: n */
    ByteBuffer mo76866n(int i10);

    void release();
}
