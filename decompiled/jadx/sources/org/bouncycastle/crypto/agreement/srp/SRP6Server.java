package org.bouncycastle.crypto.agreement.srp;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.SRP6GroupParameters;

/* JADX INFO: loaded from: classes5.dex */
public class SRP6Server {

    /* JADX INFO: renamed from: A */
    protected BigInteger f87786A;

    /* JADX INFO: renamed from: B */
    protected BigInteger f87787B;
    protected BigInteger Key;

    /* JADX INFO: renamed from: M1 */
    protected BigInteger f87788M1;

    /* JADX INFO: renamed from: M2 */
    protected BigInteger f87789M2;

    /* JADX INFO: renamed from: N */
    protected BigInteger f87790N;

    /* JADX INFO: renamed from: S */
    protected BigInteger f87791S;

    /* JADX INFO: renamed from: b */
    protected BigInteger f87792b;
    protected Digest digest;

    /* JADX INFO: renamed from: g */
    protected BigInteger f87793g;
    protected SecureRandom random;

    /* JADX INFO: renamed from: u */
    protected BigInteger f87794u;

    /* JADX INFO: renamed from: v */
    protected BigInteger f87795v;

    private BigInteger calculateS() {
        return this.f87795v.modPow(this.f87794u, this.f87790N).multiply(this.f87786A).mod(this.f87790N).modPow(this.f87792b, this.f87790N);
    }

    public BigInteger calculateSecret(BigInteger bigInteger) throws CryptoException {
        BigInteger bigIntegerValidatePublicValue = SRP6Util.validatePublicValue(this.f87790N, bigInteger);
        this.f87786A = bigIntegerValidatePublicValue;
        this.f87794u = SRP6Util.calculateU(this.digest, this.f87790N, bigIntegerValidatePublicValue, this.f87787B);
        BigInteger bigIntegerCalculateS = calculateS();
        this.f87791S = bigIntegerCalculateS;
        return bigIntegerCalculateS;
    }

    public BigInteger calculateServerEvidenceMessage() throws CryptoException {
        BigInteger bigInteger;
        BigInteger bigInteger2;
        BigInteger bigInteger3 = this.f87786A;
        if (bigInteger3 == null || (bigInteger = this.f87788M1) == null || (bigInteger2 = this.f87791S) == null) {
            throw new CryptoException("Impossible to compute M2: some data are missing from the previous operations (A,M1,S)");
        }
        BigInteger bigIntegerCalculateM2 = SRP6Util.calculateM2(this.digest, this.f87790N, bigInteger3, bigInteger, bigInteger2);
        this.f87789M2 = bigIntegerCalculateM2;
        return bigIntegerCalculateM2;
    }

    public BigInteger calculateSessionKey() throws CryptoException {
        BigInteger bigInteger = this.f87791S;
        if (bigInteger == null || this.f87788M1 == null || this.f87789M2 == null) {
            throw new CryptoException("Impossible to compute Key: some data are missing from the previous operations (S,M1,M2)");
        }
        BigInteger bigIntegerCalculateKey = SRP6Util.calculateKey(this.digest, this.f87790N, bigInteger);
        this.Key = bigIntegerCalculateKey;
        return bigIntegerCalculateKey;
    }

    public BigInteger generateServerCredentials() {
        BigInteger bigIntegerCalculateK = SRP6Util.calculateK(this.digest, this.f87790N, this.f87793g);
        this.f87792b = selectPrivateValue();
        BigInteger bigIntegerMod = bigIntegerCalculateK.multiply(this.f87795v).mod(this.f87790N).add(this.f87793g.modPow(this.f87792b, this.f87790N)).mod(this.f87790N);
        this.f87787B = bigIntegerMod;
        return bigIntegerMod;
    }

    public void init(SRP6GroupParameters sRP6GroupParameters, BigInteger bigInteger, Digest digest, SecureRandom secureRandom) {
        init(sRP6GroupParameters.getN(), sRP6GroupParameters.getG(), bigInteger, digest, secureRandom);
    }

    public BigInteger selectPrivateValue() {
        return SRP6Util.generatePrivateValue(this.digest, this.f87790N, this.f87793g, this.random);
    }

    public boolean verifyClientEvidenceMessage(BigInteger bigInteger) throws CryptoException {
        BigInteger bigInteger2;
        BigInteger bigInteger3;
        BigInteger bigInteger4 = this.f87786A;
        if (bigInteger4 == null || (bigInteger2 = this.f87787B) == null || (bigInteger3 = this.f87791S) == null) {
            throw new CryptoException("Impossible to compute and verify M1: some data are missing from the previous operations (A,B,S)");
        }
        if (!SRP6Util.calculateM1(this.digest, this.f87790N, bigInteger4, bigInteger2, bigInteger3).equals(bigInteger)) {
            return false;
        }
        this.f87788M1 = bigInteger;
        return true;
    }

    public void init(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, Digest digest, SecureRandom secureRandom) {
        this.f87790N = bigInteger;
        this.f87793g = bigInteger2;
        this.f87795v = bigInteger3;
        this.random = secureRandom;
        this.digest = digest;
    }
}
