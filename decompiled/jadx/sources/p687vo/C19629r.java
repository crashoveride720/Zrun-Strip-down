package p687vo;

import java.io.IOException;
import no.InterfaceC16567l;

/* JADX INFO: renamed from: vo.r */
/* JADX INFO: loaded from: classes5.dex */
public class C19629r {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static <T> void m93992a(Appendable appendable, T t10, InterfaceC16567l<? super T, ? extends CharSequence> interfaceC16567l) throws IOException {
        appendable.getClass();
        if (interfaceC16567l != null) {
            appendable.append(interfaceC16567l.invoke(t10));
            return;
        }
        if (t10 == 0 ? true : t10 instanceof CharSequence) {
            appendable.append((CharSequence) t10);
        } else if (t10 instanceof Character) {
            appendable.append(((Character) t10).charValue());
        } else {
            appendable.append(t10.toString());
        }
    }
}
