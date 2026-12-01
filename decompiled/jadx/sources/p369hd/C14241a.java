package p369hd;

import java.util.ArrayList;
import java.util.Collections;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p755yc.AbstractC20612e;
import p755yc.C20609b;
import p755yc.C20615h;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: hd.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C14241a extends AbstractC20612e {

    /* JADX INFO: renamed from: o */
    public final C15681b0 f78704o;

    public C14241a() {
        super("Mp4WebvttDecoder");
        this.f78704o = new C15681b0();
    }

    /* JADX INFO: renamed from: B */
    public static C20609b m74883B(C15681b0 c15681b0, int i10) throws C20615h {
        CharSequence charSequenceM74942q = null;
        C20609b.b bVarM74940o = null;
        while (i10 > 0) {
            if (i10 < 8) {
                throw new C20615h("Incomplete vtt cue box header found.");
            }
            int iM80449n = c15681b0.m80449n();
            int iM80449n2 = c15681b0.m80449n();
            int i11 = iM80449n - 8;
            String strM80577B = C15703m0.m80577B(c15681b0.m80439d(), c15681b0.m80440e(), i11);
            c15681b0.m80435Q(i11);
            i10 = (i10 - 8) - i11;
            if (iM80449n2 == 1937011815) {
                bVarM74940o = C14246f.m74940o(strM80577B);
            } else if (iM80449n2 == 1885436268) {
                charSequenceM74942q = C14246f.m74942q(null, strM80577B.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceM74942q == null) {
            charSequenceM74942q = "";
        }
        return bVarM74940o != null ? bVarM74940o.m97174o(charSequenceM74942q).m97160a() : C14246f.m74937l(charSequenceM74942q);
    }

    @Override // p755yc.AbstractC20612e
    /* JADX INFO: renamed from: z */
    public InterfaceC20613f mo820z(byte[] bArr, int i10, boolean z10) throws C20615h {
        this.f78704o.m80432N(bArr, i10);
        ArrayList arrayList = new ArrayList();
        while (this.f78704o.m80436a() > 0) {
            if (this.f78704o.m80436a() < 8) {
                throw new C20615h("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iM80449n = this.f78704o.m80449n();
            int iM80449n2 = this.f78704o.m80449n();
            C15681b0 c15681b0 = this.f78704o;
            if (iM80449n2 == 1987343459) {
                arrayList.add(m74883B(c15681b0, iM80449n - 8));
            } else {
                c15681b0.m80435Q(iM80449n - 8);
            }
        }
        return new C14242b(arrayList);
    }
}
