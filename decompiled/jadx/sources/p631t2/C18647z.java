package p631t2;

import android.annotation.SuppressLint;
import android.media.MediaFormat;
import androidx.media3.common.C1072a;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.analytics.pro.C11807bt;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;
import kg.AbstractC15407z;
import p567q2.C17564i;

/* JADX INFO: renamed from: t2.z */
/* JADX INFO: loaded from: classes.dex */
public final class C18647z {
    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: a */
    public static C1072a m90477a(MediaFormat mediaFormat) {
        int i10 = 0;
        C1072a.b bVarM5483s0 = new C1072a.b().m5489y0(mediaFormat.getString("mime")).m5478n0(mediaFormat.getString(C11807bt.f67003N)).m5484t0(m90483g(mediaFormat, "max-bitrate", -1)).m5457S(m90483g(mediaFormat, "bitrate", -1)).m5459U(m90480d(mediaFormat)).m5470f0(m90482f(mediaFormat, -1.0f)).m5453D0(m90483g(mediaFormat, "width", -1)).m5472h0(m90483g(mediaFormat, "height", -1)).m5485u0(m90484h(mediaFormat, 1.0f)).m5479o0(m90483g(mediaFormat, "max-input-size", -1)).m5488x0(m90483g(mediaFormat, "rotation-degrees", 0)).m5460V(m90481e(mediaFormat)).m5490z0(m90483g(mediaFormat, "sample-rate", -1)).m5458T(m90483g(mediaFormat, "channel-count", -1)).m5483s0(m90483g(mediaFormat, "pcm-encoding", -1));
        AbstractC15407z.a aVar = new AbstractC15407z.a();
        while (true) {
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-" + i10);
            if (byteBuffer == null) {
                break;
            }
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            byteBuffer.rewind();
            aVar.mo79454a(bArr);
            i10++;
        }
        bVarM5483s0.m5475k0(aVar.m79747m());
        if (mediaFormat.containsKey("track-id")) {
            bVarM5483s0.m5473i0(mediaFormat.getInteger("track-id"));
        }
        return bVarM5483s0.m5454P();
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: b */
    public static MediaFormat m90478b(C1072a c1072a) {
        MediaFormat mediaFormat = new MediaFormat();
        m90492p(mediaFormat, "bitrate", c1072a.f4699j);
        m90492p(mediaFormat, "max-bitrate", c1072a.f4698i);
        m90492p(mediaFormat, "channel-count", c1072a.f4679G);
        m90490n(mediaFormat, c1072a.f4677E);
        m90495s(mediaFormat, "mime", c1072a.f4704o);
        m90495s(mediaFormat, "codecs-string", c1072a.f4700k);
        m90491o(mediaFormat, "frame-rate", c1072a.f4715z);
        m90492p(mediaFormat, "width", c1072a.f4711v);
        m90492p(mediaFormat, "height", c1072a.f4712w);
        m90497u(mediaFormat, c1072a.f4707r);
        m90493q(mediaFormat, c1072a.f4681I);
        m90495s(mediaFormat, C11807bt.f67003N, c1072a.f4693d);
        m90492p(mediaFormat, "max-input-size", c1072a.f4705p);
        m90492p(mediaFormat, "sample-rate", c1072a.f4680H);
        m90492p(mediaFormat, "caption-service-number", c1072a.f4684L);
        mediaFormat.setInteger("rotation-degrees", c1072a.f4673A);
        int i10 = c1072a.f4694e;
        m90496t(mediaFormat, "is-autoselect", i10 & 4);
        m90496t(mediaFormat, "is-default", i10 & 1);
        m90496t(mediaFormat, "is-forced-subtitle", i10 & 2);
        mediaFormat.setInteger("encoder-delay", c1072a.f4682J);
        mediaFormat.setInteger("encoder-padding", c1072a.f4683K);
        m90494r(mediaFormat, c1072a.f4674B);
        String str = c1072a.f4690a;
        if (str != null) {
            try {
                mediaFormat.setInteger("track-id", Integer.parseInt(str));
            } catch (NumberFormatException unused) {
            }
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m90479c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: d */
    public static String m90480d(MediaFormat mediaFormat) {
        if (Objects.equals(mediaFormat.getString("mime"), "video/3gpp") && mediaFormat.containsKey("profile") && mediaFormat.containsKey(MapBundleKey.MapObjKey.OBJ_LEVEL)) {
            return C18616j.m90153i(mediaFormat.getInteger("profile"), mediaFormat.getInteger(MapBundleKey.MapObjKey.OBJ_LEVEL));
        }
        return (Objects.equals(mediaFormat.getString("mime"), "video/dolby-vision") && mediaFormat.containsKey("profile") && mediaFormat.containsKey(MapBundleKey.MapObjKey.OBJ_LEVEL)) ? C18616j.m90152h(C18616j.m90159o(mediaFormat.getInteger("profile")), C18616j.m90158n(mediaFormat.getInteger(MapBundleKey.MapObjKey.OBJ_LEVEL))) : m90485i(mediaFormat, "codecs-string", null);
    }

    /* JADX INFO: renamed from: e */
    public static C17564i m90481e(MediaFormat mediaFormat) {
        int iM90483g = m90483g(mediaFormat, "color-standard", -1);
        int iM90483g2 = m90483g(mediaFormat, "color-range", -1);
        int iM90483g3 = m90483g(mediaFormat, "color-transfer", -1);
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
        byte[] bArrM90479c = byteBuffer != null ? m90479c(byteBuffer) : null;
        if (!m90487k(iM90483g)) {
            iM90483g = -1;
        }
        if (!m90486j(iM90483g2)) {
            iM90483g2 = -1;
        }
        if (!m90488l(iM90483g3)) {
            iM90483g3 = -1;
        }
        if (iM90483g == -1 && iM90483g2 == -1 && iM90483g3 == -1 && bArrM90479c == null) {
            return null;
        }
        return new C17564i.b().m85726d(iM90483g).m85725c(iM90483g2).m85727e(iM90483g3).m85728f(bArrM90479c).m85723a();
    }

    /* JADX INFO: renamed from: f */
    public static float m90482f(MediaFormat mediaFormat, float f10) {
        if (!mediaFormat.containsKey("frame-rate")) {
            return f10;
        }
        try {
            return mediaFormat.getFloat("frame-rate");
        } catch (ClassCastException unused) {
            return mediaFormat.getInteger("frame-rate");
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m90483g(MediaFormat mediaFormat, String str, int i10) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i10;
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: h */
    public static float m90484h(MediaFormat mediaFormat, float f10) {
        return (mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) ? mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height") : f10;
    }

    /* JADX INFO: renamed from: i */
    public static String m90485i(MediaFormat mediaFormat, String str, String str2) {
        return mediaFormat.containsKey(str) ? mediaFormat.getString(str) : str2;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m90486j(int i10) {
        return i10 == 2 || i10 == 1 || i10 == -1;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m90487k(int i10) {
        return i10 == 2 || i10 == 1 || i10 == 6 || i10 == -1;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m90488l(int i10) {
        return i10 == 1 || i10 == 3 || i10 == 6 || i10 == 7 || i10 == -1;
    }

    /* JADX INFO: renamed from: m */
    public static void m90489m(MediaFormat mediaFormat, String str, byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m90490n(MediaFormat mediaFormat, C17564i c17564i) {
        if (c17564i != null) {
            m90492p(mediaFormat, "color-transfer", c17564i.f89489c);
            m90492p(mediaFormat, "color-standard", c17564i.f89487a);
            m90492p(mediaFormat, "color-range", c17564i.f89488b);
            m90489m(mediaFormat, "hdr-static-info", c17564i.f89490d);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m90491o(MediaFormat mediaFormat, String str, float f10) {
        if (f10 != -1.0f) {
            mediaFormat.setFloat(str, f10);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m90492p(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: q */
    public static void m90493q(MediaFormat mediaFormat, int i10) {
        int i11;
        if (i10 == -1) {
            return;
        }
        m90492p(mediaFormat, "exo-pcm-encoding-int", i10);
        if (i10 != 0) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 4;
                    if (i10 != 4) {
                        i11 = 21;
                        if (i10 != 21) {
                            i11 = 22;
                            if (i10 != 22) {
                                return;
                            }
                        }
                    }
                }
            }
        } else {
            i11 = 0;
        }
        mediaFormat.setInteger("pcm-encoding", i11);
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: r */
    public static void m90494r(MediaFormat mediaFormat, float f10) {
        int i10;
        mediaFormat.setFloat("exo-pixel-width-height-ratio-float", f10);
        int i11 = MemoryConstants.f12967GB;
        if (f10 < 1.0f) {
            i11 = (int) (f10 * MemoryConstants.f12967GB);
            i10 = 1073741824;
        } else if (f10 > 1.0f) {
            i10 = (int) (MemoryConstants.f12967GB / f10);
        } else {
            i11 = 1;
            i10 = 1;
        }
        mediaFormat.setInteger("sar-width", i11);
        mediaFormat.setInteger("sar-height", i10);
    }

    /* JADX INFO: renamed from: s */
    public static void m90495s(MediaFormat mediaFormat, String str, String str2) {
        if (str2 != null) {
            mediaFormat.setString(str, str2);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m90496t(MediaFormat mediaFormat, String str, int i10) {
        mediaFormat.setInteger(str, i10 != 0 ? 1 : 0);
    }

    /* JADX INFO: renamed from: u */
    public static void m90497u(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            mediaFormat.setByteBuffer("csd-" + i10, ByteBuffer.wrap(list.get(i10)));
        }
    }
}
