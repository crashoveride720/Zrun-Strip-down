package p620s4;

import java.util.ArrayList;
import java.util.Collections;
import p405j4.C14739e;
import p405j4.InterfaceC14753s;
import p618s2.C18339a;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: s4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18354a implements InterfaceC14753s {

    /* JADX INFO: renamed from: a */
    public final C18615i0 f93704a = new C18615i0();

    /* JADX INFO: renamed from: d */
    public static C18339a m89061d(C18615i0 c18615i0, int i10) {
        CharSequence charSequenceM89121r = null;
        C18339a.b bVarM89119p = null;
        while (i10 > 0) {
            C18598a.m90013b(i10 >= 8, "Incomplete vtt cue box header found.");
            int iM90132u = c18615i0.m90132u();
            int iM90132u2 = c18615i0.m90132u();
            int i11 = iM90132u - 8;
            String strM90362G = C18643w0.m90362G(c18615i0.m90119f(), c18615i0.m90120g(), i11);
            c18615i0.m90114b0(i11);
            i10 = (i10 - 8) - i11;
            if (iM90132u2 == 1937011815) {
                bVarM89119p = C18358e.m89119p(strM90362G);
            } else if (iM90132u2 == 1885436268) {
                charSequenceM89121r = C18358e.m89121r(null, strM90362G.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceM89121r == null) {
            charSequenceM89121r = "";
        }
        return bVarM89119p != null ? bVarM89119p.m89019o(charSequenceM89121r).m89005a() : C18358e.m89116m(charSequenceM89121r);
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: a */
    public void mo76491a(byte[] bArr, int i10, int i11, InterfaceC14753s.b bVar, InterfaceC18624n<C14739e> interfaceC18624n) {
        this.f93704a.m90109Y(bArr, i11 + i10);
        this.f93704a.m90112a0(i10);
        ArrayList arrayList = new ArrayList();
        while (this.f93704a.m90111a() > 0) {
            C18598a.m90013b(this.f93704a.m90111a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iM90132u = this.f93704a.m90132u();
            int iM90132u2 = this.f93704a.m90132u();
            C18615i0 c18615i0 = this.f93704a;
            if (iM90132u2 == 1987343459) {
                arrayList.add(m89061d(c18615i0, iM90132u - 8));
            } else {
                c18615i0.m90114b0(iM90132u - 8);
            }
        }
        interfaceC18624n.accept(new C14739e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p405j4.InterfaceC14753s
    /* JADX INFO: renamed from: c */
    public int mo76493c() {
        return 2;
    }
}
