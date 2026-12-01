package p434k9;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.clj.fastble.data.BleDevice;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p410j9.C14804a;
import p455l9.AbstractC15660b;
import p455l9.AbstractC15661c;
import p455l9.AbstractC15662d;
import p455l9.AbstractC15663e;
import p455l9.AbstractC15664f;
import p455l9.AbstractC15665g;
import p455l9.AbstractC15669k;
import p478m9.C15932a;
import p493n9.C16441b;
import p493n9.C16442c;
import p493n9.C16443d;
import p556p9.C17429a;

/* JADX INFO: renamed from: k9.a */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(18)
public class C15269a {

    /* JADX INFO: renamed from: a */
    public AbstractC15660b f82578a;

    /* JADX INFO: renamed from: f */
    public b f82583f;

    /* JADX INFO: renamed from: h */
    public final BleDevice f82585h;

    /* JADX INFO: renamed from: i */
    public BluetoothGatt f82586i;

    /* JADX INFO: renamed from: b */
    public final HashMap<String, AbstractC15663e> f82579b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public final HashMap<String, AbstractC15661c> f82580c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    public final HashMap<String, AbstractC15669k> f82581d = new HashMap<>();

    /* JADX INFO: renamed from: e */
    public final HashMap<String, AbstractC15664f> f82582e = new HashMap<>();

    /* JADX INFO: renamed from: g */
    public boolean f82584g = false;

    /* JADX INFO: renamed from: j */
    public final c f82587j = new c(Looper.getMainLooper());

    /* JADX INFO: renamed from: k */
    public int f82588k = 0;

    /* JADX INFO: renamed from: l */
    public BluetoothGattCallback f82589l = new a();

