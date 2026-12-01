package com.baidu.p055ar;

import android.R;
import android.content.Context;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.p055ar.arplay.core.engine.ARPDataInteraction;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import com.baidu.p055ar.arplay.core.message.ARPMessage;
import com.baidu.p055ar.constants.HttpConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.aw */
/* JADX INFO: loaded from: classes.dex */
public class C2963aw {

    /* JADX INFO: renamed from: iq */
    private static volatile C2963aw f14135iq;

    /* JADX INFO: renamed from: ir */
    private ViewGroup f14138ir;

    /* JADX INFO: renamed from: is */
    private View.OnTouchListener f14139is;

    /* JADX INFO: renamed from: it */
    private View.OnTouchListener f14140it;

    /* JADX INFO: renamed from: iu */
    private String f14141iu;

    /* JADX INFO: renamed from: iw */
    private ViewGroup f14143iw;

    /* JADX INFO: renamed from: ix */
    private WebView f14144ix;
    private Context mContext;

    /* JADX INFO: renamed from: iv */
    private List<C2962av> f14142iv = new ArrayList();

    /* JADX INFO: renamed from: iy */
    private volatile boolean f14145iy = true;

    /* JADX INFO: renamed from: iz */
    private Handler f14146iz = new Handler(Looper.getMainLooper()) { // from class: com.baidu.ar.aw.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            final C2962av c2962avM13056k;
            String str;
            super.handleMessage(message);
            Object obj = message.obj;
            C2962av.a aVar = obj instanceof C2962av.a ? (C2962av.a) obj : null;
            switch (message.what) {
                case 103:
                    C2963aw.this.m13040a(aVar);
                    break;
                case 104:
                    if (aVar != null && (c2962avM13056k = C2963aw.this.m13056k(aVar.f14132gb)) != null && (str = aVar.f14134ip) != null) {
                        c2962avM13056k.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.baidu.ar.aw.1.1
                            @Override // android.webkit.ValueCallback
                            /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
                            public void onReceiveValue(String str2) {
                                c2962avM13056k.invalidate();
                                c2962avM13056k.setIsNeedRender(true);
                                C2963aw.this.m13055j(((Integer) c2962avM13056k.getTag()).intValue());
                            }
                        });
                        break;
                    }
                    break;
                case 105:
                    C2962av c2962avM13056k2 = C2963aw.this.m13056k(message.arg1);
                    if (c2962avM13056k2 != null) {
                        c2962avM13056k2.setIsNeedRender(true);
                        c2962avM13056k2.invalidate();
                    }
                    break;
                case 106:
                    C2963aw.this.m13044b(aVar);
                    break;
            }
        }
    };

    /* JADX INFO: renamed from: iA */
    WebViewClient f14136iA = new WebViewClient() { // from class: com.baidu.ar.aw.6
        @Override // android.webkit.WebViewClient
        public void onPageCommitVisible(WebView webView, String str) {
            super.onPageCommitVisible(webView, str);
            int iIntValue = ((Integer) webView.getTag()).intValue();
            C2963aw.this.m13054i(iIntValue);
            C2963aw.this.m13057l(iIntValue);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            if (webResourceError != null) {
                a aVar = C2963aw.this.new a();
                aVar.f14158gm = webResourceError.getErrorCode();
                if (webResourceError.getDescription() != null) {
                    aVar.f14161iG = webResourceError.getDescription().toString();
                }
                C2963aw.this.m13039a(((Integer) webView.getTag()).intValue(), aVar);
            }
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            if (webResourceResponse != null) {
                a aVar = C2963aw.this.new a();
                aVar.f14158gm = webResourceResponse.getStatusCode();
                aVar.f14161iG = webResourceResponse.getReasonPhrase();
                C2963aw.this.m13039a(((Integer) webView.getTag()).intValue(), aVar);
            }
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (sslError != null) {
                a aVar = C2963aw.this.new a();
                aVar.f14158gm = sslError.getPrimaryError();
                aVar.f14161iG = "ssl error!";
                C2963aw.this.m13039a(((Integer) webView.getTag()).intValue(), aVar);
            }
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    };

    /* JADX INFO: renamed from: iB */
    private WebChromeClient f14137iB = new WebChromeClient() { // from class: com.baidu.ar.aw.7
        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            if (i10 == 100) {
                C2963aw.this.m13057l(((C2962av) webView).getWebViewData().f14132gb);
            }
        }
    };

    /* JADX INFO: renamed from: com.baidu.ar.aw$a */
    public class a {

        /* JADX INFO: renamed from: iG */
        public String f14161iG;

        /* JADX INFO: renamed from: iF */
        public String f14160iF = HttpConstants.OS_TYPE_VALUE;

        /* JADX INFO: renamed from: gm */
        public int f14158gm = 0;

        public a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13040a(C2962av.a aVar) {
        if (aVar == null || !isValid()) {
            return;
        }
        C2962av c2962avM13053g = m13053g(aVar.width, aVar.height);
        c2962avM13053g.setWebViewData(aVar);
        C2965ay.m13068bl().m13069b(aVar.f14132gb, aVar.width, aVar.height);
        c2962avM13053g.setTag(Integer.valueOf(aVar.f14132gb));
        String str = aVar.url;
        if (!aVar.f14133io) {
            str = "file://" + this.mContext.getFilesDir().getAbsolutePath().concat(File.separator) + "ar/" + str;
        }
        c2962avM13053g.loadUrl(str);
        c2962avM13053g.invalidate();
        c2962avM13053g.setIsNeedRender(true);
        m13063e(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m13044b(C2962av.a aVar) {
        if (aVar == null || !m13048bj()) {
            return;
        }
        if (this.f14144ix == null) {
            WebView webView = new WebView(this.mContext);
            this.f14144ix = webView;
            webView.setBackgroundColor(R.color.transparent);
            WebSettings settings = this.f14144ix.getSettings();
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
            settings.setJavaScriptEnabled(true);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            this.f14144ix.setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.ar.aw.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (C2963aw.this.f14140it != null) {
                        return C2963aw.this.f14140it.onTouch(view, motionEvent);
                    }
                    return false;
                }
            });
            this.f14143iw.addView(this.f14144ix, layoutParams);
        }
        String str = aVar.url;
        if (!aVar.f14133io) {
            str = "file://" + this.mContext.getFilesDir().getAbsolutePath().concat(File.separator) + "ar/" + str;
        }
        this.f14144ix.loadUrl(str);
        this.f14144ix.invalidate();
    }

    /* JADX INFO: renamed from: bi */
    public static C2963aw m13047bi() {
        if (f14135iq == null) {
            synchronized (C2963aw.class) {
                try {
                    if (f14135iq == null) {
                        f14135iq = new C2963aw();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14135iq;
    }

    /* JADX INFO: renamed from: bj */
    private boolean m13048bj() {
        if (this.mContext != null && this.f14143iw != null) {
            return true;
        }
        Log.e("GLWebView", "Native WebView context or root is null!");
        return false;
    }

    /* JADX INFO: renamed from: g */
    private C2962av m13053g(int i10, int i11) {
        ViewGroup.LayoutParams layoutParams;
        final C2962av c2962av = new C2962av(this.mContext);
        ViewGroup viewGroup = this.f14138ir;
        if (viewGroup instanceof FrameLayout) {
            layoutParams = new FrameLayout.LayoutParams(i10, i11);
        } else if (viewGroup instanceof LinearLayout) {
            layoutParams = new LinearLayout.LayoutParams(i10, i11);
        } else {
            layoutParams = viewGroup instanceof RelativeLayout ? new RelativeLayout.LayoutParams(i10, i11) : null;
        }
        c2962av.setBackgroundColor(R.color.transparent);
        c2962av.setWebViewClient(this.f14136iA);
        c2962av.setWebChromeClient(this.f14137iB);
        c2962av.setHorizontalScrollBarEnabled(false);
        c2962av.setVerticalScrollBarEnabled(false);
        WebSettings settings = c2962av.getSettings();
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setJavaScriptEnabled(true);
        c2962av.addJavascriptInterface(new Object() { // from class: com.baidu.ar.aw.4
            @JavascriptInterface
            public void updateFinish(String str) {
                C2962av c2962av2 = c2962av;
                if (c2962av2 == null) {
                    return;
                }
                C2963aw.this.m13057l(((Integer) c2962av2.getTag()).intValue());
            }
        }, "NativeCallback");
        c2962av.setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.ar.aw.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (C2963aw.this.f14139is != null) {
                    return C2963aw.this.f14139is.onTouch(view, motionEvent);
                }
                return false;
            }
        });
        this.f14138ir.addView(c2962av, layoutParams);
        this.f14142iv.add(c2962av);
        return c2962av;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m13054i(int i10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "webView_operation_load_finish");
        HashMap map2 = new HashMap();
        map2.put("texture_id", Integer.valueOf(i10));
        map.put("event_data", map2);
        ARPMessage.getInstance().sendMessage(1902, map);
    }

    private boolean isValid() {
        if (this.mContext != null && this.f14138ir != null) {
            return true;
        }
        Log.e("GLWebView", "GLWebView context or root is null!");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m13055j(int i10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "webView_operation_update_finish");
        HashMap map2 = new HashMap();
        map2.put("texture_id", Integer.valueOf(i10));
        map.put("event_data", map2);
        ARPMessage.getInstance().sendMessage(1902, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public C2962av m13056k(int i10) {
        for (C2962av c2962av : this.f14142iv) {
            if (c2962av != null && c2962av.getWebViewData() != null && c2962av.getWebViewData().f14132gb == i10) {
                return c2962av;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m13057l(int i10) {
        if (this.f14145iy) {
            Message messageObtainMessage = this.f14146iz.obtainMessage();
            messageObtainMessage.what = 105;
            messageObtainMessage.arg1 = i10;
            this.f14146iz.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: renamed from: H */
    public void m13058H(String str) {
        this.f14141iu = str;
    }

    /* JADX INFO: renamed from: c */
    public void m13061c(C2962av.a aVar) {
        if (this.f14145iy) {
            Message messageObtainMessage = this.f14146iz.obtainMessage();
            messageObtainMessage.what = 103;
            messageObtainMessage.obj = aVar;
            this.f14146iz.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m13062d(C2962av.a aVar) {
        if (this.f14145iy) {
            Message messageObtainMessage = this.f14146iz.obtainMessage();
            messageObtainMessage.what = 106;
            messageObtainMessage.obj = aVar;
            this.f14146iz.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m13063e(C2962av.a aVar) {
        if (this.f14145iy) {
            Message messageObtainMessage = this.f14146iz.obtainMessage();
            messageObtainMessage.what = 104;
            messageObtainMessage.obj = aVar;
            C2962av c2962avM13056k = m13056k(aVar.f14132gb);
            if (c2962avM13056k != null) {
                c2962avM13056k.setWebViewData(aVar);
                this.f14146iz.sendMessage(messageObtainMessage);
            }
        }
    }

    public void release() {
        this.mContext = null;
        C2965ay.m13068bl().release();
        ARPEngine.getInstance().setHtmlUpdateCallback(null);
        Handler handler = this.f14146iz;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            runOnUiThread(new Runnable() { // from class: com.baidu.ar.aw.8
                @Override // java.lang.Runnable
                public void run() {
                    C2941ar.m12995b(C2963aw.class.getName(), "remove webviewList in ui thread");
                    if (C2963aw.this.f14142iv != null) {
                        for (C2962av c2962av : C2963aw.this.f14142iv) {
                            if (c2962av != null) {
                                if (c2962av.getParent() == C2963aw.this.f14138ir) {
                                    C2963aw.this.f14138ir.removeView(c2962av);
                                }
                                c2962av.destroy();
                            }
                        }
                        C2963aw.this.f14142iv.clear();
                        C2963aw.this.f14142iv = null;
                    }
                }
            });
            this.f14146iz = null;
        }
        this.f14145iy = false;
        f14135iq = null;
        this.f14144ix = null;
        this.f14140it = null;
    }

    public void runOnUiThread(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            this.f14146iz.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13039a(int i10, a aVar) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_name", "webView_operation_load_failed");
        HashMap map2 = new HashMap();
        map2.put("texture_id", Integer.valueOf(i10));
        HashMap map3 = new HashMap();
        map3.put("platform", aVar.f14160iF);
        map3.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(aVar.f14158gm));
        map3.put("error_msg", aVar.f14161iG);
        map2.put("data", map3);
        map.put("event_data", map2);
        ARPMessage.getInstance().sendMessage(1902, map);
        m13057l(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m13059a(Context context, ViewGroup viewGroup, View.OnTouchListener onTouchListener) {
        this.mContext = context;
        this.f14138ir = viewGroup;
        this.f14139is = onTouchListener;
        ARPEngine.getInstance().setHtmlUpdateCallback(new ARPDataInteraction.InterfaceC2946a() { // from class: com.baidu.ar.aw.2
            @Override // com.baidu.p055ar.arplay.core.engine.ARPDataInteraction.InterfaceC2946a
            /* JADX INFO: renamed from: e */
            public boolean mo12997e(int i10, int i11) {
                C2963aw.this.m13057l(i10);
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m13060b(Context context, ViewGroup viewGroup, View.OnTouchListener onTouchListener) {
        this.mContext = context;
        this.f14143iw = viewGroup;
        this.f14140it = onTouchListener;
    }
}
