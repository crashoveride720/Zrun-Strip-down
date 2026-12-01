package com.baidu.location.p075e;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.location.e.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3741c {
    /* JADX INFO: renamed from: a */
    public static int m16442a(ArrayList<ArrayList<Float>> arrayList) {
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ArrayList<Float> arrayList2 = arrayList.get(i11);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() > LlmConfig.TEMPERATURE_MIN) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static int m16443b(ArrayList<ArrayList<Float>> arrayList) {
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ArrayList<Float> arrayList2 = arrayList.get(i11);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() >= 15.0f) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static int m16444c(ArrayList<ArrayList<Float>> arrayList) {
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ArrayList<Float> arrayList2 = arrayList.get(i11);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() >= 20.0f) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static int m16445d(ArrayList<ArrayList<Float>> arrayList) {
        float fFloatValue = 0.0f;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ArrayList<Float> arrayList2 = arrayList.get(i10);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() > LlmConfig.TEMPERATURE_MIN) {
                fFloatValue += arrayList2.get(2).floatValue();
            }
        }
        return Math.round(fFloatValue);
    }

    /* JADX INFO: renamed from: e */
    public static int m16446e(ArrayList<ArrayList<Float>> arrayList) {
        return Math.round(m16445d(arrayList) / m16442a(arrayList));
    }

    /* JADX INFO: renamed from: f */
    public static int m16447f(ArrayList<ArrayList<Float>> arrayList) {
        float fFloatValue = 0.0f;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ArrayList<Float> arrayList2 = arrayList.get(i10);
            if (arrayList2 != null && arrayList2.size() > 2 && arrayList2.get(2).floatValue() > LlmConfig.TEMPERATURE_MIN) {
                fFloatValue += arrayList2.get(2).floatValue() * arrayList2.get(1).floatValue();
            }
        }
        return Math.round(fFloatValue);
    }

    /* JADX INFO: renamed from: g */
    public static int m16448g(ArrayList<ArrayList<Float>> arrayList) {
        return Math.round(m16447f(arrayList) / m16442a(arrayList));
    }

    /* JADX INFO: renamed from: h */
    public static int m16449h(ArrayList<ArrayList<Float>> arrayList) {
        int i10;
        int[] iArr = new int[37];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            try {
                if (i12 >= arrayList.size()) {
                    break;
                }
                ArrayList<Float> arrayList2 = arrayList.get(i12);
                if (arrayList2 != null && arrayList2.size() > 0 && arrayList2.get(0).floatValue() < 360.0d) {
                    int iCeil = (int) Math.ceil(arrayList2.get(0).floatValue() / 10.0f);
                    iArr[iCeil] = iArr[iCeil] + 1;
                }
                i12++;
            } catch (Exception unused) {
                return 0;
            }
        }
        for (i10 = 1; i10 <= 36; i10++) {
            if (iArr[i10] > 0) {
                i11++;
            }
        }
        return Math.round((i11 / 36.0f) * 1000.0f);
    }
}
