package p754yb;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: yb.m */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC20594m {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC20594m f101341a = new InterfaceC20594m() { // from class: yb.l
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return InterfaceC20594m.m97113c();
        }
    };

    /* JADX INFO: renamed from: c */
    static /* synthetic */ InterfaceC20589h[] m97113c() {
        return new InterfaceC20589h[0];
    }

    /* JADX INFO: renamed from: a */
    default InterfaceC20589h[] mo97104a(Uri uri, Map<String, List<String>> map) {
        return mo805b();
    }

    /* JADX INFO: renamed from: b */
    InterfaceC20589h[] mo805b();
}
