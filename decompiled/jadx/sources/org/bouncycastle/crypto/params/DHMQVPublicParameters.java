package org.bouncycastle.crypto.params;

import com.baidu.p057b.C3582i;
import org.bouncycastle.crypto.CipherParameters;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes5.dex */
public class DHMQVPublicParameters implements CipherParameters {
    private DHPublicKeyParameters ephemeralPublicKey;
    private DHPublicKeyParameters staticPublicKey;

    public DHMQVPublicParameters(DHPublicKeyParameters dHPublicKeyParameters, DHPublicKeyParameters dHPublicKeyParameters2) {
        if (dHPublicKeyParameters == null) {
            C3582i.m15514a("staticPublicKey cannot be null");
            throw null;
        }
        if (dHPublicKeyParameters2 == null) {
            C3582i.m15514a("ephemeralPublicKey cannot be null");
            throw null;
        }
        if (!dHPublicKeyParameters.getParameters().equals(dHPublicKeyParameters2.getParameters())) {
            C16412h0.m82600a("Static and ephemeral public keys have different domain parameters");
            throw null;
        }
        this.staticPublicKey = dHPublicKeyParameters;
        this.ephemeralPublicKey = dHPublicKeyParameters2;
    }

    public DHPublicKeyParameters getEphemeralPublicKey() {
        return this.ephemeralPublicKey;
    }

    public DHPublicKeyParameters getStaticPublicKey() {
        return this.staticPublicKey;
    }
}
