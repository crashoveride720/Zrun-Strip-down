package p720x4;

import androidx.media3.common.C1072a;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kg.AbstractC15407z;
import p026b4.C1516c;
import p026b4.C1517d;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18643w0;
import p647u2.C18949g;

/* JADX INFO: renamed from: x4.h2 */
/* JADX INFO: loaded from: classes.dex */
public final class C19975h2 {

    /* JADX INFO: renamed from: l */
    public static final int f99072l = C18949g.f96222a.length;

    /* JADX INFO: renamed from: b */
    public final C1516c f99074b;

    /* JADX INFO: renamed from: c */
    public final String f99075c;

    /* JADX INFO: renamed from: d */
    public final Iterator<C1516c.a> f99076d;

    /* JADX INFO: renamed from: e */
    public final float f99077e;

    /* JADX INFO: renamed from: f */
    public final int f99078f;

    /* JADX INFO: renamed from: g */
    public final int f99079g;

    /* JADX INFO: renamed from: h */
    public b f99080h;

    /* JADX INFO: renamed from: i */
    public b f99081i;

    /* JADX INFO: renamed from: j */
    public long f99082j;

    /* JADX INFO: renamed from: a */
    public final byte[] f99073a = new byte[f99072l];

    /* JADX INFO: renamed from: k */
    public long f99083k = -9223372036854775807L;

    /* JADX INFO: renamed from: x4.h2$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public float f99084a = -3.4028235E38f;

        /* JADX INFO: renamed from: b */
        public int f99085b = -1;

        /* JADX INFO: renamed from: c */
        public int f99086c = -1;

