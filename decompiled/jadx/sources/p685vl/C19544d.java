package p685vl;

import com.qix.library.sdk.BTBluetoothManager;
import p352gj.InterfaceC14008c;
import p789zl.C21275b0;

/* JADX INFO: renamed from: vl.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C19544d implements InterfaceC14008c {
    @Override // p352gj.InterfaceC14008c
    /* JADX INFO: renamed from: a */
    public boolean mo73939a() {
        return BTBluetoothManager.getInstance().getDevice() != null;
    }

    @Override // p352gj.InterfaceC14008c
    /* JADX INFO: renamed from: b */
    public boolean mo73940b() {
        try {
            return C21275b0.f103086a.m99167a("device_is_hid", false);
        } catch (Exception unused) {
            return false;
        }
    }
}
