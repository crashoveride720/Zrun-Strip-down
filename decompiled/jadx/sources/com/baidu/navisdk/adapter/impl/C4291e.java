package com.baidu.navisdk.adapter.impl;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.baidu.entity.p068pb.Cars;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.navisdk.C4263a;
import com.baidu.navisdk.adapter.impl.base.BNaviAuthManager;
import com.baidu.navisdk.adapter.struct.BNPassCityInfo;
import com.baidu.navisdk.adapter.struct.BNRouteDetail;
import com.baidu.navisdk.adapter.struct.BNRoutePlanInfos;
import com.baidu.navisdk.adapter.struct.BNRoutePlanItem;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.framework.utils.C5278b;
import com.baidu.navisdk.pbprocess.C5408a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.pbanaliysis.C7381b;
import com.baidu.nplatform.comapi.basestruct.C7503a;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comjni.tools.JNITools;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.protobuf.micro.MessageMicro;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4291e {
    /* JADX INFO: renamed from: a */
    private static void m18947a(Cars cars, int i10, BNRoutePlanInfos bNRoutePlanInfos) {
        if (cars == null || cars.getContent() == null || cars.getContent().getLongDistanceInfoCount() == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        ArrayList<ArrayList<BNPassCityInfo>> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < i10; i11++) {
            ArrayList<BNPassCityInfo> arrayList2 = new ArrayList<>();
            List<Cars.Content.LongDistanceInfo.ViaCityInfo> arrayList3 = new ArrayList<>();
            if (i11 < cars.getContent().getLongDistanceInfoCount()) {
                arrayList3 = cars.getContent().getLongDistanceInfo(i11).getViaCityInfoList();
            }
            if (arrayList3 != null && arrayList3.size() > 0) {
                if (arrayList3.size() <= 2) {
                    for (Cars.Content.LongDistanceInfo.ViaCityInfo viaCityInfo : arrayList3) {
                        if (viaCityInfo != null) {
                            arrayList2.add(m18941a(viaCityInfo));
                        }
                    }
                } else {
                    HashSet hashSet = new HashSet();
                    Cars.Content.LongDistanceInfo.ViaCityInfo viaCityInfo2 = arrayList3.get(0);
                    Cars.Content.LongDistanceInfo.ViaCityInfo viaCityInfo3 = arrayList3.get(arrayList3.size() - 1);
                    if (viaCityInfo2 != null) {
                        arrayList2.add(m18941a(viaCityInfo2));
                        hashSet.add(viaCityInfo2.hasCityName() ? viaCityInfo2.getCityName() : "");
                    }
                    if (viaCityInfo3 != null) {
                        hashSet.add(viaCityInfo3.hasCityName() ? viaCityInfo3.getCityName() : "");
                    }
                    for (int i12 = 1; i12 < arrayList3.size() - 1; i12++) {
                        Cars.Content.LongDistanceInfo.ViaCityInfo viaCityInfo4 = arrayList3.get(i12);
                        if (viaCityInfo4 != null) {
                            String cityName = viaCityInfo4.hasCityName() ? viaCityInfo4.getCityName() : "";
                            if (!hashSet.contains(cityName)) {
                                hashSet.add(cityName);
                                arrayList2.add(m18941a(viaCityInfo4));
                            }
                        }
                    }
                    if (viaCityInfo3 != null) {
                        arrayList2.add(m18941a(viaCityInfo3));
                    }
                }
            }
            bundle.putParcelableArrayList(String.valueOf(i11), arrayList2);
            arrayList.add(arrayList2);
        }
        if (bNRoutePlanInfos != null) {
            bNRoutePlanInfos.setCityLists(arrayList);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m18953b(Cars cars, int i10, BNRoutePlanInfos bNRoutePlanInfos) {
        List<Cars.Content.Steps> listM25987d;
        Bundle bundle = new Bundle();
        ArrayList<ArrayList<BNRouteDetail>> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < i10; i11++) {
            if (C5408a.m25990g(cars, i11)) {
                LogUtil.out("BNRoutePlanResolver", "isDetailDataEmpty empty");
                listM25987d = C5408a.m25978a(i11);
            } else {
                LogUtil.out("BNRoutePlanResolver", "isDetailData useful");
                listM25987d = C5408a.m25987d(cars, i11);
            }
            int size = listM25987d.size();
            ArrayList<BNRouteDetail> arrayList2 = new ArrayList<>();
            for (int i12 = 0; i12 < size; i12++) {
                Cars.Content.Steps steps = listM25987d.get(i12);
                if (steps != null) {
                    BNRouteDetail bNRouteDetail = new BNRouteDetail();
                    bNRouteDetail.setIndex(i12 + 1);
                    m18946a(steps, bNRouteDetail);
                    int turn = steps.getTurn();
                    int[] iArr = C5278b.f25784a;
                    if (turn >= iArr.length || steps.getTurn() <= 0) {
                        bNRouteDetail.setIconId(iArr[0]);
                    } else {
                        bNRouteDetail.setIconId(iArr[steps.getTurn()]);
                    }
                    bNRouteDetail.setDescription(steps.getInstructions().replace("<b>", "").replace("</b>", ""));
                    arrayList2.add(bNRouteDetail);
                }
            }
            if (cars != null) {
                BNRouteDetail bNRouteDetail2 = new BNRouteDetail();
                bNRouteDetail2.setIndex(0);
                bNRouteDetail2.setIconId(C4662R.drawable.nsdk_icon_route_result_start_point);
                bNRouteDetail2.setDescription(C5408a.m25981b(cars));
                arrayList2.add(0, bNRouteDetail2);
                BNRouteDetail bNRouteDetail3 = new BNRouteDetail();
                bNRouteDetail3.setIndex(listM25987d.size() + 1);
                bNRouteDetail3.setIconId(C4662R.drawable.nsdk_icon_route_result_end_point);
                bNRouteDetail3.setDescription(C5408a.m25977a(cars));
                arrayList2.add(bNRouteDetail3);
            }
            bundle.putParcelableArrayList(String.valueOf(i11), arrayList2);
            arrayList.add(arrayList2);
        }
        if (bNRoutePlanInfos != null) {
            bNRoutePlanInfos.setRouteDetailLists(arrayList);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m18954c(Cars cars, int i10, BNRoutePlanInfos bNRoutePlanInfos) {
        List<Cars.Content.Steps> listM25987d;
        C7503a c7503aM39791a;
        Bundle bundle = new Bundle();
        ArrayList<ArrayList<ArrayList<LatLng>>> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < i10; i11++) {
            if (C5408a.m25990g(cars, i11)) {
                LogUtil.out("BNRoutePlanResolver", "isDetailDataEmpty empty");
                listM25987d = C5408a.m25978a(i11);
            } else {
                LogUtil.out("BNRoutePlanResolver", "isDetailData useful");
                listM25987d = C5408a.m25987d(cars, i11);
            }
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            ArrayList<ArrayList<LatLng>> arrayList3 = new ArrayList<>();
            int size = listM25987d.size();
            for (int i12 = 0; i12 < size; i12++) {
                Cars.Content.Steps steps = listM25987d.get(i12);
                if (steps != null && steps.getSpathList() != null && (c7503aM39791a = C7503a.m39791a(steps.getSpathList())) != null) {
                    ArrayList<LatLng> arrayListM18944a = m18944a(c7503aM39791a.m39792a());
                    arrayList2.addAll(arrayListM18944a);
                    arrayList3.add(arrayListM18944a);
                }
            }
            bundle.putParcelableArrayList(String.valueOf(i11), arrayList2);
            arrayList.add(arrayList3);
        }
        if (bNRoutePlanInfos != null) {
            bNRoutePlanInfos.setRouteInfoLatLngLists(arrayList);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m18955d(Cars cars, int i10, BNRoutePlanInfos bNRoutePlanInfos) {
        ArrayList<BNRoutePlanItem> arrayList = new ArrayList<>();
        for (int i11 = 0; i11 < i10; i11++) {
            BNRoutePlanItem bNRoutePlanItem = new BNRoutePlanItem();
            String strM25988e = C5408a.m25988e(cars, i11);
            if (TextUtils.isEmpty(strM25988e)) {
                if (i11 == 0) {
                    strM25988e = "方案一";
                } else if (i11 == 1) {
                    strM25988e = "方案二";
                } else if (i11 == 2) {
                    strM25988e = "方案三";
                }
            }
            bNRoutePlanItem.setPusLabelName(strM25988e);
            if (BNRoutePlaner.getInstance().m20511m() != 3 || BNaviAuthManager.getInstance().hasEtcPermission()) {
                bNRoutePlanItem.setToll(C5408a.m25989f(cars, i11));
            } else {
                bNRoutePlanItem.setToll(0);
            }
            bNRoutePlanItem.setLights(C5408a.m25984c(cars, i11));
            bNRoutePlanItem.setPassTime(C5408a.m25980b(cars, i11));
            bNRoutePlanItem.setLength(C5408a.m25974a(cars, i11));
            arrayList.add(bNRoutePlanItem);
        }
        if (bNRoutePlanInfos != null) {
            bNRoutePlanInfos.setRouteTabInfos(arrayList);
        }
    }

    /* JADX INFO: renamed from: b */
    private static Cars m18951b(List<MessageMicro> list) {
        List<MessageMicro> listM18945a;
        Cars carsM18939a = m18939a(list);
        if (m18950a(carsM18939a) && (listM18945a = m18945a(BNRoutePlaner.getInstance().m20361m(2))) != null && !listM18945a.isEmpty()) {
            m18948a(m18939a(listM18945a), carsM18939a);
        }
        LogUtil.out("BNRoutePlanResolver", "setResultData --> cars: " + carsM18939a);
        return carsM18939a;
    }

    /* JADX INFO: renamed from: b */
    private static Cars m18952b(byte[] bArr) {
        LogUtil.out("BNRoutePlanResolver", "parsePbData --> start parse!!!");
        List<MessageMicro> listM18945a = m18945a(bArr);
        if (listM18945a != null && listM18945a.size() > 1 && listM18945a.get(1) != null) {
            LogUtil.out("BNRoutePlanResolver", "parsePbData --> parse success!!!");
            return m18951b(listM18945a);
        }
        if (listM18945a != null && listM18945a.size() > 0 && listM18945a.get(0) != null) {
            LogUtil.out("BNRoutePlanResolver", "parsePbData --> parse abnormal!!!");
            return m18951b(listM18945a);
        }
        LogUtil.out("BNRoutePlanResolver", "parsePbData --> parse error!!!");
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static List<MessageMicro> m18945a(byte[] bArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.out("BNRoutePlanResolver", "getPbListData --> start parse pb to car!!!");
        }
        if (bArr == null) {
            return null;
        }
        try {
            return C7381b.m38862a(bArr);
        } catch (IOException e10) {
            if (!LogUtil.LOGGABLE) {
                return null;
            }
            LogUtil.out("BNRoutePlanResolver", "getPbListData --> e = " + e10.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m18950a(Cars cars) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanResolver", "isShouldAddLongDistanceData --> cars = " + cars);
        }
        return cars != null;
    }

    /* JADX INFO: renamed from: a */
    private static void m18948a(Cars cars, Cars cars2) {
        int longDistanceInfoCount;
        if (cars == null || cars2 == null || cars.getContent() == null || cars2.getContent() == null || (longDistanceInfoCount = cars.getContent().getLongDistanceInfoCount()) <= 0) {
            return;
        }
        cars2.getContent().clearLongDistanceInfo();
        for (int i10 = 0; i10 < longDistanceInfoCount; i10++) {
            Cars.Content.LongDistanceInfo longDistanceInfo = cars.getContent().getLongDistanceInfo(i10);
            if (longDistanceInfo != null) {
                cars2.getContent().addLongDistanceInfo(longDistanceInfo);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static BNPassCityInfo m18941a(Cars.Content.LongDistanceInfo.ViaCityInfo viaCityInfo) {
        BNPassCityInfo bNPassCityInfo = new BNPassCityInfo();
        bNPassCityInfo.setCityName(viaCityInfo.hasCityName() ? viaCityInfo.getCityName() : "");
        bNPassCityInfo.setCityCode(viaCityInfo.hasCityId() ? viaCityInfo.getCityId() : -1);
        return bNPassCityInfo;
    }

    /* JADX INFO: renamed from: a */
    private static Cars m18939a(List<MessageMicro> list) {
        if (list != null && !list.isEmpty()) {
            for (MessageMicro messageMicro : list) {
                if (messageMicro instanceof Cars) {
                    return (Cars) messageMicro;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static BNRoutePlanInfos m18942a(Cars cars, BNRoutePlanInfos bNRoutePlanInfos, int i10) {
        int iM25986d = C5408a.m25986d(cars);
        if (iM25986d <= 0 || bNRoutePlanInfos == null) {
            return null;
        }
        if (i10 == 0) {
            m18955d(cars, iM25986d, bNRoutePlanInfos);
            m18947a(cars, iM25986d, bNRoutePlanInfos);
            m18953b(cars, iM25986d, bNRoutePlanInfos);
            m18954c(cars, iM25986d, bNRoutePlanInfos);
            m18949a(cars, bNRoutePlanInfos);
            return bNRoutePlanInfos;
        }
        if ((i10 & 1) == 1) {
            m18955d(cars, iM25986d, bNRoutePlanInfos);
        }
        if ((i10 & 2) == 2) {
            m18947a(cars, iM25986d, bNRoutePlanInfos);
        }
        if ((i10 & 4) == 4) {
            m18953b(cars, iM25986d, bNRoutePlanInfos);
        }
        if ((i10 & 8) == 8) {
            m18954c(cars, iM25986d, bNRoutePlanInfos);
        }
        if ((i10 & 16) == 16) {
            m18949a(cars, bNRoutePlanInfos);
        }
        return bNRoutePlanInfos;
    }

    /* JADX INFO: renamed from: a */
    public static BNRoutePlanInfos m18943a(BNRoutePlanInfos bNRoutePlanInfos, int i10) {
        byte[] bArrM20361m = BNRoutePlaner.getInstance().m20361m(1);
        if (bArrM20361m == null || bArrM20361m.length == 0) {
            LogUtil.m37974e("BNRoutePlanResolver", "parseCarsDataAfterSuccess --> pb is empty!!!");
        }
        return m18942a(m18952b(bArrM20361m), bNRoutePlanInfos, i10);
    }

    /* JADX INFO: renamed from: a */
    private static void m18946a(Cars.Content.Steps steps, BNRouteDetail bNRouteDetail) {
        int steprcsCount = steps.getSteprcsCount();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sPath=[");
        for (int i10 = 0; i10 < steps.getSpathCount(); i10++) {
            sb2.append(steps.getSpath(i10) + SystemInfoUtil.COMMA);
        }
        if (sb2.charAt(sb2.length() - 1) == ',') {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        sb2.append("]");
        if (steprcsCount > 0) {
            ArrayList arrayList = new ArrayList();
            int spath = steps.getSpath(5);
            int spath2 = steps.getSpath(6);
            int i11 = 7;
            for (int i12 = 0; i12 < steprcsCount; i12++) {
                Cars.Content.Steps.Steprcs steprcs = steps.getSteprcs(i12);
                int end = steprcs.getEnd();
                int status = steprcs.getStatus();
                ArrayList arrayList2 = new ArrayList();
                if (end == 0) {
                    arrayList2.add(m18940a(spath, spath2));
                } else if (end > 0) {
                    if (i12 == 0) {
                        arrayList2.add(m18940a(spath, spath2));
                    }
                    while (i11 < (end * 2) + 7) {
                        spath += steps.getSpath(i11);
                        spath2 += steps.getSpath(i11 + 1);
                        arrayList2.add(m18940a(spath, spath2));
                        i11 += 2;
                    }
                }
                arrayList.add(new BNRouteDetail.RoadCondition(arrayList2, status));
            }
            bNRouteDetail.setRoadConditions(arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m18949a(Cars cars, BNRoutePlanInfos bNRoutePlanInfos) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoutePlanResolver", "parseRouteYBannerDataFromCars --> cars = " + cars);
        }
        if (cars == null || cars.getContent() == null || cars.getContent().getYellowTipsListCount() <= 0) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < cars.getContent().getYellowTipsListCount(); i10++) {
            Cars.Content.YellowTipsList yellowTipsList = cars.getContent().getYellowTipsList(i10);
            if (yellowTipsList != null && yellowTipsList.hasMrsl() && yellowTipsList.getMrsl() != null && yellowTipsList.getMrsl().length() > 0 && yellowTipsList.getYellowTipsInfoCount() > 0) {
                for (int i11 = 0; i11 < yellowTipsList.getYellowTipsInfoCount(); i11++) {
                    Cars.Content.YellowTipsList.YellowTipsInfo yellowTipsInfo = yellowTipsList.getYellowTipsInfo(i11);
                    if (yellowTipsInfo.getTipId() == 4) {
                        String title = yellowTipsInfo.getTitle();
                        if (yellowTipsInfo.getTitle() != null && title.contains(">")) {
                            int iIndexOf = title.indexOf(">");
                            arrayList.add(i10 + SystemInfoUtil.COMMA + title.substring(iIndexOf + 1, title.indexOf("<", iIndexOf)));
                        }
                    }
                }
            }
        }
        if (bNRoutePlanInfos != null) {
            bNRoutePlanInfos.setLimitInfo(arrayList);
        }
    }

    /* JADX INFO: renamed from: a */
    private static ArrayList<LatLng> m18944a(ArrayList<C7505c> arrayList) {
        ArrayList<LatLng> arrayList2 = new ArrayList<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            LatLng latLngM18779a = C4263a.m18779a((float) arrayList.get(i10).m39793a(), (float) arrayList.get(i10).m39798b());
            if (SDKInitializer.getCoordType().equals(CoordType.BD09LL)) {
                arrayList2.add(latLngM18779a);
            } else {
                Bundle bundleBd09llToGcj02 = JNITools.Bd09llToGcj02(latLngM18779a.longitude, latLngM18779a.latitude);
                arrayList2.add(new LatLng(bundleBd09llToGcj02.getDouble("LLy"), bundleBd09llToGcj02.getDouble("LLx")));
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: a */
    private static LatLng m18940a(int i10, int i11) {
        LatLng latLngM18779a = C4263a.m18779a(i10, i11);
        if (!SDKInitializer.getCoordType().equals(CoordType.GCJ02)) {
            return latLngM18779a;
        }
        Bundle bundleBd09llToGcj02 = JNITools.Bd09llToGcj02(latLngM18779a.longitude, latLngM18779a.latitude);
        return new LatLng(bundleBd09llToGcj02.getDouble("LLy"), bundleBd09llToGcj02.getDouble("LLx"));
    }
}
