package com.baidu.tts.webview;

import android.annotation.TargetApi;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.WebView;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.Utility;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
public class LipWebview {
    public static final String LIFT_HAND = "liftHand";
    public static final String RESET_LIP = "resetLip";
    private static final String TAG = "LipWebview";
    private static final int UI_JS_CLEAR_ANIMATE_BUFFER = 4;
    private static final int UI_JS_DATA = 5;
    private static final int UI_JS_EMIT_EVENT = 7;
    private static final int UI_JS_PLAY_ANIMATE = 3;
    private static final int UI_JS_REST_ANIMATE = 6;
    private WebView webview;
    private boolean isH5Ready = false;
    private boolean isPlay = false;
    private Timer timer = null;
    private Handler mHandler = new HandlerC8127b(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.baidu.tts.webview.LipWebview$a */
    public class C8126a extends TimerTask {
        public C8126a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LipWebview.this.mHandler.sendMessage(LipWebview.this.mHandler.obtainMessage(3));
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.webview.LipWebview$b */
    public class HandlerC8127b extends Handler {
        public HandlerC8127b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i10 = message.what;
            if (i10 == 3) {
                LipWebview.this.webview.loadUrl("javascript:playAnimate()");
                return;
            }
            if (i10 == 4) {
                LipWebview.this.webview.loadUrl("javascript:clearAnimateBuffer()");
                LoggerProxy.m42870d(LipWebview.TAG, "clearAnimateBuffer()");
                return;
            }
            if (i10 == 5) {
                String strEncryptBASE64 = Utility.encryptBASE64((byte[]) message.obj);
                LipWebview.this.webview.loadUrl("javascript:setViewData('" + strEncryptBASE64 + "')");
                return;
            }
            if (i10 == 6) {
                LipWebview.this.webview.loadUrl("javascript:resetModel()");
                LoggerProxy.m42870d(LipWebview.TAG, "resetModel()");
                return;
            }
            if (i10 != 7) {
                return;
            }
            String string = message.getData().getString("EventName");
            String string2 = message.getData().getString("Params");
            LoggerProxy.m42870d(LipWebview.TAG, "nativeEmitEvent : UI_JS_EMIT_EVENT: " + string + " params: " + string2);
            boolean zIsEmpty = string2.isEmpty();
            LipWebview lipWebview = LipWebview.this;
            if (zIsEmpty) {
                lipWebview.setJsEmitEvent(string, "");
            } else {
                lipWebview.setJsEmitEvent(string, string2);
            }
        }
    }

    public LipWebview(WebView webView) {
        this.webview = webView;
    }

    private void clearAnimateBuffer() {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJsEmitEvent(String str, String str2) {
        boolean zIsEmpty = str2.isEmpty();
        WebView webView = this.webview;
        if (zIsEmpty) {
            webView.loadUrl("javascript:nativeEmitEvent('" + str + "')");
            return;
        }
        webView.loadUrl("javascript:nativeEmitEvent('" + str + "','" + str2 + "')");
    }

    private byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    @TargetApi(19)
    public void initModle(String str, String str2) {
        InputStream fileInputStream;
        try {
            if (str.startsWith("file:///android_asset/")) {
                fileInputStream = getClass().getResourceAsStream(str.replace("file:///android_asset/", "/assets/"));
            } else {
                File file = new File(str);
                if (file.canRead()) {
                    LoggerProxy.m42870d(TAG, "setModleFile model path:" + file.getAbsolutePath());
                    fileInputStream = new FileInputStream(file);
                } else {
                    LoggerProxy.m42871e(TAG, "setModleFile model Path file is error");
                    fileInputStream = null;
                }
            }
            byte[] byteArray = fileInputStream != null ? toByteArray(fileInputStream) : null;
            if (byteArray == null) {
                LoggerProxy.m42871e(TAG, "model byte is null");
                return;
            }
            String strReplaceAll = Utility.encryptBASE64(byteArray).replaceAll("\n", "");
            this.webview.evaluateJavascript("javascript:init('" + strReplaceAll + "','" + str2 + "')", null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void pauseAnimate() {
        resetAnimate();
    }

    public void resetAnimate() {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(6));
    }

    public void setAnimateEvent(String str, String str2) {
        Message message = new Message();
        message.what = 7;
        Bundle bundle = new Bundle();
        bundle.putString("EventName", str);
        bundle.putString("Params", str2);
        message.setData(bundle);
        this.mHandler.sendMessage(message);
    }

    public void setLipData(byte[] bArr) {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(5, bArr));
    }

    public void startAnimate() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
        Timer timer2 = new Timer();
        this.timer = timer2;
        timer2.scheduleAtFixedRate(new C8126a(), 0L, 33L);
    }

    public void stopAnimate() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
        clearAnimateBuffer();
        resetAnimate();
        setAnimateEvent(RESET_LIP, "");
    }
}
