package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class jt0 extends AbstractC9270nl {

    /* JADX INFO: renamed from: c */
    public static final jt0 f50979c = new jt0();

    @Override // com.google.android.gms.internal.ads.AbstractC9270nl
    /* JADX INFO: renamed from: b */
    public final InterfaceC9419rl mo51475b(String str, byte[] bArr, String str2) {
        if ("moov".equals(str)) {
            return new C9494tl();
        }
        return "mvhd".equals(str) ? new C9531ul() : new C9568vl(str);
    }
}
