package p428k3;

import java.nio.ByteBuffer;
import java.util.List;
import p647u2.C18950h;

/* JADX INFO: renamed from: k3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15191a {

    /* JADX INFO: renamed from: a */
    public C18950h.e f82012a;

    /* JADX INFO: renamed from: a */
    public final boolean m78443a(C18950h.d dVar, boolean z10) {
        C18950h.e eVar;
        C18950h.b bVarM92101b;
        int i10 = dVar.f96305a;
        if (i10 == 2 || i10 == 15) {
            return true;
        }
        if (i10 != 3 || z10) {
            return ((i10 != 6 && i10 != 3) || (eVar = this.f82012a) == null || (bVarM92101b = C18950h.b.m92101b(eVar, dVar)) == null || bVarM92101b.m92102a()) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m78444b(ByteBuffer byteBuffer) {
        m78447e(C18950h.m92099e(byteBuffer));
    }

    /* JADX INFO: renamed from: c */
    public void m78445c() {
        this.f82012a = null;
    }

    /* JADX INFO: renamed from: d */
    public int m78446d(ByteBuffer byteBuffer, boolean z10) {
        List<C18950h.d> listM92099e = C18950h.m92099e(byteBuffer);
        m78447e(listM92099e);
        int size = listM92099e.size() - 1;
        int i10 = 0;
        while (size >= 0 && m78443a(listM92099e.get(size), z10)) {
            if (listM92099e.get(size).f96305a == 6 || listM92099e.get(size).f96305a == 3) {
                i10++;
            }
            size--;
        }
        if (i10 > 1 || size + 1 >= 8) {
            return byteBuffer.limit();
        }
        return size >= 0 ? listM92099e.get(size).f96306b.limit() : byteBuffer.position();
    }

    /* JADX INFO: renamed from: e */
    public final void m78447e(List<C18950h.d> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).f96305a == 1) {
                this.f82012a = C18950h.e.m92103a(list.get(i10));
            }
        }
    }
}
