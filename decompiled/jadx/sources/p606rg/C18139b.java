package p606rg;

import java.util.List;
import java.util.Map;
import p580qg.C17668c;
import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p580qg.EnumC17684s;
import p580qg.InterfaceC17681p;
import p580qg.InterfaceC17686u;
import p732xg.C20168e;
import sg.C18489a;
import tg.C18884a;

/* JADX INFO: renamed from: rg.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C18139b implements InterfaceC17681p {
    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: a */
    public C17683r mo1149a(C17668c c17668c) throws C17678m, C17673h {
        return mo1150b(c17668c, null);
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: b */
    public C17683r mo1150b(C17668c c17668c, Map<EnumC17670e, ?> map) throws C17678m, C17673h {
        C17685t[] c17685tArrM95452b;
        C17678m c17678m;
        C17685t[] c17685tArr;
        C17673h c17673h;
        C17685t[] c17685tArr2;
        InterfaceC17686u interfaceC17686u;
        C18884a c18884a = new C18884a(c17668c.m86229a());
        C20168e c20168eM89688c = null;
        try {
            C18138a c18138aM91806a = c18884a.m91806a(false);
            c17685tArrM95452b = c18138aM91806a.m95452b();
            try {
                c17673h = null;
                c20168eM89688c = new C18489a().m89688c(c18138aM91806a);
                c17685tArr = c17685tArrM95452b;
                c17678m = null;
            } catch (C17673h e10) {
                e = e10;
                c17673h = e;
                c17685tArr = c17685tArrM95452b;
                c17678m = null;
            } catch (C17678m e11) {
                e = e11;
                C17685t[] c17685tArr3 = c17685tArrM95452b;
                c17678m = e;
                c17685tArr = c17685tArr3;
                c17673h = null;
            }
        } catch (C17673h e12) {
            e = e12;
            c17685tArrM95452b = null;
        } catch (C17678m e13) {
            e = e13;
            c17685tArrM95452b = null;
        }
        if (c20168eM89688c == null) {
            try {
                C18138a c18138aM91806a2 = c18884a.m91806a(true);
                C17685t[] c17685tArrM95452b2 = c18138aM91806a2.m95452b();
                c20168eM89688c = new C18489a().m89688c(c18138aM91806a2);
                c17685tArr2 = c17685tArrM95452b2;
            } catch (C17673h | C17678m e14) {
                if (c17678m != null) {
                    throw c17678m;
                }
                if (c17673h != null) {
                    throw c17673h;
                }
                throw e14;
            }
        } else {
            c17685tArr2 = c17685tArr;
        }
        if (map != null && (interfaceC17686u = (InterfaceC17686u) map.get(EnumC17670e.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (C17685t c17685t : c17685tArr2) {
                interfaceC17686u.mo70439a(c17685t);
            }
        }
        C17683r c17683r = new C17683r(c20168eM89688c.m95443h(), c20168eM89688c.m95440e(), c20168eM89688c.m95438c(), c17685tArr2, EnumC17666a.AZTEC, System.currentTimeMillis());
        List<byte[]> listM95436a = c20168eM89688c.m95436a();
        if (listM95436a != null) {
            c17683r.m86261h(EnumC17684s.BYTE_SEGMENTS, listM95436a);
        }
        String strM95437b = c20168eM89688c.m95437b();
        if (strM95437b != null) {
            c17683r.m86261h(EnumC17684s.ERROR_CORRECTION_LEVEL, strM95437b);
        }
        return c17683r;
    }

    @Override // p580qg.InterfaceC17681p
    public void reset() {
    }
}
