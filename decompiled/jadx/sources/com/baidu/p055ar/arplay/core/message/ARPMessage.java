package com.baidu.p055ar.arplay.core.message;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ARPMessage {
    private static final int INVALID_MESSAGE_ID = -1;
    private static final int MSG_MESSAGE_FROM_ENGINE = 1;
    private static ARPMessage mARPMessage;
    private Handler mHandler;
    private boolean mIsInitNative = false;
    private List<ArCallback> mMsgHandlers;
    private HandlerThread mThread;

    public static class ArCallback {
        public MessageHandler mHandler;
        public int mMessageId;
        public int mMessageType;

        public ArCallback(int i10, int i11, MessageHandler messageHandler) {
            this.mMessageType = i10;
            this.mMessageId = i11;
            this.mHandler = messageHandler;
        }
    }

    public static class ArMessage {
        public HashMap<String, Object> mData;
        public int mMessageID;
        public int mMessageType;
        public int mResMessageID;

        public ArMessage(int i10, int i11, HashMap<String, Object> map, int i12) {
            this.mMessageType = i10;
            this.mMessageID = i11;
            this.mData = map;
            this.mResMessageID = i12;
        }
    }

    public interface MessageHandler {
        void handleMessage(int i10, int i11, HashMap<String, Object> map);
    }

    public ARPMessage() {
        HandlerThread handlerThread = new HandlerThread("msg_callback_thread");
        this.mThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mThread.getLooper(), new Handler.Callback() { // from class: com.baidu.ar.arplay.core.message.ARPMessage.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 1) {
                    return false;
                }
                ARPMessage.this.processIncomingMessage((ArMessage) message.obj);
                return false;
            }
        });
        this.mMsgHandlers = new LinkedList();
    }

    public static ARPMessage getInstance() {
        ARPMessage aRPMessage;
        ARPMessage aRPMessage2 = mARPMessage;
        if (aRPMessage2 != null) {
            return aRPMessage2;
        }
        synchronized (ARPMessage.class) {
            try {
                if (mARPMessage == null) {
                    mARPMessage = new ARPMessage();
                }
                aRPMessage = mARPMessage;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aRPMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processIncomingMessage(ArMessage arMessage) {
        for (ArCallback arCallback : this.mMsgHandlers) {
            int i10 = arCallback.mMessageType;
            if (i10 == 0 || arMessage.mMessageType == i10) {
                int i11 = arCallback.mMessageId;
                if (-1 == i11 || arMessage.mResMessageID == i11) {
                    arCallback.mHandler.handleMessage(arMessage.mMessageType, arMessage.mMessageID, arMessage.mData);
                }
            }
        }
    }

    private void sendMessageImpl(int i10, boolean z10, HashMap<String, Object> map, int i11) {
        if (ARPEngine.getInstance().isEngineCanAccess()) {
            sendMessageToEngine(i10, getMessageID(), z10, map, i11);
        }
    }

    public native int getMessageID();

    public native void nativeFinalize();

    public native void nativeSetup(Object obj);

    public void receiveMsgFromEngine(int i10, int i11, HashMap<String, Object> map, int i12) {
        Log.d("ARPMessage", "receiveMsgFromEngine :" + i10);
        this.mHandler.obtainMessage(1, new ArMessage(i10, i11, map, i12)).sendToTarget();
    }

    public synchronized void registerMessageHandler(final int i10, final MessageHandler messageHandler) {
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.arplay.core.message.ARPMessage.2
            @Override // java.lang.Runnable
            public void run() {
                ARPMessage.this.mMsgHandlers.add(new ArCallback(i10, -1, messageHandler));
            }
        });
    }

    public void release() {
        this.mHandler.removeCallbacks(null);
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.arplay.core.message.ARPMessage.4
            @Override // java.lang.Runnable
            public void run() {
                if (ARPMessage.this.mMsgHandlers != null) {
                    ARPMessage.this.mMsgHandlers.clear();
                }
            }
        });
        nativeFinalize();
        this.mIsInitNative = false;
    }

    public synchronized void removeMessageHandeler(final MessageHandler messageHandler) {
        this.mHandler.post(new Runnable() { // from class: com.baidu.ar.arplay.core.message.ARPMessage.3
            @Override // java.lang.Runnable
            public void run() {
                if (ARPMessage.this.mMsgHandlers == null) {
                    return;
                }
                Iterator it = ARPMessage.this.mMsgHandlers.iterator();
                while (it.hasNext()) {
                    if (((ArCallback) it.next()).mHandler == messageHandler) {
                        it.remove();
                    }
                }
            }
        });
    }

    public void sendLuaScriptToEngine(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("script", str);
        sendMessage(2001, map);
    }

    public void sendMessage(int i10, HashMap<String, Object> map) {
        sendMessageImpl(i10, true, map, -1);
    }

    public native void sendMessageToEngine(int i10, int i11, boolean z10, HashMap<String, Object> map, int i12);

    public void sendResponseMessage(int i10, HashMap<String, Object> map, int i11) {
        sendMessageImpl(i10, true, map, i11);
    }

    public void setModelVirtualColor(int i10, boolean z10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("model_color", Integer.valueOf(i10));
        if (!z10) {
            map.put("model_type", 1);
        }
        sendMessage(2002, map);
    }

    public void setUp() {
        if (this.mIsInitNative) {
            return;
        }
        nativeSetup(new WeakReference(this));
        this.mIsInitNative = true;
    }

    public void sendMessage(int i10, boolean z10, HashMap<String, Object> map) {
        sendMessageImpl(i10, z10, map, -1);
    }

    private static void receiveMsgFromEngine(Object obj, int i10, int i11, HashMap<String, Object> map, int i12) {
        ARPMessage aRPMessage;
        if (obj == null || (aRPMessage = (ARPMessage) ((WeakReference) obj).get()) == null) {
            return;
        }
        aRPMessage.receiveMsgFromEngine(i10, i11, map, i12);
    }
}
