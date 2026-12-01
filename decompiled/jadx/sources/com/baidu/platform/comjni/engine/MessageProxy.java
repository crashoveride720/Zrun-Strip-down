package com.baidu.platform.comjni.engine;

import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MessageProxy {

    /* JADX INFO: renamed from: a */
    private static final SparseArray<List<Handler>> f38344a = new SparseArray<>();

    public static void destroy() {
        int size = f38344a.size();
        for (int i10 = 0; i10 < size; i10++) {
            SparseArray<List<Handler>> sparseArray = f38344a;
            List<Handler> list = sparseArray.get(sparseArray.keyAt(i10));
            if (list != null) {
                list.clear();
            }
        }
        f38344a.clear();
    }

    public static void dispatchMessage(int i10, int i11, int i12, long j10) {
        SparseArray<List<Handler>> sparseArray = f38344a;
        synchronized (sparseArray) {
            try {
                List<Handler> list = sparseArray.get(i10);
                if (list != null && !list.isEmpty()) {
                    for (Handler handler : list) {
                        Message messageObtain = Message.obtain(handler, i10, i11, i12, Long.valueOf(j10));
                        if (i10 == 39 && (i11 == 0 || i11 == 1)) {
                            handler.handleMessage(messageObtain);
                        } else {
                            messageObtain.sendToTarget();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void registerMessageHandler(int i10, Handler handler) {
        if (handler == null) {
            return;
        }
        SparseArray<List<Handler>> sparseArray = f38344a;
        synchronized (sparseArray) {
            try {
                List<Handler> list = sparseArray.get(i10);
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(handler);
                    sparseArray.put(i10, arrayList);
                } else if (!list.contains(handler)) {
                    list.add(handler);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void unRegisterMessageHandler(int i10, Handler handler) {
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            SparseArray<List<Handler>> sparseArray = f38344a;
            synchronized (sparseArray) {
                try {
                    List<Handler> list = sparseArray.get(i10);
                    if (list != null) {
                        list.remove(handler);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
