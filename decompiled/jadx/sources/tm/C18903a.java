package tm;

import com.qix.library.bean.DeviceNavigation;
import com.qix.library.sdk.BTCommandManager;
import com.qix.library.sdk.SendCommandManager;

/* JADX INFO: renamed from: tm.a */
/* JADX INFO: loaded from: classes5.dex */
public class C18903a {

    /* JADX INFO: renamed from: d */
    public static C18903a f96107d;

    /* JADX INFO: renamed from: a */
    public SendCommandManager f96108a;

    /* JADX INFO: renamed from: b */
    public BTCommandManager f96109b;

    /* JADX INFO: renamed from: c */
    public boolean f96110c = false;

    public C18903a() {
        this.f96108a = null;
        this.f96109b = null;
        this.f96108a = SendCommandManager.getInstance();
        this.f96109b = BTCommandManager.getInstance();
    }

    /* JADX INFO: renamed from: a */
    public static C18903a m91866a() {
        if (f96107d == null) {
            synchronized (C18903a.class) {
                try {
                    if (f96107d == null) {
                        f96107d = new C18903a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f96107d;
    }

    /* JADX INFO: renamed from: b */
    public final void m91867b(DeviceNavigation deviceNavigation) {
        this.f96108a.commandSend_a2d(this.f96109b.command_a2d_sendNavigation1(deviceNavigation));
    }

    /* JADX INFO: renamed from: c */
    public void m91868c(int i10) {
        m91867b(new DeviceNavigation.Builder().setNavigationMode(i10).build());
    }

    /* JADX INFO: renamed from: d */
    public void m91869d(int i10) {
        m91867b(new DeviceNavigation.Builder().setNavigationOrientation(i10).build());
    }

    /* JADX INFO: renamed from: e */
    public void m91870e(int i10) {
        m91867b(new DeviceNavigation.Builder().setNavigationState(i10).build());
    }

    /* JADX INFO: renamed from: f */
    public void m91871f(String str) {
        m91867b(new DeviceNavigation.Builder().setNavigationText(str).build());
    }

    /* JADX INFO: renamed from: g */
    public void m91872g(int i10) {
        m91867b(new DeviceNavigation.Builder().setNavigationType(i10).build());
    }

    /* JADX INFO: renamed from: h */
    public void m91873h(int i10) {
        m91867b(new DeviceNavigation.Builder().setResidueDis(i10).build());
    }

    /* JADX INFO: renamed from: i */
    public void m91874i(int i10) {
        m91867b(new DeviceNavigation.Builder().setResidueTime(i10).build());
    }
}
