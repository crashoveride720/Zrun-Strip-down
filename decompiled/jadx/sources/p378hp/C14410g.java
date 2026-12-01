package p378hp;

import kotlinx.coroutines.sync.Mutex;
import p290dp.C13185e0;

/* JADX INFO: renamed from: hp.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C14410g {

    /* JADX INFO: renamed from: a */
    public static final C13185e0 f79212a = new C13185e0("NO_OWNER");

    /* JADX INFO: renamed from: b */
    public static final C13185e0 f79213b = new C13185e0("ALREADY_LOCKED_BY_OWNER");

    /* JADX INFO: renamed from: a */
    public static final Mutex m75289a(boolean z10) {
        return new C14409f(z10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Mutex m75290b(boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m75289a(z10);
    }
}
