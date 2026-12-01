package com.baidu.navisdk.bluetooth;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.bluetooth.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4518b implements InterfaceC4519c {

    /* JADX INFO: renamed from: g */
    private static C4518b f21685g = null;

    /* JADX INFO: renamed from: h */
    public static String f21686h = "BNBluetooth";

    /* JADX INFO: renamed from: b */
    private BNBluetoothReceiver f21688b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4519c f21689c;

    /* JADX INFO: renamed from: d */
    private BNBluetoothAudio f21690d;

    /* JADX INFO: renamed from: f */
    private String f21692f;

    /* JADX INFO: renamed from: e */
    private int f21691e = -1;

    /* JADX INFO: renamed from: a */
    private final BluetoothAdapter f21687a = BluetoothAdapter.getDefaultAdapter();

    /* JADX INFO: renamed from: com.baidu.navisdk.bluetooth.b$a */
    public class a implements BluetoothProfile.ServiceListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ b f21693a;

        public a(b bVar) {
            this.f21693a = bVar;
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i10, BluetoothProfile bluetoothProfile) {
            LogUtil.m37974e(C4518b.f21686h, "onServiceConnected");
            try {
                List<BluetoothDevice> connectedDevices = bluetoothProfile.getConnectedDevices();
                if (connectedDevices == null || connectedDevices.size() <= 0) {
                    this.f21693a.onFail();
                    return;
                }
                LogUtil.m37974e(C4518b.f21686h, "connected devices not null");
                if (connectedDevices.size() <= 1 || Build.VERSION.SDK_INT < 28) {
                    C4518b.this.f21692f = connectedDevices.get(0).getName();
                } else if (bluetoothProfile instanceof BluetoothA2dp) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) Class.forName("android.bluetooth.BluetoothA2dp").getMethod("getActiveDevice", null).invoke((BluetoothA2dp) bluetoothProfile, null);
                    C4518b.this.f21692f = bluetoothDevice.getName();
                }
                this.f21693a.mo19947a(C4518b.this.f21692f);
            } catch (Exception unused) {
                this.f21693a.onFail();
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i10) {
            LogUtil.m37974e(C4518b.f21686h, "onServiceDisconnected");
            this.f21693a.onFail();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.bluetooth.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo19947a(String str);

        void onFail();
    }

    private C4518b() {
    }

    /* JADX INFO: renamed from: i */
    public static C4518b m19928i() {
        if (f21685g == null) {
            synchronized (C4518b.class) {
                try {
                    if (f21685g == null) {
                        f21685g = new C4518b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f21685g;
    }

    /* JADX INFO: renamed from: j */
    private void m19929j() {
        BNBluetoothReceiver bNBluetoothReceiver = new BNBluetoothReceiver();
        this.f21688b = bNBluetoothReceiver;
        bNBluetoothReceiver.m19924a(this);
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.ACTIVE_DEVICE_CHANGED");
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
            Context contextM20959a = C4665a.m20958c().m20959a();
            if (contextM20959a != null) {
                int i10 = Build.VERSION.SDK_INT;
                BNBluetoothReceiver bNBluetoothReceiver2 = this.f21688b;
                if (i10 >= 33) {
                    contextM20959a.registerReceiver(bNBluetoothReceiver2, intentFilter, 4);
                } else {
                    contextM20959a.registerReceiver(bNBluetoothReceiver2, intentFilter);
                }
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m19930k() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a != null) {
            contextM20959a.unregisterReceiver(this.f21688b);
        }
        this.f21688b = null;
        this.f21689c = null;
    }

    /* JADX INFO: renamed from: a */
    public void m19933a(int i10, BNBluetoothAudio.InterfaceC4516g interfaceC4516g) {
        if (!m19944f()) {
            if (interfaceC4516g != null) {
                interfaceC4516g.mo19921a(i10);
                return;
            }
            return;
        }
        BNBluetoothAudio bNBluetoothAudio = this.f21690d;
        if (bNBluetoothAudio != null) {
            bNBluetoothAudio.m19918a(i10, interfaceC4516g);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f21686h, "setPlayMode2: mode = " + i10);
            }
        }
    }

    @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
    /* JADX INFO: renamed from: b */
    public void mo19940b() {
        if (this.f21689c != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f21686h, "on ");
            }
            this.f21689c.mo19940b();
        }
    }

    @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
    /* JADX INFO: renamed from: c */
    public void mo19941c() {
        if (this.f21689c != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f21686h, "scoAudioDisconnect ");
            }
            this.f21689c.mo19941c();
        }
    }

    /* JADX INFO: renamed from: d */
    public String m19942d() {
        String str = this.f21692f;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: e */
    public void m19943e() {
        this.f21690d = new BNBluetoothAudio(C4665a.m20958c().m20959a());
        m19929j();
    }

    /* JADX INFO: renamed from: f */
    public boolean m19944f() {
        BluetoothAdapter bluetoothAdapter = this.f21687a;
        if (bluetoothAdapter == null) {
            return false;
        }
        try {
            int profileConnectionState = bluetoothAdapter.getProfileConnectionState(2);
            int profileConnectionState2 = this.f21687a.getProfileConnectionState(1);
            int profileConnectionState3 = this.f21687a.getProfileConnectionState(3);
            if (profileConnectionState == 2) {
                this.f21691e = 2;
            } else if (profileConnectionState2 == 2) {
                this.f21691e = 1;
            } else if (profileConnectionState3 == 2) {
                this.f21691e = 3;
            } else {
                this.f21691e = -1;
            }
            if (this.f21691e != -1) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(f21686h, "bluetooth is connected, type:" + this.f21691e);
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m19945g() {
        try {
            m19930k();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m19946h() {
        if (this.f21690d != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f21686h, "resetAudio ");
            }
            this.f21690d.m19920b();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19936a(InterfaceC4519c interfaceC4519c) {
        this.f21689c = interfaceC4519c;
    }

    @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
    /* JADX INFO: renamed from: a */
    public void mo19939a(boolean z10, String str) {
        if (this.f21689c != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f21686h, "connect, headset = " + z10);
            }
            this.f21692f = str;
            this.f21689c.mo19939a(z10, str);
        }
    }

    @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
    /* JADX INFO: renamed from: a */
    public void mo19938a(boolean z10) {
        if (this.f21689c != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f21686h, "disconnect = " + z10);
            }
            this.f21689c.mo19938a(z10);
        }
    }

    @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
    /* JADX INFO: renamed from: a */
    public void mo19931a() {
        if (this.f21689c != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f21686h, "off ");
            }
            this.f21689c.mo19931a();
        }
    }

    @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
    /* JADX INFO: renamed from: a */
    public void mo19937a(String str) {
        InterfaceC4519c interfaceC4519c = this.f21689c;
        if (interfaceC4519c != null) {
            this.f21692f = str;
            interfaceC4519c.mo19937a(str);
        }
    }

    @Override // com.baidu.navisdk.bluetooth.InterfaceC4519c
    /* JADX INFO: renamed from: a */
    public void mo19935a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a(f21686h, "playingStateChanged, bundle = " + bundle);
        }
        InterfaceC4519c interfaceC4519c = this.f21689c;
        if (interfaceC4519c != null) {
            interfaceC4519c.mo19935a(bundle);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19932a(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f21686h, "setPlayMode: mode = " + i10);
        }
        m19933a(i10, (BNBluetoothAudio.InterfaceC4516g) null);
    }

    /* JADX INFO: renamed from: a */
    public void m19934a(Context context, b bVar) {
        BluetoothAdapter bluetoothAdapter = this.f21687a;
        if (bluetoothAdapter != null && this.f21691e != -1) {
            bluetoothAdapter.getProfileProxy(context, new a(bVar), this.f21691e);
        } else {
            bVar.onFail();
        }
    }
}
