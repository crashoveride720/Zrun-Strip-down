package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p057b.p060c.p062b.C3558d;
import com.qix.library.command.CommandCode;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.V */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12082V {

    /* JADX INFO: renamed from: a */
    public static final byte[] f69057a = {87, CommandCode.COMMAND_GET_NOTIFY_STATE, CommandCode.COMMAND_GET_CONTACTS, 50};

    /* JADX WARN: Code duplicated, block: B:27:0x0069 A[EDGE_INSN: B:27:0x0069->B:24:0x0064 BREAK  A[LOOP:0: B:10:0x0014->B:14:0x0021]] */
    /* JADX INFO: renamed from: a */
    public static byte[] m66477a(byte[] bArr, byte[] bArr2, C12081U c12081u) throws GeneralSecurityException {
        String str;
        if (bArr2 == null) {
            C16412h0.m82600a("session decryption inputs are required");
            return null;
        }
        if (bArr.length < 289) {
            str = "invalid legacy session envelope";
            break;
        }
        if ((bArr[0] & 255) == 2 && bArr.length >= 5) {
            int i10 = 0;
            while (true) {
                byte[] bArr3 = f69057a;
                if (i10 >= 4) {
                    byte[] bArrM66474a = c12081u.m66474a(Arrays.copyOfRange(bArr, 5, BNMapObserver.EventMapView.EVENT_CLICKED_BASE_LAYER));
                    if (bArrM66474a.length != 32) {
                        Arrays.fill(bArrM66474a, (byte) 0);
                        str = "invalid unwrapped session key size";
                        break;
                    }
                    try {
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(2, new SecretKeySpec(bArrM66474a, "AES"), new GCMParameterSpec(128, bArr, BNMapObserver.EventMapView.EVENT_CLICKED_BASE_LAYER, 12));
                        cipher.updateAAD(bArr2);
                        return cipher.doFinal(bArr, 273, bArr.length - 273);
                    } finally {
                        Arrays.fill(bArrM66474a, (byte) 0);
                    }
                }
                int i11 = i10 + 1;
                if (bArr[i11] != bArr3[i10]) {
                    str = "invalid legacy session envelope";
                    break;
                }
                i10 = i11;
            }
        } else {
            str = "invalid legacy session envelope";
            break;
        }
        C3558d.m15416a(str);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m66478b(byte[] bArr, byte[] bArr2, C12081U c12081u) {
        if (bArr == null || bArr2 == null) {
            C16412h0.m82600a("session encryption inputs are required");
            return null;
        }
        byte[] bArr3 = new byte[32];
        byte[] bArr4 = new byte[12];
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(bArr3);
        secureRandom.nextBytes(bArr4);
        try {
            byte[] bArrM66476b = c12081u.m66476b(bArr3);
            if (bArrM66476b.length != 256) {
                throw new GeneralSecurityException("invalid wrapped session key size");
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, new SecretKeySpec(bArr3, "AES"), new GCMParameterSpec(128, bArr4));
            cipher.updateAAD(bArr2);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] bArr5 = f69057a;
            byte[] bArr6 = new byte[bArrDoFinal.length + 273];
            bArr6[0] = 2;
            System.arraycopy(bArr5, 0, bArr6, 1, 4);
            System.arraycopy(bArrM66476b, 0, bArr6, 5, 256);
            System.arraycopy(bArr4, 0, bArr6, BNMapObserver.EventMapView.EVENT_CLICKED_BASE_LAYER, 12);
            System.arraycopy(bArrDoFinal, 0, bArr6, 273, bArrDoFinal.length);
            Arrays.fill(bArr3, (byte) 0);
            return bArr6;
        } catch (Throwable th2) {
            Arrays.fill(bArr3, (byte) 0);
            throw th2;
        }
    }
}
