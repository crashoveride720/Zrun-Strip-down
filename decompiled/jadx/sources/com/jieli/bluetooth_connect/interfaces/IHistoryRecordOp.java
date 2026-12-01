package com.jieli.bluetooth_connect.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.data.OnHistoryRecordObserver;
import com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface IHistoryRecordOp extends IBluetoothBase {
    void addOnHistoryRecordObserver(OnHistoryRecordObserver onHistoryRecordObserver);

    void clearHistoryRecords();

    void connectHistoryRecord(HistoryRecord historyRecord, OnHistoryRecordCallback onHistoryRecordCallback);

    void deleteHistoryRecord(HistoryRecord historyRecord);

    void fastConnect();

    HistoryRecord getHistoryRecord(String str);

    HistoryRecord getHistoryRecordByDevice(BluetoothDevice bluetoothDevice);

    List<HistoryRecord> getHistoryRecordList();

    String getMappedDeviceAddress(String str);

    boolean isMatchDevice(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2);

    boolean isMatchDevice(String str, String str2);

    boolean isReconnectDevice();

    void removeHistoryRecord(String str, OnHistoryRecordCallback onHistoryRecordCallback);

    void removeOnHistoryRecordObserver(OnHistoryRecordObserver onHistoryRecordObserver);

    void saveHistoryRecord(BluetoothDevice bluetoothDevice, int i10);

    void saveHistoryRecord(HistoryRecord historyRecord);

    void stopReconnect();

    void updateHistoryRecord(HistoryRecord historyRecord);
}
