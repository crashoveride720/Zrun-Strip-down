package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.constant.JL_Constant;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.impl.p255bt.BluetoothAssistant;
import com.jieli.jl_bt_ota.interfaces.BtEventCallback;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.ReConnectDevMsg;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.jieli.jl_bt_ota.util.ParseDataUtil;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceReConnectManager {
    public static long RECONNECT_TIMEOUT = 65000;

    /* JADX INFO: renamed from: i */
    private static final String f64619i = "DeviceReConnectManager";

    /* JADX INFO: renamed from: j */
    private static final int f64620j = 3000;

    /* JADX INFO: renamed from: k */
    private static final int f64621k = 20000;

    /* JADX INFO: renamed from: l */
    private static final int f64622l = 2;

    /* JADX INFO: renamed from: m */
    private static final int f64623m = 30000;

    /* JADX INFO: renamed from: n */
    private static final int f64624n = 2000;

    /* JADX INFO: renamed from: o */
    private static final int f64625o = 37973;

    /* JADX INFO: renamed from: p */
    private static final int f64626p = 37974;

    /* JADX INFO: renamed from: q */
    private static final int f64627q = 37975;

    /* JADX INFO: renamed from: a */
    private final Context f64628a;

    /* JADX INFO: renamed from: b */
    private final BluetoothOTAManager f64629b;

    /* JADX INFO: renamed from: c */
    private final BluetoothAssistant f64630c;

    /* JADX INFO: renamed from: d */
    private volatile ReConnectDevMsg f64631d;

    /* JADX INFO: renamed from: e */
    private long f64632e = 0;

    /* JADX INFO: renamed from: f */
    private final Map<String, BleScanMessage> f64633f = new HashMap();

    /* JADX INFO: renamed from: g */
    private final Handler f64634g = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_bt_ota.tool.DeviceReConnectManager.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case DeviceReConnectManager.f64625o /* 37973 */:
                    DeviceReConnectManager.this.m62145b();
                    break;
                case DeviceReConnectManager.f64626p /* 37974 */:
                    JL_Log.m62342w(DeviceReConnectManager.f64619i, "MSG_RECONNECT_DEVICE_TIMEOUT", "" + DeviceReConnectManager.this.f64631d);
                    if (DeviceReConnectManager.this.f64631d != null) {
                        DeviceReConnectManager.this.f64631d.setState(0);
                        DeviceReConnectManager deviceReConnectManager = DeviceReConnectManager.this;
                        deviceReConnectManager.m62131a(OTAError.buildError(ErrorCode.SUB_ERR_RECONNECT_TIMEOUT, deviceReConnectManager.f64631d.toString()));
                    }
                    break;
                case DeviceReConnectManager.f64627q /* 37975 */:
                    JL_Log.m62342w(DeviceReConnectManager.f64619i, "MSG_CONNECT_DEVICE_TIMEOUT", "" + DeviceReConnectManager.this.f64631d);
                    if (DeviceReConnectManager.this.f64631d != null) {
                        DeviceReConnectManager.this.f64631d.setState(0);
                        DeviceReConnectManager deviceReConnectManager2 = DeviceReConnectManager.this;
                        deviceReConnectManager2.m62137a(deviceReConnectManager2.f64631d.getAddress());
                    }
                    break;
            }
            return true;
        }
    });

    /* JADX INFO: renamed from: h */
    private final BtEventCallback f64635h;

    public DeviceReConnectManager(Context context, BluetoothOTAManager bluetoothOTAManager) {
        BtEventCallback btEventCallback = new BtEventCallback() { // from class: com.jieli.jl_bt_ota.tool.DeviceReConnectManager.2
            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
            public void onAdapterStatus(boolean z10, boolean z11) {
                if (DeviceReConnectManager.this.isDeviceReconnecting()) {
                    if (!z10) {
                        JL_Log.m62334d(DeviceReConnectManager.f64619i, "onAdapterStatus", "bluetooth is off.");
                    } else {
                        JL_Log.m62338i(DeviceReConnectManager.f64619i, "onAdapterStatus", "Bluetooth is on, so resume reconnect task.");
                        DeviceReConnectManager.this.m62128a(DeviceReConnectManager.f64625o, 0L);
                    }
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.p256bt.IBluetoothCallback
            public void onConnection(BluetoothDevice bluetoothDevice, int i10) {
                byte[] rawData;
                if (bluetoothDevice == null || !DeviceReConnectManager.this.isDeviceReconnecting() || i10 == 3) {
                    return;
                }
                boolean z10 = DeviceReConnectManager.this.m62138a(DeviceReConnectManager.f64627q) || DeviceReConnectManager.this.m62155f();
                JL_Log.m62334d(DeviceReConnectManager.f64619i, "onConnection", "isConnecting: " + z10 + ", status = " + i10);
                if (z10) {
                    BleScanMessage bleScanMessage = (BleScanMessage) DeviceReConnectManager.this.f64633f.get(bluetoothDevice.getAddress());
                    if (bleScanMessage != null) {
                        JL_Log.m62334d(DeviceReConnectManager.f64619i, "onConnection", "bleScanMessage: " + bleScanMessage);
                        rawData = bleScanMessage.getRawData();
                    } else {
                        rawData = null;
                    }
                    boolean zM62139a = DeviceReConnectManager.this.m62139a(bluetoothDevice, rawData);
                    JL_Log.m62342w(DeviceReConnectManager.f64619i, "onConnection", CommonUtil.formatString("device : %s, status : %d, isReConnectDevice : %s", DeviceReConnectManager.this.m62143b(bluetoothDevice), Integer.valueOf(i10), Boolean.valueOf(zM62139a)));
                    if (zM62139a) {
                        if (DeviceReConnectManager.this.f64631d != null) {
                            DeviceReConnectManager.this.f64631d.setState(0);
                        }
                        DeviceReConnectManager.this.m62146b(DeviceReConnectManager.f64627q);
                        if (i10 == 1 || i10 == 4) {
                            JL_Log.m62334d(DeviceReConnectManager.f64619i, "onConnection", "reconnect device success.");
                            DeviceReConnectManager.this.stopReconnectTask();
                        } else if (i10 == 2 || i10 == 0) {
                            JL_Log.m62338i(DeviceReConnectManager.f64619i, "onConnection", "connect device failed.");
                            DeviceReConnectManager.this.m62137a(bluetoothDevice.getAddress());
                        }
                    }
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
            public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                byte[] rawData;
                if (bluetoothDevice == null || !DeviceReConnectManager.this.isDeviceReconnecting()) {
                    return;
                }
                if (bleScanMessage != null) {
                    DeviceReConnectManager.this.f64633f.put(bluetoothDevice.getAddress(), bleScanMessage);
                    rawData = bleScanMessage.getRawData();
                } else {
                    rawData = null;
                }
                boolean zM62139a = DeviceReConnectManager.this.m62139a(bluetoothDevice, rawData);
                JL_Log.m62334d(DeviceReConnectManager.f64619i, "onDiscovery", CommonUtil.formatString("isReConnectDevice : %s, device : %s", Boolean.valueOf(zM62139a), DeviceReConnectManager.this.m62143b(bluetoothDevice)));
                if (zM62139a) {
                    DeviceReConnectManager.this.m62130a(bluetoothDevice);
                    DeviceReConnectManager.this.m62156g();
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.p256bt.IBtAssistantCallback
            public void onDiscoveryStatus(boolean z10, boolean z11) {
                if (!DeviceReConnectManager.this.isDeviceReconnecting() || DeviceReConnectManager.this.m62155f()) {
                    return;
                }
                JL_Log.m62334d(DeviceReConnectManager.f64619i, "onDiscoveryStatus", "bStart : " + z11);
                if (!z11) {
                    JL_Log.m62334d(DeviceReConnectManager.f64619i, "onDiscoveryStatus", "ready start scan");
                    DeviceReConnectManager.this.m62128a(DeviceReConnectManager.f64625o, 3000L);
                } else {
                    if (DeviceReConnectManager.this.f64631d == null || DeviceReConnectManager.this.f64631d.getState() != 0) {
                        return;
                    }
                    DeviceReConnectManager.this.f64631d.setState(1);
                }
            }
        };
        this.f64635h = btEventCallback;
        this.f64628a = (Context) CommonUtil.checkNotNull(context);
        BluetoothOTAManager bluetoothOTAManager2 = (BluetoothOTAManager) CommonUtil.checkNotNull(bluetoothOTAManager);
        this.f64629b = bluetoothOTAManager2;
        this.f64630c = BluetoothAssistant.getInstance();
        bluetoothOTAManager2.registerBluetoothCallback(btEventCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62130a(BluetoothDevice bluetoothDevice) {
        String str = f64619i;
        JL_Log.m62334d(str, "connectBtDevice", this.f64631d + ", device : " + bluetoothDevice);
        if (this.f64631d == null || this.f64631d.getState() == 2) {
            return;
        }
        this.f64631d.setState(2);
        long jM62151d = m62151d();
        JL_Log.m62338i(str, "connectBtDevice", "left time = " + jM62151d);
        if (jM62151d <= 2000) {
            m62128a(f64626p, 31000L);
            JL_Log.m62338i(str, "connectBtDevice", "Extend the time of reconnecting to the device.");
        }
        m62128a(f64627q, 30000L);
        BluetoothOTAConfigure bluetoothOption = this.f64629b.getBluetoothOption();
        if (!bluetoothOption.isAutoConnectBle()) {
            this.f64629b.connectBluetoothDevice(bluetoothDevice);
        } else {
            JL_Log.m62338i(str, "connectBtDevice", "Start automatic BLE reconnection.");
            this.f64630c.connectBLEDevice(bluetoothDevice, bluetoothOption.getBleConnectParam());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m62145b() {
        int iStartBLEScan;
        ReConnectDevMsg reConnectDevMsgM62153e = m62153e();
        if (reConnectDevMsgM62153e == null) {
            JL_Log.m62342w(f64619i, "doReconnectTask", "reConnectDevMsg is null.");
            stopReconnectTask();
            return;
        }
        if (!BluetoothUtil.isBluetoothEnable()) {
            JL_Log.m62342w(f64619i, "doReconnectTask", "Bluetooth is close.");
            m62146b(f64625o);
            return;
        }
        if (reConnectDevMsgM62153e.getState() == 2) {
            JL_Log.m62342w(f64619i, "doReconnectTask", "Task is connecting. " + reConnectDevMsgM62153e);
            if (m62138a(f64627q)) {
                return;
            }
            m62128a(f64627q, 30000L);
            return;
        }
        BluetoothDevice targetDevice = this.f64629b.getTargetDevice();
        boolean z10 = targetDevice != null;
        String str = f64619i;
        JL_Log.m62338i(str, "doReconnectTask", reConnectDevMsgM62153e + ", isConnected : " + z10);
        if (z10) {
            JL_Log.m62338i(str, "doReconnectTask", "device is connected. " + reConnectDevMsgM62153e + ", device = " + targetDevice);
            return;
        }
        BluetoothDevice bluetoothDeviceM62142b = m62142b(reConnectDevMsgM62153e.getAddress());
        JL_Log.m62342w(str, "doReconnectTask", "connectedDevice : " + m62143b(bluetoothDeviceM62142b));
        if (bluetoothDeviceM62142b != null) {
            m62130a(bluetoothDeviceM62142b);
            return;
        }
        if (reConnectDevMsgM62153e.isUseADV() && reConnectDevMsgM62153e.getWay() != 0) {
            reConnectDevMsgM62153e.setWay(0);
        }
        if (this.f64630c.isScanning()) {
            int scanType = this.f64630c.getScanType();
            boolean z11 = scanType == 2;
            if (!z11) {
                z11 = (reConnectDevMsgM62153e.getWay() == 1 && scanType == 1) || (reConnectDevMsgM62153e.getWay() == 0 && scanType == 0);
            }
            JL_Log.m62338i(str, "doReconnectTask", "isScanOk : " + z11 + ", scanType = " + scanType);
            if (z11) {
                return;
            }
            m62156g();
            SystemClock.sleep(100L);
        }
        long jM62151d = m62151d();
        JL_Log.m62334d(str, "doReconnectTask", "leftTime ： " + jM62151d + ", beginTaskTime : " + this.f64632e);
        if (jM62151d >= RECONNECT_TIMEOUT - 40000 || reConnectDevMsgM62153e.isUseADV()) {
            long jMin = Math.min(jM62151d, 20000L);
            int way = reConnectDevMsgM62153e.getWay();
            BluetoothAssistant bluetoothAssistant = this.f64630c;
            if (way == 1) {
                iStartBLEScan = bluetoothAssistant.startDeviceScan(jMin, 1);
                JL_Log.m62338i(str, "doReconnectTask", "startDeviceScan : " + iStartBLEScan + ", scanTime = " + jMin);
            } else {
                iStartBLEScan = bluetoothAssistant.startBLEScan(jMin);
                JL_Log.m62338i(str, "doReconnectTask", "startBLEScan : " + iStartBLEScan + ", scanTime = " + jMin);
            }
        } else {
            int i10 = reConnectDevMsgM62153e.getWay() == 1 ? 0 : 2;
            long j10 = jM62151d - 3000;
            if (j10 > 0) {
                jM62151d = j10;
            }
            iStartBLEScan = this.f64630c.startDeviceScan(jM62151d, i10);
            JL_Log.m62338i(str, "doReconnectTask", "startDeviceScan : " + iStartBLEScan + ", way = " + i10 + ", timeout = " + jM62151d);
        }
        if (iStartBLEScan != 0) {
            m62128a(f64625o, 3000L);
        }
    }

    /* JADX INFO: renamed from: c */
    private long m62149c() {
        return Calendar.getInstance().getTimeInMillis();
    }

    /* JADX INFO: renamed from: d */
    private long m62151d() {
        long jM62149c = RECONNECT_TIMEOUT - (m62149c() - this.f64632e);
        if (jM62149c < 0) {
            return 0L;
        }
        return jM62149c;
    }

    /* JADX INFO: renamed from: e */
    private ReConnectDevMsg m62153e() {
        if (this.f64631d == null) {
            return null;
        }
        return this.f64631d.cloneObject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public boolean m62155f() {
        return m62153e() != null && m62153e().getState() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m62156g() {
        JL_Log.m62334d(f64619i, "stopScan", "---->");
        this.f64630c.stopBLEScan();
        this.f64630c.stopDeviceScan();
    }

    public String getReconnectAddress() {
        ReConnectDevMsg reConnectDevMsgM62153e = m62153e();
        if (reConnectDevMsgM62153e == null) {
            return null;
        }
        return reConnectDevMsgM62153e.getAddress();
    }

    public boolean isDeviceReconnecting() {
        return m62138a(f64626p);
    }

    public boolean isWaitingForUpdate() {
        return m62153e() != null;
    }

    public void release() {
        stopReconnectTask();
        this.f64629b.unregisterBluetoothCallback(this.f64635h);
        this.f64634g.removeCallbacksAndMessages(null);
    }

    public void setReConnectDevMsg(ReConnectDevMsg reConnectDevMsg) {
        if (this.f64631d != reConnectDevMsg) {
            this.f64631d = reConnectDevMsg;
            this.f64633f.clear();
            JL_Log.m62334d(f64619i, "setReConnectDevMsg", "" + reConnectDevMsg);
        }
    }

    public void setReconnectAddress(String str) {
        if (CHexConver.checkBluetoothAddress(str)) {
            if (this.f64631d == null) {
                setReConnectDevMsg(new ReConnectDevMsg(this.f64630c.getBluetoothOption().getPriority(), str));
            } else {
                this.f64631d.setAddress(str);
            }
            JL_Log.m62334d(f64619i, "setReconnectAddress", "" + this.f64631d);
        }
    }

    public void setReconnectUseADV(boolean z10) {
        if (this.f64631d != null) {
            this.f64631d.setUseADV(z10);
        }
    }

    public void startReconnectTask() {
        if (isDeviceReconnecting()) {
            return;
        }
        JL_Log.m62338i(f64619i, "startReconnectTask", "start...., timeout : " + RECONNECT_TIMEOUT);
        m62129a(m62149c());
        m62128a(f64626p, RECONNECT_TIMEOUT);
        m62128a(f64625o, 0L);
    }

    public void stopReconnectTask() {
        boolean zIsDeviceReconnecting = isDeviceReconnecting();
        boolean zIsWaitingForUpdate = isWaitingForUpdate();
        JL_Log.m62338i(f64619i, "stopReconnectTask", "isReconnecting : " + zIsDeviceReconnecting + ", isWaitingForUpdate : " + zIsWaitingForUpdate);
        m62129a(0L);
        setReConnectDevMsg(null);
        m62156g();
        this.f64634g.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m62139a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        ReConnectDevMsg reConnectDevMsgM62153e;
        if (bluetoothDevice == null || (reConnectDevMsgM62153e = m62153e()) == null) {
            return false;
        }
        String address = reConnectDevMsgM62153e.getAddress();
        if (!CHexConver.checkBluetoothAddress(address)) {
            return false;
        }
        String str = f64619i;
        JL_Log.m62334d(str, "checkIsReconnectDevice", "device : " + m62143b(bluetoothDevice));
        if (!reConnectDevMsgM62153e.isUseADV()) {
            return address.equals(bluetoothDevice.getAddress());
        }
        JL_Log.m62334d(str, "checkIsReconnectDevice", "advertiseRawData : " + CHexConver.byte2HexStr(bArr));
        BleScanMessage oTAFlagFilterWithBroad = ParseDataUtil.parseOTAFlagFilterWithBroad(bArr, JL_Constant.OTA_IDENTIFY);
        if (oTAFlagFilterWithBroad == null) {
            return false;
        }
        JL_Log.m62334d(str, "checkIsReconnectDevice", "" + oTAFlagFilterWithBroad);
        return address.equalsIgnoreCase(oTAFlagFilterWithBroad.getOldBleAddress());
    }

    /* JADX INFO: renamed from: a */
    private void m62129a(long j10) {
        this.f64632e = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62131a(BaseError baseError) {
        if (baseError == null) {
            return;
        }
        if (this.f64629b.isOTA()) {
            JL_Log.m62342w(f64619i, "cbReconnectError", "error : " + baseError);
            this.f64629b.onError(baseError);
        }
        stopReconnectTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62137a(String str) {
        long jM62151d = m62151d();
        String str2 = f64619i;
        JL_Log.m62334d(str2, "dealWithConnectFailed", "address : " + str + ", Left Time = " + jM62151d);
        if (jM62151d <= 2000) {
            JL_Log.m62338i(str2, "dealWithConnectFailed", "time not enough.");
            m62131a(OTAError.buildError(ErrorCode.SUB_ERR_RECONNECT_FAILED, str));
        } else {
            JL_Log.m62338i(str2, "dealWithConnectFailed", "resume reconnect task.");
            m62128a(f64625o, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m62138a(int i10) {
        return this.f64634g.hasMessages(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62128a(int i10, long j10) {
        m62146b(i10);
        Handler handler = this.f64634g;
        if (j10 > 0) {
            handler.sendEmptyMessageDelayed(i10, j10);
        } else {
            handler.sendEmptyMessage(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    private BluetoothDevice m62142b(String str) {
        List<BluetoothDevice> systemConnectedBtDeviceList;
        if (CHexConver.checkBluetoothAddress(str) && (systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(this.f64628a)) != null && !systemConnectedBtDeviceList.isEmpty()) {
            for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
                if (str.equals(bluetoothDevice.getAddress())) {
                    return bluetoothDevice;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public String m62143b(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(this.f64628a, bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m62146b(int i10) {
        this.f64634g.removeMessages(i10);
    }
}
