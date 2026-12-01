package p636t7;

import android.graphics.Color;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p490n6.C16412h0;
import p572q7.C17619d;
import p652u7.AbstractC18971c;
import p676v7.C19218c;
import p676v7.C19226k;

/* JADX INFO: renamed from: t7.o */
/* JADX INFO: loaded from: classes.dex */
public class C18727o implements InterfaceC18726n0<C17619d> {

    /* JADX INFO: renamed from: a */
    public int f95131a;

    public C18727o(int i10) {
        this.f95131a = i10;
    }

    /* JADX INFO: renamed from: e */
    public static float[] m90835e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            float f10 = i11 < fArr.length ? fArr[i11] : Float.NaN;
            float f11 = i12 < fArr2.length ? fArr2[i12] : Float.NaN;
            if (Float.isNaN(f11) || f10 < f11) {
                fArr3[i13] = f10;
                i11++;
            } else if (Float.isNaN(f10) || f11 < f10) {
                fArr3[i13] = f11;
                i12++;
            } else {
                fArr3[i13] = f10;
                i11++;
                i12++;
                i10++;
            }
        }
        return i10 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i10);
    }

    /* JADX INFO: renamed from: b */
    public final C17619d m90836b(C17619d c17619d, List<Float> list) {
        int i10 = this.f95131a * 4;
        if (list.size() <= i10) {
            return c17619d;
        }
        float[] fArrM86036e = c17619d.m86036e();
        int[] iArrM86035d = c17619d.m86035d();
        int size = (list.size() - i10) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i11 = 0;
        while (i10 < list.size()) {
            if (i10 % 2 == 0) {
                fArr[i11] = list.get(i10).floatValue();
            } else {
                fArr2[i11] = list.get(i10).floatValue();
                i11++;
            }
            i10++;
        }
        float[] fArrM90835e = m90835e(c17619d.m86036e(), fArr);
        int length = fArrM90835e.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            float f10 = fArrM90835e[i12];
            int iBinarySearch = Arrays.binarySearch(fArrM86036e, f10);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f10);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i12] = m90837c(f10, fArr2[iBinarySearch2], fArrM86036e, iArrM86035d);
            } else {
                iArr[i12] = m90838d(f10, iArrM86035d[iBinarySearch], fArr, fArr2);
            }
        }
        return new C17619d(fArrM90835e, iArr);
    }

    /* JADX INFO: renamed from: c */
    public int m90837c(float f10, float f11, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f10 == fArr[0]) {
            return iArr[0];
        }
        for (int i10 = 1; i10 < fArr.length; i10++) {
            float f12 = fArr[i10];
            if (f12 >= f10 || i10 == fArr.length - 1) {
                if (i10 == fArr.length - 1 && f10 >= f12) {
                    return Color.argb((int) (f11 * 255.0f), Color.red(iArr[i10]), Color.green(iArr[i10]), Color.blue(iArr[i10]));
                }
                int i11 = i10 - 1;
                float f13 = fArr[i11];
                int iM92794c = C19218c.m92794c((f10 - f13) / (f12 - f13), iArr[i11], iArr[i10]);
                return Color.argb((int) (f11 * 255.0f), Color.red(iM92794c), Color.green(iM92794c), Color.blue(iM92794c));
            }
        }
        C16412h0.m82600a("Unreachable code.");
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m90838d(float f10, int i10, float[] fArr, float[] fArr2) {
        float fM92837i;
        if (fArr2.length < 2 || f10 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
        }
        for (int i11 = 1; i11 < fArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 >= f10 || i11 == fArr.length - 1) {
                if (f11 <= f10) {
                    fM92837i = fArr2[i11];
                } else {
                    int i12 = i11 - 1;
                    float f12 = fArr[i12];
                    fM92837i = C19226k.m92837i(fArr2[i12], fArr2[i11], (f10 - f12) / (f11 - f12));
                }
                return Color.argb((int) (fM92837i * 255.0f), Color.red(i10), Color.green(i10), Color.blue(i10));
            }
        }
        C16412h0.m82600a("Unreachable code.");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    @Override // p636t7.InterfaceC18726n0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C17619d mo90784a(AbstractC18971c abstractC18971c, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z10 = abstractC18971c.mo92179a0() == AbstractC18971c.b.BEGIN_ARRAY;
        if (z10) {
            abstractC18971c.mo92183g();
        }
        while (abstractC18971c.mo92188m()) {
            arrayList.add(Float.valueOf((float) abstractC18971c.mo92175D()));
        }
        if (arrayList.size() == 4 && arrayList.get(0).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(LlmConfig.TEMPERATURE_MIN));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add(arrayList.get(1));
            arrayList.add(arrayList.get(2));
            arrayList.add(arrayList.get(3));
            this.f95131a = 2;
        }
        if (z10) {
            abstractC18971c.mo92186k();
        }
        if (this.f95131a == -1) {
            this.f95131a = arrayList.size() / 4;
        }
        int i10 = this.f95131a;
        float[] fArr = new float[i10];
        int[] iArr = new int[i10];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f95131a * 4; i13++) {
            int i14 = i13 / 4;
            double dFloatValue = arrayList.get(i13).floatValue();
            int i15 = i13 % 4;
            if (i15 != 0) {
                if (i15 == 1) {
                    i11 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 2) {
                    i12 = (int) (dFloatValue * 255.0d);
                } else if (i15 == 3) {
                    iArr[i14] = Color.argb(255, i11, i12, (int) (dFloatValue * 255.0d));
                }
            } else if (i14 > 0) {
                float f11 = (float) dFloatValue;
                if (fArr[i14 - 1] >= f11) {
                    fArr[i14] = f11 + 0.01f;
                } else {
                    fArr[i14] = (float) dFloatValue;
                }
            } else {
                fArr[i14] = (float) dFloatValue;
            }
        }
        return m90836b(new C17619d(fArr, iArr), arrayList);
    }
}
