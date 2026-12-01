package com.baidu.mapsdkplatform.comjni.tools;

import android.os.Bundle;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comjni.tools.ParcelItem;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comjni.tools.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4120a {
    /* JADX INFO: renamed from: a */
    public static ComplexPt m17911a(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("strkey", str);
        JNITools.TransGeoStr2ComplexPt(bundle);
        ComplexPt complexPt = new ComplexPt();
        Bundle bundle2 = bundle.getBundle("map_bound");
        if (bundle2 != null) {
            Bundle bundle3 = bundle2.getBundle("ll");
            if (bundle3 != null) {
                complexPt.mLL = new Point((int) bundle3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle3.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
            }
            Bundle bundle4 = bundle2.getBundle("ru");
            if (bundle4 != null) {
                complexPt.mRu = new Point((int) bundle4.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle4.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY));
            }
        }
        ParcelItem[] parcelItemArr = (ParcelItem[]) bundle.getParcelableArray("poly_line");
        int i10 = 0;
        while (true) {
            int length = parcelItemArr.length;
            ArrayList<ArrayList<Point>> arrayList = complexPt.mGeoPt;
            if (i10 >= length) {
                arrayList.trimToSize();
                complexPt.eType = (int) bundle.getDouble("type");
                return complexPt;
            }
            if (arrayList == null) {
                complexPt.mGeoPt = new ArrayList<>();
            }
            Bundle bundle5 = parcelItemArr[i10].getBundle();
            if (bundle5 != null) {
                ParcelItem[] parcelItemArr2 = (ParcelItem[]) bundle5.getParcelableArray("point_array");
                ArrayList<Point> arrayList2 = new ArrayList<>();
                for (ParcelItem parcelItem : parcelItemArr2) {
                    Bundle bundle6 = parcelItem.getBundle();
                    if (bundle6 != null) {
                        arrayList2.add(new Point((int) bundle6.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTX), (int) bundle6.getDouble(MapBundleKey.MapObjKey.OBJ_SL_PTY)));
                    }
                }
                arrayList2.trimToSize();
                complexPt.mGeoPt.add(arrayList2);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m17914b() {
        return JNITools.GetToken();
    }

    /* JADX INFO: renamed from: a */
    public static double m17910a(Point point, Point point2) {
        Bundle bundle = new Bundle();
        bundle.putDouble("x1", point.f36417x);
        bundle.putDouble("y1", point.f36418y);
        bundle.putDouble("x2", point2.f36417x);
        bundle.putDouble("y2", point2.f36418y);
        JNITools.GetDistanceByMC(bundle);
        return bundle.getDouble("distance");
    }

    /* JADX INFO: renamed from: a */
    public static void m17913a(boolean z10, int i10) {
        JNITools.openLogEnable(z10, i10);
    }

    /* JADX INFO: renamed from: a */
    public static void m17912a() {
        JNITools.initClass(new Bundle(), 0);
    }
}
