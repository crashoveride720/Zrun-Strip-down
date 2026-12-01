package p344g3;

import androidx.media3.common.C1072a;
import com.baidu.p055ar.C2968b0;
import com.qix.library.utils.OtaConstant;
import java.util.Objects;
import p405j4.C14742h;
import p405j4.InterfaceC14746l;
import p405j4.InterfaceC14753s;
import p429k4.C15230a;
import p429k4.C15232c;

/* JADX INFO: renamed from: g3.g */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13824g {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC13824g f76790a = new a();

    /* JADX INFO: renamed from: g3.g$a */
    public class a implements InterfaceC13824g {

        /* JADX INFO: renamed from: b */
        public final C14742h f76791b = new C14742h();

        @Override // p344g3.InterfaceC13824g
        /* JADX INFO: renamed from: a */
        public InterfaceC14746l mo73323a(C1072a c1072a) {
            String str = c1072a.f4704o;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new C15230a(str, c1072a.f4684L, OtaConstant.SCAN_TIMEOUT);
                    case "application/cea-708":
                        return new C15232c(c1072a.f4684L, c1072a.f4707r);
                }
            }
            if (this.f76791b.mo76470b(c1072a)) {
                InterfaceC14753s interfaceC14753sMo76471c = this.f76791b.mo76471c(c1072a);
                return new C13819b(interfaceC14753sMo76471c.getClass().getSimpleName().concat("Decoder"), interfaceC14753sMo76471c);
            }
            C2968b0.m13077a("Attempted to create decoder for unsupported MIME type: ", str);
            return null;
        }

        @Override // p344g3.InterfaceC13824g
        /* JADX INFO: renamed from: b */
        public boolean mo73324b(C1072a c1072a) {
            String str = c1072a.f4704o;
            return this.f76791b.mo76470b(c1072a) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC14746l mo73323a(C1072a c1072a);

    /* JADX INFO: renamed from: b */
    boolean mo73324b(C1072a c1072a);
}
