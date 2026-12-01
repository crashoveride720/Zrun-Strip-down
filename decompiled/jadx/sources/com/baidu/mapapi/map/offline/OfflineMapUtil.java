package com.baidu.mapapi.map.offline;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.C4091j;
import com.baidu.mapsdkplatform.comapi.map.C4093l;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class OfflineMapUtil {
    public static MKOLSearchRecord getSearchRecordFromLocalCityInfo(C4091j c4091j) {
        if (c4091j == null) {
            return null;
        }
        MKOLSearchRecord mKOLSearchRecord = new MKOLSearchRecord();
        mKOLSearchRecord.cityID = c4091j.f20456a;
        mKOLSearchRecord.cityName = c4091j.f20457b;
        mKOLSearchRecord.cityType = c4091j.f20459d;
        long j10 = 0;
        if (c4091j.m17743a() != null) {
            ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
            for (C4091j c4091j2 : c4091j.m17743a()) {
                arrayList.add(getSearchRecordFromLocalCityInfo(c4091j2));
                j10 += (long) c4091j2.f20458c;
                mKOLSearchRecord.childCities = arrayList;
            }
        }
        if (mKOLSearchRecord.cityType == 1) {
            mKOLSearchRecord.dataSize = j10;
            return mKOLSearchRecord;
        }
        mKOLSearchRecord.dataSize = c4091j.f20458c;
        return mKOLSearchRecord;
    }

    public static MKOLUpdateElement getUpdatElementFromLocalMapElement(C4093l c4093l) {
        if (c4093l == null) {
            return null;
        }
        MKOLUpdateElement mKOLUpdateElement = new MKOLUpdateElement();
        mKOLUpdateElement.cityID = c4093l.f20466a;
        mKOLUpdateElement.cityName = c4093l.f20467b;
        GeoPoint geoPoint = c4093l.f20472g;
        if (geoPoint != null) {
            mKOLUpdateElement.geoPt = CoordUtil.mc2ll(geoPoint);
        }
        mKOLUpdateElement.level = c4093l.f20470e;
        int i10 = c4093l.f20474i;
        mKOLUpdateElement.ratio = i10;
        int i11 = c4093l.f20473h;
        mKOLUpdateElement.serversize = i11;
        if (i10 == 100) {
            mKOLUpdateElement.size = i11;
        } else {
            mKOLUpdateElement.size = (i11 / 100) * i10;
        }
        mKOLUpdateElement.status = c4093l.f20477l;
        mKOLUpdateElement.update = c4093l.f20475j;
        return mKOLUpdateElement;
    }
}
