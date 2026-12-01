package p754yb;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.p259uc.crashsdk.export.LogType;
import java.util.Collections;
import java.util.List;
import p456ld.C15679a0;
import p456ld.C15703m0;
import p640tb.C18822o1;

/* JADX INFO: renamed from: yb.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C20598q {

    /* JADX INFO: renamed from: a */
    public final int f101346a;

    /* JADX INFO: renamed from: b */
    public final int f101347b;

    /* JADX INFO: renamed from: c */
    public final int f101348c;

    /* JADX INFO: renamed from: d */
    public final int f101349d;

    /* JADX INFO: renamed from: e */
    public final int f101350e;

    /* JADX INFO: renamed from: f */
    public final int f101351f;

    /* JADX INFO: renamed from: g */
    public final int f101352g;

    /* JADX INFO: renamed from: h */
    public final int f101353h;

    /* JADX INFO: renamed from: i */
    public final int f101354i;

    /* JADX INFO: renamed from: j */
    public final long f101355j;

    /* JADX INFO: renamed from: k */
    public final a f101356k;

    /* JADX INFO: renamed from: l */
    public final Metadata f101357l;

    /* JADX INFO: renamed from: yb.q$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final long[] f101358a;

        /* JADX INFO: renamed from: b */
        public final long[] f101359b;

        public a(long[] jArr, long[] jArr2) {
            this.f101358a = jArr;
            this.f101359b = jArr2;
        }
    }

    public C20598q(byte[] bArr, int i10) {
        C15679a0 c15679a0 = new C15679a0(bArr);
        c15679a0.m80413p(i10 * 8);
        this.f101346a = c15679a0.m80405h(16);
        this.f101347b = c15679a0.m80405h(16);
        this.f101348c = c15679a0.m80405h(24);
        this.f101349d = c15679a0.m80405h(24);
        int iM80405h = c15679a0.m80405h(20);
        this.f101350e = iM80405h;
        this.f101351f = m97136j(iM80405h);
        this.f101352g = c15679a0.m80405h(3) + 1;
        int iM80405h2 = c15679a0.m80405h(5) + 1;
        this.f101353h = iM80405h2;
        this.f101354i = m97135e(iM80405h2);
        this.f101355j = c15679a0.m80407j(36);
        this.f101356k = null;
        this.f101357l = null;
    }

    /* JADX INFO: renamed from: e */
    public static int m97135e(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 != 20) {
            return i10 != 24 ? -1 : 6;
        }
        return 5;
    }

    /* JADX INFO: renamed from: j */
    public static int m97136j(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case LogType.UNEXP_KNOWN_REASON /* 32000 */:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public C20598q m97137a(List<PictureFrame> list) {
        return new C20598q(this.f101346a, this.f101347b, this.f101348c, this.f101349d, this.f101350e, this.f101352g, this.f101353h, this.f101355j, this.f101356k, m97143h(new Metadata(list)));
    }

    /* JADX INFO: renamed from: b */
    public C20598q m97138b(a aVar) {
        return new C20598q(this.f101346a, this.f101347b, this.f101348c, this.f101349d, this.f101350e, this.f101352g, this.f101353h, this.f101355j, aVar, this.f101357l);
    }

    /* JADX INFO: renamed from: c */
    public C20598q m97139c(List<String> list) {
        return new C20598q(this.f101346a, this.f101347b, this.f101348c, this.f101349d, this.f101350e, this.f101352g, this.f101353h, this.f101355j, this.f101356k, m97143h(C20583b0.m97073c(list)));
    }

    /* JADX INFO: renamed from: d */
    public long m97140d() {
        long j10;
        long j11;
        int i10 = this.f101349d;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.f101348c)) / 2;
            j11 = 1;
        } else {
            int i11 = this.f101346a;
            j10 = ((((i11 != this.f101347b || i11 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i11) * ((long) this.f101352g)) * ((long) this.f101353h)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    /* JADX INFO: renamed from: f */
    public long m97141f() {
        long j10 = this.f101355j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f101350e);
    }

    /* JADX INFO: renamed from: g */
    public C18822o1 m97142g(byte[] bArr, Metadata metadata) {
        bArr[4] = -128;
        int i10 = this.f101349d;
        if (i10 <= 0) {
            i10 = -1;
        }
        return new C18822o1.b().m91474e0("audio/flac").m91466W(i10).m91451H(this.f101352g).m91475f0(this.f101350e).m91463T(Collections.singletonList(bArr)).m91467X(m97143h(metadata)).m91448E();
    }

    /* JADX INFO: renamed from: h */
    public Metadata m97143h(Metadata metadata) {
        Metadata metadata2 = this.f101357l;
        return metadata2 == null ? metadata : metadata2.copyWithAppendedEntriesFrom(metadata);
    }

    /* JADX INFO: renamed from: i */
    public long m97144i(long j10) {
        return C15703m0.m80648q((j10 * ((long) this.f101350e)) / 1000000, 0L, this.f101355j - 1);
    }

    public C20598q(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, Metadata metadata) {
        this.f101346a = i10;
        this.f101347b = i11;
        this.f101348c = i12;
        this.f101349d = i13;
        this.f101350e = i14;
        this.f101351f = m97136j(i14);
        this.f101352g = i15;
        this.f101353h = i16;
        this.f101354i = m97135e(i16);
        this.f101355j = j10;
        this.f101356k = aVar;
        this.f101357l = metadata;
    }
}
