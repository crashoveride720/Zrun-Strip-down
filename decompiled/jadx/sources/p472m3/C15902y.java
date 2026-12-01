package p472m3;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.C1072a;
import com.p259uc.crashsdk.export.LogType;
import java.util.Collections;
import java.util.List;
import p567q2.C17593z;
import p631t2.C18613h0;
import p631t2.C18643w0;
import p746y3.C20529a;

/* JADX INFO: renamed from: m3.y */
/* JADX INFO: loaded from: classes.dex */
public final class C15902y {

    /* JADX INFO: renamed from: a */
    public final int f84356a;

    /* JADX INFO: renamed from: b */
    public final int f84357b;

    /* JADX INFO: renamed from: c */
    public final int f84358c;

    /* JADX INFO: renamed from: d */
    public final int f84359d;

    /* JADX INFO: renamed from: e */
    public final int f84360e;

    /* JADX INFO: renamed from: f */
    public final int f84361f;

    /* JADX INFO: renamed from: g */
    public final int f84362g;

    /* JADX INFO: renamed from: h */
    public final int f84363h;

    /* JADX INFO: renamed from: i */
    public final int f84364i;

    /* JADX INFO: renamed from: j */
    public final long f84365j;

    /* JADX INFO: renamed from: k */
    public final a f84366k;

    /* JADX INFO: renamed from: l */
    public final C17593z f84367l;

    /* JADX INFO: renamed from: m3.y$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final long[] f84368a;

        /* JADX INFO: renamed from: b */
        public final long[] f84369b;

        public a(long[] jArr, long[] jArr2) {
            this.f84368a = jArr;
            this.f84369b = jArr2;
        }
    }

    public C15902y(byte[] bArr, int i10) {
        C18613h0 c18613h0 = new C18613h0(bArr);
        c18613h0.m90073p(i10 * 8);
        this.f84356a = c18613h0.m90065h(16);
        this.f84357b = c18613h0.m90065h(16);
        this.f84358c = c18613h0.m90065h(24);
        this.f84359d = c18613h0.m90065h(24);
        int iM90065h = c18613h0.m90065h(20);
        this.f84360e = iM90065h;
        this.f84361f = m81324j(iM90065h);
        this.f84362g = c18613h0.m90065h(3) + 1;
        int iM90065h2 = c18613h0.m90065h(5) + 1;
        this.f84363h = iM90065h2;
        this.f84364i = m81323e(iM90065h2);
        this.f84365j = c18613h0.m90067j(36);
        this.f84366k = null;
        this.f84367l = null;
    }

    /* JADX INFO: renamed from: e */
    public static int m81323e(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 20) {
            return 5;
        }
        if (i10 != 24) {
            return i10 != 32 ? -1 : 7;
        }
        return 6;
    }

    /* JADX INFO: renamed from: j */
    public static int m81324j(int i10) {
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
    public C15902y m81325a(List<C20529a> list) {
        return new C15902y(this.f84356a, this.f84357b, this.f84358c, this.f84359d, this.f84360e, this.f84362g, this.f84363h, this.f84365j, this.f84366k, m81331h(new C17593z(list)));
    }

    /* JADX INFO: renamed from: b */
    public C15902y m81326b(a aVar) {
        return new C15902y(this.f84356a, this.f84357b, this.f84358c, this.f84359d, this.f84360e, this.f84362g, this.f84363h, this.f84365j, aVar, this.f84367l);
    }

    /* JADX INFO: renamed from: c */
    public C15902y m81327c(List<String> list) {
        return new C15902y(this.f84356a, this.f84357b, this.f84358c, this.f84359d, this.f84360e, this.f84362g, this.f84363h, this.f84365j, this.f84366k, m81331h(C15894r0.m81282d(list)));
    }

    /* JADX INFO: renamed from: d */
    public long m81328d() {
        long j10;
        long j11;
        int i10 = this.f84359d;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.f84358c)) / 2;
            j11 = 1;
        } else {
            int i11 = this.f84356a;
            j10 = ((((i11 != this.f84357b || i11 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i11) * ((long) this.f84362g)) * ((long) this.f84363h)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    /* JADX INFO: renamed from: f */
    public long m81329f() {
        long j10 = this.f84365j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f84360e);
    }

    /* JADX INFO: renamed from: g */
    public C1072a m81330g(byte[] bArr, C17593z c17593z) {
        bArr[4] = -128;
        int i10 = this.f84359d;
        if (i10 <= 0) {
            i10 = -1;
        }
        return new C1072a.b().m5489y0("audio/flac").m5479o0(i10).m5458T(this.f84362g).m5490z0(this.f84360e).m5483s0(C18643w0.m90409c0(this.f84363h)).m5475k0(Collections.singletonList(bArr)).m5482r0(m81331h(c17593z)).m5454P();
    }

    /* JADX INFO: renamed from: h */
    public C17593z m81331h(C17593z c17593z) {
        C17593z c17593z2 = this.f84367l;
        return c17593z2 == null ? c17593z : c17593z2.m85984b(c17593z);
    }

    /* JADX INFO: renamed from: i */
    public long m81332i(long j10) {
        return C18643w0.m90438o((j10 * ((long) this.f84360e)) / 1000000, 0L, this.f84365j - 1);
    }

    public C15902y(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, a aVar, C17593z c17593z) {
        this.f84356a = i10;
        this.f84357b = i11;
        this.f84358c = i12;
        this.f84359d = i13;
        this.f84360e = i14;
        this.f84361f = m81324j(i14);
        this.f84362g = i15;
        this.f84363h = i16;
        this.f84364i = m81323e(i16);
        this.f84365j = j10;
        this.f84366k = aVar;
        this.f84367l = c17593z;
    }
}
