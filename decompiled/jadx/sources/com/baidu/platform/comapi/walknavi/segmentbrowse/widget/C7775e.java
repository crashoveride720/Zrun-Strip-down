package com.baidu.platform.comapi.walknavi.segmentbrowse.widget;

import android.os.Bundle;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.segmentbrowse.widget.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7775e {

    /* JADX INFO: renamed from: a */
    private static int f37803a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static ArrayList<C7773c> m41779a(Bundle bundle) {
        int i10;
        int i11;
        int i12;
        int iIntValue;
        int iIntValue2;
        C7799a.m42019c("GuideUtility.getGuideLineText", "" + bundle.toString());
        ArrayList<C7773c> arrayList = new ArrayList<>();
        try {
            bundle.getInt("updatetype");
            if (bundle.getInt("POIIsPassingPOI") != 0) {
                String string = bundle.getString("usPOIGuideText");
                int[] intArray = bundle.getIntArray("unPOIIdx");
                int[] intArray2 = bundle.getIntArray("unPOIWordCnt");
                int[] intArray3 = bundle.getIntArray("unPOILineNo");
                boolean[] booleanArray = bundle.getBooleanArray("bPOIHighLight");
                m41784a(intArray, intArray2, intArray3, booleanArray);
                if (string.contains("@")) {
                    string = string.replace("@", "...");
                }
                if (intArray.length != 0) {
                    HashMap map = new HashMap();
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = 0;
                    while (true) {
                        i10 = 1;
                        if (i13 >= intArray3.length) {
                            break;
                        }
                        int i16 = intArray2[i13];
                        i15 += i16;
                        if (i14 != intArray3[i13]) {
                            map.put(Integer.valueOf(i14), Integer.valueOf(i15 - i16));
                            i14++;
                            i15 = intArray2[i13];
                        }
                        if (i13 == intArray3.length - 1) {
                            map.put(Integer.valueOf(i14), Integer.valueOf(i15));
                        }
                        i13++;
                    }
                    C7799a.m42015a("yang11", "poi segNumMap size:" + map.size());
                    for (int i17 = 0; i17 < map.size(); i17++) {
                        C7799a.m42015a("yang11", i17 + "==" + map.get(Integer.valueOf(i17)));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = map.size();
                    int i18 = 0;
                    while (i18 < size) {
                        int iIntValue3 = ((Integer) map.get(Integer.valueOf(i18))).intValue();
                        char[] cArr = new char[iIntValue3];
                        int[] iArr = new int[iIntValue3];
                        int[] iArr2 = new int[iIntValue3];
                        int i19 = 0;
                        while (i19 < iIntValue3) {
                            if (i18 > 0) {
                                if (i18 > i10) {
                                    i11 = 0;
                                    iIntValue2 = ((Integer) map.get(Integer.valueOf(i18 - 1))).intValue() + i19;
                                    iIntValue = ((Integer) map.get(Integer.valueOf(i18 - 2))).intValue();
                                } else {
                                    i11 = 0;
                                    iIntValue = ((Integer) map.get(Integer.valueOf(i18 - 1))).intValue();
                                    iIntValue2 = i19;
                                }
                                i12 = iIntValue2 + iIntValue;
                            } else {
                                i10 = i10;
                                i11 = 0;
                                i12 = i19;
                            }
                            if (i12 < string.length()) {
                                cArr[i19] = string.charAt(i12);
                            }
                            iArr2[i19] = i10;
                            int i20 = i11;
                            boolean[] zArr = booleanArray;
                            while (i20 < intArray.length) {
                                if (i20 == intArray.length - 1) {
                                    if (!zArr[i20]) {
                                        iArr[i19] = i11;
                                        break;
                                    }
                                    iArr[i19] = i10;
                                    break;
                                }
                                int i21 = i20 + 1;
                                if (i12 < intArray[i21]) {
                                    if (!zArr[i20]) {
                                        iArr[i19] = i11;
                                        break;
                                    }
                                    iArr[i19] = i10;
                                    break;
                                }
                                i20 = i21;
                            }
                            i19++;
                            booleanArray = zArr;
                            i10 = i10;
                        }
                        arrayList2.add(new C7773c(cArr, iArr, iArr2));
                        i18++;
                        booleanArray = booleanArray;
                        i10 = i10;
                    }
                    m41783a((ArrayList<C7773c>) arrayList2);
                    for (int i22 = 0; i22 < arrayList2.size(); i22++) {
                        arrayList.add(arrayList2.get(i22));
                    }
                    for (int i23 = 0; i23 < arrayList.size(); i23++) {
                        C7799a.m42015a("yang11", "poi line:" + i23 + String.valueOf(((C7773c) arrayList.get(i23)).f37795c));
                    }
                }
            }
            return arrayList;
        } catch (Exception e10) {
            e10.printStackTrace();
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m41782a(int i10) {
        f37803a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static ArrayList<C7773c> m41781a(Bundle bundle, boolean z10) {
        int i10;
        int iIntValue;
        C7799a.m42015a("yang11", "GuideUtility.getGuideLineText--->" + bundle.toString());
        ArrayList<C7773c> arrayList = new ArrayList<>();
        String string = bundle.getString("usGuideText");
        int[] intArray = bundle.getIntArray("unIdx");
        int[] intArray2 = bundle.getIntArray("unWordCnt");
        int[] intArray3 = bundle.getIntArray("unLineNo");
        bundle.getBooleanArray("bHighLight");
        int[] intArray4 = bundle.getIntArray("enWordType");
        if (string.contains("@")) {
            string = string.replace("@", "...");
        }
        if (intArray.length != 0) {
            HashMap map = new HashMap();
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                i10 = 1;
                if (i11 >= intArray3.length) {
                    break;
                }
                int i14 = intArray2[i11];
                i13 += i14;
                if (i12 != intArray3[i11]) {
                    map.put(Integer.valueOf(i12), Integer.valueOf(i13 - i14));
                    i12++;
                    i13 = intArray2[i11];
                }
                if (i11 == intArray3.length - 1) {
                    map.put(Integer.valueOf(i12), Integer.valueOf(i13));
                }
                i11++;
            }
            ArrayList arrayList2 = new ArrayList();
            int size = map.size();
            int i15 = 0;
            while (i15 < size) {
                int iIntValue2 = ((Integer) map.get(Integer.valueOf(i15))).intValue();
                char[] cArr = new char[iIntValue2];
                int[] iArr = new int[iIntValue2];
                int i16 = 0;
                while (i16 < iIntValue2) {
                    if (i15 <= 0) {
                        iIntValue = i16;
                    } else if (i15 > i10) {
                        iIntValue = ((Integer) map.get(Integer.valueOf(i15 - 1))).intValue() + i16 + ((Integer) map.get(Integer.valueOf(i15 - 2))).intValue();
                    } else {
                        iIntValue = ((Integer) map.get(Integer.valueOf(i15 - 1))).intValue() + i16;
                    }
                    if (iIntValue < string.length()) {
                        cArr[i16] = string.charAt(iIntValue);
                    }
                    int i17 = 0;
                    while (i17 < intArray.length) {
                        if (i17 == intArray.length - i10) {
                            if (intArray4 == null) {
                                break;
                            }
                            iArr[i16] = intArray4[i17];
                            break;
                        }
                        int i18 = i17 + 1;
                        if (iIntValue < intArray[i18]) {
                            if (intArray4 == null) {
                                break;
                            }
                            iArr[i16] = intArray4[i17];
                            break;
                        }
                        i17 = i18;
                        i10 = 1;
                    }
                    i16++;
                    i10 = 1;
                }
                arrayList2.add(new C7773c(cArr, iArr));
                i15++;
                i10 = 1;
            }
            for (int i19 = 0; i19 < arrayList2.size(); i19++) {
                arrayList.add(arrayList2.get(i19));
            }
            if (arrayList.size() >= 1 && ((C7773c) arrayList.get(0)).f37795c != null && ((C7773c) arrayList.get(0)).f37795c.length == 0) {
                arrayList.remove(0);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<C7773c> m41780a(Bundle bundle, String str) {
        C7799a.m42015a("yang11", "GuideUtility.getGuideText from--->" + str);
        ArrayList<C7773c> arrayListM41781a = m41781a(bundle, false);
        arrayListM41781a.addAll(m41779a(bundle));
        ArrayList<C7773c> arrayList = new ArrayList<>();
        if (arrayListM41781a.size() > 0) {
            arrayList.add(arrayListM41781a.get(0));
            if (arrayListM41781a.size() >= 2) {
                C7773c c7773cM41766a = arrayListM41781a.get(1);
                for (int i10 = 2; i10 < arrayListM41781a.size(); i10++) {
                    c7773cM41766a = C7773c.m41766a(c7773cM41766a, arrayListM41781a.get(i10));
                }
                arrayList.add(c7773cM41766a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static void m41783a(ArrayList<C7773c> arrayList) {
        if (arrayList.size() >= 1) {
            C7773c c7773cM41766a = C7773c.m41766a(arrayList.get(0), arrayList.get(1));
            arrayList.remove(0);
            arrayList.remove(0);
            arrayList.add(0, c7773cM41766a);
            if (arrayList.get(0).f37795c.length > f37803a) {
                C7799a.m42015a("yang11", "poi enter new branch2!!!");
                C7773c c7773c = arrayList.get(0);
                C7773c c7773c2 = arrayList.size() >= 2 ? arrayList.get(1) : null;
                C7773c c7773cM41765a = C7773c.m41765a(arrayList.get(0), f37803a);
                C7773c c7773cM41767b = C7773c.m41767b(arrayList.get(0), f37803a);
                C7799a.m42015a("yang11", "headSecondText:" + String.valueOf(c7773cM41765a.f37795c));
                C7799a.m42015a("yang11", "tailSecondText:" + String.valueOf(c7773cM41767b.f37795c));
                if (arrayList.size() >= 2) {
                    c7773cM41767b = C7773c.m41766a(c7773cM41767b, arrayList.get(1));
                }
                arrayList.remove(c7773c);
                if (c7773c2 != null) {
                    arrayList.remove(c7773c2);
                }
                arrayList.add(c7773cM41765a);
                arrayList.add(c7773cM41767b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m41784a(int[] iArr, int[] iArr2, int[] iArr3, boolean[] zArr) {
        String str = "";
        String str2 = "";
        for (int i10 : iArr) {
            str2 = str2 + i10 + SystemInfoUtil.COMMA;
        }
        String str3 = "";
        for (int i11 : iArr2) {
            str3 = str3 + i11 + SystemInfoUtil.COMMA;
        }
        String str4 = "";
        for (int i12 : iArr3) {
            str4 = str4 + i12 + SystemInfoUtil.COMMA;
        }
        for (boolean z10 : zArr) {
            str = str + z10 + SystemInfoUtil.COMMA;
        }
        C7799a.m42015a("yang11", "unIdxString:".concat(str2));
        C7799a.m42015a("yang11", "unWordCntString:".concat(str3));
        C7799a.m42015a("yang11", "unLineNoString:".concat(str4));
        C7799a.m42015a("yang11", "highLightString:".concat(str));
    }
}
