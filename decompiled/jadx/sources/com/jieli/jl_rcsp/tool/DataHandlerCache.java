package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.tool.datahandles.DataHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class DataHandlerCache {

    /* JADX INFO: renamed from: c */
    public static volatile DataHandlerCache f65282c;

    /* JADX INFO: renamed from: a */
    public final Map<String, DataHandler> f65283a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: b */
    public final List<BluetoothDevice> f65284b = Collections.synchronizedList(new ArrayList());

    public static DataHandlerCache getInstance() {
        if (f65282c == null) {
            synchronized (DataHandlerCache.class) {
                try {
                    if (f65282c == null) {
                        f65282c = new DataHandlerCache();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f65282c;
    }

    /* JADX INFO: renamed from: a */
    public final void m62719a() {
        Iterator it = new HashSet(this.f65283a.keySet()).iterator();
        while (it.hasNext()) {
            DataHandler dataHandler = this.f65283a.get((String) it.next());
            if (dataHandler != null) {
                dataHandler.release();
            }
        }
        this.f65283a.clear();
        this.f65284b.clear();
    }

    public void addDataHandler(BluetoothDevice bluetoothDevice, DataHandler dataHandler) {
        if (bluetoothDevice == null || dataHandler == null) {
            return;
        }
        if (!this.f65284b.contains(bluetoothDevice)) {
            this.f65284b.add(bluetoothDevice);
        }
        if (this.f65283a.containsKey(bluetoothDevice.getAddress())) {
            return;
        }
        this.f65283a.put(bluetoothDevice.getAddress(), dataHandler);
    }

    public void destroy() {
        m62719a();
        f65282c = null;
    }

    public DataHandler getDataHandler(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.f65283a.get(bluetoothDevice.getAddress());
    }

    public List<BluetoothDevice> getDeviceList() {
        return this.f65284b;
    }

    public void removeDataHandler(BluetoothDevice bluetoothDevice) {
        DataHandler dataHandlerRemove;
        if (bluetoothDevice == null || (dataHandlerRemove = this.f65283a.remove(bluetoothDevice.getAddress())) == null) {
            return;
        }
        this.f65284b.remove(bluetoothDevice);
        dataHandlerRemove.release();
    }
}
