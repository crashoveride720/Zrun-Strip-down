package com.jieli.bluetooth_connect.data;

import com.jieli.bluetooth_connect.bean.history.HistoryRecord;

/* JADX INFO: loaded from: classes4.dex */
public interface OnHistoryRecordObserver {
    void onDelete(HistoryRecord historyRecord);

    void onInsert(HistoryRecord historyRecord);

    void onModify(HistoryRecord historyRecord);
}
