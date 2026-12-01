package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.asn1.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3978l0 extends AbstractC3996r {

    /* JADX INFO: renamed from: a */
    public final char[] f20002a;

    public C3978l0(char[] cArr) {
        this.f20002a = cArr;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final boolean mo17308a(AbstractC3996r abstractC3996r) {
        if (!(abstractC3996r instanceof C3978l0)) {
            return false;
        }
        char[] cArr = this.f20002a;
        char[] cArr2 = ((C3978l0) abstractC3996r).f20002a;
        if (cArr == cArr2) {
            return true;
        }
        if (cArr != null && cArr2 != null && cArr.length == cArr2.length) {
            for (int i10 = 0; i10 != cArr.length; i10++) {
                if (cArr[i10] == cArr2[i10]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: e */
    public final int mo17309e() {
        return (this.f20002a.length * 2) + C4007u1.m17356a(this.f20002a.length * 2) + 1;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: f */
    public final boolean mo17310f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r, com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3977l
    public final int hashCode() {
        char[] cArr = this.f20002a;
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED) ^ cArr[length];
        }
    }

    public final String toString() {
        return new String(this.f20002a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.AbstractC3996r
    /* JADX INFO: renamed from: a */
    public final void mo17307a(C3989p c3989p) throws IOException {
        c3989p.mo17342a(30);
        c3989p.m17347b(this.f20002a.length * 2);
        int i10 = 0;
        while (true) {
            char[] cArr = this.f20002a;
            if (i10 == cArr.length) {
                return;
            }
            char c10 = cArr[i10];
            c3989p.mo17342a((byte) (c10 >> '\b'));
            c3989p.mo17342a((byte) c10);
            i10++;
        }
    }
}
