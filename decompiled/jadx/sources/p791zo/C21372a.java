package p791zo;

import android.os.Looper;
import java.util.List;
import p290dp.InterfaceC13212s;
import p614rp.C18248r0;
import p766yo.AbstractC20875m2;

/* JADX INFO: renamed from: zo.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C21372a implements InterfaceC13212s {
    @Override // p290dp.InterfaceC13212s
    /* JADX INFO: renamed from: a */
    public String mo70964a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // p290dp.InterfaceC13212s
    /* JADX INFO: renamed from: b */
    public AbstractC20875m2 mo70965b(List<? extends InterfaceC13212s> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C21377f(C21379h.m99591a(mainLooper, true), null, 2, null);
        }
        C18248r0.m88772a("The main looper is not available");
        return null;
    }

    @Override // p290dp.InterfaceC13212s
    /* JADX INFO: renamed from: c */
    public int mo70966c() {
        return 1073741823;
    }
}
