package com.baidu.navisdk.module.routepreference;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.datastruct.C4876c0;
import com.baidu.navisdk.module.plate.C5212d;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routepreference.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5263b {
    private static final String TAG = "BNPlateModel";
    protected String areaPlate;
    private String plate = "";
    private String platePA = "";
    private String plateNumber = "";
    public int isEtc = -1;
    private String multiFlag = null;
    private final SparseArray<HashMap<String, String>> plateArray = new SparseArray<>(2);

    public void clone(C5263b c5263b) {
        if (c5263b == null) {
            return;
        }
        c5263b.areaPlate = this.areaPlate;
        c5263b.multiFlag = this.multiFlag;
    }

    public void copyBaseParam(C5263b c5263b) {
        if (c5263b == null) {
            return;
        }
        this.multiFlag = c5263b.multiFlag;
        this.areaPlate = c5263b.areaPlate;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.plate, ((C5263b) obj).plate);
    }

    public String getAreaPlate() {
        return this.areaPlate;
    }

    public int getExtTag() {
        return 0;
    }

    public String getIcon() {
        return "";
    }

    public String getMultiFlag() {
        return this.multiFlag;
    }

    public Bundle[] getPassportBundleInfos(int i10, int i11, String str, int i12) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<C4876c0> passportInfos = getPassportInfos(i10, i11, str);
        for (int i13 = 0; i13 < passportInfos.size(); i13++) {
            String str2 = passportInfos.get(i13).f23069a;
            passportInfos.get(i13).f23080l = i12;
            if (!TextUtils.isEmpty(str2)) {
                arrayList.add(passportInfos.get(i13).m22054d());
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public Bundle[] getPassportIds() {
        return null;
    }

    public ArrayList<C4876c0> getPassportInfos(int i10, int i11, String str) {
        return C4876c0.m22050a(C4666b.m21022b(i10, i11, str));
    }

    public String getPlate(int i10) {
        if (this.plateArray.size() >= 1) {
            if (this.plateArray.get(i10) != null) {
                this.plate = this.plateArray.get(i10).get("plate");
            } else if (i10 == 0 && this.plateArray.get(1) != null) {
                this.plate = this.plateArray.get(1).get("plate");
            }
        }
        return this.plate;
    }

    public String getPlateNumber(int i10) {
        if (this.plateArray.size() >= 1) {
            if (this.plateArray.get(i10) != null) {
                this.plateNumber = this.plateArray.get(i10).get("plateNumber");
            } else if (i10 == 0 && this.plateArray.get(1) != null) {
                this.plateNumber = this.plateArray.get(1).get("plateNumber");
            }
        }
        return this.plateNumber;
    }

    public String getPlatePA(int i10) {
        if (this.plateArray.size() >= 1) {
            if (this.plateArray.get(i10) != null) {
                this.platePA = this.plateArray.get(i10).get("platePA");
            } else if (i10 == 0 && this.plateArray.get(1) != null) {
                this.platePA = this.plateArray.get(1).get("platePA");
            }
        }
        return this.platePA;
    }

    public int getPowerType() {
        return -1;
    }

    public int getTruckType() {
        return -1;
    }

    public int hashCode() {
        String str = this.plate;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isPassportChanged(String str, String str2) {
        if (TextUtils.equals(str, str2)) {
            return false;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return true;
        }
        String[] strArrSplit = str.replaceAll("[]\\[]|\\s*", "").split(SystemInfoUtil.COMMA);
        String[] strArrSplit2 = str2.replaceAll("[]\\[]|\\s*", "").split(SystemInfoUtil.COMMA);
        if (strArrSplit.length != strArrSplit2.length) {
            return true;
        }
        Arrays.sort(strArrSplit);
        Arrays.sort(strArrSplit2);
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            if (!TextUtils.equals(strArrSplit[i10], strArrSplit2[i10])) {
                return true;
            }
        }
        return false;
    }

    public void parseBaseParam(Bundle bundle) {
        if (bundle == null || bundle.isEmpty()) {
            this.areaPlate = null;
            return;
        }
        if (bundle.containsKey("multiFlag")) {
            this.multiFlag = bundle.getString("multiFlag", null);
        } else {
            this.multiFlag = null;
        }
        this.areaPlate = C5212d.m24699a(0, this.multiFlag);
    }

    public Bundle[] parsePassportIds(String str) {
        Bundle bundleM22054d;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = str.replaceAll("[]\\[]|\\s*", "").split(SystemInfoUtil.COMMA);
        if (strArrSplit.length > 0) {
            for (String str2 : strArrSplit) {
                if (!TextUtils.isEmpty(str2) && (bundleM22054d = C4876c0.m22047a(str2).m22054d()) != null) {
                    arrayList.add(bundleM22054d);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public void setPlateInfo(String str) {
        this.plate = str;
        if (TextUtils.isEmpty(str)) {
            this.platePA = "";
            this.plateNumber = "";
        } else {
            this.platePA = str.substring(0, 1);
            this.plateNumber = str.substring(1);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "fixPreferValue. mCalcPrefCarNo = " + str + " || carPA = " + this.platePA + " || carNum = " + this.plateNumber);
            }
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("plate", this.plate);
        map.put("platePA", this.platePA);
        map.put("plateNumber", this.plateNumber);
        this.plateArray.put(0, map);
    }

    public String toString() {
        return "BNPlateModel{fullPlateNumber='" + this.plate + "', platePA='" + this.platePA + "', plateNumber='" + this.plateNumber + "', areaPlate='" + this.areaPlate + "'}";
    }

    public String getPlate() {
        if (this.plateArray.size() >= 1) {
            HashMap<String, String> map = this.plateArray.get(0);
            SparseArray<HashMap<String, String>> sparseArray = this.plateArray;
            if (map != null) {
                this.plate = sparseArray.get(0).get("plate");
            } else {
                this.plate = sparseArray.get(1).get("plate");
            }
        }
        return this.plate;
    }

    public void setPlateInfo(String str, int i10) {
        this.plate = str;
        if (!TextUtils.isEmpty(str)) {
            this.platePA = str.substring(0, 1);
            this.plateNumber = str.substring(1);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "setPlateInfo: fullPlateNumber = " + str + " || carPA = " + this.platePA + " || carNum = " + this.plateNumber);
            }
        } else {
            this.platePA = "";
            this.plateNumber = "";
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("plate", this.plate);
        map.put("platePA", this.platePA);
        map.put("plateNumber", this.plateNumber);
        this.plateArray.put(i10, map);
    }
}
