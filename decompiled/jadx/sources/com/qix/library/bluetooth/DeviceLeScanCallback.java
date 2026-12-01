package com.qix.library.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.qix.library.bean.BluetoothLeDevice;
import com.qix.library.sdk.BTConnectListener;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceLeScanCallback implements BluetoothAdapter.LeScanCallback {
    private static final String TAG = "[ScanCallback]";
    private ArrayList<BTConnectListener> arrList;

    public DeviceLeScanCallback(ArrayList<BTConnectListener> arrayList) {
        this.arrList = arrayList;
    }

    private void filterBleDevice(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
        int i11;
        boolean zContains;
        boolean z10;
        ArrayList<BTConnectListener> arrayList;
        if (bluetoothDevice == null || TextUtils.isEmpty(bluetoothDevice.getName())) {
            return;
        }
        List<UUID> fromAdvertisementData = parseFromAdvertisementData(bArr);
        Iterator<UUID> it = fromAdvertisementData.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().equals(ConstantsUUID.FILTER_UUID)) {
                    zContains = fromAdvertisementData.contains(ConstantsUUID.HID_UUID);
                    z10 = true;
                    break;
                }
            } else {
                zContains = false;
                z10 = false;
                break;
            }
        }
        if (!z10 || (arrayList = this.arrList) == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.arrList.size();
        for (i11 = 0; i11 < size; i11++) {
            BluetoothLeDevice bluetoothLeDevice = new BluetoothLeDevice(bluetoothDevice, i10);
            bluetoothLeDevice.setSupportHID(zContains);
            this.arrList.get(i11).onScanDevice(bluetoothLeDevice);
        }
    }

    public static List<UUID> parseFromAdvertisementData(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        byte b10 = byteBufferOrder.get();
        while (byteBufferOrder.remaining() > b10 && b10 != 0) {
            byte b11 = byteBufferOrder.get();
            if (b11 == 2 || b11 == 3) {
                while (b10 >= 2) {
                    arrayList.add(UUID.fromString(String.format("%08x-0000-1000-8000-00805f9b34fb", Short.valueOf(byteBufferOrder.getShort()))));
                    b10 = (byte) (b10 - 2);
                }
            } else if (b11 == 6 || b11 == 7) {
                while (b10 >= 16) {
                    arrayList.add(new UUID(byteBufferOrder.getLong(), byteBufferOrder.getLong()));
                    b10 = (byte) (b10 - 16);
                }
            } else {
                byteBufferOrder.position((byteBufferOrder.position() + b10) - 1);
            }
            b10 = byteBufferOrder.get();
        }
        return arrayList;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
        filterBleDevice(bluetoothDevice, i10, bArr);
    }
}
