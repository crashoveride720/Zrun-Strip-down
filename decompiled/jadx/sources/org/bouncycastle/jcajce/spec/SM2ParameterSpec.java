package org.bouncycastle.jcajce.spec;

import com.baidu.p057b.C3582i;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class SM2ParameterSpec implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: id */
    private byte[] f88293id;

    public SM2ParameterSpec(byte[] bArr) {
        if (bArr != null) {
            this.f88293id = Arrays.clone(bArr);
        } else {
            C3582i.m15514a("id string cannot be null");
            throw null;
        }
    }

    public byte[] getID() {
        return Arrays.clone(this.f88293id);
    }
}
