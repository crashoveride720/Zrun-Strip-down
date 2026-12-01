package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3050d0;
import com.baidu.p057b.p060c.p062b.C3558d;
import com.qix.library.command.CommandCode;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.spec.PKCS8EncodedKeySpec;
import org.bouncycastle.jcajce.spec.EdDSAParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public final class z25 implements gi4 {

    /* JADX INFO: renamed from: a */
    public static final byte[] f60672a = {48, 46, 2, 1, 0, 48, 5, 6, 3, CommandCode.COMMAND_SEND_WEATHER, 101, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 4, CommandCode.COMMAND_RET_STEP_DATA, 4, CommandCode.COMMAND_SET_REAL_SYNCH};

    public z25(byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            C3050d0.m13405a("Given private key's length is not %s", new Object[]{32});
            throw null;
        }
        KeyFactory.getInstance(EdDSAParameterSpec.Ed25519, provider).generatePrivate(new PKCS8EncodedKeySpec(l45.m52143a(f60672a, bArr)));
    }

    /* JADX INFO: renamed from: b */
    public static gi4 m58497b(rz4 rz4Var) throws GeneralSecurityException {
        Provider providerM48309a = dp4.m48309a();
        if (providerM48309a != null) {
            return new z25(rz4Var.m55355g().m47660c(eh4.m48731a()), rz4Var.m55354f().mo48508c().m46049c(), rz4Var.m55353e().m54900c().equals(pz4.f54718d) ? new byte[]{0} : new byte[0], providerM48309a);
        }
        throw new NoSuchProviderException("Ed25519SignJce requires the Conscrypt provider.");
    }

    @Override // com.google.android.gms.internal.ads.gi4
    /* JADX INFO: renamed from: a */
    public final byte[] mo47576a(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
