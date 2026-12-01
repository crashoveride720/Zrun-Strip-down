package p572q7;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import p676v7.C19218c;
import p676v7.C19226k;
import retrofit2.C18130t;

/* JADX INFO: renamed from: q7.d */
/* JADX INFO: loaded from: classes.dex */
public class C17619d {

    /* JADX INFO: renamed from: a */
    public final float[] f90026a;

    /* JADX INFO: renamed from: b */
    public final int[] f90027b;

    public C17619d(float[] fArr, int[] iArr) {
        this.f90026a = fArr;
        this.f90027b = iArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m86032a(C17619d c17619d) {
        int i10 = 0;
        while (true) {
            int[] iArr = c17619d.f90027b;
            if (i10 >= iArr.length) {
                return;
            }
            this.f90026a[i10] = c17619d.f90026a[i10];
            this.f90027b[i10] = iArr[i10];
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C17619d m86033b(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            iArr[i10] = m86034c(fArr[i10]);
        }
        return new C17619d(fArr, iArr);
    }

    /* JADX INFO: renamed from: c */
    public final int m86034c(float f10) {
        int iBinarySearch = Arrays.binarySearch(this.f90026a, f10);
        if (iBinarySearch >= 0) {
            return this.f90027b[iBinarySearch];
        }
        int i10 = -(iBinarySearch + 1);
        int[] iArr = this.f90027b;
        if (i10 == 0) {
            return iArr[0];
        }
        if (i10 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f90026a;
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        return C19218c.m92794c((f10 - f11) / (fArr[i10] - f11), iArr[i11], iArr[i10]);
    }

    /* JADX INFO: renamed from: d */
    public int[] m86035d() {
        return this.f90027b;
    }

    /* JADX INFO: renamed from: e */
    public float[] m86036e() {
        return this.f90026a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C17619d c17619d = (C17619d) obj;
            if (Arrays.equals(this.f90026a, c17619d.f90026a) && Arrays.equals(this.f90027b, c17619d.f90027b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m86037f() {
        return this.f90027b.length;
    }

    /* JADX INFO: renamed from: g */
    public void m86038g(C17619d c17619d, C17619d c17619d2, float f10) {
        int[] iArr;
        if (c17619d.equals(c17619d2)) {
            m86032a(c17619d);
            return;
        }
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            m86032a(c17619d);
            return;
        }
        if (f10 >= 1.0f) {
            m86032a(c17619d2);
            return;
        }
        if (c17619d.f90027b.length != c17619d2.f90027b.length) {
            C18130t.m88372a("Cannot interpolate between gradients. Lengths vary (", c17619d.f90027b.length, " vs ", c17619d2.f90027b.length, ")");
            return;
        }
        int i10 = 0;
        while (true) {
            iArr = c17619d.f90027b;
            if (i10 >= iArr.length) {
                break;
            }
            this.f90026a[i10] = C19226k.m92837i(c17619d.f90026a[i10], c17619d2.f90026a[i10], f10);
            this.f90027b[i10] = C19218c.m92794c(f10, c17619d.f90027b[i10], c17619d2.f90027b[i10]);
            i10++;
        }
        int length = iArr.length;
        while (true) {
            float[] fArr = this.f90026a;
            if (length >= fArr.length) {
                return;
            }
            int[] iArr2 = c17619d.f90027b;
            fArr[length] = fArr[iArr2.length - 1];
            int[] iArr3 = this.f90027b;
            iArr3[length] = iArr3[iArr2.length - 1];
            length++;
        }
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f90026a) * 31) + Arrays.hashCode(this.f90027b);
    }
}
