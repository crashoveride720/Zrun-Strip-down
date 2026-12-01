package com.baidu.p055ar;

import com.baidu.p055ar.arplay.representation.Vector4f;

/* JADX INFO: renamed from: com.baidu.ar.no */
/* JADX INFO: loaded from: classes.dex */
public class C3360no {
    /* JADX INFO: renamed from: a */
    public static boolean m14815a(float[] fArr, int i10, double[] dArr, int i11) {
        double d10 = dArr[i11];
        double d11 = dArr[i11 + 1];
        double d12 = dArr[i11 + 2];
        double d13 = dArr[i11 + 3];
        double d14 = dArr[i11 + 4];
        double d15 = dArr[i11 + 5];
        double d16 = dArr[i11 + 6];
        double d17 = dArr[i11 + 7];
        double d18 = dArr[i11 + 8];
        double d19 = dArr[i11 + 9];
        double d20 = dArr[i11 + 10];
        double d21 = dArr[i11 + 11];
        double d22 = dArr[i11 + 12];
        double d23 = dArr[i11 + 13];
        double d24 = dArr[i11 + 14];
        double d25 = dArr[i11 + 15];
        double d26 = d20 * d25;
        double d27 = d24 * d21;
        double d28 = d16 * d25;
        double d29 = d24 * d17;
        double d30 = d16 * d21;
        double d31 = d20 * d17;
        double d32 = d12 * d25;
        double d33 = d24 * d13;
        double d34 = d12 * d21;
        double d35 = d20 * d13;
        double d36 = d12 * d17;
        double d37 = d16 * d13;
        double d38 = (((d26 * d15) + (d29 * d19)) + (d30 * d23)) - (((d27 * d15) + (d28 * d19)) + (d31 * d23));
        double d39 = (((d27 * d11) + (d32 * d19)) + (d35 * d23)) - (((d26 * d11) + (d33 * d19)) + (d34 * d23));
        double d40 = (((d28 * d11) + (d33 * d15)) + (d36 * d23)) - (((d29 * d11) + (d32 * d15)) + (d37 * d23));
        double d41 = (((d31 * d11) + (d34 * d15)) + (d37 * d19)) - (((d30 * d11) + (d35 * d15)) + (d36 * d19));
        double d42 = (((d27 * d14) + (d28 * d18)) + (d31 * d22)) - (((d26 * d14) + (d29 * d18)) + (d30 * d22));
        double d43 = (((d26 * d10) + (d33 * d18)) + (d34 * d22)) - (((d27 * d10) + (d32 * d18)) + (d35 * d22));
        double d44 = (((d29 * d10) + (d32 * d14)) + (d37 * d22)) - (((d28 * d10) + (d33 * d14)) + (d36 * d22));
        double d45 = (((d30 * d10) + (d35 * d14)) + (d36 * d18)) - (((d31 * d10) + (d34 * d14)) + (d37 * d18));
        double d46 = d18 * d23;
        double d47 = d22 * d19;
        double d48 = d14 * d23;
        double d49 = d22 * d15;
        double d50 = d14 * d19;
        double d51 = d18 * d15;
        double d52 = d23 * d10;
        double d53 = d22 * d11;
        double d54 = d19 * d10;
        double d55 = d18 * d11;
        double d56 = d15 * d10;
        double d57 = d11 * d14;
        double d58 = (((d46 * d17) + (d49 * d21)) + (d50 * d25)) - (((d47 * d17) + (d48 * d21)) + (d51 * d25));
        double d59 = (((d47 * d13) + (d52 * d21)) + (d55 * d25)) - (((d46 * d13) + (d53 * d21)) + (d54 * d25));
        double d60 = (((d48 * d13) + (d53 * d17)) + (d56 * d25)) - (((d49 * d13) + (d52 * d17)) + (d25 * d57));
        double d61 = (((d51 * d13) + (d54 * d17)) + (d57 * d21)) - (((d13 * d50) + (d17 * d55)) + (d21 * d56));
        double d62 = (((d48 * d20) + (d51 * d24)) + (d47 * d16)) - (((d50 * d24) + (d46 * d16)) + (d49 * d20));
        double d63 = (((d54 * d24) + (d46 * d12)) + (d53 * d20)) - (((d52 * d20) + (d55 * d24)) + (d47 * d12));
        double d64 = (((d52 * d16) + (d57 * d24)) + (d49 * d12)) - (((d24 * d56) + (d48 * d12)) + (d53 * d16));
        double d65 = (((d56 * d20) + (d50 * d12)) + (d55 * d16)) - (((d54 * d16) + (d57 * d20)) + (d51 * d12));
        double d66 = (d10 * d38) + (d14 * d39) + (d18 * d40) + (d22 * d41);
        if (d66 == 0.0d) {
            return false;
        }
        double d67 = 1.0d / d66;
        fArr[i10] = (float) (d38 * d67);
        fArr[i10 + 1] = (float) (d39 * d67);
        fArr[i10 + 2] = (float) (d40 * d67);
        fArr[i10 + 3] = (float) (d41 * d67);
        fArr[i10 + 4] = (float) (d42 * d67);
        fArr[i10 + 5] = (float) (d43 * d67);
        fArr[i10 + 6] = (float) (d44 * d67);
        fArr[i10 + 7] = (float) (d45 * d67);
        fArr[i10 + 8] = (float) (d58 * d67);
        fArr[i10 + 9] = (float) (d59 * d67);
        fArr[i10 + 10] = (float) (d60 * d67);
        fArr[i10 + 11] = (float) (d61 * d67);
        fArr[i10 + 12] = (float) (d62 * d67);
        fArr[i10 + 13] = (float) (d63 * d67);
        fArr[i10 + 14] = (float) (d64 * d67);
        fArr[i10 + 15] = (float) (d65 * d67);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static void m14814a(double[] dArr, Vector4f vector4f) {
        if (dArr.length == 16) {
            double[] dArr2 = {vector4f.toArray()[0], vector4f.toArray()[1], vector4f.toArray()[2], vector4f.toArray()[3]};
            double d10 = 0.0d;
            double d11 = 0.0d;
            double d12 = 0.0d;
            double d13 = 0.0d;
            for (int i10 = 0; i10 < 4; i10++) {
                int i11 = i10 * 4;
                double d14 = dArr[i11];
                double d15 = dArr2[i10];
                d13 += d14 * d15;
                d12 += dArr[i11 + 1] * d15;
                d11 += dArr[i11 + 2] * d15;
                d10 += dArr[i11 + 3] * d15;
            }
            vector4f.setX((float) d13);
            vector4f.setY((float) d12);
            vector4f.setZ((float) d11);
            vector4f.setW((float) d10);
        }
    }
}
