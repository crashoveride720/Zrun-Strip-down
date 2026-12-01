package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Message;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.p055ar.util.SystemInfoUtil;
import p657ud.C19053b;
import p657ud.C19070s;
import p680vd.C19327a0;
import p756yd.BinderC20655x;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class rv0 extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    public final sv0 f55832a;

    public rv0(sv0 sv0Var) {
        this.f55832a = sv0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final Context m55304b(WebView webView) {
        if (!(webView instanceof sv0)) {
            return webView.getContext();
        }
        sv0 sv0Var = (sv0) webView;
        Activity activityMo50473I0 = sv0Var.mo50473I0();
        return activityMo50473I0 != null ? activityMo50473I0 : sv0Var.getContext();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m55305a(Context context, String str, String str2, String str3, String str4, JsResult jsResult, JsPromptResult jsPromptResult, boolean z10) {
        C19053b c19053bMo48892H0;
        try {
            sv0 sv0Var = this.f55832a;
            if (sv0Var != null && sv0Var.mo54418b0() != null && sv0Var.mo54418b0().mo48892H0() != null && (c19053bMo48892H0 = sv0Var.mo54418b0().mo48892H0()) != null && !c19053bMo48892H0.m92397b()) {
                StringBuilder sb2 = new StringBuilder(str.length() + 9 + String.valueOf(str3).length() + 2);
                sb2.append("window.");
                sb2.append(str);
                sb2.append("('");
                sb2.append(str3);
                sb2.append("')");
                c19053bMo48892H0.m92398c(sb2.toString());
                return false;
            }
            C19070s.m92441g();
            AlertDialog.Builder builderM98836n = C21148d2.m98836n(context);
            builderM98836n.setTitle(str2);
            if (z10) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                textView.setText(str3);
                EditText editText = new EditText(context);
                editText.setText(str4);
                linearLayout.addView(textView);
                linearLayout.addView(editText);
                builderM98836n.setView(linearLayout).setPositiveButton(R.string.ok, new pv0(jsPromptResult, editText)).setNegativeButton(R.string.cancel, new ov0(jsPromptResult)).setOnCancelListener(new nv0(jsPromptResult)).create().show();
            } else {
                builderM98836n.setMessage(str3).setPositiveButton(R.string.ok, new mv0(jsResult)).setNegativeButton(R.string.cancel, new lv0(jsResult)).setOnCancelListener(new kv0(jsResult)).create().show();
            }
            return true;
        } catch (WindowManager.BadTokenException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Fail to display Dialog.", e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(WebView webView) {
        if (!(webView instanceof sv0)) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Tried to close a WebView that wasn't an AdWebView.");
            return;
        }
        BinderC20655x binderC20655xMo54404P = ((sv0) webView).mo54404P();
        if (binderC20655xMo54404P != null) {
            binderC20655xMo54404P.m97248k();
        } else {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("Tried to close an AdWebView not associated with an overlay.");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String strMessage = consoleMessage.message();
        String strSourceId = consoleMessage.sourceId();
        int iLineNumber = consoleMessage.lineNumber();
        int length = String.valueOf(strMessage).length();
        StringBuilder sb2 = new StringBuilder(length + 6 + String.valueOf(strSourceId).length() + 1 + String.valueOf(iLineNumber).length() + 1);
        sb2.append("JS: ");
        sb2.append(strMessage);
        sb2.append(" (");
        sb2.append(strSourceId);
        sb2.append(SystemInfoUtil.COLON);
        sb2.append(iLineNumber);
        sb2.append(")");
        String string = sb2.toString();
        if (string.contains("Application Cache")) {
            return super.onConsoleMessage(consoleMessage);
        }
        int i10 = qv0.f55199a[consoleMessage.messageLevel().ordinal()];
        if (i10 == 1) {
            int i11 = C21183m1.f102850b;
            C0195o.m904c(string);
        } else if (i10 == 2) {
            int i12 = C21183m1.f102850b;
            C0195o.m907f(string);
        } else if (i10 == 3 || i10 == 4 || i10 != 5) {
            int i13 = C21183m1.f102850b;
            C0195o.m906e(string);
        } else {
            int i14 = C21183m1.f102850b;
            C0195o.m902a(string);
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        WebView webView2 = new WebView(webView.getContext());
        sv0 sv0Var = this.f55832a;
        if (sv0Var.mo54444q1() != null) {
            webView2.setWebViewClient(sv0Var.mo54444q1());
        }
        webViewTransport.setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onExceededDatabaseQuota(String str, String str2, long j10, long j11, long j12, WebStorage.QuotaUpdater quotaUpdater) {
        long j13 = 5242880 - j12;
        if (j13 <= 0) {
            quotaUpdater.updateQuota(j10);
            return;
        }
        if (j10 == 0) {
            if (j11 > j13 || j11 > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                j11 = 0;
            }
        } else if (j11 == 0) {
            j11 = Math.min(j10 + Math.min(PlaybackStateCompat.ACTION_PREPARE_FROM_URI, j13), PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        } else {
            if (j11 <= Math.min(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED - j10, j13)) {
                j10 += j11;
            }
            j11 = j10;
        }
        quotaUpdater.updateQuota(j11);
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (callback != null) {
            callback.invoke(str, false, true);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44059of)).booleanValue()) {
                int i10 = C21183m1.f102850b;
                C0195o.m902a("AdWebChromeClient.onGeolocationPermissionsShowPrompt()");
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        BinderC20655x binderC20655xMo54404P = this.f55832a.mo54404P();
        if (binderC20655xMo54404P != null) {
            binderC20655xMo54404P.m97251p();
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Could not get ad overlay when hiding custom view.");
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        return m55305a(m55304b(webView), "alert", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return m55305a(m55304b(webView), "onBeforeUnload", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        return m55305a(m55304b(webView), "confirm", str, str2, null, jsResult, null, false);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return m55305a(m55304b(webView), "prompt", str, str2, str3, null, jsPromptResult, true);
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated
    public final void onShowCustomView(View view, int i10, WebChromeClient.CustomViewCallback customViewCallback) {
        BinderC20655x binderC20655xMo54404P = this.f55832a.mo54404P();
        if (binderC20655xMo54404P != null) {
            binderC20655xMo54404P.m97246i6(view, customViewCallback);
            binderC20655xMo54404P.m97240c0(i10);
        } else {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("Could not get ad overlay when showing custom view.");
            customViewCallback.onCustomViewHidden();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        onShowCustomView(view, -1, customViewCallback);
    }
}
