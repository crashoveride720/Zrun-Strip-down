package com.baidu.navisdk.comapi.commontool;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.p167db.model.C7306b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4549c {

    /* JADX INFO: renamed from: a */
    private static HandlerThread f21784a = null;

    /* JADX INFO: renamed from: b */
    private static Looper f21785b = null;

    /* JADX INFO: renamed from: c */
    private static Handler f21786c = null;

    /* JADX INFO: renamed from: d */
    private static boolean f21787d = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.c$a */
    public class a extends Handler {

        /* JADX INFO: renamed from: a */
        ArrayList<RoutePlanNode> f21788a;

        /* JADX INFO: renamed from: b */
        b f21789b;

        public a(Looper looper) {
            super(looper);
            this.f21788a = null;
            this.f21789b = null;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            this.f21788a = null;
            switch (message.what) {
                case 33:
                    this.f21789b = (b) message.obj;
                    C7306b.m38361d().m38366c();
                    b bVar = this.f21789b;
                    if (bVar != null) {
                        bVar.mo20142a();
                    }
                    break;
                case 34:
                    this.f21788a = (ArrayList) message.obj;
                    C7306b.m38361d().m38364a(this.f21788a);
                    break;
                case 35:
                    C7306b.m38361d().m38363a((RoutePlanNode) message.obj);
                    break;
                case 36:
                    C7306b.m38361d().m38362a();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.commontool.c$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo20142a();
    }

    /* JADX INFO: renamed from: a */
    public static void m20139a() {
        if (f21787d) {
            return;
        }
        try {
            HandlerThread handlerThread = new HandlerThread("DBManager");
            f21784a = handlerThread;
            handlerThread.start();
            f21785b = f21784a.getLooper();
            f21786c = new a(f21785b);
        } catch (Throwable unused) {
            LogUtil.m37974e("DBManager", "onCreateView: LogUtil -->> Failed to onCreateView db!");
        }
        f21787d = true;
    }

    /* JADX INFO: renamed from: a */
    public static void m20141a(ArrayList<RoutePlanNode> arrayList) {
        Handler handler = f21786c;
        if (handler == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 34;
        messageObtainMessage.obj = arrayList;
        f21786c.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: a */
    public static void m20140a(RoutePlanNode routePlanNode) {
        Handler handler = f21786c;
        if (handler == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 35;
        messageObtainMessage.obj = routePlanNode;
        f21786c.sendMessage(messageObtainMessage);
    }
}
