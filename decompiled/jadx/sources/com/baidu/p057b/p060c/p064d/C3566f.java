package com.baidu.p057b.p060c.p064d;

import com.baidu.p057b.p058a.C3531m;
import com.baidu.p057b.p060c.p061a.C3553k;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.MGF1ParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: renamed from: com.baidu.b.c.d.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3566f {

    /* JADX INFO: renamed from: a */
    private static final Map f16418a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: b */
    private final int f16419b;

    /* JADX INFO: renamed from: c */
    private final int f16420c;

    /* JADX INFO: renamed from: d */
    private SecureRandom f16421d;

    /* JADX INFO: renamed from: e */
    private final int f16422e;

    /* JADX INFO: renamed from: f */
    private MessageDigest f16423f;

    /* JADX INFO: renamed from: g */
    private MessageDigest f16424g;

    /* JADX INFO: renamed from: h */
    private byte[] f16425h;

    private C3566f(int i10, int i11, SecureRandom secureRandom, OAEPParameterSpec oAEPParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        byte[] bArr;
        this.f16419b = i10;
        this.f16420c = i11;
        this.f16421d = secureRandom;
        if (i11 < 64) {
            C3553k.m15397a("Padded size must be at least 64");
            throw null;
        }
        if (i10 == 1 || i10 == 2) {
            this.f16422e = i11 - 11;
            return;
        }
        if (i10 == 3) {
            this.f16422e = i11;
            return;
        }
        if (i10 != 4) {
            C3568h.m15449a("Invalid padding: ", i10);
            throw null;
        }
        String str2 = McElieceCCA2KeyGenParameterSpec.SHA1;
        if (oAEPParameterSpec != null) {
            try {
                String digestAlgorithm = oAEPParameterSpec.getDigestAlgorithm();
                String mGFAlgorithm = oAEPParameterSpec.getMGFAlgorithm();
                if (!mGFAlgorithm.equalsIgnoreCase("MGF1")) {
                    throw new InvalidAlgorithmParameterException("Unsupported MGF algo: ".concat(mGFAlgorithm));
                }
                String digestAlgorithm2 = ((MGF1ParameterSpec) oAEPParameterSpec.getMGFParameters()).getDigestAlgorithm();
                PSource pSource = oAEPParameterSpec.getPSource();
                String algorithm = pSource.getAlgorithm();
                if (!algorithm.equalsIgnoreCase("PSpecified")) {
                    throw new InvalidAlgorithmParameterException("Unsupported pSource algo: ".concat(algorithm));
                }
                byte[] value = ((PSource.PSpecified) pSource).getValue();
                str = digestAlgorithm;
                str2 = digestAlgorithm2;
                bArr = value;
            } catch (NoSuchAlgorithmException e10) {
                e = e10;
                throw new InvalidKeyException("Digest " + str2 + " not available", e);
            }
        } else {
            bArr = null;
            str = McElieceCCA2KeyGenParameterSpec.SHA1;
        }
        try {
            this.f16423f = MessageDigest.getInstance(str);
            this.f16424g = MessageDigest.getInstance(str2);
            byte[] bArrM15439a = m15439a(this.f16423f, bArr);
            this.f16425h = bArrM15439a;
            int length = (i11 - 2) - (bArrM15439a.length * 2);
            this.f16422e = length;
            if (length > 0) {
                return;
            }
            throw new InvalidKeyException("Key is too short for encryption using OAEPPadding with " + str + " and MGF1" + str2);
        } catch (NoSuchAlgorithmException e11) {
            e = e11;
            str2 = str;
            throw new InvalidKeyException("Digest " + str2 + " not available", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15438a(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) throws BadPaddingException {
        byte[] bArr3 = new byte[4];
        byte[] bArr4 = new byte[20];
        while (i13 > 0) {
            this.f16424g.update(bArr, i10, i11);
            this.f16424g.update(bArr3);
            try {
                this.f16424g.digest(bArr4, 0, 20);
                for (int i14 = 0; i14 < 20 && i13 > 0; i14++) {
                    bArr2[i12] = (byte) (bArr4[i14] ^ bArr2[i12]);
                    i13--;
                    i12++;
                }
                if (i13 > 0) {
                    int i15 = 3;
                    while (true) {
                        byte b10 = (byte) (bArr3[i15] + 1);
                        bArr3[i15] = b10;
                        if (b10 != 0 || i15 <= 0) {
                            break;
                        } else {
                            i15--;
                        }
                    }
                }
            } catch (DigestException e10) {
                throw new BadPaddingException(e10.toString());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private byte[] m15440c(byte[] bArr) throws BadPaddingException {
        int i10;
        int i11;
        int i12 = this.f16420c;
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, 0, bArr2, i12 - bArr.length, bArr.length);
        int length = (this.f16420c - 3) - bArr.length;
        bArr2[0] = 0;
        int i13 = this.f16419b;
        bArr2[1] = (byte) i13;
        int i14 = -1;
        int i15 = 2;
        if (i13 != 1) {
            if (this.f16421d == null) {
                this.f16421d = C3562b.f16405a;
            }
            byte[] bArr3 = new byte[64];
            while (true) {
                int i16 = length - 1;
                if (length <= 0) {
                    break;
                }
                while (true) {
                    if (i14 < 0) {
                        this.f16421d.nextBytes(bArr3);
                        i14 = 63;
                    }
                    i10 = i14 - 1;
                    i11 = bArr3[i14] & 255;
                    if (i11 != 0) {
                        break;
                    }
                    i14 = i10;
                }
                bArr2[i15] = (byte) i11;
                i14 = i10;
                length = i16;
                i15++;
            }
        } else {
            while (true) {
                int i17 = length - 1;
                if (length <= 0) {
                    break;
                }
                bArr2[i15] = -1;
                i15++;
                length = i17;
            }
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    private byte[] m15441d(byte[] bArr) throws BadPaddingException {
        if (bArr[0] != 0) {
            throw new BadPaddingException("Data must start with zero");
        }
        if (bArr[1] != this.f16419b) {
            throw new BadPaddingException("Blocktype mismatch: " + ((int) bArr[1]));
        }
        int i10 = 2;
        while (true) {
            int i11 = i10 + 1;
            int i12 = bArr[i10] & 255;
            if (i12 == 0) {
                int length = bArr.length - i11;
                if (length > this.f16422e) {
                    throw new BadPaddingException("Padding string too short");
                }
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, bArr.length - length, bArr2, 0, length);
                return bArr2;
            }
            if (i11 == bArr.length) {
                throw new BadPaddingException("Padding string not terminated");
            }
            if (this.f16419b == 1 && i12 != 255) {
                throw new BadPaddingException("Padding byte not 0xff: " + i12);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: e */
    private byte[] m15442e(byte[] bArr) throws BadPaddingException {
        if (this.f16421d == null) {
            this.f16421d = C3562b.f16405a;
        }
        int length = this.f16425h.length;
        byte[] bArr2 = new byte[length];
        this.f16421d.nextBytes(bArr2);
        int i10 = this.f16420c;
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr2, 0, bArr3, 1, length);
        int i11 = length + 1;
        int i12 = i10 - i11;
        int length2 = this.f16420c - bArr.length;
        System.arraycopy(this.f16425h, 0, bArr3, i11, length);
        bArr3[length2 - 1] = 1;
        System.arraycopy(bArr, 0, bArr3, length2, bArr.length);
        m15438a(bArr3, 1, length, bArr3, i11, i12);
        m15438a(bArr3, i11, i12, bArr3, 1, length);
        return bArr3;
    }

    /* JADX INFO: renamed from: f */
    private byte[] m15443f(byte[] bArr) throws BadPaddingException {
        int length = this.f16425h.length;
        if (bArr[0] != 0) {
            throw new BadPaddingException("Data must start with zero");
        }
        int i10 = length + 1;
        int length2 = bArr.length - i10;
        m15438a(bArr, i10, length2, bArr, 1, length);
        m15438a(bArr, 1, length, bArr, i10, length2);
        for (int i11 = 0; i11 < length; i11++) {
            if (this.f16425h[i11] != bArr[i10 + i11]) {
                throw new BadPaddingException("lHash mismatch");
            }
        }
        int i12 = i10 + length;
        do {
            byte b10 = bArr[i12];
            if (b10 != 0) {
                int i13 = i12 + 1;
                if (b10 != 1) {
                    throw new BadPaddingException("Padding string not terminated by 0x01 byte");
                }
                int length3 = bArr.length - i13;
                byte[] bArr2 = new byte[length3];
                System.arraycopy(bArr, i13, bArr2, 0, length3);
                return bArr2;
            }
            i12++;
        } while (i12 < bArr.length);
        throw new BadPaddingException("Padding string not terminated");
    }

    /* JADX INFO: renamed from: b */
    public byte[] m15447b(byte[] bArr) throws BadPaddingException {
        if (bArr.length != this.f16420c) {
            throw new BadPaddingException("Padded length must be " + this.f16420c);
        }
        int i10 = this.f16419b;
        if (i10 == 1 || i10 == 2) {
            return m15441d(bArr);
        }
        if (i10 == 3) {
            return bArr;
        }
        if (i10 == 4) {
            return m15443f(bArr);
        }
        C3531m.m15300a();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C3566f m15436a(int i10, int i11, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        return new C3566f(i10, i11, secureRandom, null);
    }

    /* JADX INFO: renamed from: a */
    public static C3566f m15437a(int i10, int i11, SecureRandom secureRandom, OAEPParameterSpec oAEPParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        return new C3566f(i10, i11, secureRandom, oAEPParameterSpec);
    }

    /* JADX INFO: renamed from: a */
    public int m15444a() {
        return this.f16422e;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m15439a(MessageDigest messageDigest, byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            return messageDigest.digest(bArr);
        }
        String algorithm = messageDigest.getAlgorithm();
        Map map = f16418a;
        byte[] bArr2 = (byte[]) map.get(algorithm);
        if (bArr2 != null) {
            return bArr2;
        }
        byte[] bArrDigest = messageDigest.digest();
        map.put(algorithm, bArrDigest);
        return bArrDigest;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m15445a(byte[] bArr) throws BadPaddingException {
        if (bArr.length > this.f16422e) {
            throw new BadPaddingException("Data must be shorter than " + (this.f16422e + 1) + " bytes");
        }
        int i10 = this.f16419b;
        if (i10 == 1 || i10 == 2) {
            return m15440c(bArr);
        }
        if (i10 == 3) {
            return bArr;
        }
        if (i10 == 4) {
            return m15442e(bArr);
        }
        C3531m.m15300a();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m15446a(byte[] bArr, int i10, int i11) throws BadPaddingException {
        return m15445a(C3562b.m15425a(bArr, i10, i11));
    }
}
