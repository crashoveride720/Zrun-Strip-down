package cc;

import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* JADX INFO: renamed from: cc.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C2163b {

    /* JADX INFO: renamed from: a */
    public final long f9828a;

    /* JADX INFO: renamed from: b */
    public final List<a> f9829b;

    /* JADX INFO: renamed from: cc.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f9830a;

        /* JADX INFO: renamed from: b */
        public final String f9831b;

        /* JADX INFO: renamed from: c */
        public final long f9832c;

        /* JADX INFO: renamed from: d */
        public final long f9833d;

        public a(String str, String str2, long j10, long j11) {
            this.f9830a = str;
            this.f9831b = str2;
            this.f9832c = j10;
            this.f9833d = j11;
        }
    }

    public C2163b(long j10, List<a> list) {
        this.f9828a = j10;
        this.f9829b = list;
    }

    /* JADX INFO: renamed from: a */
    public MotionPhotoMetadata m9211a(long j10) {
        long j11;
        if (this.f9829b.size() < 2) {
            return null;
        }
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        boolean z10 = false;
        for (int size = this.f9829b.size() - 1; size >= 0; size--) {
            a aVar = this.f9829b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f9830a) | z10;
            if (size == 0) {
                j12 -= aVar.f9833d;
                j11 = 0;
            } else {
                j11 = j12 - aVar.f9832c;
            }
            long j17 = j11;
            long j18 = j12;
            j12 = j17;
            if (!zEquals || j12 == j18) {
                z10 = zEquals;
            } else {
                j16 = j18 - j12;
                j15 = j12;
                z10 = false;
            }
            if (size == 0) {
                j13 = j12;
                j14 = j18;
            }
        }
        if (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j13, j14, this.f9828a, j15, j16);
    }
}
