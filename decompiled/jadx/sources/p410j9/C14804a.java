package p410j9;

import android.annotation.TargetApi;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Looper;
import com.clj.fastble.data.BleDevice;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import p434k9.C15270b;
import p455l9.AbstractC15660b;
import p455l9.AbstractC15667i;
import p490n6.C16412h0;
import p493n9.C16442c;
import p511o9.C16729b;
import p511o9.C16730c;
import p556p9.C17429a;

/* JADX INFO: renamed from: j9.a */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(18)
public class C14804a {

    /* JADX INFO: renamed from: a */
    public Application f80568a;

    /* JADX INFO: renamed from: b */
    public C16729b f80569b;

    /* JADX INFO: renamed from: c */
    public BluetoothAdapter f80570c;

    /* JADX INFO: renamed from: d */
    public C15270b f80571d;

    /* JADX INFO: renamed from: e */
    public BluetoothManager f80572e;

    /* JADX INFO: renamed from: f */
    public int f80573f = 7;

    /* JADX INFO: renamed from: g */
    public int f80574g = 5000;

    /* JADX INFO: renamed from: h */
    public int f80575h = 0;

    /* JADX INFO: renamed from: i */
    public long f80576i = 5000;

    /* JADX INFO: renamed from: j */
    public int f80577j = 20;

    /* JADX INFO: renamed from: k */
    public long f80578k = 10000;

    /* JADX INFO: renamed from: j9.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C14804a f80579a = new C14804a();
    }

    /* JADX INFO: renamed from: g */
    public static C14804a m76725g() {
        return a.f80579a;
    }

    /* JADX INFO: renamed from: a */
    public void m76726a() {
        C16730c.m83773b().m83776e();
    }

    /* JADX INFO: renamed from: b */
    public BluetoothGatt m76727b(BleDevice bleDevice, AbstractC15660b abstractC15660b) {
        if (abstractC15660b == null) {
            C16412h0.m82600a("BleGattCallback can not be Null!");
            return null;
        }
        if (!m76738n()) {
            C17429a.m85241a("Bluetooth not enable!");
            abstractC15660b.m80366c(bleDevice, new C16442c("Bluetooth not enable!"));
            return null;
        }
        if (Looper.myLooper() == null || Looper.myLooper() != Looper.getMainLooper()) {
            C17429a.m85243c("Be careful: currentThread is not MainThread!");
        }
        if (bleDevice != null && bleDevice.getDevice() != null) {
            return this.f80571d.m79026b(bleDevice).m79022x(bleDevice, this.f80569b.m83766k(), abstractC15660b);
        }
        abstractC15660b.m80366c(bleDevice, new C16442c("Not Found Device Exception Occurred!"));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public C14804a m76728c(boolean z10) {
        C17429a.f88986a = z10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public BluetoothAdapter m76729d() {
        return this.f80570c;
    }

    /* JADX INFO: renamed from: e */
    public long m76730e() {
        return this.f80578k;
    }

    /* JADX INFO: renamed from: f */
    public Context m76731f() {
        return this.f80568a;
    }

    /* JADX INFO: renamed from: h */
    public int m76732h() {
        return this.f80573f;
    }

    /* JADX INFO: renamed from: i */
    public C15270b m76733i() {
        return this.f80571d;
    }

    /* JADX INFO: renamed from: j */
    public int m76734j() {
        return this.f80575h;
    }

    /* JADX INFO: renamed from: k */
    public long m76735k() {
        return this.f80576i;
    }

    /* JADX INFO: renamed from: l */
    public void m76736l(Application application) {
        if (this.f80568a != null || application == null) {
            return;
        }
        this.f80568a = application;
        if (m76739o()) {
            this.f80572e = (BluetoothManager) this.f80568a.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        }
        this.f80570c = BluetoothAdapter.getDefaultAdapter();
        this.f80571d = new C15270b();
        this.f80569b = new C16729b();
    }

    /* JADX INFO: renamed from: m */
    public void m76737m(C16729b c16729b) {
        this.f80569b = c16729b;
    }

    /* JADX INFO: renamed from: n */
    public boolean m76738n() {
        BluetoothAdapter bluetoothAdapter = this.f80570c;
        return bluetoothAdapter != null && bluetoothAdapter.isEnabled();
    }

    /* JADX INFO: renamed from: o */
    public boolean m76739o() {
        return this.f80568a.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    /* JADX INFO: renamed from: p */
    public void m76740p(AbstractC15667i abstractC15667i) {
        if (abstractC15667i == null) {
            C16412h0.m82600a("BleScanCallback can not be Null!");
            return;
        }
        if (!m76738n()) {
            C17429a.m85241a("Bluetooth not enable!");
            abstractC15667i.mo67512a(false);
            return;
        }
        C16730c.m83773b().m83774c(this.f80569b.m83765j(), this.f80569b.m83763h(), this.f80569b.m83762g(), this.f80569b.m83767l(), this.f80569b.m83764i(), abstractC15667i);
    }

    /* JADX INFO: renamed from: q */
    public C14804a m76741q(long j10) {
        if (j10 <= 0) {
            j10 = 100;
        }
        this.f80578k = j10;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C14804a m76742r(int i10) {
        this.f80574g = i10;
        return this;
    }

    /* JADX INFO: renamed from: s */
    public C14804a m76743s(int i10, long j10) {
        if (i10 > 10) {
            i10 = 10;
        }
        if (j10 < 0) {
            j10 = 0;
        }
        this.f80575h = i10;
        this.f80576i = j10;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C14804a m76744t(int i10) {
        if (i10 > 0) {
            this.f80577j = i10;
        }
        return this;
    }
}
