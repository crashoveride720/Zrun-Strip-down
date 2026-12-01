package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

/* JADX INFO: loaded from: classes5.dex */
public class SRP6Client {

    /* JADX INFO: renamed from: A */
    protected BigInteger f87776A;

    /* JADX INFO: renamed from: B */
    protected BigInteger f87777B;
    protected BigInteger Key;

    /* JADX INFO: renamed from: M1 */
    protected BigInteger f87778M1;

    /* JADX INFO: renamed from: M2 */
    protected BigInteger f87779M2;

    /* JADX INFO: renamed from: N */
    protected BigInteger f87780N;

    /* JADX INFO: renamed from: S */
    protected BigInteger f87781S;

    /* JADX INFO: renamed from: a */
    protected BigInteger f87782a;
    protected Digest digest;

    /* JADX INFO: renamed from: g */
    protected BigInteger f87783g;
    protected SecureRandom random;

    /* JADX INFO: renamed from: u */
    protected BigInteger f87784u;

    /* JADX INFO: renamed from: x */
    protected BigInteger f87785x;

    private BigInteger calculateS() {
        BigInteger bigIntegerCalculateK = SRP6Util.calculateK(this.digest, this.f87780N, this.f87783g);
        return this.f87777B.subtract(this.f87783g.modPow(this.f87785x, this.f87780N).multiply(bigIntegerCalculateK).mod(this.f87780N)).mod(this.f87780N).modPow(this.f87784u.multiply(this.f87785x).add(this.f87782a), this.f87780N);
    }

    public BigInteger calculateClientEvidenceMessage() throws CryptoException {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        BigInteger bigInteger3 = this.f87776A;
        if (bigInteger3 == null || (bigInteger = this.f87777B) == null || (bigInteger2 = this.f87781S) == null) {
            throw new CryptoException("Impossible to compute M1: some data are missing from the previous operations (A,B,S)");
        }
        BigInteger bigIntegerCalculateM1 = SRP6Util.calculateM1(this.digest, this.f87780N, bigInteger3, bigInteger, bigInteger2);
        this.f87778M1 = bigIntegerCalculateM1;
        return bigIntegerCalculateM1;
    }

    public BigInteger calculateSecret(BigInteger bigInteger) throws CryptoException {
        BigInteger bigIntegerValidatePublicValue = SRP6Util.validatePublicValue(this.f87780N, bigInteger);
        this.f87777B = bigIntegerValidatePublicValue;
        this.f87784u = SRP6Util.calculateU(this.digest, this.f87780N, this.f87776A, bigIntegerValidatePublicValue);
        BigInteger bigIntegerCalculateS = calculateS();
        this.f87781S = bigIntegerCalculateS;
        return bigIntegerCalculateS;
    }

    public BigInteger calculateSessionKey() throws CryptoException {
        BigInteger bigInteger = this.f87781S;
        if (bigInteger == null || this.f87778M1 == null || this.f87779M2 == null) {
            throw new CryptoException("Impossible to compute Key: some data are missing from the previous operations (S,M1,M2)");
        }
        BigInteger bigIntegerCalculateKey = SRP6Util.calculateKey(this.digest, this.f87780N, bigInteger);
        this.Key = bigIntegerCalculateKey;
        return bigIntegerCalculateKey;
    }

    public BigInteger generateClientCredentials(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f87785x = SRP6Util.calculateX(this.digest, this.f87780N, bArr, bArr2, bArr3);
        BigInteger bigIntegerSelectPrivateValue = selectPrivateValue();
        this.f87782a = bigIntegerSelectPrivateValue;
        BigInteger bigIntegerModPow = this.f87783g.modPow(bigIntegerSelectPrivateValue, this.f87780N);
        this.f87776A = bigIntegerModPow;
        return bigIntegerModPow;
    }

    public void init(SRP6GroupParameters sRP6GroupParameters, Digest digest, SecureRandom secureRandom) {
        init(sRP6GroupParameters.getN(), sRP6GroupParameters.getG(), digest, secureRandom);
    }

    public BigInteger selectPrivateValue() {
        return SRP6Util.generatePrivateValue(this.digest, this.f87780N, this.f87783g, this.random);
    }

    public boolean verifyServerEvidenceMessage(BigInteger bigInteger) throws CryptoException {
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        BigInteger bigInteger4 = this.f87776A;
        if (bigInteger4 == null || (bigInteger2 = this.f87778M1) == null || (bigInteger3 = this.f87781S) == null) {
            throw new CryptoException("Impossible to compute and verify M2: some data are missing from the previous operations (A,M1,S)");
        }
        if (!SRP6Util.calculateM2(this.digest, this.f87780N, bigInteger4, bigInteger2, bigInteger3).equals(bigInteger)) {
            return false;
        }
        this.f87779M2 = bigInteger;
        return true;
    }

    public void init(BigInteger bigInteger, BigInteger bigInteger2, Digest digest, SecureRandom secureRandom) {
        this.f87780N = bigInteger;
        this.f87783g = bigInteger2;
        this.digest = digest;
        this.random = secureRandom;
    }
}
