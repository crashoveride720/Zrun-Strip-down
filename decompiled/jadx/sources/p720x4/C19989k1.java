package p720x4;

import android.media.CamcorderProfile;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import kg.AbstractC15357e0;
import kg.AbstractC15407z;
import kg.C15362g;
import ng.C16475f;
import p416jg.C14880c;
import p567q2.C17549a0;
import p567q2.C17564i;
import p631t2.C18598a;

/* JADX INFO: renamed from: x4.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C19989k1 {

    /* JADX INFO: renamed from: a */
    public static final C15362g<String, MediaCodecInfo> f99144a = C15362g.m79474D();

    /* JADX INFO: renamed from: x4.k1$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m94874a(MediaCodecInfo mediaCodecInfo) {
            return mediaCodecInfo.isHardwareAccelerated();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m94875b(MediaCodecInfo mediaCodecInfo) {
            return mediaCodecInfo.isSoftwareOnly();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m94857a(int i10, int i11) {
        return i10 % 10 == 1 ? (int) (((double) i11) * Math.floor(i10 / i11)) : i11 * Math.round(i10 / i11);
    }

    /* JADX INFO: renamed from: b */
    public static int m94858b(MediaCodecInfo mediaCodecInfo, String str, int i10) {
        int iMax = -1;
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo.getCapabilitiesForType(str).profileLevels) {
            if (codecProfileLevel.profile == i10) {
                iMax = Math.max(iMax, codecProfileLevel.level);
            }
        }
        return iMax;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC15357e0<Integer> m94859c(MediaCodecInfo mediaCodecInfo, String str) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = mediaCodecInfo.getCapabilitiesForType(str).profileLevels;
        AbstractC15357e0.a aVar = new AbstractC15357e0.a();
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
            aVar.mo79454a(Integer.valueOf(codecProfileLevel.profile));
        }
        return aVar.m79459m();
    }

    /* JADX INFO: renamed from: d */
    public static int m94860d(MediaCodecInfo mediaCodecInfo, String str, int i10) {
        MediaCodecInfo.AudioCapabilities audioCapabilities = (MediaCodecInfo.AudioCapabilities) C18598a.m90016e(mediaCodecInfo.getCapabilitiesForType(str).getAudioCapabilities());
        int[] supportedSampleRates = audioCapabilities.getSupportedSampleRates();
        int i11 = 0;
        int i12 = Integer.MAX_VALUE;
        if (supportedSampleRates != null) {
            int length = supportedSampleRates.length;
            while (i11 < length) {
                int i13 = supportedSampleRates[i11];
                if (Math.abs(i13 - i10) < Math.abs(i12 - i10)) {
                    i12 = i13;
                }
                i11++;
            }
            return i12;
        }
        Range<Integer>[] supportedSampleRateRanges = audioCapabilities.getSupportedSampleRateRanges();
        int length2 = supportedSampleRateRanges.length;
        while (i11 < length2) {
            int iIntValue = ((Integer) supportedSampleRateRanges[i11].clamp(Integer.valueOf(i10))).intValue();
            if (Math.abs(iIntValue - i10) < Math.abs(i12 - i10)) {
                i12 = iIntValue;
            }
            i11++;
        }
        return i12;
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC15407z<Integer> m94861e(String str, int i10) {
        byte b10 = 2;
        str.getClass();
        switch (str.hashCode()) {
            case -1851077871:
                b10 = !str.equals("video/dolby-vision") ? (byte) -1 : (byte) 0;
                break;
            case -1662735862:
                b10 = !str.equals("video/av01") ? (byte) -1 : (byte) 1;
                break;
            case -1662541442:
                if (!str.equals("video/hevc")) {
                    b10 = -1;
                }
                break;
            case 1331836730:
                b10 = !str.equals("video/avc") ? (byte) -1 : (byte) 3;
                break;
            case 1599127257:
                b10 = !str.equals("video/x-vnd.on2.vp9") ? (byte) -1 : (byte) 4;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                if (i10 == 7) {
                    return AbstractC15407z.m79720D(256);
                }
                break;
            case 1:
                if (i10 == 7) {
                    return AbstractC15407z.m79720D(2);
                }
                if (i10 == 6) {
                    return AbstractC15407z.m79720D(4096);
                }
                break;
            case 2:
                if (i10 == 7) {
                    return AbstractC15407z.m79720D(2);
                }
                if (i10 == 6) {
                    return AbstractC15407z.m79720D(4096);
                }
                break;
            case 3:
                if (i10 == 7) {
                    return AbstractC15407z.m79720D(16);
                }
                break;
            case 4:
                if (i10 == 7 || i10 == 6) {
                    return AbstractC15407z.m79721E(4096, 8192);
                }
                break;
        }
        return AbstractC15407z.m79719C();
    }

    /* JADX INFO: renamed from: f */
    public static Range<Integer> m94862f(MediaCodecInfo mediaCodecInfo, String str) {
        return ((MediaCodecInfo.VideoCapabilities) C18598a.m90016e(mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities())).getBitrateRange();
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC15407z<Integer> m94863g(MediaCodecInfo mediaCodecInfo, String str) {
        return AbstractC15407z.m79735w(C16475f.m82780c(mediaCodecInfo.getCapabilitiesForType(str).colorFormats));
    }

    /* JADX INFO: renamed from: h */
    public static synchronized AbstractC15407z<MediaCodecInfo> m94864h(String str) {
        m94873q();
        return AbstractC15407z.m79735w(f99144a.get(C14880c.m77251e(str)));
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC15407z<MediaCodecInfo> m94865i(String str, C17564i c17564i) {
        if (Build.VERSION.SDK_INT < 33 || c17564i == null) {
            return AbstractC15407z.m79719C();
        }
        AbstractC15407z<MediaCodecInfo> abstractC15407zM94864h = m94864h(str);
        AbstractC15407z.a aVar = new AbstractC15407z.a();
        for (int i10 = 0; i10 < abstractC15407zM94864h.size(); i10++) {
            MediaCodecInfo mediaCodecInfo = abstractC15407zM94864h.get(i10);
            if (!mediaCodecInfo.isAlias() && m94870n(mediaCodecInfo, str, c17564i)) {
                aVar.mo79454a(mediaCodecInfo);
            }
        }
        return aVar.m79747m();
    }

    /* JADX INFO: renamed from: j */
    public static Size m94866j(MediaCodecInfo mediaCodecInfo, String str, int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities = (MediaCodecInfo.VideoCapabilities) C18598a.m90016e(mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities());
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int iM94857a = m94857a(i10, widthAlignment);
        int iM94857a2 = m94857a(i11, heightAlignment);
        if (m94871o(mediaCodecInfo, str, iM94857a, iM94857a2)) {
            return new Size(iM94857a, iM94857a2);
        }
        float[] fArr = {0.95f, 0.9f, 0.85f, 0.8f, 0.75f, 0.7f, 0.6666667f, 0.6f, 0.55f, 0.5f, 0.4f, 0.33333334f, 0.25f};
        for (int i12 = 0; i12 < 13; i12++) {
            float f10 = fArr[i12];
            int iM94857a3 = m94857a(Math.round(i10 * f10), widthAlignment);
            int iM94857a4 = m94857a(Math.round(i11 * f10), heightAlignment);
            if (m94871o(mediaCodecInfo, str, iM94857a3, iM94857a4)) {
                return new Size(iM94857a3, iM94857a4);
            }
        }
        int iIntValue = ((Integer) videoCapabilities.getSupportedHeightsFor(((Integer) videoCapabilities.getSupportedWidths().clamp(Integer.valueOf(i10))).intValue()).clamp(Integer.valueOf(i11))).intValue();
        if (iIntValue != i11) {
            i10 = m94857a((int) Math.round((((double) i10) * ((double) iIntValue)) / ((double) i11)), widthAlignment);
            i11 = m94857a(iIntValue, heightAlignment);
        }
        if (m94871o(mediaCodecInfo, str, i10, i11)) {
            return new Size(i10, i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m94867k(MediaCodecInfo mediaCodecInfo, String str, int i10) {
        return ((MediaCodecInfo.EncoderCapabilities) C18598a.m90016e(mediaCodecInfo.getCapabilitiesForType(str).getEncoderCapabilities())).isBitrateModeSupported(i10);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m94868l(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        return mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported(str2);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m94869m(MediaCodecInfo mediaCodecInfo, String str) {
        return Build.VERSION.SDK_INT >= 29 ? a.m94874a(mediaCodecInfo) : !m94872p(mediaCodecInfo, str);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m94870n(MediaCodecInfo mediaCodecInfo, String str, C17564i c17564i) {
        if (!str.equals("video/dolby-vision") && !m94868l(mediaCodecInfo, str, "hdr-editing") && (c17564i.f89489c != 7 || Build.VERSION.SDK_INT < 35 || !m94868l(mediaCodecInfo, str, "hlg-editing"))) {
            return false;
        }
        AbstractC15407z<Integer> abstractC15407zM94861e = m94861e(str, c17564i.f89489c);
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo.getCapabilitiesForType(str).profileLevels) {
            if (abstractC15407zM94861e.contains(Integer.valueOf(codecProfileLevel.profile))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m94871o(MediaCodecInfo mediaCodecInfo, String str, int i10, int i11) {
        if (((MediaCodecInfo.VideoCapabilities) C18598a.m90016e(mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities())).isSizeSupported(i10, i11)) {
            return true;
        }
        if (i10 == 1920 && i11 == 1080) {
            return CamcorderProfile.hasProfile(6);
        }
        if (i10 == 3840 && i11 == 2160) {
            return CamcorderProfile.hasProfile(8);
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m94872p(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return a.m94875b(mediaCodecInfo);
        }
        if (C17549a0.m85623l(str)) {
            return true;
        }
        String strM77251e = C14880c.m77251e(mediaCodecInfo.getName());
        if (strM77251e.startsWith("arc.")) {
            return false;
        }
        return strM77251e.startsWith("omx.google.") || strM77251e.startsWith("omx.ffmpeg.") || (strM77251e.startsWith("omx.sec.") && strM77251e.contains(".sw.")) || strM77251e.equals("omx.qcom.video.decoder.hevcswvdec") || strM77251e.startsWith("c2.android.") || strM77251e.startsWith("c2.google.") || !(strM77251e.startsWith("omx.") || strM77251e.startsWith("c2."));
    }

    /* JADX INFO: renamed from: q */
    public static synchronized void m94873q() {
        if (f99144a.mo79460j()) {
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                if (mediaCodecInfo.isEncoder()) {
                    for (String str : mediaCodecInfo.getSupportedTypes()) {
                        f99144a.put(C14880c.m77251e(str), mediaCodecInfo);
                    }
                }
            }
        }
    }
}
