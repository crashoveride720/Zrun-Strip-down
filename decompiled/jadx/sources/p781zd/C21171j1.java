package p781zd;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.util.Range;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: zd.j1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21171j1 {

    /* JADX INFO: renamed from: b */
    public static List f102830b;

    /* JADX INFO: renamed from: a */
    public static final Map f102829a = new HashMap();

    /* JADX INFO: renamed from: c */
    public static final Object f102831c = new Object();

    /* JADX INFO: renamed from: a */
    public static List m98883a(String str) {
        ArrayList arrayList;
        Object obj = f102831c;
        synchronized (obj) {
            Map map = f102829a;
            if (map.containsKey(str)) {
                return (List) map.get(str);
            }
            try {
                synchronized (obj) {
                    try {
                        if (f102830b == null) {
                            f102830b = Arrays.asList(new MediaCodecList(0).getCodecInfos());
                        }
                        arrayList = new ArrayList();
                        for (MediaCodecInfo mediaCodecInfo : f102830b) {
                            if (!mediaCodecInfo.isEncoder() && Arrays.asList(mediaCodecInfo.getSupportedTypes()).contains(str)) {
                                HashMap map2 = new HashMap();
                                map2.put("codecName", mediaCodecInfo.getName());
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                                ArrayList arrayList2 = new ArrayList();
                                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                    arrayList2.add(new Integer[]{Integer.valueOf(codecProfileLevel.profile), Integer.valueOf(codecProfileLevel.level)});
                                }
                                map2.put("profileLevels", arrayList2);
                                MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                                if (videoCapabilities != null) {
                                    map2.put("bitRatesBps", m98884b(videoCapabilities.getBitrateRange()));
                                    map2.put("widthAlignment", Integer.valueOf(videoCapabilities.getWidthAlignment()));
                                    map2.put("heightAlignment", Integer.valueOf(videoCapabilities.getHeightAlignment()));
                                    map2.put("frameRates", m98884b(videoCapabilities.getSupportedFrameRates()));
                                    map2.put("widths", m98884b(videoCapabilities.getSupportedWidths()));
                                    map2.put("heights", m98884b(videoCapabilities.getSupportedHeights()));
                                }
                                map2.put("instancesLimit", Integer.valueOf(capabilitiesForType.getMaxSupportedInstances()));
                                arrayList.add(map2);
                            }
                        }
                        f102829a.put(str, arrayList);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return arrayList;
            } catch (LinkageError e10) {
                e = e10;
                HashMap map3 = new HashMap();
                map3.put(C11869f.f67394U, e.getClass().getSimpleName());
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(map3);
                f102829a.put(str, arrayList3);
                return arrayList3;
            } catch (RuntimeException e11) {
                e = e11;
                HashMap map4 = new HashMap();
                map4.put(C11869f.f67394U, e.getClass().getSimpleName());
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(map4);
                f102829a.put(str, arrayList4);
                return arrayList4;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static Integer[] m98884b(Range range) {
        return new Integer[]{(Integer) range.getLower(), (Integer) range.getUpper()};
    }
}
