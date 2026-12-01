package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.a0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6927a0 {

    /* JADX INFO: renamed from: b */
    private static C6927a0 f33517b;

    /* JADX INFO: renamed from: a */
    private a[] f33518a = new a[3];

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.a0$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public String f33519a;

        /* JADX INFO: renamed from: b */
        public String f33520b;

        /* JADX INFO: renamed from: c */
        public String f33521c;

        /* JADX INFO: renamed from: d */
        public int f33522d;

        /* JADX INFO: renamed from: e */
        public int f33523e;

        /* JADX INFO: renamed from: f */
        public int f33524f;

        public a(C6927a0 c6927a0) {
        }

        /* JADX INFO: renamed from: a */
        public boolean m36395a() {
            return !TextUtils.isEmpty(this.f33519a);
        }

        public String toString() {
            return "RGSelectRouteItem{mrsl='" + this.f33519a + "', labelStr='" + this.f33520b + "', labelInfo='" + this.f33521c + "', remainDist=" + this.f33522d + ", remainTime=" + this.f33523e + ", trafficLight=" + this.f33524f + '}';
        }
    }

    private C6927a0() {
        for (int i10 = 0; i10 < 3; i10++) {
            this.f33518a[i10] = new a(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C6927a0 m36391c() {
        if (f33517b == null) {
            f33517b = new C6927a0();
        }
        return f33517b;
    }

    /* JADX INFO: renamed from: a */
    public void m36392a(Bundle bundle) {
        String[] stringArray = bundle.getStringArray("mrslArray");
        if (stringArray != null) {
            for (int i10 = 0; i10 < stringArray.length; i10++) {
                this.f33518a[i10].f33519a = stringArray[i10];
            }
        }
        String[] stringArray2 = bundle.getStringArray("labelStrArray");
        if (stringArray2 != null) {
            for (int i11 = 0; i11 < stringArray2.length; i11++) {
                this.f33518a[i11].f33520b = stringArray2[i11];
            }
        }
        String[] stringArray3 = bundle.getStringArray("labelInfoArray");
        if (stringArray3 != null) {
            for (int i12 = 0; i12 < stringArray3.length; i12++) {
                this.f33518a[i12].f33521c = stringArray3[i12];
            }
        }
        int[] intArray = bundle.getIntArray("remainDistArray");
        if (intArray != null) {
            for (int i13 = 0; i13 < intArray.length; i13++) {
                this.f33518a[i13].f33522d = intArray[i13];
            }
        }
        int[] intArray2 = bundle.getIntArray("remainTimeArray");
        if (intArray2 != null) {
            for (int i14 = 0; i14 < intArray2.length; i14++) {
                this.f33518a[i14].f33523e = intArray2[i14];
            }
        }
        int[] intArray3 = bundle.getIntArray("trafficLightArray");
        if (intArray3 != null) {
            for (int i15 = 0; i15 < intArray3.length; i15++) {
                this.f33518a[i15].f33524f = intArray3[i15];
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSelectRouteModel", toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public int m36394b() {
        a[] aVarArr = this.f33518a;
        int length = aVarArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length && aVarArr[i11].m36395a(); i11++) {
            i10++;
        }
        return i10;
    }

    public String toString() {
        return "RGSelectRouteModel{mETAItems=" + Arrays.toString(this.f33518a) + '}';
    }

    /* JADX INFO: renamed from: a */
    public a[] m36393a() {
        return (a[]) Arrays.copyOfRange(this.f33518a, 0, m36394b());
    }
}
