package org.bouncycastle.pqc.crypto.rainbow;

import org.bouncycastle.crypto.CipherParameters;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class RainbowParameters implements CipherParameters {
    private final int[] DEFAULT_VI;

    /* JADX INFO: renamed from: vi */
    private int[] f88569vi;

    public RainbowParameters(int[] iArr) {
        this.DEFAULT_VI = new int[]{6, 12, 17, 22, 33};
        this.f88569vi = iArr;
        checkParams();
    }

    private void checkParams() {
        String str;
        int[] iArr;
        int i10;
        int[] iArr2 = this.f88569vi;
        if (iArr2 == null) {
            str = "no layers defined.";
        } else if (iArr2.length > 1) {
            int i11 = 0;
            do {
                iArr = this.f88569vi;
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

    public int getDocLength() {
        int[] iArr = this.f88569vi;
        return iArr[iArr.length - 1] - iArr[0];
    }

    public int getNumOfLayers() {
        return this.f88569vi.length - 1;
    }

    public int[] getVi() {
        return this.f88569vi;
    }

    public RainbowParameters() {
        int[] iArr = {6, 12, 17, 22, 33};
        this.DEFAULT_VI = iArr;
        this.f88569vi = iArr;
    }
}
