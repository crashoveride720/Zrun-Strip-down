package com.google.android.gms.internal.consent_sdk;

import com.baidu.p057b.p058a.C3532n;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.we */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10192we implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final AbstractC10192we f62167b = new C10152ue(C9833eg.f61744b);

    /* JADX INFO: renamed from: a */
    public int f62168a = 0;

    static {
        int i10 = C9992me.f61934a;
    }

    /* JADX INFO: renamed from: q */
    public static int m59439q(int i10, int i11, int i12) {
        if (((i12 - 47) | 47) >= 0) {
            return 47;
        }
        C3532n.m15301a("End index: 47 >= ", i12);
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public abstract byte mo59321e(int i10);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC10192we)) {
            return false;
        }
        AbstractC10192we abstractC10192we = (AbstractC10192we) obj;
        int iMo59323h = mo59323h();
        if (iMo59323h != abstractC10192we.mo59323h()) {
            return false;
        }
        if (iMo59323h == 0) {
            return true;
        }
        int i10 = this.f62168a;
        int i11 = abstractC10192we.f62168a;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return mo59379o(abstractC10192we);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract byte mo59322g(int i10);

    /* JADX INFO: renamed from: h */
    public abstract int mo59323h();

    public final int hashCode() {
        int iMo59376i = this.f62168a;
        if (iMo59376i == 0) {
            int iMo59323h = mo59323h();
            iMo59376i = mo59376i(iMo59323h, 0, iMo59323h);
            if (iMo59376i == 0) {
                iMo59376i = 1;
            }
            this.f62168a = iMo59376i;
        }
        return iMo59376i;
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo59376i(int i10, int i11, int i12);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C10052pe(this);
    }

    /* JADX INFO: renamed from: j */
    public abstract AbstractC10192we mo59377j(int i10, int i11);

    /* JADX INFO: renamed from: m */
    public abstract void mo59378m(AbstractC10032oe abstractC10032oe) throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract boolean mo59379o(AbstractC10192we abstractC10192we);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(mo59323h()), mo59323h() <= 50 ? C10215xh.m59455a(this) : C10215xh.m59455a(mo59377j(0, 47)).concat("..."));
    }
}
