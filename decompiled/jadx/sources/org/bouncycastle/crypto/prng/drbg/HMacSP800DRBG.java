package org.bouncycastle.crypto.prng.drbg;

import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.prng.EntropySource;
import org.bouncycastle.util.Arrays;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes5.dex */
public class HMacSP800DRBG implements SP80090DRBG {
    private static final int MAX_BITS_REQUEST = 262144;
    private static final long RESEED_MAX = 140737488355328L;

    /* JADX INFO: renamed from: _K */
    private byte[] f88246_K;

    /* JADX INFO: renamed from: _V */
    private byte[] f88247_V;
    private EntropySource _entropySource;
    private Mac _hMac;
    private long _reseedCounter;
    private int _securityStrength;

    public HMacSP800DRBG(Mac mac, int i10, EntropySource entropySource, byte[] bArr, byte[] bArr2) {
        if (i10 > Utils.getMaxSecurityStrength(mac)) {
            C16412h0.m82600a("Requested security strength is not supported by the derivation function");
            throw null;
        }
        if (entropySource.entropySize() < i10) {
            C16412h0.m82600a("Not enough entropy for security strength required");
            throw null;
        }
        this._securityStrength = i10;
        this._entropySource = entropySource;
        this._hMac = mac;
        byte[] bArrConcatenate = Arrays.concatenate(getEntropy(), bArr2, bArr);
        byte[] bArr3 = new byte[mac.getMacSize()];
        this.f88246_K = bArr3;
        byte[] bArr4 = new byte[bArr3.length];
        this.f88247_V = bArr4;
        Arrays.fill(bArr4, (byte) 1);
        hmac_DRBG_Update(bArrConcatenate);
        this._reseedCounter = 1L;
    }

    private byte[] getEntropy() {
        byte[] entropy = this._entropySource.getEntropy();
        if (entropy.length >= (this._securityStrength + 7) / 8) {
            return entropy;
        }
        C18248r0.m88772a("Insufficient entropy provided by entropy source");
        return null;
    }

    private void hmac_DRBG_Update(byte[] bArr) {
        hmac_DRBG_Update_Func(bArr, (byte) 0);
        if (bArr != null) {
            hmac_DRBG_Update_Func(bArr, (byte) 1);
        }
    }

    private void hmac_DRBG_Update_Func(byte[] bArr, byte b10) {
        this._hMac.init(new KeyParameter(this.f88246_K));
        Mac mac = this._hMac;
        byte[] bArr2 = this.f88247_V;
        mac.update(bArr2, 0, bArr2.length);
        this._hMac.update(b10);
        if (bArr != null) {
            this._hMac.update(bArr, 0, bArr.length);
        }
        this._hMac.doFinal(this.f88246_K, 0);
        this._hMac.init(new KeyParameter(this.f88246_K));
        Mac mac2 = this._hMac;
        byte[] bArr3 = this.f88247_V;
        mac2.update(bArr3, 0, bArr3.length);
        this._hMac.doFinal(this.f88247_V, 0);
    }

    @Override // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int generate(byte[] bArr, byte[] bArr2, boolean z10) {
        int length = bArr.length * 8;
        if (length > 262144) {
            C16412h0.m82600a("Number of bits per request limited to 262144");
            return 0;
        }
        if (this._reseedCounter > RESEED_MAX) {
            return -1;
        }
        if (z10) {
            reseed(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            hmac_DRBG_Update(bArr2);
        }
        int length2 = bArr.length;
        byte[] bArr3 = new byte[length2];
        int length3 = bArr.length / this.f88247_V.length;
        this._hMac.init(new KeyParameter(this.f88246_K));
        for (int i10 = 0; i10 < length3; i10++) {
            Mac mac = this._hMac;
            byte[] bArr4 = this.f88247_V;
            mac.update(bArr4, 0, bArr4.length);
            this._hMac.doFinal(this.f88247_V, 0);
            byte[] bArr5 = this.f88247_V;
            System.arraycopy(bArr5, 0, bArr3, bArr5.length * i10, bArr5.length);
        }
        byte[] bArr6 = this.f88247_V;
        if (bArr6.length * length3 < length2) {
            this._hMac.update(bArr6, 0, bArr6.length);
            this._hMac.doFinal(this.f88247_V, 0);
            byte[] bArr7 = this.f88247_V;
            System.arraycopy(bArr7, 0, bArr3, bArr7.length * length3, length2 - (length3 * bArr7.length));
        }
        hmac_DRBG_Update(bArr2);
        this._reseedCounter++;
        System.arraycopy(bArr3, 0, bArr, 0, bArr.length);
        return length;
    }

    @Override // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public int getBlockSize() {
        return this.f88247_V.length * 8;
    }

    @Override // org.bouncycastle.crypto.prng.drbg.SP80090DRBG
    public void reseed(byte[] bArr) {
        hmac_DRBG_Update(Arrays.concatenate(getEntropy(), bArr));
        this._reseedCounter = 1L;
    }
}
