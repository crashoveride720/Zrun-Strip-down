package p369hd;

import android.text.TextUtils;
import java.util.ArrayList;
import p456ld.C15681b0;
import p640tb.C18798j2;
import p755yc.AbstractC20612e;
import p755yc.C20615h;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: hd.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C14248h extends AbstractC20612e {

    /* JADX INFO: renamed from: o */
    public final C15681b0 f78754o;

    /* JADX INFO: renamed from: p */
    public final C14243c f78755p;

    public C14248h() {
        super("WebvttDecoder");
        this.f78754o = new C15681b0();
        this.f78755p = new C14243c();
    }

    /* JADX INFO: renamed from: B */
    public static int m74963B(C15681b0 c15681b0) {
        int i10 = -1;
        int iM80440e = 0;
        while (i10 == -1) {
            iM80440e = c15681b0.m80440e();
            String strM80451p = c15681b0.m80451p();
            if (strM80451p == null) {
                i10 = 0;
            } else if ("STYLE".equals(strM80451p)) {
                i10 = 2;
            } else {
                i10 = strM80451p.startsWith("NOTE") ? 1 : 3;
            }
        }
        c15681b0.m80434P(iM80440e);
        return i10;
    }

    /* JADX INFO: renamed from: C */
    public static void m74964C(C15681b0 c15681b0) {
        while (!TextUtils.isEmpty(c15681b0.m80451p())) {
        }
    }

    @Override // p755yc.AbstractC20612e
    /* JADX INFO: renamed from: z */
    public InterfaceC20613f mo820z(byte[] bArr, int i10, boolean z10) throws C20615h {
        C14245e c14245eM74939n;
        this.f78754o.m80432N(bArr, i10);
        ArrayList arrayList = new ArrayList();
        try {
            C14249i.m74968d(this.f78754o);
            while (!TextUtils.isEmpty(this.f78754o.m80451p())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iM74963B = m74963B(this.f78754o);
                if (iM74963B == 0) {
                    return new C14251k(arrayList2);
                }
                if (iM74963B == 1) {
                    m74964C(this.f78754o);
                } else if (iM74963B == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new C20615h("A style block was found after the first cue.");
                    }
                    this.f78754o.m80451p();
                    arrayList.addAll(this.f78755p.m74897d(this.f78754o));
                } else if (iM74963B == 3 && (c14245eM74939n = C14246f.m74939n(this.f78754o, arrayList)) != null) {
                    arrayList2.add(c14245eM74939n);
                }
            }
        } catch (C18798j2 e10) {
            throw new C20615h(e10);
        }
    }
}
