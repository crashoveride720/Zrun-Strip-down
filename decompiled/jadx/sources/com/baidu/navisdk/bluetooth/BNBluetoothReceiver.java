package com.baidu.navisdk.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.hjq.permissions.Permission;

/* JADX INFO: loaded from: classes2.dex */
public class BNBluetoothReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: b */
    private static String f21683b = C4518b.f21686h;

    /* JADX INFO: renamed from: a */
    private InterfaceC4519c f21684a;

    /* JADX INFO: renamed from: a */
    private String m19923a(Intent intent) {
        BluetoothDevice bluetoothDevice;
        return (intent == null || (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) == null) ? "" : bluetoothDevice.getName();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        InterfaceC4519c interfaceC4519c;
        if (Build.VERSION.SDK_INT < 31 || context.checkSelfPermission(Permission.BLUETOOTH_CONNECT) == 0) {
            String action = intent.getAction();
            LogUtil.m37974e(f21683b, "onReceive action = " + action);
            if ("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(action)) {
                int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                if (intExtra == 0) {
                    LogUtil.m37974e(f21683b, "BluetoothProfile is STATE_DISCONNECTED");
                    InterfaceC4519c interfaceC4519c2 = this.f21684a;
                    if (interfaceC4519c2 != null) {
                        interfaceC4519c2.mo19938a(true);
                        return;
                    }
                    return;
                }
                if (intExtra == 1) {
                    LogUtil.m37974e(f21683b, "BluetoothProfile is STATE_CONNECTING");
                    return;
                }
                if (intExtra != 2) {
                    return;
                }
                LogUtil.m37974e(f21683b, "BluetoothProfile is STATE_CONNECTED");
                InterfaceC4519c interfaceC4519c3 = this.f21684a;
                if (interfaceC4519c3 != null) {
                    interfaceC4519c3.mo19939a(true, m19923a(intent));
                    return;
                }
                return;
            }
            if ("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED".equals(action)) {
                int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", 0);
                LogUtil.m37974e(f21683b, "BluetoothAdapter.ACTION_CONNECTION_STATE_CHANGED: remote state = " + intExtra2);
                if (intExtra2 == 0) {
                    LogUtil.m37974e(f21683b, "BluetoothAdapter is STATE_DISCONNECTED");
                    InterfaceC4519c interfaceC4519c4 = this.f21684a;
                    if (interfaceC4519c4 != null) {
                        interfaceC4519c4.mo19938a(false);
                        return;
                    }
                    return;
                }
                if (intExtra2 == 1) {
                    LogUtil.m37974e(f21683b, "BluetoothAdapter is STATE_CONNECTING");
                    return;
                }
                if (intExtra2 != 2) {
                    return;
                }
                LogUtil.m37974e(f21683b, "BluetoothAdapter is STATE_CONNECTED");
                InterfaceC4519c interfaceC4519c5 = this.f21684a;
                if (interfaceC4519c5 != null) {
                    interfaceC4519c5.mo19939a(false, m19923a(intent));
                    return;
                }
                return;
            }
            if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
                switch (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 10)) {
                    case 10:
                        LogUtil.m37974e(f21683b, "BluetoothAdapter is STATE_OFF");
                        InterfaceC4519c interfaceC4519c6 = this.f21684a;
                        if (interfaceC4519c6 != null) {
                            interfaceC4519c6.mo19931a();
                        }
                        break;
                    case 11:
                        LogUtil.m37974e(f21683b, "BluetoothAdapter is STATE_TURNING_ON");
                        break;
                    case 12:
                        LogUtil.m37974e(f21683b, "BluetoothAdapter is STATE_ON");
                        InterfaceC4519c interfaceC4519c7 = this.f21684a;
                        if (interfaceC4519c7 != null) {
                            interfaceC4519c7.mo19940b();
                        }
                        break;
                    case 13:
                        LogUtil.m37974e(f21683b, "BluetoothAdapter is STATE_TURNING_OFF");
                        break;
                }
            }
            if ("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED".equals(action)) {
                int intExtra3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                LogUtil.m37974e(f21683b, "BluetoothHeadset.ACTION_AUDIO_STATE_CHANGED BluetoothProfile.EXTRA_STATE state = " + intExtra3);
                switch (intExtra3) {
                    case 10:
                        LogUtil.m37974e(f21683b, "BluetoothHeadset.ACTION_CONNECTION_STATE_CHANGED is BluetoothHeadset.STATE_AUDIO_DISCONNECTED");
                        InterfaceC4519c interfaceC4519c8 = this.f21684a;
                        if (interfaceC4519c8 != null) {
                            interfaceC4519c8.mo19941c();
                        }
                        break;
                    case 11:
                        LogUtil.m37974e(f21683b, "BluetoothHeadset.ACTION_CONNECTION_STATE_CHANGED is BluetoothHeadset.STATE_AUDIO_CONNECTING");
                        break;
                    case 12:
                        LogUtil.m37974e(f21683b, "BluetoothHeadset.ACTION_CONNECTION_STATE_CHANGED is BluetoothHeadset.STATE_AUDIO_CONNECTED");
                        break;
                }
            }
            if ("android.bluetooth.headset.profile.action.ACTIVE_DEVICE_CHANGED".equals(action)) {
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    Log.e(f21683b, "onReceive bundle = " + extras2);
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) extras2.getParcelable("android.bluetooth.device.extra.DEVICE");
                    if (bluetoothDevice == null || (interfaceC4519c = this.f21684a) == null) {
                        return;
                    }
                    interfaceC4519c.mo19937a(bluetoothDevice.getName());
                    return;
                }
                return;
            }
            if (!"android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38111a()) {
                enumC7268i.m38105a(f21683b, "onReceive bundle = " + extras);
            }
            InterfaceC4519c interfaceC4519c9 = this.f21684a;
            if (interfaceC4519c9 != null) {
                interfaceC4519c9.mo19935a(extras);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19924a(InterfaceC4519c interfaceC4519c) {
        this.f21684a = interfaceC4519c;
    }
}
