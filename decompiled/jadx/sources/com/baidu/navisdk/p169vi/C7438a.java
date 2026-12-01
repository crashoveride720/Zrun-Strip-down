package com.baidu.navisdk.p169vi;

import android.annotation.SuppressLint;
import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.vi.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7438a {

    /* JADX INFO: renamed from: a */
    private static final String f35625a = "a";

    /* JADX INFO: renamed from: b */
    @SuppressLint({"UseSparseArrays"})
    private static final Map<Integer, Bundle> f35626b = new HashMap();

    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    /* JADX INFO: renamed from: a */
    private static Bundle m39151a(int i10) {
        JNIGuidanceControl jNIGuidanceControl = JNIGuidanceControl.getInstance();
        if (jNIGuidanceControl == null) {
            return null;
        }
        switch (i10) {
            case 4100:
                Bundle bundle = new Bundle();
                jNIGuidanceControl.getSimpleMapInfo(bundle);
                return bundle;
            case 4101:
            case 4102:
            case 4103:
                Bundle bundle2 = new Bundle();
                jNIGuidanceControl.getRasterExpandMapInfo(bundle2);
                return bundle2;
            case 4104:
            case 4105:
            case 4106:
                Bundle bundle3 = new Bundle();
                jNIGuidanceControl.getAssistRemainDist(bundle3);
                int i11 = bundle3.getInt("remainDist");
                Integer numValueOf = Integer.valueOf(i11);
                Bundle bundle4 = new Bundle();
                LogUtil.m37974e(f35625a, "~~~ msgId=" + i10 + ", remain dist=" + numValueOf);
                bundle4.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist, i11);
                bundle4.putString("description", bundle3.getString("description"));
                return bundle4;
            default:
                switch (i10) {
                    case 4108:
                        Bundle bundle5 = new Bundle();
                        jNIGuidanceControl.getCurRoadName(bundle5);
                        return bundle5;
                    case 4109:
                    case 4110:
                    case 4111:
                        Bundle bundle6 = new Bundle();
                        jNIGuidanceControl.getDirectBoardInfo(bundle6);
                        return bundle6;
                    default:
                        switch (i10) {
                            case 4146:
                            case 4147:
                            case 4148:
                                Bundle bundle7 = new Bundle();
                                jNIGuidanceControl.getHighWayInfo(bundle7);
                                return bundle7;
                            default:
                                switch (i10) {
                                    case 4179:
                                    case 4180:
                                    case 4181:
                                        Bundle bundle8 = new Bundle();
                                        jNIGuidanceControl.getDestStreetViewInfo(bundle8);
                                        return bundle8;
                                    default:
                                        switch (i10) {
                                            case 4406:
                                            case 4407:
                                            case 4408:
                                                Bundle bundle9 = new Bundle();
                                                jNIGuidanceControl.getInHighWay(bundle9);
                                                return bundle9;
                                            case 4409:
                                            case 4410:
                                            case 4411:
                                                Bundle bundle10 = new Bundle();
                                                jNIGuidanceControl.getExitFastway(bundle10);
                                                return bundle10;
                                            default:
                                                switch (i10) {
                                                    case 4441:
                                                    case 4442:
                                                    case 4443:
                                                        Bundle bundle11 = new Bundle();
                                                        jNIGuidanceControl.getExitDirectionBoardInfo(bundle11);
                                                        return bundle11;
                                                    default:
                                                        switch (i10) {
                                                            case 4608:
                                                                Bundle bundle12 = new Bundle();
                                                                bundle12.putInt(RouteGuideParams.RGKey.ExpandMap.GetImage, 1);
                                                                jNIGuidanceControl.getVectorExpandMapInfo(bundle12);
                                                                return bundle12;
                                                            case 4609:
                                                                Bundle bundle13 = new Bundle();
                                                                bundle13.putInt(RouteGuideParams.RGKey.ExpandMap.GetImage, 0);
                                                                jNIGuidanceControl.getVectorExpandMapInfo(bundle13);
                                                                return bundle13;
                                                            case 4610:
                                                                Bundle bundle14 = new Bundle();
                                                                jNIGuidanceControl.getVectorExpandMapInfo(bundle14);
                                                                return bundle14;
                                                            default:
                                                                switch (i10) {
                                                                    case 4617:
                                                                    case 4618:
                                                                        Bundle bundle15 = new Bundle();
                                                                        bundle15.putInt(RouteGuideParams.RGKey.ExpandMap.GetImage, 0);
                                                                        jNIGuidanceControl.getVectorExpandMapInfo(bundle15);
                                                                        return bundle15;
                                                                    case 4619:
                                                                        Bundle bundle16 = new Bundle();
                                                                        jNIGuidanceControl.getVectorExpandMapInfo(bundle16);
                                                                        return bundle16;
                                                                    default:
                                                                        return null;
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m39153b(int i10) {
        Bundle bundleM39151a = m39151a(i10);
        if (bundleM39151a != null) {
            m39152a(i10, bundleM39151a);
        }
        return bundleM39151a;
    }

    /* JADX INFO: renamed from: a */
    private static synchronized void m39152a(int i10, Bundle bundle) {
        f35626b.put(Integer.valueOf(i10), bundle);
    }
}
