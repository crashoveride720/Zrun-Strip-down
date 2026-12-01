package lc;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p416jg.C14882e;
import p437kc.AbstractC15291e;
import p437kc.C15289c;
import p456ld.C15679a0;

/* JADX INFO: renamed from: lc.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C15677a extends AbstractC15291e {
    /* JADX INFO: renamed from: c */
    public static Metadata m80388c(C15679a0 c15679a0) {
        c15679a0.m80415r(12);
        int iM80401d = (c15679a0.m80401d() + c15679a0.m80405h(12)) - 4;
        c15679a0.m80415r(44);
        c15679a0.m80416s(c15679a0.m80405h(12));
        c15679a0.m80415r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM80409l = null;
            if (c15679a0.m80401d() >= iM80401d) {
                break;
            }
            c15679a0.m80415r(48);
            int iM80405h = c15679a0.m80405h(8);
            c15679a0.m80415r(4);
            int iM80401d2 = c15679a0.m80401d() + c15679a0.m80405h(12);
            String strM80409l2 = null;
            while (c15679a0.m80401d() < iM80401d2) {
                int iM80405h2 = c15679a0.m80405h(8);
                int iM80405h3 = c15679a0.m80405h(8);
                int iM80401d3 = c15679a0.m80401d() + iM80405h3;
                if (iM80405h2 == 2) {
                    int iM80405h4 = c15679a0.m80405h(16);
                    c15679a0.m80415r(8);
                    if (iM80405h4 == 3) {
                        while (c15679a0.m80401d() < iM80401d3) {
                            strM80409l = c15679a0.m80409l(c15679a0.m80405h(8), C14882e.f81048a);
                            int iM80405h5 = c15679a0.m80405h(8);
                            for (int i10 = 0; i10 < iM80405h5; i10++) {
                                c15679a0.m80416s(c15679a0.m80405h(8));
                            }
                        }
                    }
                } else if (iM80405h2 == 21) {
                    strM80409l2 = c15679a0.m80409l(iM80405h3, C14882e.f81048a);
                }
                c15679a0.m80413p(iM80401d3 * 8);
            }
            c15679a0.m80413p(iM80401d2 * 8);
            if (strM80409l != null && strM80409l2 != null) {
                arrayList.add(new AppInfoTable(iM80405h, strM80409l2.length() != 0 ? strM80409l.concat(strM80409l2) : new String(strM80409l)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // p437kc.AbstractC15291e
    /* JADX INFO: renamed from: b */
    public Metadata mo79136b(C15289c c15289c, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return m80388c(new C15679a0(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
