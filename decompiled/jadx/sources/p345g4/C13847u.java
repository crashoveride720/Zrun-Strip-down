package p345g4;

import p472m3.InterfaceC15888o0;
import p631t2.C18598a;
import p631t2.C18642w;

/* JADX INFO: renamed from: g4.u */
/* JADX INFO: loaded from: classes.dex */
public final class C13847u {

    /* JADX INFO: renamed from: a */
    public final boolean f76997a;

    /* JADX INFO: renamed from: b */
    public final String f76998b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15888o0.a f76999c;

    /* JADX INFO: renamed from: d */
    public final int f77000d;

    /* JADX INFO: renamed from: e */
    public final byte[] f77001e;

    public C13847u(boolean z10, String str, int i10, byte[] bArr, int i11, int i12, byte[] bArr2) {
        C18598a.m90012a((bArr2 == null) ^ (i10 == 0));
        this.f76997a = z10;
        this.f76998b = str;
        this.f77000d = i10;
        this.f77001e = bArr2;
        this.f76999c = new InterfaceC15888o0.a(m73534a(str), bArr, i11, i12);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static int m73534a(String str) {
        if (str == null) {
            return 1;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b10 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b10 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b10 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b10 = 3;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 1:
                return 2;
            default:
                C18642w.m90344i("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
