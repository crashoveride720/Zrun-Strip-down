package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"InlinedApi"})
public final class ex5 {

    /* JADX INFO: renamed from: a */
    public static final HashMap f47213a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static lw5 m48951a(String str, boolean z10, boolean z11) throws yw5 {
        List listM48952b = m48952b("audio/raw", false, false);
        if (listM48952b.isEmpty()) {
            return null;
        }
        return (lw5) listM48952b.get(0);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0199  */
    /* JADX WARN: Code duplicated, block: B:108:0x019d  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:148:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a1 A[EDGE_INSN: B:39:0x00a1->B:63:0x00f9 BREAK  A[LOOP:1: B:24:0x0069->B:28:0x0077]] */
    /* JADX WARN: Code duplicated, block: B:78:0x0133 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0135  */
    /* JADX WARN: Code duplicated, block: B:81:0x0139  */
    /* JADX WARN: Code duplicated, block: B:90:0x0153 A[Catch: all -> 0x0051, Exception -> 0x014b, TRY_LEAVE, TryCatch #0 {all -> 0x0051, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x002b, B:11:0x0039, B:13:0x0043, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:65:0x00fc, B:67:0x0108, B:74:0x011d, B:82:0x013c, B:85:0x0144, B:94:0x015d, B:96:0x0167, B:109:0x01ac, B:118:0x01c1, B:119:0x01ee, B:99:0x0176, B:101:0x0186, B:103:0x018e, B:90:0x0153, B:28:0x0077, B:29:0x007c, B:31:0x0084, B:34:0x0090, B:36:0x0098, B:41:0x00a6, B:43:0x00ae, B:45:0x00b6, B:48:0x00c1, B:50:0x00c9, B:53:0x00d4, B:55:0x00dc, B:58:0x00e7, B:60:0x00ef, B:125:0x0201, B:126:0x0204, B:128:0x020c, B:129:0x0211, B:131:0x0217, B:133:0x021d, B:135:0x022e, B:136:0x0237, B:139:0x0240, B:140:0x0246), top: B:143:0x0009, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0159  */
    /* JADX WARN: Code duplicated, block: B:93:0x015b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0167 A[Catch: all -> 0x0051, Exception -> 0x016e, TryCatch #0 {all -> 0x0051, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x002b, B:11:0x0039, B:13:0x0043, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:65:0x00fc, B:67:0x0108, B:74:0x011d, B:82:0x013c, B:85:0x0144, B:94:0x015d, B:96:0x0167, B:109:0x01ac, B:118:0x01c1, B:119:0x01ee, B:99:0x0176, B:101:0x0186, B:103:0x018e, B:90:0x0153, B:28:0x0077, B:29:0x007c, B:31:0x0084, B:34:0x0090, B:36:0x0098, B:41:0x00a6, B:43:0x00ae, B:45:0x00b6, B:48:0x00c1, B:50:0x00c9, B:53:0x00d4, B:55:0x00dc, B:58:0x00e7, B:60:0x00ef, B:125:0x0201, B:126:0x0204, B:128:0x020c, B:129:0x0211, B:131:0x0217, B:133:0x021d, B:135:0x022e, B:136:0x0237, B:139:0x0240, B:140:0x0246), top: B:143:0x0009, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0176 A[Catch: all -> 0x0051, Exception -> 0x016e, TryCatch #0 {all -> 0x0051, blocks: (B:4:0x0009, B:8:0x001a, B:9:0x002b, B:11:0x0039, B:13:0x0043, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:65:0x00fc, B:67:0x0108, B:74:0x011d, B:82:0x013c, B:85:0x0144, B:94:0x015d, B:96:0x0167, B:109:0x01ac, B:118:0x01c1, B:119:0x01ee, B:99:0x0176, B:101:0x0186, B:103:0x018e, B:90:0x0153, B:28:0x0077, B:29:0x007c, B:31:0x0084, B:34:0x0090, B:36:0x0098, B:41:0x00a6, B:43:0x00ae, B:45:0x00b6, B:48:0x00c1, B:50:0x00c9, B:53:0x00d4, B:55:0x00dc, B:58:0x00e7, B:60:0x00ef, B:125:0x0201, B:126:0x0204, B:128:0x020c, B:129:0x0211, B:131:0x0217, B:133:0x021d, B:135:0x022e, B:136:0x0237, B:139:0x0240, B:140:0x0246), top: B:143:0x0009, inners: #6 }] */
    /* JADX INFO: renamed from: b */
    public static synchronized List m48952b(String str, boolean z10, boolean z11) throws yw5 {
        zw5 zw5Var;
        int i10;
        int i11;
        String str2;
        String str3;
        int i12;
        boolean zIsFeatureSupported;
        boolean z12;
        boolean z13;
        int i13;
        boolean zIsHardwareAccelerated;
        boolean zM48958h;
        boolean z14;
        String strM53735a;
        boolean zIsVendor;
        try {
            xw5 xw5Var = new xw5(str, z10, z11);
            HashMap map = f47213a;
            List list = (List) map.get(xw5Var);
            if (list != null) {
                return list;
            }
            zw5 zw5Var2 = new zw5(z10, z11, str.equals("video/mv-hevc"));
            try {
                ArrayList arrayList = new ArrayList();
                String str4 = xw5Var.f59948a;
                int iM58820a = zw5Var2.m58820a();
                int i14 = 0;
                while (i14 < iM58820a) {
                    MediaCodecInfo mediaCodecInfoM58821b = zw5Var2.m58821b(i14);
                    if (Build.VERSION.SDK_INT < 29 || !mediaCodecInfoM58821b.isAlias()) {
                        int i15 = iM58820a;
                        String name = mediaCodecInfoM58821b.getName();
                        if (mediaCodecInfoM58821b.isEncoder()) {
                            zw5Var = zw5Var2;
                        } else {
                            String[] supportedTypes = mediaCodecInfoM58821b.getSupportedTypes();
                            int length = supportedTypes.length;
                            zw5Var = zw5Var2;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length) {
                                    if (!str4.equals("video/dolby-vision")) {
                                        if (!str4.equals("video/mv-hevc")) {
                                            if (!str4.equals("audio/alac") || !"OMX.lge.alac.decoder".equals(name)) {
                                                if (!str4.equals("audio/flac") || !"OMX.lge.flac.decoder".equals(name)) {
                                                    if (!str4.equals("audio/ac3") || !"OMX.lge.ac3.decoder".equals(name)) {
                                                        str2 = null;
                                                        break;
                                                    }
                                                    str2 = "audio/lg-ac3";
                                                    break;
                                                }
                                                str2 = "audio/x-lg-flac";
                                                break;
                                            }
                                            str2 = "audio/x-lg-alac";
                                            break;
                                        }
                                        if (!"c2.qti.mvhevc.decoder".equals(name) && !"c2.qti.mvhevc.decoder.secure".equals(name)) {
                                            str2 = null;
                                            break;
                                        }
                                        str2 = "video/x-mvhevc";
                                        break;
                                    }
                                    if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        if (!"OMX.RTK.video.decoder".equals(name) && !"OMX.realtek.video.decoder.tunneled".equals(name)) {
                                            str2 = null;
                                            break;
                                        }
                                        str2 = "video/dv_hevc";
                                        break;
                                    }
                                    str2 = "video/hevcdv";
                                    break;
                                }
                                int i17 = length;
                                str2 = supportedTypes[i16];
                                if (str2.equalsIgnoreCase(str4)) {
                                    break;
                                }
                                i16++;
                                length = i17;
                            }
                            if (str2 != null) {
                                i10 = i14;
                                try {
                                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoM58821b.getCapabilitiesForType(str2);
                                    boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("tunneled-playback");
                                    String str5 = str2;
                                    try {
                                        boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                                        if (xw5Var.f59950c) {
                                            if (zIsFeatureSupported2) {
                                                zIsFeatureSupported = capabilitiesForType.isFeatureSupported("secure-playback");
                                                boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                                z12 = xw5Var.f59949b;
                                                if (!z12) {
                                                }
                                                if (z12) {
                                                    z13 = zIsFeatureSupported;
                                                } else if (zIsFeatureSupported) {
                                                    z13 = true;
                                                }
                                                i13 = Build.VERSION.SDK_INT;
                                                if (i13 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoM58821b.isHardwareAccelerated();
                                                } else if (m48958h(mediaCodecInfoM58821b, str4)) {
                                                    zIsHardwareAccelerated = false;
                                                } else {
                                                    zIsHardwareAccelerated = true;
                                                }
                                                zM48958h = m48958h(mediaCodecInfoM58821b, str4);
                                                z14 = zIsHardwareAccelerated;
                                                if (i13 >= 29) {
                                                    zIsVendor = mediaCodecInfoM58821b.isVendor();
                                                } else {
                                                    strM53735a = o54.m53735a(mediaCodecInfoM58821b.getName());
                                                    if (strM53735a.startsWith("omx.google.")) {
                                                        zIsVendor = false;
                                                    } else {
                                                        zIsVendor = false;
                                                    }
                                                }
                                                if (z12 == z13) {
                                                    str3 = str5;
                                                    i10 = i10;
                                                    i11 = i15;
                                                    name = name;
                                                    i12 = 1;
                                                    arrayList.add(lw5.m52501a(name, str4, str3, capabilitiesForType, z14, zM48958h, zIsVendor, false, false));
                                                } else {
                                                    i11 = i15;
                                                    i10 = i10;
                                                }
                                            }
                                        } else if (!zIsFeatureRequired) {
                                            zIsFeatureSupported = capabilitiesForType.isFeatureSupported("secure-playback");
                                            boolean zIsFeatureRequired3 = capabilitiesForType.isFeatureRequired("secure-playback");
                                            z12 = xw5Var.f59949b;
                                            if (!z12 || !zIsFeatureRequired3) {
                                                if (z12) {
                                                    z13 = zIsFeatureSupported;
                                                } else if (zIsFeatureSupported) {
                                                    z13 = true;
                                                }
                                                i13 = Build.VERSION.SDK_INT;
                                                if (i13 >= 29) {
                                                    try {
                                                        zIsHardwareAccelerated = mediaCodecInfoM58821b.isHardwareAccelerated();
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        str3 = str5;
                                                        name = name;
                                                        i12 = 1;
                                                        StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 24 + str3.length() + i12);
                                                        sb2.append("Failed to query codec ");
                                                        sb2.append(name);
                                                        sb2.append(" (");
                                                        sb2.append(str3);
                                                        sb2.append(")");
                                                        t82.m56037e("MediaCodecUtil", sb2.toString());
                                                        throw e;
                                                    }
                                                } else if (m48958h(mediaCodecInfoM58821b, str4)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                try {
                                                    zM48958h = m48958h(mediaCodecInfoM58821b, str4);
                                                    z14 = zIsHardwareAccelerated;
                                                    if (i13 >= 29) {
                                                        zIsVendor = mediaCodecInfoM58821b.isVendor();
                                                    } else {
                                                        strM53735a = o54.m53735a(mediaCodecInfoM58821b.getName());
                                                        if (strM53735a.startsWith("omx.google.") || strM53735a.startsWith("c2.android.") || strM53735a.startsWith("c2.google.")) {
                                                            zIsVendor = false;
                                                        } else {
                                                            zIsVendor = true;
                                                        }
                                                    }
                                                    if (z12 == z13) {
                                                        str3 = str5;
                                                        i10 = i10;
                                                        i11 = i15;
                                                        name = name;
                                                        i12 = 1;
                                                        try {
                                                            arrayList.add(lw5.m52501a(name, str4, str3, capabilitiesForType, z14, zM48958h, zIsVendor, false, false));
                                                        } catch (Exception e11) {
                                                            e = e11;
                                                            StringBuilder sb3 = new StringBuilder(String.valueOf(name).length() + 24 + str3.length() + i12);
                                                            sb3.append("Failed to query codec ");
                                                            sb3.append(name);
                                                            sb3.append(" (");
                                                            sb3.append(str3);
                                                            sb3.append(")");
                                                            t82.m56037e("MediaCodecUtil", sb3.toString());
                                                            throw e;
                                                        }
                                                    } else {
                                                        i11 = i15;
                                                        i10 = i10;
                                                    }
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    str3 = str5;
                                                    name = name;
                                                    i12 = 1;
                                                }
                                            }
                                        }
                                    } catch (Exception e13) {
                                        e = e13;
                                        str3 = str5;
                                    }
                                } catch (Exception e14) {
                                    e = e14;
                                    str3 = str2;
                                }
                            }
                            i11 = i15;
                        }
                        i10 = i14;
                        i11 = i15;
                    } else {
                        zw5Var = zw5Var2;
                        i11 = iM58820a;
                        i10 = i14;
                    }
                    i14 = i10 + 1;
                    iM58820a = i11;
                    zw5Var2 = zw5Var;
                }
                if (z10) {
                    arrayList.isEmpty();
                }
                if ("audio/raw".equals(str)) {
                    m48959i(arrayList, new dx5() { // from class: com.google.android.gms.internal.ads.ax5
                        @Override // com.google.android.gms.internal.ads.dx5
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ int mo46689a(Object obj) {
                            HashMap map2 = ex5.f47213a;
                            String str6 = ((lw5) obj).f52309a;
                            return (str6.startsWith("OMX.google") || str6.startsWith("c2.android")) ? 1 : 0;
                        }
                    });
                }
                if (Build.VERSION.SDK_INT < 32 && arrayList.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((lw5) arrayList.get(0)).f52309a)) {
                    arrayList.add((lw5) arrayList.remove(0));
                }
                m94 m94VarM52742y = m94.m52742y(arrayList);
                map.put(xw5Var, m94VarM52742y);
                return m94VarM52742y;
            } catch (Exception e15) {
                throw new yw5(e15, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static List m48953c(ww5 ww5Var, lv5 lv5Var, boolean z10, boolean z11) throws yw5 {
        List listMo57183a = ww5Var.mo57183a(lv5Var.f52281p, z10, z11);
        List listM48954d = m48954d(ww5Var, lv5Var, z10, z11);
        dc4 dc4Var = m94.f52503b;
        i94 i94Var = new i94();
        i94Var.m50655i(listMo57183a);
        i94Var.m50655i(listM48954d);
        return i94Var.m50656j();
    }

    /* JADX INFO: renamed from: d */
    public static List m48954d(ww5 ww5Var, lv5 lv5Var, boolean z10, boolean z11) throws yw5 {
        String strM48957g = m48957g(lv5Var);
        return strM48957g == null ? m94.m52735r() : ww5Var.mo57183a(strM48957g, z10, z11);
    }

    /* JADX INFO: renamed from: e */
    public static List m48955e(final Context context, List list, final lv5 lv5Var) {
        ArrayList arrayList = new ArrayList(list);
        m48959i(arrayList, new dx5() { // from class: com.google.android.gms.internal.ads.cx5
            @Override // com.google.android.gms.internal.ads.dx5
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int mo46689a(Object obj) {
                HashMap map = ex5.f47213a;
                return ((lw5) obj).m52506d(context, lv5Var) ? 1 : 0;
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static MediaCodecInfo.CodecProfileLevel m48956f(int i10, int i11) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i10;
        codecProfileLevel.level = i11;
        return codecProfileLevel;
    }

    /* JADX INFO: renamed from: g */
    public static String m48957g(lv5 lv5Var) {
        ar1 ar1VarM47255f;
        String str = lv5Var.f52281p;
        if ("audio/eac3-joc".equals(str)) {
            if (Objects.equals(Build.MANUFACTURER, "Google")) {
                return null;
            }
            return "audio/eac3";
        }
        if ("audio/vnd.dts.hd".equals(str) || "audio/vnd.dts.uhd;profile=p2".equals(str)) {
            return "audio/vnd.dts";
        }
        if ("video/dolby-vision".equals(str) && (ar1VarM47255f = bs1.m47255f(lv5Var)) != null && ar1VarM47255f.m46495c()) {
            int iM46493a = ar1VarM47255f.m46493a();
            if (iM46493a == 16 || iM46493a == 256) {
                return "video/hevc";
            }
            if (iM46493a == 512) {
                return "video/avc";
            }
            if (iM46493a == 1024) {
                y15 y15Var = lv5Var.f52254G;
                if (y15Var != null && y15Var.f60043c == 6 && y15Var.f60042b == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m48958h(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (C9676yh.m58223a(str)) {
            return true;
        }
        String strM53735a = o54.m53735a(mediaCodecInfo.getName());
        if (strM53735a.startsWith("arc.")) {
            return false;
        }
        if (strM53735a.startsWith("omx.google.") || strM53735a.startsWith("omx.ffmpeg.") || ((strM53735a.startsWith("omx.sec.") && strM53735a.contains(".sw.")) || strM53735a.equals("omx.qcom.video.decoder.hevcswvdec") || strM53735a.startsWith("c2.android.") || strM53735a.startsWith("c2.google."))) {
            return true;
        }
        return (strM53735a.startsWith("omx.") || strM53735a.startsWith("c2.")) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public static void m48959i(List list, final dx5 dx5Var) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.bx5
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                HashMap map = ex5.f47213a;
                dx5 dx5Var2 = dx5Var;
                return dx5Var2.mo46689a(obj2) - dx5Var2.mo46689a(obj);
            }
        });
    }
}
