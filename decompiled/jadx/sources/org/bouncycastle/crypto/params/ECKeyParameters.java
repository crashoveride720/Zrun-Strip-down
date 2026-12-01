package org.bouncycastle.crypto.params;

import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes5.dex */
public class ECKeyParameters extends AsymmetricKeyParameter {
    private final ECDomainParameters parameters;

    public ECKeyParameters(boolean z10, ECDomainParameters eCDomainParameters) {
        super(z10);
        if (eCDomainParameters != null) {
            this.parameters = eCDomainParameters;
        } else {
            C3582i.m15514a("'parameters' cannot be null");
            throw null;
        }
    }

    public ECDomainParameters getParameters() {
        return this.parameters;
    }
}
