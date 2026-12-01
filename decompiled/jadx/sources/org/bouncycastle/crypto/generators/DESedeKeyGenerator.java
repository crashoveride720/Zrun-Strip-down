package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.DESParameters;
import org.bouncycastle.crypto.params.DESedeParameters;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class DESedeKeyGenerator extends DESKeyGenerator {
    private static final int MAX_IT = 20;

    @Override // org.bouncycastle.crypto.generators.DESKeyGenerator, org.bouncycastle.crypto.CipherKeyGenerator
    public byte[] generateKey() {
        int i10 = this.strength;
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (true) {
            this.random.nextBytes(bArr);
            DESParameters.setOddParity(bArr);
            i11++;
            if (i11 >= 20 || (!DESedeParameters.isWeakKey(bArr, 0, i10) && DESedeParameters.isRealEDEKey(bArr, 0))) {
                break;
            }
        }
        if (!DESedeParameters.isWeakKey(bArr, 0, i10) && DESedeParameters.isRealEDEKey(bArr, 0)) {
            return bArr;
        }
        C18248r0.m88772a("Unable to generate DES-EDE key");
        return null;
    }

    @Override // org.bouncycastle.crypto.generators.DESKeyGenerator, org.bouncycastle.crypto.CipherKeyGenerator
    public void init(KeyGenerationParameters keyGenerationParameters) {
        this.random = keyGenerationParameters.getRandom();
        int strength = (keyGenerationParameters.getStrength() + 7) / 8;
        this.strength = strength;
        if (strength == 0 || strength == 21) {
            this.strength = 24;
            return;
        }
        if (strength == 14) {
            this.strength = 16;
        } else {
            if (strength == 24 || strength == 16) {
                return;
            }
            C16412h0.m82600a("DESede key must be 192 or 128 bits long.");
        }
    }
}
