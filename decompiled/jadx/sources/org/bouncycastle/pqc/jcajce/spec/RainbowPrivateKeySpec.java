package org.bouncycastle.pqc.jcajce.spec;

import java.security.spec.KeySpec;
import org.bouncycastle.pqc.crypto.rainbow.Layer;

/* JADX INFO: loaded from: classes5.dex */
public class RainbowPrivateKeySpec implements KeySpec {
    private short[][] A1inv;
    private short[][] A2inv;

    /* JADX INFO: renamed from: b1 */
    private short[] f88589b1;

    /* JADX INFO: renamed from: b2 */
    private short[] f88590b2;
    private Layer[] layers;

    /* JADX INFO: renamed from: vi */
    private int[] f88591vi;

    public RainbowPrivateKeySpec(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, Layer[] layerArr) {
        this.A1inv = sArr;
        this.f88589b1 = sArr2;
        this.A2inv = sArr3;
        this.f88590b2 = sArr4;
        this.f88591vi = iArr;
        this.layers = layerArr;
    }

    public short[] getB1() {
        return this.f88589b1;
    }

    public short[] getB2() {
        return this.f88590b2;
    }

    public short[][] getInvA1() {
        return this.A1inv;
    }

    public short[][] getInvA2() {
        return this.A2inv;
    }

    public Layer[] getLayers() {
        return this.layers;
    }

    public int[] getVi() {
        return this.f88591vi;
    }
}
