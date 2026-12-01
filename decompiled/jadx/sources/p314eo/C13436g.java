package p314eo;

import java.lang.reflect.Field;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: renamed from: eo.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13436g {
    /* JADX INFO: renamed from: a */
    public static final void m71965a(int i10, int i11) {
        if (i11 <= i10) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i10 + ", got " + i11 + ". Please update the Kotlin standard library.").toString());
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC13435f m71966b(AbstractC13430a abstractC13430a) {
        return (InterfaceC13435f) abstractC13430a.getClass().getAnnotation(InterfaceC13435f.class);
    }

    /* JADX INFO: renamed from: c */
    public static final int m71967c(AbstractC13430a abstractC13430a) {
        try {
            Field declaredField = abstractC13430a.getClass().getDeclaredField(AnnotatedPrivateKey.LABEL);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(abstractC13430a);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final StackTraceElement m71968d(AbstractC13430a abstractC13430a) {
        String strM71960c;
        abstractC13430a.getClass();
        InterfaceC13435f interfaceC13435fM71966b = m71966b(abstractC13430a);
        if (interfaceC13435fM71966b == null) {
            return null;
        }
        m71965a(1, interfaceC13435fM71966b.m71964v());
        int iM71967c = m71967c(abstractC13430a);
        int i10 = iM71967c < 0 ? -1 : interfaceC13435fM71966b.m71962l()[iM71967c];
        String strM71973b = C13438i.f75344a.m71973b(abstractC13430a);
        if (strM71973b == null) {
            strM71960c = interfaceC13435fM71966b.m71960c();
        } else {
            strM71960c = strM71973b + '/' + interfaceC13435fM71966b.m71960c();
        }
        return new StackTraceElement(strM71960c, interfaceC13435fM71966b.m71963m(), interfaceC13435fM71966b.m71961f(), i10);
    }
}
