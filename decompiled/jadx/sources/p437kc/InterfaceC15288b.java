package p437kc;

import lc.C15677a;
import mc.C15950a;
import nc.C16449a;
import p514oc.C16743b;
import p576qc.C17653a;
import p640tb.C18822o1;

/* JADX INFO: renamed from: kc.b */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC15288b {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC15288b f82686a = new a();

    /* JADX INFO: renamed from: kc.b$a */
    public class a implements InterfaceC15288b {
        @Override // p437kc.InterfaceC15288b
        /* JADX INFO: renamed from: b */
        public boolean mo79134b(C18822o1 c18822o1) {
            String str = c18822o1.f95614l;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // p437kc.InterfaceC15288b
        /* JADX INFO: renamed from: c */
        public InterfaceC15287a mo79135c(C18822o1 c18822o1) {
            String str = c18822o1.f95614l;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new C15677a();
                    case "application/x-icy":
                        return new C16449a();
                    case "application/id3":
                        return new C16743b();
                    case "application/x-emsg":
                        return new C15950a();
                    case "application/x-scte35":
                        return new C17653a();
                }
            }
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    /* JADX INFO: renamed from: b */
    boolean mo79134b(C18822o1 c18822o1);

    /* JADX INFO: renamed from: c */
    InterfaceC15287a mo79135c(C18822o1 c18822o1);
}
