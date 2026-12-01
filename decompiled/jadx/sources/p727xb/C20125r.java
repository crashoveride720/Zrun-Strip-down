package p727xb;

import java.util.UUID;
import p456ld.C15703m0;
import p701wb.InterfaceC19687b;

/* JADX INFO: renamed from: xb.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C20125r implements InterfaceC19687b {

    /* JADX INFO: renamed from: d */
    public static final boolean f99740d;

    /* JADX INFO: renamed from: a */
    public final UUID f99741a;

    /* JADX INFO: renamed from: b */
    public final byte[] f99742b;

    /* JADX INFO: renamed from: c */
    public final boolean f99743c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z10;
        if ("Amazon".equals(C15703m0.f83824c)) {
            String str = C15703m0.f83825d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        f99740d = z10;
    }

    public C20125r(UUID uuid, byte[] bArr, boolean z10) {
        this.f99741a = uuid;
        this.f99742b = bArr;
        this.f99743c = z10;
    }
}
