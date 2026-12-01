package com.baidu.navisdk.p169vi;

import android.os.Message;
import com.baidu.navisdk.comapi.base.AbstractHandlerC4544d;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VMsg {
    public static final int VM_USER_ID = 4096;
    private static final List<AbstractHandlerC4544d> outboxHandlers = new ArrayList();

    public static void dispatchMessage(int i10, int i11, int i12) {
        List<AbstractHandlerC4544d> list;
        if (i10 <= 4096 || (list = outboxHandlers) == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        for (int i13 = 0; i13 < arrayList.size(); i13++) {
            AbstractHandlerC4544d abstractHandlerC4544d = (AbstractHandlerC4544d) arrayList.get(i13);
            if (abstractHandlerC4544d != null && abstractHandlerC4544d.isObserved(i10)) {
                Message.obtain(abstractHandlerC4544d, i10, i11, i12, null).sendToTarget();
            }
        }
    }

    public static void dumpList() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(outboxHandlers);
        LogUtil.m37974e("VMsg", "dumpList()  handlers count=" + arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            LogUtil.m37974e("VMsg", i10 + "handler.class=" + ((AbstractHandlerC4544d) arrayList.get(i10)).getClass() + ", name=" + ((AbstractHandlerC4544d) arrayList.get(i10)).getClass().getSimpleName());
        }
    }

    private static void postMessage(int i10, int i11, int i12) {
        C7439b.m39154a(i10, i11, i12);
    }

    public static void registerMessageHandler(AbstractHandlerC4544d abstractHandlerC4544d) {
        if (abstractHandlerC4544d != null) {
            List<AbstractHandlerC4544d> list = outboxHandlers;
            if (list.contains(abstractHandlerC4544d)) {
                return;
            }
            list.add(abstractHandlerC4544d);
        }
    }

    public static void unRegisterMessageHandler(AbstractHandlerC4544d abstractHandlerC4544d) {
        if (abstractHandlerC4544d != null) {
            List<AbstractHandlerC4544d> list = outboxHandlers;
            if (list.contains(abstractHandlerC4544d)) {
                list.remove(abstractHandlerC4544d);
            }
        }
    }
}
