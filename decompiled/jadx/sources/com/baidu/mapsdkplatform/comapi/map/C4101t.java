package com.baidu.mapsdkplatform.comapi.map;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.AlgorithmUtil;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comjni.tools.JNITools;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.t */
/* JADX INFO: loaded from: classes2.dex */
public class C4101t {
    /* JADX INFO: renamed from: a */
    private ArrayList<LatLng> m17779a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList<LatLng> arrayList = new ArrayList<>();
        for (String str2 : str.split("\\|")) {
            String[] strArrSplit = str2.split(SystemInfoUtil.COMMA);
            try {
                arrayList.add(new LatLng(Integer.parseInt(strArrSplit[0]) / 1000000.0f, Integer.parseInt(strArrSplit[1]) / 1000000.0f));
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
                return null;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private String m17781c(String str) {
        String authToken = SyncSysInfo.getAuthToken();
        if (TextUtils.isEmpty(authToken)) {
            return null;
        }
        String aESSaltKey = JNITools.getAESSaltKey(authToken);
        String aESViKey = JNITools.getAESViKey(authToken);
        if (!TextUtils.isEmpty(aESSaltKey) && !TextUtils.isEmpty(aESViKey) && !TextUtils.isEmpty(str)) {
            try {
                return new String(AlgorithmUtil.getDecryptInfo(aESViKey, aESSaltKey, m17783g(str))).trim();
            } catch (Exception unused) {
                Log.e("PrismBuildingInfo", "getBuildingGeom Decrypt failed");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private byte[] m17782f(String str) {
        if (str == null || str.length() < 2) {
            return new byte[0];
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) (Integer.parseInt(str.substring(i11, i11 + 2), 16) & 255);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    private byte[] m17783g(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            bArr[i10] = (byte) ((Integer.parseInt(str.substring(i11, i12), 16) * 16) + Integer.parseInt(str.substring(i12, i11 + 2), 16));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public ArrayList<LatLng> m17784b(String str) {
        String strM17781c = m17781c(str);
        ArrayList<LatLng> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(strM17781c)) {
            for (String str2 : strM17781c.split("\\|")) {
                String[] strArrSplit = str2.split(SystemInfoUtil.COMMA);
                if (strArrSplit.length == 2) {
                    try {
                        arrayList.add(CoordUtil.mc2llDirect(new GeoPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]))));
                    } catch (NumberFormatException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<LatLng> m17785d(String str) {
        String strM17781c = m17781c(str);
        ArrayList<LatLng> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(strM17781c)) {
            for (String str2 : strM17781c.split(";")) {
                String[] strArrSplit = str2.split(SystemInfoUtil.COMMA);
                if (strArrSplit.length == 2) {
                    try {
                        arrayList.add(new LatLng(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0])));
                    } catch (NumberFormatException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<LatLng> m17786e(String str) {
        ArrayList<LatLng> arrayListM17779a = m17779a(new String(JNITools.decryptPNKD(m17782f(str)), StandardCharsets.UTF_8));
        if (arrayListM17779a == null) {
            return null;
        }
        return m17780a(arrayListM17779a);
    }

    /* JADX INFO: renamed from: a */
    private ArrayList<LatLng> m17780a(List<LatLng> list) {
        ArrayList<LatLng> arrayList = new ArrayList<>();
        arrayList.add(0, list.get(0));
        int size = list.size();
        for (int i10 = 1; i10 < size; i10++) {
            int i11 = i10 - 1;
            arrayList.add(new LatLng(arrayList.get(i11).latitude + list.get(i10).latitude, arrayList.get(i11).longitude + list.get(i10).longitude));
        }
        return arrayList;
    }
}
