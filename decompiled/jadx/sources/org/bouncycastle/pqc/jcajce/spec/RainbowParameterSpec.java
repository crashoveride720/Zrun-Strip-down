package org.bouncycastle.pqc.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class RainbowParameterSpec implements AlgorithmParameterSpec {
    private static final int[] DEFAULT_VI = {6, 12, 17, 22, 33};

    /* JADX INFO: renamed from: vi */
    private int[] f88588vi;

    public RainbowParameterSpec(int[] iArr) {
        this.f88588vi = iArr;
        checkParams();
    }

    private void checkParams() {
        String str;
        int[] iArr;
        int i10;
        int[] iArr2 = this.f88588vi;
        if (iArr2 == null) {
            str = "no layers defined.";
        } else if (iArr2.length > 1) {
            int i11 = 0;
            do {
                iArr = this.f88588vi;
                if (i11 >= iArr.length - 1) {
                    return;
                }
                i10 = iArr[i11];
                i11++;
            } while (i10 < iArr[i11]);
            str = "v[i] has to be smaller than v[i+1]";
        } else {
            str = "Rainbow needs at least 1 layer, such that v1 < v2.";
        }
        C16412h0.m82600a(str);
    }

    public int getDocumentLength() {
        int[] iArr = this.f88588vi;
        return iArr[iArr.length - 1] - iArr[0];
    }

    public int getNumOfLayers() {
        return this.f88588vi.length - 1;
    }

    public int[] getVi() {
        return Arrays.clone(this.f88588vi);
    }

    public RainbowParameterSpec() {
        this.f88588vi = DEFAULT_VI;
    }
}
