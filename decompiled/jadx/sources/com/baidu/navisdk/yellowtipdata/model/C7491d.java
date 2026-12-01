package com.baidu.navisdk.yellowtipdata.model;

import com.baidu.entity.p068pb.CloudDataBase;
import com.baidu.entity.p068pb.CloudDataCom;
import com.baidu.entity.p068pb.NaviRpCloudData;
import com.baidu.entity.p068pb.OnRouteData;
import com.baidu.entity.p068pb.OutRouteData;
import com.baidu.entity.p068pb.cloud_yellow_tips_t;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.jni.nativeif.JNICloudDataInterface;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.yellowtipdata.model.data.C7495d;
import com.baidu.navisdk.yellowtipdata.model.data.C7499h;
import com.baidu.platform.comjni.tools.ProtobufUtils;
import com.google.protobuf.micro.ByteStringMicro;
import com.google.protobuf.micro.MessageMicro;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C7491d {

    /* JADX INFO: renamed from: a */
    private ArrayList<ArrayList<C7495d>> f35943a;

    public C7491d() {
        new HashMap();
        this.f35943a = new ArrayList<>();
        new ArrayList();
        new ArrayList();
        new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    private final NaviRpCloudData m39613b(byte[] bArr) {
        if (bArr == null) {
            EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a("YellowTipDataParse", "RouteResult core log, parseToNaviRpCloudData --> pb is null, create default card data!!!");
            }
            return null;
        }
        try {
            MessageMicro messageLite = ProtobufUtils.getMessageLite(NaviRpCloudData.class.getSimpleName(), bArr);
            if (messageLite instanceof NaviRpCloudData) {
                return (NaviRpCloudData) messageLite;
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i2 = EnumC7268i.B4NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38116c("YellowTipDataParse", "parseToNaviRpCloudData --> e = " + e10.getMessage());
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0136 A[EDGE_INSN: B:56:0x0136->B:57:0x0139 BREAK  A[LOOP:0: B:26:0x00b1->B:55:0x0131], PHI: r3
      0x0136: PHI (r3v5 long) = (r3v0 long), (r3v0 long), (r3v25 long) binds: [B:19:0x0089, B:24:0x00aa, B:120:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public final void m39615a(String[] strArr, int i10) {
        cloud_yellow_tips_t cloud_yellow_tips_tVar;
        cloud_yellow_tips_t cloud_yellow_tips_tVarM39612a;
        CloudDataBase base;
        CloudDataBase base2;
        CloudDataBase base3;
        CloudDataBase base4;
        m39614a();
        JNICloudDataInterface cloudDataInterface = DefaultJniNavControl.sInstance.getCloudDataInterface();
        long j10 = 1000;
        byte[] cloudDataPB = cloudDataInterface != null ? cloudDataInterface.getCloudDataPB(1000L) : null;
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("requestData --> routeMd5Array = ");
            sb2.append(Arrays.toString(strArr));
            sb2.append(", pb.size = ");
            sb2.append(cloudDataPB != null ? Integer.valueOf(cloudDataPB.length) : null);
            enumC7268i.m38122e("YellowTipDataParse", sb2.toString());
        }
        HashMap map = new HashMap();
        NaviRpCloudData naviRpCloudDataM39613b = m39613b(cloudDataPB);
        if (naviRpCloudDataM39613b != null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("YellowTipDataParse", "requestData --> rpCloudData = " + naviRpCloudDataM39613b + ", outRouteData = " + naviRpCloudDataM39613b.getOutRouteData() + ", onRouteDataListSize = " + naviRpCloudDataM39613b.getOnRouteDataCount());
            }
            OutRouteData outRouteData = naviRpCloudDataM39613b.getOutRouteData();
            if (outRouteData != null) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("YellowTipDataParse", "requestData --> outRouteData dataCount = " + outRouteData.getDataCount());
                }
                List<CloudDataCom> dataList = outRouteData.getDataList();
                if (dataList == null) {
                    j10 = j10;
                    cloud_yellow_tips_tVarM39612a = null;
                    break;
                }
                Iterator<T> it = dataList.iterator();
                int i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        j10 = j10;
                        cloud_yellow_tips_tVarM39612a = null;
                        break;
                    }
                    Object next = it.next();
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        C20803r.m97734u();
                    }
                    CloudDataCom cloudDataCom = (CloudDataCom) next;
                    EnumC7268i enumC7268i2 = EnumC7268i.ROUTE_RESULT;
                    if (enumC7268i2.m38120d()) {
                        StringBuilder sb3 = new StringBuilder("requestData --> outRouteData 第");
                        sb3.append(i11);
                        sb3.append("个数据, dataId = ");
                        sb3.append((cloudDataCom == null || (base4 = cloudDataCom.getBase()) == null) ? null : Long.valueOf(base4.getDataId()));
                        sb3.append(", detail pb size ");
                        ByteStringMicro detail = cloudDataCom.getDetail();
                        sb3.append(detail != null ? Integer.valueOf(detail.size()) : null);
                        enumC7268i2.m38122e("YellowTipDataParse", sb3.toString());
                    }
                    if (cloudDataCom != null && (base3 = cloudDataCom.getBase()) != null && base3.getDataId() == j10) {
                        ByteStringMicro detail2 = cloudDataCom.getDetail();
                        cloud_yellow_tips_tVarM39612a = m39612a(detail2 != null ? detail2.toByteArray() : null);
                        break;
                    } else {
                        i11 = i12;
                        j10 = j10;
                    }
                }
            } else {
                j10 = j10;
                cloud_yellow_tips_tVarM39612a = null;
                break;
            }
            List<OnRouteData> onRouteDataList = naviRpCloudDataM39613b.getOnRouteDataList();
            if (onRouteDataList != null) {
                Iterator it2 = onRouteDataList.iterator();
                int i13 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        C20803r.m97734u();
                    }
                    OnRouteData onRouteData = (OnRouteData) next2;
                    EnumC7268i enumC7268i3 = EnumC7268i.ROUTE_RESULT;
                    if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38122e("YellowTipDataParse", "requestData --> onRouteData 第" + i13 + "条路线, routeMd5 = " + onRouteData.getMd5() + ", dataCount = " + onRouteData.getDataCount());
                    }
                    List<CloudDataCom> dataList2 = onRouteData.getDataList();
                    if (dataList2 == null) {
                        it2 = it2;
                        cloud_yellow_tips_tVarM39612a = cloud_yellow_tips_tVarM39612a;
                        break;
                        break;
                    }
                    Iterator<T> it3 = dataList2.iterator();
                    int i15 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            it2 = it2;
                            cloud_yellow_tips_tVarM39612a = cloud_yellow_tips_tVarM39612a;
                            break;
                        }
                        Object next3 = it3.next();
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            C20803r.m97734u();
                        }
                        CloudDataCom cloudDataCom2 = (CloudDataCom) next3;
                        EnumC7268i enumC7268i4 = EnumC7268i.ROUTE_RESULT;
                        if (enumC7268i4.m38120d()) {
                            StringBuilder sb4 = new StringBuilder("requestData --> onRouteData 第");
                            sb4.append(i13);
                            sb4.append("条路线, 第");
                            sb4.append(i15);
                            sb4.append("个数据, dataId = ");
                            sb4.append((cloudDataCom2 == null || (base2 = cloudDataCom2.getBase()) == null) ? null : Long.valueOf(base2.getDataId()));
                            sb4.append(", detail pb size ");
                            ByteStringMicro detail3 = cloudDataCom2.getDetail();
                            sb4.append(detail3 != null ? Integer.valueOf(detail3.size()) : null);
                            enumC7268i4.m38122e("YellowTipDataParse", sb4.toString());
                        }
                        if (cloudDataCom2 != null && (base = cloudDataCom2.getBase()) != null && base.getDataId() == j10) {
                            ByteStringMicro detail4 = cloudDataCom2.getDetail();
                            cloud_yellow_tips_t cloud_yellow_tips_tVarM39612a2 = m39612a(detail4 != null ? detail4.toByteArray() : null);
                            if (cloud_yellow_tips_tVarM39612a2 == null) {
                                break;
                            }
                            String md5 = onRouteData.getMd5();
                            md5.getClass();
                            map.put(md5, cloud_yellow_tips_tVarM39612a2);
                            break;
                        }
                        i15 = i16;
                        it2 = it2;
                        cloud_yellow_tips_tVarM39612a = cloud_yellow_tips_tVarM39612a;
                    }
                    i13 = i14;
                    it2 = it2;
                    cloud_yellow_tips_tVarM39612a = cloud_yellow_tips_tVarM39612a;
                }
            }
            cloud_yellow_tips_tVar = cloud_yellow_tips_tVarM39612a;
        } else {
            cloud_yellow_tips_tVar = null;
        }
        EnumC7268i enumC7268i5 = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i5.m38120d()) {
            enumC7268i5.m38122e("YellowTipDataParse", "requestData --> outRouteCloudYellow = " + cloud_yellow_tips_tVar + ", onRouteCloudYellowMap = " + map);
        }
        ArrayList<ArrayList<C7495d>> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        HashMap map2 = new HashMap();
        if (strArr != null) {
            int length = strArr.length;
            int i17 = 0;
            int i18 = 0;
            while (i17 < length) {
                String str = strArr[i17];
                int i19 = i18 + 1;
                if (i18 < i10) {
                    C7499h c7499hM39773a = C7499h.f36037e.m39773a(str, (cloud_yellow_tips_t) map.get(str), cloud_yellow_tips_tVar);
                    map2.put(str, c7499hM39773a);
                    arrayList.add(c7499hM39773a.m39770d());
                    arrayList2.add(c7499hM39773a.m39767a());
                    arrayList3.add(c7499hM39773a.m39769c());
                    arrayList4.add(c7499hM39773a.m39768b());
                }
                i17++;
                i18 = i19;
            }
        }
        this.f35943a = arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<ArrayList<C7495d>> m39616b() {
        return (ArrayList) C20771a0.m97517F0(this.f35943a);
    }

    /* JADX INFO: renamed from: a */
    public final void m39614a() {
        new HashMap();
        this.f35943a = new ArrayList<>();
        new ArrayList();
        new ArrayList();
        new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    private final cloud_yellow_tips_t m39612a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            MessageMicro messageLite = ProtobufUtils.getMessageLite(cloud_yellow_tips_t.class.getSimpleName(), bArr);
            if (messageLite instanceof cloud_yellow_tips_t) {
                return (cloud_yellow_tips_t) messageLite;
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.B4NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38116c("YellowTipDataRepository", "parseToCloudYellowTip --> e = " + e10.getMessage());
            }
        }
        return null;
    }
}
