package p296e3;

import androidx.media3.common.C1072a;
import com.baidu.p055ar.C2968b0;
import p005a4.C0131h;
import p042c4.C2109c;
import p672v3.InterfaceC19203a;
import p693w3.C19656b;
import p719x3.C19935b;
import p772z3.C21068a;

/* JADX INFO: renamed from: e3.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13261a {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC13261a f74711a = new a();

    /* JADX INFO: renamed from: e3.a$a */
    public class a implements InterfaceC13261a {
        @Override // p296e3.InterfaceC13261a
        /* JADX INFO: renamed from: a */
        public InterfaceC19203a mo71393a(C1072a c1072a) {
            String str = c1072a.f4704o;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new C19656b();
                    case "application/x-icy":
                        return new C21068a();
                    case "application/id3":
                        return new C0131h();
                    case "application/x-emsg":
                        return new C19935b();
                    case "application/x-scte35":
                        return new C2109c();
                }
            }
            C2968b0.m13077a("Attempted to create decoder for unsupported MIME type: ", str);
            return null;
        }

        @Override // p296e3.InterfaceC13261a
        /* JADX INFO: renamed from: b */
        public boolean mo71394b(C1072a c1072a) {
            String str = c1072a.f4704o;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC19203a mo71393a(C1072a c1072a);

    /* JADX INFO: renamed from: b */
    boolean mo71394b(C1072a c1072a);
}
