package com.baidu.p057b.p060c.p064d;

import com.baidu.p057b.p060c.p061a.C3553k;
import com.baidu.p057b.p060c.p061a.C3554l;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.util.Locale;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: renamed from: com.baidu.b.c.d.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3563c {

    /* JADX INFO: renamed from: a */
    private static final byte[] f16406a = new byte[0];

    /* JADX INFO: renamed from: b */
    private int f16407b;

    /* JADX INFO: renamed from: d */
    private C3566f f16409d;

    /* JADX INFO: renamed from: f */
    private byte[] f16411f;

    /* JADX INFO: renamed from: g */
    private int f16412g;

    /* JADX INFO: renamed from: h */
    private int f16413h;

    /* JADX INFO: renamed from: i */
    private InterfaceC3564d f16414i;

    /* JADX INFO: renamed from: e */
    private OAEPParameterSpec f16410e = null;

    /* JADX INFO: renamed from: j */
    private String f16415j = McElieceCCA2KeyGenParameterSpec.SHA1;

    /* JADX INFO: renamed from: c */
    private String f16408c = "PKCS1Padding";

    /* JADX WARN: Code duplicated, block: B:11:0x0016  */
    /* JADX INFO: renamed from: a */
    private void m15428a(int i10, InterfaceC3564d interfaceC3564d, SecureRandom secureRandom, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        boolean z10;
        OAEPParameterSpec oAEPParameterSpec;
        if (i10 == 1) {
            z10 = true;
        } else {
            if (i10 != 2) {
                if (i10 == 3) {
                    z10 = true;
                } else if (i10 != 4) {
                    C3568h.m15449a("Unknown mode: ", i10);
                    return;
                }
            }
            z10 = false;
        }
        if (interfaceC3564d == null) {
            C3553k.m15397a("only support helios key");
            return;
        }
        this.f16407b = z10 ? 1 : 4;
        this.f16414i = interfaceC3564d;
        int iM15422a = C3562b.m15422a(interfaceC3564d.mo15434a());
        this.f16413h = iM15422a;
        this.f16412g = 0;
        String str = this.f16408c;
        if (str == "NoPadding") {
            if (algorithmParameterSpec != null) {
                C3554l.m15398a("Parameters not supported");
                return;
            } else {
                this.f16409d = C3566f.m15436a(3, iM15422a, secureRandom);
                this.f16411f = new byte[iM15422a];
                return;
            }
        }
        if (str == "PKCS1Padding") {
            if (algorithmParameterSpec != null) {
                C3554l.m15398a("Parameters not supported");
                return;
            }
            C3566f c3566fM15436a = C3566f.m15436a(this.f16407b > 2 ? 1 : 2, iM15422a, secureRandom);
            this.f16409d = c3566fM15436a;
            if (z10) {
                this.f16411f = new byte[c3566fM15436a.m15444a()];
                return;
            } else {
                this.f16411f = new byte[iM15422a];
                return;
            }
        }
        int i11 = this.f16407b;
        if (i11 == 3 || i11 == 4) {
            C3553k.m15397a("OAEP cannot be used to sign or verify signatures");
            return;
        }
        if (algorithmParameterSpec == null) {
            oAEPParameterSpec = new OAEPParameterSpec(this.f16415j, "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT);
        } else {
            if (!(algorithmParameterSpec instanceof OAEPParameterSpec)) {
                C3554l.m15398a("Wrong Parameters for OAEP Padding");
                return;
            }
            oAEPParameterSpec = (OAEPParameterSpec) algorithmParameterSpec;
        }
        C3566f c3566fM15437a = C3566f.m15437a(4, iM15422a, secureRandom, oAEPParameterSpec);
        this.f16409d = c3566fM15437a;
        if (z10) {
            this.f16411f = new byte[c3566fM15437a.m15444a()];
        } else {
            this.f16411f = new byte[iM15422a];
        }
    }

    /* JADX INFO: renamed from: b */
    private void m15430b(byte[] bArr, int i10, int i11) {
        int length;
        if (i11 == 0 || bArr == null) {
            return;
        }
        int i12 = this.f16412g;
        int i13 = i12 + i11;
        byte[] bArr2 = this.f16411f;
        if (i13 > bArr2.length) {
            length = bArr2.length + 1;
        } else {
            System.arraycopy(bArr, i10, bArr2, i12, i11);
            length = this.f16412g + i11;
        }
        this.f16412g = length;
    }

    /* JADX INFO: renamed from: a */
    public void m15431a(int i10, InterfaceC3564d interfaceC3564d, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            m15428a(i10, interfaceC3564d, secureRandom, null);
        } catch (InvalidAlgorithmParameterException e10) {
            InvalidKeyException invalidKeyException = new InvalidKeyException("Wrong parameters");
            invalidKeyException.initCause(e10);
            throw invalidKeyException;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15432a(String str) throws NoSuchPaddingException {
        if (str.equalsIgnoreCase("NoPadding")) {
            this.f16408c = "NoPadding";
            return;
        }
        if (str.equalsIgnoreCase("PKCS1Padding")) {
            this.f16408c = "PKCS1Padding";
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        if (lowerCase.equals("oaeppadding")) {
            this.f16408c = "OAEP";
        } else if (!lowerCase.startsWith("oaepwith") || !lowerCase.endsWith("andmgf1padding")) {
            C3567g.m15448a(str, " not supported");
        } else {
            this.f16408c = "OAEP";
            this.f16415j = str.substring(8, str.length() - 14);
            throw new NoSuchPaddingException("MessageDigest not available for ".concat(str));
        }
    }

    /* JADX INFO: renamed from: a */
    private byte[] m15429a() throws BadPaddingException, IllegalBlockSizeException {
        int i10 = this.f16412g;
        byte[] bArr = this.f16411f;
        if (i10 > bArr.length) {
            throw new IllegalBlockSizeException("Data must not be longer than " + this.f16411f.length + " bytes");
        }
        try {
            int i11 = this.f16407b;
            if (i11 == 1) {
                byte[] bArrM15426a = C3562b.m15426a(this.f16409d.m15446a(bArr, 0, i10), this.f16414i);
                this.f16412g = 0;
                return bArrM15426a;
            }
            if (i11 == 2) {
                throw new UnsupportedOperationException("only verify supported");
            }
            if (i11 == 3) {
                throw new UnsupportedOperationException("only verify supported");
            }
            if (i11 != 4) {
                throw new AssertionError("Internal error");
            }
            byte[] bArrM15447b = this.f16409d.m15447b(C3562b.m15426a(C3562b.m15425a(bArr, 0, i10), this.f16414i));
            this.f16412g = 0;
            return bArrM15447b;
        } catch (Throwable th2) {
            this.f16412g = 0;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public byte[] m15433a(byte[] bArr, int i10, int i11) throws BadPaddingException, IllegalBlockSizeException {
        m15430b(bArr, i10, i11);
        return m15429a();
    }
}
