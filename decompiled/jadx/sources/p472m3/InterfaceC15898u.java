package p472m3;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p405j4.InterfaceC14753s;

/* JADX INFO: renamed from: m3.u */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC15898u {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC15898u f84351a = new InterfaceC15898u() { // from class: m3.t
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return InterfaceC15898u.m81301f();
        }
    };

    /* JADX INFO: renamed from: f */
    static /* synthetic */ InterfaceC15889p[] m81301f() {
        return new InterfaceC15889p[0];
    }

    /* JADX INFO: renamed from: a */
    default InterfaceC15889p[] mo81241a(Uri uri, Map<String, List<String>> map) {
        return mo71418b();
    }

    /* JADX INFO: renamed from: b */
    InterfaceC15889p[] mo71418b();

    /* JADX INFO: renamed from: c */
    default InterfaceC15898u mo81242c(InterfaceC14753s.a aVar) {
        return this;
    }

    /* JADX INFO: renamed from: d */
    default InterfaceC15898u mo81243d(int i10) {
        return this;
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    default InterfaceC15898u mo81244e(boolean z10) {
        return this;
    }
}
