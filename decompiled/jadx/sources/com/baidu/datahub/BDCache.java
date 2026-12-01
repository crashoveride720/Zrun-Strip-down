package com.baidu.datahub;

import com.baidu.datahub.protocol.OrderInfoProtocol;
import com.baidu.datahub.protocol.ShareLocationInfoProtocol;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BDCache {
    private static int MAX_SIZE = 60;
    private static final String TAG = "BDCache";
    private static final int protocol_type_one = 1;
    private static final int protocol_type_two = 2;
    private CopyOnWriteArrayList<ShareLocationInfo> list = new CopyOnWriteArrayList<>();
    private OrderInfoProtocol mParentOrderInfo;

    public BDCache(OrderInfoProtocol orderInfoProtocol) {
        this.mParentOrderInfo = orderInfoProtocol;
    }

    private String calCoordinateDiff(double d10, double d11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((int) ((d10 * 100000.0d) - (d11 * 100000.0d)));
        return sb2.toString();
    }

    private String calSpeedDirectDiff(float f10, float f11, int i10) {
        StringBuilder sb2 = new StringBuilder();
        float f12 = i10;
        sb2.append((int) ((f10 * f12) - (f11 * f12)));
        return sb2.toString();
    }

    private String getOrderStatsStr(List<? extends OrderInfoProtocol> list) throws Throwable {
        OrderInfoProtocol orderInfoProtocol = this.mParentOrderInfo;
        if (orderInfoProtocol != null && 1 == orderInfoProtocol.orderType) {
            return "10";
        }
        if (list == null || list.size() <= 0) {
            BDLog.m15580e(TAG, "[getOrderStatsStr]: orderInfos is empty");
            return String.valueOf(0);
        }
        StringBuilder sb2 = new StringBuilder();
        for (OrderInfoProtocol orderInfoProtocol2 : list) {
            if (orderInfoProtocol2 != null) {
                sb2.append(orderInfoProtocol2.orderState);
                break;
            }
            BDLog.m15580e(TAG, "[getOrderStatsStr]: null == orderInfo");
        }
        return sb2.toString();
    }

    public synchronized void addLocationInfoToCache(ShareLocationInfo shareLocationInfo) {
        while (true) {
            try {
                int size = this.list.size();
                int i10 = MAX_SIZE;
                CopyOnWriteArrayList<ShareLocationInfo> copyOnWriteArrayList = this.list;
                if (size >= i10) {
                    copyOnWriteArrayList.remove(0);
                } else {
                    copyOnWriteArrayList.add(shareLocationInfo);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String formatPointsData(int i10) throws Throwable {
        if (i10 > MAX_SIZE || i10 <= 0) {
            BDLog.m15580e(TAG, "[formatPointsData]: number > MAX_SIZE || number <= 0, number" + i10);
            return null;
        }
        Iterator<ShareLocationInfo> it = this.list.iterator();
        if (!it.hasNext()) {
            BDLog.m15580e(TAG, "[formatPointsData]: !value.hasNext()");
            return null;
        }
        ShareLocationInfo next = it.next();
        ShareLocationInfoProtocol info = next.getInfo();
        String strValueOf = String.valueOf(1);
        String strValueOf2 = String.valueOf(i10);
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        StringBuffer stringBuffer3 = new StringBuffer();
        StringBuffer stringBuffer4 = new StringBuffer();
        StringBuffer stringBuffer5 = new StringBuffer();
        StringBuffer stringBuffer6 = new StringBuffer();
        StringBuffer stringBuffer7 = new StringBuffer();
        stringBuffer.append(next.getTimestamp());
        stringBuffer2.append(getOrderStatsStr(info.orderInfos));
        StringBuilder sb2 = new StringBuilder();
        Iterator<ShareLocationInfo> it2 = it;
        sb2.append((int) (info.postLongitude * 100000.0d));
        sb2.append(SystemInfoUtil.COMMA);
        sb2.append((int) (info.postLatitude * 100000.0d));
        stringBuffer3.append(sb2.toString());
        stringBuffer4.append((int) info.postDirection);
        stringBuffer5.append(((int) (info.gpsLongitude * 100000.0d)) + SystemInfoUtil.COMMA + ((int) (info.gpsLatitude * 100000.0d)));
        stringBuffer6.append((int) info.gpsDirection);
        stringBuffer7.append((int) (info.gpsSpeed * 10.0f));
        int i11 = i10 + (-1);
        ShareLocationInfo shareLocationInfo = next;
        while (it2.hasNext() && i11 != 0) {
            ShareLocationInfo next2 = it2.next();
            ShareLocationInfoProtocol info2 = next2.getInfo();
            ShareLocationInfo shareLocationInfo2 = shareLocationInfo;
            StringBuilder sb3 = new StringBuilder(SystemInfoUtil.COMMA);
            long timestamp = next2.getTimestamp();
            long timestamp2 = shareLocationInfo2.getTimestamp();
            StringBuffer stringBuffer8 = stringBuffer6;
            StringBuffer stringBuffer9 = stringBuffer7;
            sb3.append(timestamp - timestamp2);
            stringBuffer.append(sb3.toString());
            if (stringBuffer2.length() > 0) {
                stringBuffer2.append(',');
            }
            stringBuffer2.append(getOrderStatsStr(info2.orderInfos));
            StringBuilder sb4 = new StringBuilder(";");
            StringBuffer stringBuffer10 = stringBuffer5;
            sb4.append(calCoordinateDiff(info2.postLongitude, info.postLongitude));
            sb4.append(SystemInfoUtil.COMMA);
            sb4.append(calCoordinateDiff(info2.postLatitude, info.postLatitude));
            stringBuffer3.append(sb4.toString());
            stringBuffer4.append(SystemInfoUtil.COMMA + calSpeedDirectDiff(info2.postDirection, info.postDirection, 1));
            stringBuffer10.append(";" + calCoordinateDiff(info2.gpsLongitude, info.gpsLongitude) + SystemInfoUtil.COMMA + calCoordinateDiff(info2.gpsLatitude, info.gpsLatitude));
            StringBuilder sb5 = new StringBuilder(SystemInfoUtil.COMMA);
            sb5.append(calSpeedDirectDiff(info2.gpsDirection, info.gpsDirection, 1));
            stringBuffer8.append(sb5.toString());
            stringBuffer9.append(SystemInfoUtil.COMMA + calSpeedDirectDiff(info2.gpsSpeed, info.gpsSpeed, 10));
            i11 += -1;
            stringBuffer5 = stringBuffer10;
            stringBuffer6 = stringBuffer8;
            stringBuffer = stringBuffer;
            it2 = it2;
            stringBuffer7 = stringBuffer9;
            info = next2.getInfo();
            shareLocationInfo = next2;
        }
        StringBuffer stringBuffer11 = new StringBuffer();
        stringBuffer11.append(strValueOf);
        stringBuffer11.append("|");
        stringBuffer11.append(strValueOf2);
        stringBuffer11.append("|");
        stringBuffer11.append(stringBuffer.toString());
        stringBuffer11.append("|");
        stringBuffer11.append(stringBuffer2.toString());
        stringBuffer11.append("|");
        stringBuffer11.append(stringBuffer3.toString());
        stringBuffer11.append("|");
        stringBuffer11.append(stringBuffer4.toString());
        stringBuffer11.append("|");
        stringBuffer11.append(stringBuffer5.toString());
        stringBuffer11.append("|");
        stringBuffer11.append(stringBuffer6.toString());
        stringBuffer11.append("|");
        stringBuffer11.append(stringBuffer7.toString());
        BDLog.m15578d(TAG, "points:" + stringBuffer11.toString());
        return stringBuffer11.toString();
    }

    public ShareLocationInfoProtocol getLastLocation(int i10) {
        if (i10 <= MAX_SIZE || i10 > 0) {
            return this.list.get(i10 - 1).getInfo();
        }
        return null;
    }

    public int getSize() {
        return this.list.size();
    }

    public synchronized void remove(int i10) {
        if (i10 <= MAX_SIZE && i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                this.list.remove(0);
            }
        }
    }
}
