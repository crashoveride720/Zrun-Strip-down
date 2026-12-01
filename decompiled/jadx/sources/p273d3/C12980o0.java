package p273d3;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.C1072a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import kg.AbstractC15407z;
import p416jg.C14880c;
import p567q2.C17549a0;
import p631t2.C18616j;
import p631t2.C18642w;
import p631t2.C18643w0;
import p647u2.C18949g;

/* JADX INFO: renamed from: d3.o0 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public final class C12980o0 {

    /* JADX INFO: renamed from: a */
    public static final HashMap<b, List<C12988t>> f73430a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public static int f73431b = -1;

    /* JADX INFO: renamed from: d3.o0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f73432a;

        /* JADX INFO: renamed from: b */
        public final boolean f73433b;

        /* JADX INFO: renamed from: c */
        public final boolean f73434c;

        public b(String str, boolean z10, boolean z11) {
            this.f73432a = str;
            this.f73433b = z10;
            this.f73434c = z11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == b.class) {
                b bVar = (b) obj;
                if (TextUtils.equals(this.f73432a, bVar.f73432a) && this.f73433b == bVar.f73433b && this.f73434c == bVar.f73434c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f73432a.hashCode() + 31) * 31) + (this.f73433b ? 1231 : 1237)) * 31) + (this.f73434c ? 1231 : 1237);
        }
    }

    /* JADX INFO: renamed from: d3.o0$c */
    public static class c extends Exception {
        public c(Throwable th2) {
            super("Failed to query underlying media codecs", th2);
        }
    }

    /* JADX INFO: renamed from: d3.o0$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        MediaCodecInfo mo70070a(int i10);

        /* JADX INFO: renamed from: b */
        boolean mo70071b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: c */
        boolean mo70072c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: d */
        int mo70073d();

        /* JADX INFO: renamed from: e */
        boolean mo70074e();
    }

    /* JADX INFO: renamed from: d3.o0$e */
    public static final class e implements d {

        /* JADX INFO: renamed from: a */
        public final int f73435a;

        /* JADX INFO: renamed from: b */
        public MediaCodecInfo[] f73436b;

        public e(boolean z10, boolean z11, boolean z12) {
            this.f73435a = (z10 || z11 || z12) ? 1 : 0;
        }

        @Override // p273d3.C12980o0.d
        /* JADX INFO: renamed from: a */
        public MediaCodecInfo mo70070a(int i10) {
            m70075f();
            return this.f73436b[i10];
        }

        @Override // p273d3.C12980o0.d
        /* JADX INFO: renamed from: b */
        public boolean mo70071b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // p273d3.C12980o0.d
        /* JADX INFO: renamed from: c */
        public boolean mo70072c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // p273d3.C12980o0.d
        /* JADX INFO: renamed from: d */
        public int mo70073d() {
            m70075f();
            return this.f73436b.length;
        }

        @Override // p273d3.C12980o0.d
        /* JADX INFO: renamed from: e */
        public boolean mo70074e() {
            return true;
        }

        /* JADX INFO: renamed from: f */
        public final void m70075f() {
            if (this.f73436b == null) {
                this.f73436b = new MediaCodecList(this.f73435a).getCodecInfos();
            }
        }
    }

    /* JADX INFO: renamed from: d3.o0$f */
    public interface f<T> {
        /* JADX INFO: renamed from: a */
        int mo70029a(T t10);
    }

    /* JADX INFO: renamed from: A */
    public static boolean m70041A(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m70042B(mediaCodecInfo);
        }
        String strM77251e = C14880c.m77251e(mediaCodecInfo.getName());
        return (strM77251e.startsWith("omx.google.") || strM77251e.startsWith("c2.android.") || strM77251e.startsWith("c2.google.")) ? false : true;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m70042B(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* JADX INFO: renamed from: C */
    public static <T> void m70043C(List<T> list, final f<T> fVar) {
        Collections.sort(list, new Comparator() { // from class: d3.m0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C12980o0.m70044a(fVar, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m70044a(f fVar, Object obj, Object obj2) {
        return fVar.mo70029a(obj2) - fVar.mo70029a(obj);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m70045b(C12988t c12988t) {
        return (c12988t.f73460i ? 2 : 0) + (!c12988t.f73461j ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m70046c(C1072a c1072a, C12988t c12988t) {
        return c12988t.m70106o(c1072a) ? 1 : 0;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m70047d(C12988t c12988t) {
        String str = c12988t.f73452a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m70048e(C1072a c1072a, C12988t c12988t) {
        try {
            return c12988t.m70107p(c1072a) ? 1 : 0;
        } catch (c unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m70049f(String str, List<C12988t> list) {
        if ("audio/raw".equals(str)) {
            m70043C(list, new f() { // from class: d3.l0
                @Override // p273d3.C12980o0.f
                /* JADX INFO: renamed from: a */
                public final int mo70029a(Object obj) {
                    return C12980o0.m70047d((C12988t) obj);
                }
            });
        }
        if (Build.VERSION.SDK_INT >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f73452a)) {
            return;
        }
        list.add(list.remove(0));
    }

    /* JADX INFO: renamed from: g */
    public static String m70050g(C1072a c1072a) {
        Pair<Integer, Integer> pairM70053j;
        if ("audio/eac3-joc".equals(c1072a.f4704o)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(c1072a.f4704o) && (pairM70053j = m70053j(c1072a)) != null) {
            int iIntValue = ((Integer) pairM70053j.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(c1072a.f4704o)) {
            return "video/hevc";
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static List<C12988t> m70051h(InterfaceC12960e0 interfaceC12960e0, C1072a c1072a, boolean z10, boolean z11) throws c {
        String strM70050g = m70050g(c1072a);
        return strM70050g == null ? AbstractC15407z.m79719C() : interfaceC12960e0.mo69981a(strM70050g, z10, z11);
    }

    /* JADX INFO: renamed from: i */
    public static String m70052i(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public static Pair<Integer, Integer> m70053j(C1072a c1072a) {
        return C18616j.m90166v(c1072a);
    }

    /* JADX INFO: renamed from: k */
    public static C12988t m70054k(String str, boolean z10, boolean z11) throws c {
        List<C12988t> listM70055l = m70055l(str, z10, z11);
        if (listM70055l.isEmpty()) {
            return null;
        }
        return listM70055l.get(0);
    }

    /* JADX INFO: renamed from: l */
    public static synchronized List<C12988t> m70055l(String str, boolean z10, boolean z11) throws c {
        try {
            b bVar = new b(str, z10, z11);
            HashMap<b, List<C12988t>> map = f73430a;
            List<C12988t> list = map.get(bVar);
            if (list != null) {
                return list;
            }
            ArrayList<C12988t> arrayListM70056m = m70056m(bVar, new e(z10, z11, str.equals("video/mv-hevc")));
            if (z10) {
                arrayListM70056m.isEmpty();
            }
            m70049f(str, arrayListM70056m);
            AbstractC15407z abstractC15407zM79735w = AbstractC15407z.m79735w(arrayListM70056m);
            map.put(bVar, abstractC15407zM79735w);
            return abstractC15407zM79735w;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX INFO: renamed from: m */
    public static ArrayList<C12988t> m70056m(b bVar, d dVar) throws c {
        String strM70052i;
        String str;
        int i10;
        d dVar2 = dVar;
        try {
            ArrayList<C12988t> arrayList = new ArrayList<>();
            String str2 = bVar.f73432a;
            int iMo70073d = dVar2.mo70073d();
            boolean zMo70074e = dVar2.mo70074e();
            int i11 = 0;
            while (i11 < iMo70073d) {
                MediaCodecInfo mediaCodecInfoMo70070a = dVar2.mo70070a(i11);
                if (m70063t(mediaCodecInfoMo70070a)) {
                    i10 = i11;
                } else {
                    int i12 = i11;
                    String name = mediaCodecInfoMo70070a.getName();
                    if (m70065v(mediaCodecInfoMo70070a, name, zMo70074e, str2) && (strM70052i = m70052i(mediaCodecInfoMo70070a, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoMo70070a.getCapabilitiesForType(strM70052i);
                            boolean zMo70071b = dVar2.mo70071b("tunneled-playback", strM70052i, capabilitiesForType);
                            boolean zMo70072c = dVar2.mo70072c("tunneled-playback", strM70052i, capabilitiesForType);
                            boolean z10 = bVar.f73434c;
                            if ((z10 || !zMo70072c) && (!z10 || zMo70071b)) {
                                boolean zMo70071b2 = dVar2.mo70071b("secure-playback", strM70052i, capabilitiesForType);
                                boolean zMo70072c2 = dVar2.mo70072c("secure-playback", strM70052i, capabilitiesForType);
                                boolean z11 = bVar.f73433b;
                                if ((z11 || !zMo70072c2) && (!z11 || zMo70071b2)) {
                                    try {
                                        boolean zM70066w = m70066w(mediaCodecInfoMo70070a, str2);
                                        boolean zM70068y = m70068y(mediaCodecInfoMo70070a, str2);
                                        boolean zM70041A = m70041A(mediaCodecInfoMo70070a);
                                        try {
                                            if (zMo70074e) {
                                                if (bVar.f73433b != zMo70071b2) {
                                                }
                                                str = strM70052i;
                                                i10 = i12;
                                                arrayList.add(C12988t.m70087E(name, str2, str, capabilitiesForType, zM70066w, zM70068y, zM70041A, false, false));
                                            }
                                            arrayList.add(C12988t.m70087E(name, str2, str, capabilitiesForType, zM70066w, zM70068y, zM70041A, false, false));
                                        } catch (Exception e10) {
                                            e = e10;
                                            C18642w.m90339d("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                            throw e;
                                        }
                                        if (zMo70074e || bVar.f73433b) {
                                            str = strM70052i;
                                            i10 = i12;
                                            if (!zMo70074e && zMo70071b2) {
                                                try {
                                                    try {
                                                        arrayList.add(C12988t.m70087E(name + ".secure", str2, str, capabilitiesForType, zM70066w, zM70068y, zM70041A, false, true));
                                                        return arrayList;
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        name = name;
                                                        C18642w.m90339d("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                                        throw e;
                                                    }
                                                } catch (Exception e12) {
                                                    e = e12;
                                                }
                                            }
                                        }
                                        str = strM70052i;
                                        i10 = i12;
                                    } catch (Exception e13) {
                                        e = e13;
                                        str = strM70052i;
                                    }
                                } else {
                                    i10 = i12;
                                }
                            } else {
                                i10 = i12;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            str = strM70052i;
                        }
                    } else {
                        i10 = i12;
                    }
                }
                i11 = i10 + 1;
                dVar2 = dVar;
            }
            return arrayList;
        } catch (Exception e15) {
            throw new c(e15);
        }
    }

    /* JADX INFO: renamed from: n */
    public static List<C12988t> m70057n(InterfaceC12960e0 interfaceC12960e0, C1072a c1072a, boolean z10, boolean z11) throws c {
        List<C12988t> listMo69981a = interfaceC12960e0.mo69981a(c1072a.f4704o, z10, z11);
        return AbstractC15407z.m79731s().m79745k(listMo69981a).m79745k(m70051h(interfaceC12960e0, c1072a, z10, z11)).m79747m();
    }

    /* JADX INFO: renamed from: o */
    public static List<C12988t> m70058o(List<C12988t> list, final C1072a c1072a) {
        ArrayList arrayList = new ArrayList(list);
        m70043C(arrayList, new f() { // from class: d3.n0
            @Override // p273d3.C12980o0.f
            /* JADX INFO: renamed from: a */
            public final int mo70029a(Object obj) {
                return C12980o0.m70046c(c1072a, (C12988t) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public static List<C12988t> m70059p(List<C12988t> list, final C1072a c1072a) {
        ArrayList arrayList = new ArrayList(list);
        m70043C(arrayList, new f() { // from class: d3.k0
            @Override // p273d3.C12980o0.f
            /* JADX INFO: renamed from: a */
            public final int mo70029a(Object obj) {
                return C12980o0.m70048e(c1072a, (C12988t) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public static List<C12988t> m70060q(List<C12988t> list) {
        ArrayList arrayList = new ArrayList(list);
        m70043C(arrayList, new f() { // from class: d3.j0
            @Override // p273d3.C12980o0.f
            /* JADX INFO: renamed from: a */
            public final int mo70029a(Object obj) {
                return C12980o0.m70045b((C12988t) obj);
            }
        });
        return AbstractC15407z.m79735w(arrayList);
    }

    /* JADX INFO: renamed from: r */
    public static C12988t m70061r() throws c {
        return m70054k("audio/raw", false, false);
    }

    /* JADX INFO: renamed from: s */
    public static Pair<Integer, Integer> m70062s(C1072a c1072a) {
        String strM92076h = C18949g.m92076h(c1072a.f4707r);
        if (strM92076h == null) {
            return null;
        }
        return C18616j.m90169y(strM92076h, C18643w0.m90404a1(strM92076h.trim(), "\\."), c1072a.f4677E);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m70063t(MediaCodecInfo mediaCodecInfo) {
        return Build.VERSION.SDK_INT >= 29 && m70064u(mediaCodecInfo);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m70064u(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* JADX INFO: renamed from: v */
    public static boolean m70065v(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        return z10 || !str.endsWith(".secure");
    }

    /* JADX INFO: renamed from: w */
    public static boolean m70066w(MediaCodecInfo mediaCodecInfo, String str) {
        return Build.VERSION.SDK_INT >= 29 ? m70067x(mediaCodecInfo) : !m70068y(mediaCodecInfo, str);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m70067x(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m70068y(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m70069z(mediaCodecInfo);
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

    /* JADX INFO: renamed from: z */
    public static boolean m70069z(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }
}
