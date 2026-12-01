package com.qix.library.orchestration;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.text.TextUtils;
import com.qix.library.bean.BluetoothLeDevice;
import com.qix.library.sdk.BTBluetoothManager;
import com.qix.library.sdk.BTCommandManager;
import com.qix.library.sdk.BTConnectListener;
import com.qix.library.sdk.IReceiveListener;
import com.qix.library.utils.ALog;
import java.util.Locale;
import p352gj.C14016k;
import p352gj.EnumC14012g;
import p352gj.EnumC14027v;
import p352gj.InterfaceC14017l;
import p352gj.InterfaceC14020o;
import p352gj.InterfaceC14021p;

/* JADX INFO: loaded from: classes3.dex */
public final class LegacyProtocolEngine implements InterfaceC14021p, IReceiveListener {
    private static final String TAG = "LegacyProtocolEngine";
    private final BTConnectListener bridge = new Bridge();
    private final BTBluetoothManager btManager;
    private final BTCommandManager commandManager;
    private final Context context;
    private volatile String currentTargetMac;
    private volatile InterfaceC14020o legacyDataOutput;
    private volatile InterfaceC14017l output;

    public final class Bridge implements BTConnectListener {
        private Bridge() {
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onBleDataBlockChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onCommand_d2a(byte[] bArr) {
            LegacyProtocolEngine.this.commandManager.command_d2a_parse(LegacyProtocolEngine.this.context, bArr, LegacyProtocolEngine.this);
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onCommand_d2a_raw(byte[] bArr) {
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onConnectDevice(BluetoothDevice bluetoothDevice) {
            if (bluetoothDevice != null && !TextUtils.isEmpty(bluetoothDevice.getAddress())) {
                LegacyProtocolEngine.this.currentTargetMac = LegacyProtocolEngine.normalize(bluetoothDevice.getAddress());
            }
            ALog.m63852i(LegacyProtocolEngine.TAG, "legacy connected: " + LegacyProtocolEngine.this.currentTargetMac);
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onConnectState(int i10) {
            InterfaceC14017l interfaceC14017l = LegacyProtocolEngine.this.output;
            if (interfaceC14017l != null) {
                interfaceC14017l.mo73956b(LegacyProtocolEngine.this.currentTargetMac, LegacyProtocolEngine.mapState(i10));
            }
        }

        @Override // com.qix.library.sdk.BTConnectListener
        public void onScanDevice(BluetoothLeDevice bluetoothLeDevice) {
            InterfaceC14017l interfaceC14017l = LegacyProtocolEngine.this.output;
            if (interfaceC14017l == null || bluetoothLeDevice == null || bluetoothLeDevice.getDevice() == null || TextUtils.isEmpty(bluetoothLeDevice.getDevice().getAddress())) {
                return;
            }
            BluetoothDevice device = bluetoothLeDevice.getDevice();
            interfaceC14017l.mo73955a(new C14016k(device.getAddress(), device.getName(), bluetoothLeDevice.getRssi(), EnumC14027v.LEGACY, null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LegacyProtocolEngine(BTBluetoothManager bTBluetoothManager, BTCommandManager bTCommandManager, Context context) {
        this.btManager = bTBluetoothManager;
        this.commandManager = bTCommandManager;
        this.context = context != null ? context.getApplicationContext() : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static EnumC14012g mapState(int i10) {
        if (i10 == 1) {
            return EnumC14012g.CONNECTING;
        }
        if (i10 != 2) {
            return i10 != 3 ? EnumC14012g.NONE : EnumC14012g.DISCONNECTED;
        }
        return EnumC14012g.CONNECTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String normalize(String str) {
        if (str == null) {
            return null;
        }
        return str.trim().toLowerCase(Locale.US);
    }

    @Override // p352gj.InterfaceC14026u
    public void attach(InterfaceC14017l interfaceC14017l) {
        this.output = interfaceC14017l;
        this.btManager.registerListener(this.bridge);
    }

    @Override // p352gj.InterfaceC14021p
    public void attachLegacyData(InterfaceC14020o interfaceC14020o) {
        this.legacyDataOutput = interfaceC14020o;
    }

    @Override // p352gj.InterfaceC14026u
    public void connect(String str) {
        this.currentTargetMac = normalize(str);
        this.btManager.connect(str);
    }

    public EnumC14012g connectionState(String str) {
        return (str == null || !normalize(str).equals(this.currentTargetMac)) ? EnumC14012g.NONE : mapState(this.btManager.getConnectionState());
    }

    public String currentTargetMac() {
        return this.currentTargetMac;
    }

    @Override // p352gj.InterfaceC14026u
    public boolean disconnect(String str) {
        if (str != null && normalize(str).equals(this.currentTargetMac)) {
            this.btManager.disconnect();
            return true;
        }
        ALog.m63854w(TAG, "disconnect: mac not current legacy target, rejected, mac=" + str);
        return false;
    }

    @Override // com.qix.library.sdk.IReceiveListener
    public void onReceiveData(byte b10, Object obj) {
        InterfaceC14020o interfaceC14020o = this.legacyDataOutput;
        if (interfaceC14020o != null) {
            interfaceC14020o.mo73957c(b10, obj);
        }
    }

    @Override // p352gj.InterfaceC14026u
    public EnumC14027v protocolType() {
        return EnumC14027v.LEGACY;
    }

    public void startScan() {
        this.btManager.scanDevice(true);
    }

    public void stopScan() {
        this.btManager.scanDevice(false);
    }
}