        /* JADX INFO: renamed from: d */
        public C1516c f99087d;
    }

    /* JADX INFO: renamed from: x4.h2$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final long f99088a;

        /* JADX INFO: renamed from: b */
        public final long f99089b;

        /* JADX INFO: renamed from: c */
        public final int f99090c;

        /* JADX INFO: renamed from: d */
        public final int f99091d;

        public b(C1516c.a aVar, int i10, int i11) {
            this.f99088a = C18643w0.m90371K0(aVar.f6992a);
            this.f99089b = C18643w0.m90371K0(aVar.f6993b);
            int i12 = aVar.f6994c;
            this.f99090c = i12;
            this.f99091d = m94797a(i12, i10, i11);
        }

        /* JADX INFO: renamed from: a */
        public static int m94797a(int i10, int i11, int i12) {
            for (int i13 = i10; i13 > 0; i13 >>= 1) {
                if ((i13 & 1) == 1) {
                    C18598a.m90019h((i13 >> 1) == 0, "Invalid speed divisor: " + i10);
                    break;
                }
                i12++;
            }
            return Math.min(i12, i11);
        }
    }

    public C19975h2(C1072a c1072a) {
        a aVarM94789d = m94789d(c1072a.f4701l);
        C1516c c1516c = aVarM94789d.f99087d;
        this.f99074b = c1516c;
        String str = (String) C18598a.m90016e(c1072a.f4704o);
        this.f99075c = str;
        if (c1516c != null) {
            C18598a.m90013b(str.equals("video/avc") || str.equals("video/hevc"), "Unsupported MIME type for SEF slow motion video track: " + str);
        }
        Iterator<C1516c.a> it = (c1516c != null ? c1516c.f6990a : AbstractC15407z.m79719C()).iterator();
        this.f99076d = it;
        this.f99077e = aVarM94789d.f99084a;
        int i10 = aVarM94789d.f99085b;
        this.f99078f = i10;
        int i11 = aVarM94789d.f99086c;
        this.f99079g = i11;
        this.f99081i = it.hasNext() ? new b(it.next(), i10, i11) : null;
    }

    /* JADX INFO: renamed from: d */
    public static a m94789d(C17593z c17593z) {
        a aVar = new a();
        if (c17593z != null) {
            for (int i10 = 0; i10 < c17593z.m85987e(); i10++) {
                C17593z.a aVarM85986d = c17593z.m85986d(i10);
                if (aVarM85986d instanceof C1517d) {
                    C1517d c1517d = (C1517d) aVarM85986d;
                    aVar.f99084a = c1517d.f6995a;
                    aVar.f99085b = c1517d.f6996b - 1;
                } else if (aVarM85986d instanceof C1516c) {
                    aVar.f99087d = (C1516c) aVarM85986d;
                }
            }
            if (aVar.f99087d != null) {
                C18598a.m90019h(aVar.f99085b != -1, "SVC temporal layer count not found.");
                C18598a.m90019h(aVar.f99084a != -3.4028235E38f, "Capture frame rate not found.");
                float f10 = aVar.f99084a;
                C18598a.m90019h(f10 % 1.0f == LlmConfig.TEMPERATURE_MIN && f10 % 30.0f == LlmConfig.TEMPERATURE_MIN, "Invalid capture frame rate: " + aVar.f99084a);
                int i11 = ((int) aVar.f99084a) / 30;
                for (int i12 = aVar.f99085b; i12 >= 0; i12--) {
                    if ((i11 & 1) == 1) {
                        C18598a.m90019h((i11 >> 1) == 0, "Could not compute normal speed max SVC layer for capture frame rate  " + aVar.f99084a);
                        aVar.f99086c = i12;
                        return aVar;
                    }
                    i11 >>= 1;
                }
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m94790a(ByteBuffer byteBuffer, long j10) {
        int i10;
        if (this.f99074b == null) {
            this.f99083k = j10;
            return false;
        }
        int iPosition = byteBuffer.position();
        byteBuffer.position(f99072l + iPosition);
        byteBuffer.get(this.f99073a, 0, 4);
        if (this.f99075c.equals("video/avc")) {
            byte[] bArr = this.f99073a;
            C18598a.m90019h((bArr[0] & BTConstants.NOTIFY_TYPE_OTHER) == 14 && (((bArr[1] & 255) >> 7) == 1), "Missing SVC extension prefix NAL unit.");
            i10 = (this.f99073a[3] & 255) >> 5;
        } else {
            if (!this.f99075c.equals("video/hevc")) {
                C11759a0.m64510a();
                return false;
            }
            i10 = (this.f99073a[1] & 7) - 1;
        }
        boolean zM94795g = m94795g(i10, j10);
        this.f99083k = m94792c(j10);
        if (!zM94795g) {
            return true;
        }
        byteBuffer.position(iPosition);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m94791b() {
        if (this.f99080h != null) {
            m94794f();
        }
        this.f99080h = this.f99081i;
        this.f99081i = this.f99076d.hasNext() ? new b(this.f99076d.next(), this.f99078f, this.f99079g) : null;
    }

    /* JADX INFO: renamed from: c */
    public long m94792c(long j10) {
        long j11 = this.f99082j + j10;
        b bVar = this.f99080h;
        if (bVar != null) {
            j11 += (j10 - bVar.f99088a) * ((long) (bVar.f99090c - 1));
        }
        return Math.round((j11 * 30) / this.f99077e);
    }

    /* JADX INFO: renamed from: e */
    public long m94793e() {
        C18598a.m90018g(this.f99083k != -9223372036854775807L);
        return this.f99083k;
    }

    /* JADX INFO: renamed from: f */
    public final void m94794f() {
        long j10 = this.f99082j;
        b bVar = this.f99080h;
        this.f99082j = j10 + ((bVar.f99089b - bVar.f99088a) * ((long) (bVar.f99090c - 1)));
        this.f99080h = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m94795g(int i10, long j10) {
        b bVar;
        while (true) {
            bVar = this.f99081i;
            if (bVar == null || j10 < bVar.f99089b) {
                break;
            }
            m94791b();
        }
        if (bVar == null || j10 < bVar.f99088a) {
            b bVar2 = this.f99080h;
            if (bVar2 != null && j10 >= bVar2.f99089b) {
                m94794f();
            }
        } else {
            m94791b();
        }
        b bVar3 = this.f99080h;
        return i10 <= (bVar3 != null ? bVar3.f99091d : this.f99079g) || m94796h(i10, j10);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m94796h(int i10, long j10) {
        int i11;
        b bVar = this.f99081i;
        if (bVar != null && i10 < (i11 = bVar.f99091d)) {
            long j11 = ((bVar.f99088a - j10) * 30) / 1000000;
            float f10 = (-(1 << (this.f99078f - i11))) + 0.45f;
            for (int i12 = 1; i12 < this.f99081i.f99091d && j11 < (1 << (this.f99078f - i12)) + f10; i12++) {
                if (i10 <= i12) {
                    return true;
                }
            }
        }
        return false;
    }
}
