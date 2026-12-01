package p025b3;

import android.os.Build;
import java.util.UUID;
import p692w2.InterfaceC19648b;

/* JADX INFO: renamed from: b3.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1475b0 implements InterfaceC19648b {

    /* JADX INFO: renamed from: d */
    public static final boolean f6857d;

    /* JADX INFO: renamed from: a */
    public final UUID f6858a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6859b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public final boolean f6860c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z10;
        if ("Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        f6857d = z10;
    }

    @Deprecated
    public C1475b0(UUID uuid, byte[] bArr, boolean z10) {
        this.f6858a = uuid;
        this.f6859b = bArr;
        this.f6860c = z10;
    }

    public C1475b0(UUID uuid, byte[] bArr) {
        this(uuid, bArr, false);
    }
}
