package com.jieli.bluetooth_connect.tool.callback;

import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.data.OnHistoryRecordObserver;

/* JADX INFO: loaded from: classes4.dex */
public class HistoryRecordCbManager extends BaseCbManager<OnHistoryRecordObserver> implements OnHistoryRecordObserver {
    @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(OnHistoryRecordObserver onHistoryRecordObserver) {
        return super.addListener(onHistoryRecordObserver);
    }

    @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager
    public /* bridge */ /* synthetic */ void destroy() {
        super.destroy();
    }

    @Override // com.jieli.bluetooth_connect.data.OnHistoryRecordObserver
    public void onDelete(final HistoryRecord historyRecord) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.f1
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((OnHistoryRecordObserver) obj).onDelete(historyRecord);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.data.OnHistoryRecordObserver
    public void onInsert(final HistoryRecord historyRecord) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.g1
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((OnHistoryRecordObserver) obj).onInsert(historyRecord);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.data.OnHistoryRecordObserver
    public void onModify(final HistoryRecord historyRecord) {
        callbackEvent(new BaseCbManager.CallbackImpl() { // from class: com.jieli.bluetooth_connect.tool.callback.h1
            @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager.CallbackImpl
            public final void onCallback(Object obj) {
                ((OnHistoryRecordObserver) obj).onModify(historyRecord);
            }
        });
    }

    @Override // com.jieli.bluetooth_connect.tool.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(OnHistoryRecordObserver onHistoryRecordObserver) {
        return super.removeListener(onHistoryRecordObserver);
    }
}
