package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3050d0;
import com.baidu.p057b.p060c.p062b.C3558d;
import com.qix.library.command.CommandCode;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.jcajce.spec.EdDSAParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public final class b35 implements hi4 {

    /* JADX INFO: renamed from: e */
    public static final byte[] f43342e = {48, CommandCode.COMMAND_SEND_HEALTH_DETECT, 48, 5, 6, 3, CommandCode.COMMAND_SEND_WEATHER, 101, CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, 3, CommandCode.COMMAND_RET_SYNCH_STATE, 0};

    /* JADX INFO: renamed from: a */
    public final PublicKey f43343a;

    /* JADX INFO: renamed from: b */
    public final byte[] f43344b;

    /* JADX INFO: renamed from: c */
    public final byte[] f43345c;

    /* JADX INFO: renamed from: d */
    public final Provider f43346d;

    public b35(byte[] bArr, byte[] bArr2, byte[] bArr3, Provider provider) throws GeneralSecurityException {
        if (!zo4.m58761a(1)) {
            C3558d.m15416a("Can not use Ed25519 in FIPS-mode.");
            throw null;
        }
        if (bArr.length != 32) {
            C3050d0.m13405a("Given public key's length is not %s.", new Object[]{32});
            throw null;
        }
        this.f43343a = KeyFactory.getInstance(EdDSAParameterSpec.Ed25519, provider).generatePublic(new X509EncodedKeySpec(l45.m52143a(f43342e, bArr)));
        this.f43344b = bArr2;
        this.f43345c = bArr3;
        this.f43346d = provider;
    }

    /* JADX INFO: renamed from: b */
    public static hi4 m46812b(yz4 yz4Var) throws GeneralSecurityException {
        Provider providerM48309a = dp4.m48309a();
        if (providerM48309a == null) {
            throw new NoSuchProviderException("Ed25519VerifyJce requires the Conscrypt provider.");
        }
        if (zo4.m58761a(1)) {
            return new b35(yz4Var.m58445e().m46049c(), yz4Var.mo48508c().m46049c(), yz4Var.m58446f().m54900c().equals(pz4.f54718d) ? new byte[]{0} : new byte[0], providerM48309a);
        }
        C3558d.m15416a("Can not use Ed25519 in FIPS-mode.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.hi4
    /* JADX INFO: renamed from: a */
    public final void mo46813a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f43344b;
        int length = bArr3.length;
        if (bArr.length != length + 64) {
            throw new GeneralSecurityException(String.format("Invalid signature length: %s", 64));
        }
        if (!fs4.m49441c(bArr3, bArr)) {
            C3558d.m15416a("Invalid signature (output prefix mismatch)");
            return;
        }
        Provider provider = this.f43346d;
        PublicKey publicKey = this.f43343a;
        Signature signature = Signature.getInstance(EdDSAParameterSpec.Ed25519, provider);
        signature.initVerify(publicKey);
        signature.update(bArr2);
        signature.update(this.f43345c);
        try {
            if (signature.verify(bArr, length, 64)) {
                return;
            }
        } catch (RuntimeException unused) {
        }
        C3558d.m15416a("Signature check failed.");
    }
}
