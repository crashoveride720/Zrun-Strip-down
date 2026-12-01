package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class MessengerUtils {

    /* JADX INFO: renamed from: a */
    public static ConcurrentHashMap<String, InterfaceC8180a> f39611a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    public static Map<String, Object> f39612b = new HashMap();

    public static class ServerService extends Service {

        /* JADX INFO: renamed from: a */
        public final ConcurrentHashMap<Integer, Messenger> f39613a = new ConcurrentHashMap<>();

        /* JADX INFO: renamed from: b */
        @SuppressLint({"HandlerLeak"})
        public final Handler f39614b;

        /* JADX INFO: renamed from: c */
        public final Messenger f39615c;

        /* JADX INFO: renamed from: com.blankj.utilcode.util.MessengerUtils$ServerService$a */
        public class HandlerC8179a extends Handler {
            public HandlerC8179a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i10 = message.what;
                if (i10 == 0) {
                    ServerService.this.f39613a.put(Integer.valueOf(message.arg1), message.replyTo);
                    return;
                }
                if (i10 == 1) {
                    ServerService.this.f39613a.remove(Integer.valueOf(message.arg1));
                } else if (i10 != 2) {
                    super.handleMessage(message);
                } else {
                    ServerService.this.m43319e(message);
                    ServerService.this.m43318d(message);
                }
            }
        }

        public ServerService() {
            HandlerC8179a handlerC8179a = new HandlerC8179a();
            this.f39614b = handlerC8179a;
            this.f39615c = new Messenger(handlerC8179a);
        }

        /* JADX INFO: renamed from: d */
        public final void m43318d(Message message) {
            String string;
            InterfaceC8180a interfaceC8180a;
            Bundle data = message.getData();
            if (data == null || (string = data.getString("MESSENGER_UTILS")) == null || (interfaceC8180a = (InterfaceC8180a) MessengerUtils.f39611a.get(string)) == null) {
                return;
            }
            interfaceC8180a.m43320a(data);
        }

        /* JADX INFO: renamed from: e */
        public final void m43319e(Message message) {
            Message messageObtain = Message.obtain(message);
            for (Messenger messenger : this.f39613a.values()) {
                if (messenger != null) {
                    try {
                        messenger.send(Message.obtain(messageObtain));
                    } catch (RemoteException e10) {
                        e10.printStackTrace();
                    }
                }
            }
            messageObtain.recycle();
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return this.f39615c.getBinder();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i10, int i11) {
            Bundle extras;
            startForeground(1, C8198j.m43526p(C8194f.a.f39691b, null));
            if (intent != null && (extras = intent.getExtras()) != null) {
                Message messageObtain = Message.obtain(this.f39614b, 2);
                messageObtain.replyTo = this.f39615c;
                messageObtain.setData(extras);
                m43319e(messageObtain);
                m43318d(messageObtain);
            }
            return 2;
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.MessengerUtils$a */
    public interface InterfaceC8180a {
        /* JADX INFO: renamed from: a */
        void m43320a(Bundle bundle);
    }
}