    /* JADX INFO: renamed from: k9.a$a */
    public class a extends BluetoothGattCallback {
        public a() {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            Handler handlerM80364a;
            Handler handlerM80364a2;
            super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
            Iterator it = C15269a.this.f82579b.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value instanceof AbstractC15663e) {
                    AbstractC15663e abstractC15663e = (AbstractC15663e) value;
                    if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(abstractC15663e.m80365b()) && (handlerM80364a2 = abstractC15663e.m80364a()) != null) {
                        Message messageObtainMessage = handlerM80364a2.obtainMessage();
                        messageObtainMessage.what = 19;
                        messageObtainMessage.obj = abstractC15663e;
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("notify_value", bluetoothGattCharacteristic.getValue());
                        messageObtainMessage.setData(bundle);
                        handlerM80364a2.sendMessage(messageObtainMessage);
                    }
                }
            }
            Iterator it2 = C15269a.this.f82580c.entrySet().iterator();
            while (it2.hasNext()) {
                Object value2 = ((Map.Entry) it2.next()).getValue();
                if (value2 instanceof AbstractC15661c) {
                    AbstractC15661c abstractC15661c = (AbstractC15661c) value2;
                    if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(abstractC15661c.m80365b()) && (handlerM80364a = abstractC15661c.m80364a()) != null) {
                        Message messageObtainMessage2 = handlerM80364a.obtainMessage();
                        messageObtainMessage2.what = 35;
                        messageObtainMessage2.obj = abstractC15661c;
                        Bundle bundle2 = new Bundle();
                        bundle2.putByteArray("indicate_value", bluetoothGattCharacteristic.getValue());
                        messageObtainMessage2.setData(bundle2);
                        handlerM80364a.sendMessage(messageObtainMessage2);
                    }
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            Handler handlerM80364a;
            super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i10);
            Iterator it = C15269a.this.f82582e.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value instanceof AbstractC15664f) {
                    AbstractC15664f abstractC15664f = (AbstractC15664f) value;
                    if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(abstractC15664f.m80365b()) && (handlerM80364a = abstractC15664f.m80364a()) != null) {
                        Message messageObtainMessage = handlerM80364a.obtainMessage();
                        messageObtainMessage.what = 66;
                        messageObtainMessage.obj = abstractC15664f;
                        Bundle bundle = new Bundle();
                        bundle.putInt("read_status", i10);
                        bundle.putByteArray("read_value", bluetoothGattCharacteristic.getValue());
                        messageObtainMessage.setData(bundle);
                        handlerM80364a.sendMessage(messageObtainMessage);
                    }
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
            Handler handlerM80364a;
            super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i10);
            Iterator it = C15269a.this.f82581d.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value instanceof AbstractC15669k) {
                    AbstractC15669k abstractC15669k = (AbstractC15669k) value;
                    if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase(abstractC15669k.m80365b()) && (handlerM80364a = abstractC15669k.m80364a()) != null) {
                        Message messageObtainMessage = handlerM80364a.obtainMessage();
                        messageObtainMessage.what = 50;
                        messageObtainMessage.obj = abstractC15669k;
                        Bundle bundle = new Bundle();
                        bundle.putInt("write_status", i10);
                        bundle.putByteArray("write_value", bluetoothGattCharacteristic.getValue());
                        messageObtainMessage.setData(bundle);
                        handlerM80364a.sendMessage(messageObtainMessage);
                    }
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
            super.onConnectionStateChange(bluetoothGatt, i10, i11);
            C17429a.m85242b("BluetoothGattCallback：onConnectionStateChange \nstatus: " + i10 + "\nnewState: " + i11 + "\ncurrentThread: " + Thread.currentThread().getId());
            C15269a.this.f82586i = bluetoothGatt;
            C15269a.this.f82587j.removeMessages(7);
            if (i11 == 2) {
                Message messageObtainMessage = C15269a.this.f82587j.obtainMessage();
                messageObtainMessage.what = 4;
                C15269a.this.f82587j.sendMessageDelayed(messageObtainMessage, 500L);
                return;
            }
            if (i11 == 0) {
                b bVar = C15269a.this.f82583f;
                b bVar2 = b.CONNECT_CONNECTING;
                C15269a c15269a = C15269a.this;
                if (bVar == bVar2) {
                    Message messageObtainMessage2 = c15269a.f82587j.obtainMessage();
                    messageObtainMessage2.what = 1;
                    messageObtainMessage2.obj = new C15932a(i10);
                    C15269a.this.f82587j.sendMessage(messageObtainMessage2);
                    return;
                }
                if (c15269a.f82583f == b.CONNECT_CONNECTED) {
                    Message messageObtainMessage3 = C15269a.this.f82587j.obtainMessage();
                    messageObtainMessage3.what = 2;
                    C15932a c15932a = new C15932a(i10);
                    c15932a.m81384c(C15269a.this.f82584g);
                    messageObtainMessage3.obj = c15932a;
                    C15269a.this.f82587j.sendMessage(messageObtainMessage3);
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
            Handler handlerM80364a;
            Handler handlerM80364a2;
            super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i10);
            Iterator it = C15269a.this.f82579b.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value instanceof AbstractC15663e) {
                    AbstractC15663e abstractC15663e = (AbstractC15663e) value;
                    if (bluetoothGattDescriptor.getCharacteristic().getUuid().toString().equalsIgnoreCase(abstractC15663e.m80365b()) && (handlerM80364a2 = abstractC15663e.m80364a()) != null) {
                        Message messageObtainMessage = handlerM80364a2.obtainMessage();
                        messageObtainMessage.what = 18;
                        messageObtainMessage.obj = abstractC15663e;
                        Bundle bundle = new Bundle();
                        bundle.putInt("notify_status", i10);
                        messageObtainMessage.setData(bundle);
                        handlerM80364a2.sendMessage(messageObtainMessage);
                    }
                }
            }
            Iterator it2 = C15269a.this.f82580c.entrySet().iterator();
            while (it2.hasNext()) {
                Object value2 = ((Map.Entry) it2.next()).getValue();
                if (value2 instanceof AbstractC15661c) {
                    AbstractC15661c abstractC15661c = (AbstractC15661c) value2;
                    if (bluetoothGattDescriptor.getCharacteristic().getUuid().toString().equalsIgnoreCase(abstractC15661c.m80365b()) && (handlerM80364a = abstractC15661c.m80364a()) != null) {
                        Message messageObtainMessage2 = handlerM80364a.obtainMessage();
                        messageObtainMessage2.what = 34;
                        messageObtainMessage2.obj = abstractC15661c;
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("indicate_status", i10);
                        messageObtainMessage2.setData(bundle2);
                        handlerM80364a.sendMessage(messageObtainMessage2);
                    }
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i10, int i11) {
            super.onMtuChanged(bluetoothGatt, i10, i11);
            C15269a.m79001h(C15269a.this);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i10, int i11) {
            super.onReadRemoteRssi(bluetoothGatt, i10, i11);
            C15269a.m79000g(C15269a.this);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
            super.onServicesDiscovered(bluetoothGatt, i10);
            C17429a.m85242b("BluetoothGattCallback：onServicesDiscovered \nstatus: " + i10 + "\ncurrentThread: " + Thread.currentThread().getId());
            C15269a.this.f82586i = bluetoothGatt;
            C15269a c15269a = C15269a.this;
            if (i10 != 0) {
                Message messageObtainMessage = c15269a.f82587j.obtainMessage();
                messageObtainMessage.what = 5;
                C15269a.this.f82587j.sendMessage(messageObtainMessage);
            } else {
                Message messageObtainMessage2 = c15269a.f82587j.obtainMessage();
                messageObtainMessage2.what = 6;
                messageObtainMessage2.obj = new C15932a(i10);
                C15269a.this.f82587j.sendMessage(messageObtainMessage2);
            }
        }
    }

    /* JADX INFO: renamed from: k9.a$b */
    public enum b {
        CONNECT_IDLE,
        CONNECT_CONNECTING,
        CONNECT_CONNECTED,
        CONNECT_FAILURE,
        CONNECT_DISCONNECT
    }

    /* JADX INFO: renamed from: k9.a$c */
    public final class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    C15269a.this.m79014A();
                    C15269a.this.m79016C();
                    C15269a.this.m79021w();
                    if (C15269a.this.f82588k >= C14804a.m76725g().m76734j()) {
                        C15269a.this.f82583f = b.CONNECT_FAILURE;
                        C14804a.m76725g().m76733i().m79028d(C15269a.this);
                        int iM81382a = ((C15932a) message.obj).m81382a();
                        if (C15269a.this.f82578a != null) {
                            C15269a.this.f82578a.m80366c(C15269a.this.f82585h, new C16441b(C15269a.this.f82586i, iM81382a));
                        }
                    } else {
                        C17429a.m85241a("Connect fail, try reconnect " + C14804a.m76725g().m76735k() + " millisecond later");
                        C15269a.m79004k(C15269a.this);
                        Message messageObtainMessage = C15269a.this.f82587j.obtainMessage();
                        messageObtainMessage.what = 3;
                        C15269a.this.f82587j.sendMessageDelayed(messageObtainMessage, C14804a.m76725g().m76735k());
                    }
                    break;
                case 2:
                    C15269a.this.f82583f = b.CONNECT_DISCONNECT;
                    C14804a.m76725g().m76733i().m79027c(C15269a.this);
                    C15269a.this.m79024z();
                    C15269a.this.m79016C();
                    C15269a.this.m79021w();
                    C15269a.this.m79018E();
                    C15269a.this.m79017D();
                    C15269a.this.m79020v();
                    C15269a.this.f82587j.removeCallbacksAndMessages(null);
                    C15932a c15932a = (C15932a) message.obj;
                    boolean zM81383b = c15932a.m81383b();
                    int iM81382a2 = c15932a.m81382a();
                    if (C15269a.this.f82578a != null) {
                        C15269a.this.f82578a.m80368e(zM81383b, C15269a.this.f82585h, C15269a.this.f82586i, iM81382a2);
                    }
                    break;
                case 3:
                    C15269a c15269a = C15269a.this;
                    c15269a.m79023y(c15269a.f82585h, false, C15269a.this.f82578a, C15269a.this.f82588k);
                    break;
                case 4:
                    BluetoothGatt bluetoothGatt = C15269a.this.f82586i;
                    C15269a c15269a2 = C15269a.this;
                    if (bluetoothGatt == null) {
                        Message messageObtainMessage2 = c15269a2.f82587j.obtainMessage();
                        messageObtainMessage2.what = 5;
                        C15269a.this.f82587j.sendMessage(messageObtainMessage2);
                    } else if (!c15269a2.f82586i.discoverServices()) {
                        Message messageObtainMessage3 = C15269a.this.f82587j.obtainMessage();
                        messageObtainMessage3.what = 5;
                        C15269a.this.f82587j.sendMessage(messageObtainMessage3);
                    }
                    break;
                case 5:
                    C15269a.this.m79014A();
                    C15269a.this.m79016C();
                    C15269a.this.m79021w();
                    C15269a.this.f82583f = b.CONNECT_FAILURE;
                    C14804a.m76725g().m76733i().m79028d(C15269a.this);
                    if (C15269a.this.f82578a != null) {
                        C15269a.this.f82578a.m80366c(C15269a.this.f82585h, new C16442c("GATT discover services exception occurred!"));
                    }
                    break;
                case 6:
                    C15269a.this.f82583f = b.CONNECT_CONNECTED;
                    C15269a.this.f82584g = false;
                    C14804a.m76725g().m76733i().m79028d(C15269a.this);
                    C14804a.m76725g().m76733i().m79025a(C15269a.this);
                    int iM81382a3 = ((C15932a) message.obj).m81382a();
                    if (C15269a.this.f82578a != null) {
                        C15269a.this.f82578a.m80367d(C15269a.this.f82585h, C15269a.this.f82586i, iM81382a3);
                    }
                    break;
                case 7:
                    C15269a.this.m79014A();
                    C15269a.this.m79016C();
                    C15269a.this.m79021w();
                    C15269a.this.f82583f = b.CONNECT_FAILURE;
                    C14804a.m76725g().m76733i().m79028d(C15269a.this);
                    if (C15269a.this.f82578a != null) {
                        C15269a.this.f82578a.m80366c(C15269a.this.f82585h, new C16443d());
                    }
                    break;
                default:
                    super.handleMessage(message);
                    break;
            }
        }
    }

    public C15269a(BleDevice bleDevice) {
        this.f82585h = bleDevice;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ AbstractC15665g m79000g(C15269a c15269a) {
        c15269a.getClass();
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ AbstractC15662d m79001h(C15269a c15269a) {
        c15269a.getClass();
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ int m79004k(C15269a c15269a) {
        int i10 = c15269a.f82588k + 1;
        c15269a.f82588k = i10;
        return i10;
    }

    /* JADX INFO: renamed from: A */
    public final synchronized void m79014A() {
        BluetoothGatt bluetoothGatt = this.f82586i;
        if (bluetoothGatt != null) {
            bluetoothGatt.disconnect();
        }
    }

    /* JADX INFO: renamed from: B */
    public String m79015B() {
        return this.f82585h.getKey();
    }

    /* JADX INFO: renamed from: C */
    public final synchronized void m79016C() {
        BluetoothGatt bluetoothGatt;
        try {
            Method method = BluetoothGatt.class.getMethod("refresh", null);
            if (method != null && (bluetoothGatt = this.f82586i) != null) {
                C17429a.m85242b("refreshDeviceCache, is success:  " + ((Boolean) method.invoke(bluetoothGatt, null)).booleanValue());
            }
        } catch (Exception e10) {
            C17429a.m85242b("exception occur while refreshing device: " + e10.getMessage());
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: D */
    public synchronized void m79017D() {
    }

    /* JADX INFO: renamed from: E */
    public synchronized void m79018E() {
    }

    /* JADX INFO: renamed from: u */
    public synchronized void m79019u(AbstractC15660b abstractC15660b) {
        this.f82578a = abstractC15660b;
    }

    /* JADX INFO: renamed from: v */
    public synchronized void m79020v() {
        this.f82579b.clear();
        this.f82580c.clear();
        this.f82581d.clear();
        this.f82582e.clear();
    }

    /* JADX INFO: renamed from: w */
    public final synchronized void m79021w() {
        BluetoothGatt bluetoothGatt = this.f82586i;
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
        }
    }

    /* JADX INFO: renamed from: x */
    public synchronized BluetoothGatt m79022x(BleDevice bleDevice, boolean z10, AbstractC15660b abstractC15660b) {
        return m79023y(bleDevice, z10, abstractC15660b, 0);
    }

    /* JADX INFO: renamed from: y */
    public synchronized BluetoothGatt m79023y(BleDevice bleDevice, boolean z10, AbstractC15660b abstractC15660b, int i10) {
        try {
            C17429a.m85242b("connect device: " + bleDevice.getName() + "\nmac: " + bleDevice.getMac() + "\nautoConnect: " + z10 + "\ncurrentThread: " + Thread.currentThread().getId() + "\nconnectCount:" + (i10 + 1));
            if (i10 == 0) {
                this.f82588k = 0;
            }
            m79019u(abstractC15660b);
            this.f82583f = b.CONNECT_CONNECTING;
            BluetoothGatt bluetoothGattConnectGatt = bleDevice.getDevice().connectGatt(C14804a.m76725g().m76731f(), z10, this.f82589l, 2);
            this.f82586i = bluetoothGattConnectGatt;
            if (bluetoothGattConnectGatt != null) {
                AbstractC15660b abstractC15660b2 = this.f82578a;
                if (abstractC15660b2 != null) {
                    abstractC15660b2.m80369f();
                }
                Message messageObtainMessage = this.f82587j.obtainMessage();
                messageObtainMessage.what = 7;
                this.f82587j.sendMessageDelayed(messageObtainMessage, C14804a.m76725g().m76730e());
            } else {
                m79014A();
                m79016C();
                m79021w();
                this.f82583f = b.CONNECT_FAILURE;
                C14804a.m76725g().m76733i().m79028d(this);
                AbstractC15660b abstractC15660b3 = this.f82578a;
                if (abstractC15660b3 != null) {
                    abstractC15660b3.m80366c(bleDevice, new C16442c("GATT connect exception occurred!"));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f82586i;
    }

    /* JADX INFO: renamed from: z */
    public synchronized void m79024z() {
        this.f82584g = true;
        m79014A();
    }
}
