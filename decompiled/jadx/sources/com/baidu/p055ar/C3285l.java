package com.baidu.p055ar;

import com.baidu.p055ar.auth.ARAuth;
import com.baidu.p055ar.auth.FeatureCodes;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.l */
/* JADX INFO: loaded from: classes.dex */
public class C3285l {

    /* JADX INFO: renamed from: eu */
    private static volatile Map<String, Integer> f15584eu = m14565ak();

    /* JADX INFO: renamed from: ev */
    private static volatile Map<String, Integer> f15585ev = m14566al();

    /* JADX INFO: renamed from: ak */
    private static Map<String, Integer> m14565ak() {
        HashMap map = new HashMap();
        map.put("com.baidu.ar.vo.VOAR", Integer.valueOf(FeatureCodes.f14127VO));
        Integer numValueOf = Integer.valueOf(FeatureCodes.POSE);
        map.put("com.baidu.ar.pose.PoseAR", numValueOf);
        map.put("com.baidu.ar.stretch.StretchAR", numValueOf);
        map.put("com.baidu.ar.gesture.GestureAR", 1500);
        return map;
    }

    /* JADX INFO: renamed from: al */
    private static Map<String, Integer> m14566al() {
        HashMap map = new HashMap();
        map.put("ability_face_model", Integer.valueOf(FeatureCodes.FACE));
        map.put("ability_face_filter", 1000);
        map.put("ability_makeup_filter", Integer.valueOf(FeatureCodes.BEAUTY_MAKEUP));
        map.put("ability_vo", Integer.valueOf(FeatureCodes.f14127VO));
        Integer numValueOf = Integer.valueOf(FeatureCodes.POSE);
        map.put("ability_pose", numValueOf);
        map.put("ability_body_detect", numValueOf);
        map.put("ability_gesture", 1500);
        map.put("ability_image_segmentation", Integer.valueOf(FeatureCodes.BODY_SEG));
        map.put("ability_sky_segmentation", Integer.valueOf(FeatureCodes.SKY_SEG));
        map.put("ability_hair_segmentation", Integer.valueOf(FeatureCodes.HAIR_SEG));
        map.put("ability_object_detect", 2000);
        map.put("ability_3d_track", Integer.valueOf(FeatureCodes.TRACK_3D));
        return map;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m14567r(String str) {
        if (f15584eu.containsKey(str)) {
            return ARAuth.checkFeatureAuth(f15584eu.get(str).intValue());
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m14568s(String str) {
        if (f15585ev.containsKey(str)) {
            return ARAuth.checkFeatureAuth(f15585ev.get(str).intValue());
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m14569t(String str) {
        if (f15585ev.containsKey(str)) {
            return ARAuth.enableFeature(f15585ev.get(str).intValue());
        }
        return true;
    }
}
