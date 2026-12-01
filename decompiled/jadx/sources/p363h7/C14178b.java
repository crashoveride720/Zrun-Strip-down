package p363h7;

import android.media.MediaDataSource;
import bo.InterfaceC2014e;
import java.io.IOException;
import p029b7.C1536q;
import p490n6.InterfaceC16424r;
import p508o6.C16687u;
import p508o6.EnumC16662f;
import p508o6.InterfaceC16686t;
import p571q6.C17615q;
import p571q6.InterfaceC17609k;
import p571q6.InterfaceC17610l;
import p614rp.C18219e0;
import p614rp.C18231j;
import p614rp.C18264z0;
import p614rp.InterfaceC18262y0;

/* JADX INFO: renamed from: h7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C14178b implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final MediaDataSource f78281a;

    /* JADX INFO: renamed from: b */
    public final C1536q f78282b;

    /* JADX INFO: renamed from: h7.b$a */
    public static final class a implements InterfaceC17610l.a<MediaDataSource> {
        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(MediaDataSource mediaDataSource, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            return new C14178b(mediaDataSource, c1536q);
        }
    }

    /* JADX INFO: renamed from: h7.b$b */
    public static final class b implements InterfaceC18262y0 {

        /* JADX INFO: renamed from: a */
        public final MediaDataSource f78283a;

        /* JADX INFO: renamed from: b */
        public long f78284b;

        /* JADX INFO: renamed from: c */
        public long f78285c;

        public b(MediaDataSource mediaDataSource) {
            this.f78283a = mediaDataSource;
            this.f78284b = mediaDataSource.getSize();
        }

        @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f78283a.close();
        }

        @Override // p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws IOException {
            long j11 = this.f78285c;
            long j12 = this.f78284b;
            if (j11 >= j12) {
                return -1L;
            }
            int iMin = (int) Math.min(j10, j12 - j11);
            byte[] bArr = new byte[iMin];
            int at = this.f78283a.readAt(this.f78285c, bArr, 0, iMin);
            long j13 = at;
            this.f78285c += j13;
            c18231j.write(bArr, 0, at);
            return j13;
        }

        @Override // p614rp.InterfaceC18262y0
        public C18264z0 timeout() {
            return C18264z0.NONE;
        }
    }

    /* JADX INFO: renamed from: h7.b$c */
    public static final class c extends InterfaceC16686t.a {

        /* JADX INFO: renamed from: a */
        public final MediaDataSource f78286a;

        public c(MediaDataSource mediaDataSource) {
            this.f78286a = mediaDataSource;
        }

        /* JADX INFO: renamed from: a */
        public final MediaDataSource m74611a() {
            return this.f78286a;
        }
    }

    public C14178b(MediaDataSource mediaDataSource, C1536q c1536q) {
        this.f78281a = mediaDataSource;
        this.f78282b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) {
        return new C17615q(C16687u.m83534a(C18219e0.m88561d(new b(this.f78281a)), this.f78282b.m8125g(), new c(this.f78281a)), null, EnumC16662f.DISK);
    }
}
