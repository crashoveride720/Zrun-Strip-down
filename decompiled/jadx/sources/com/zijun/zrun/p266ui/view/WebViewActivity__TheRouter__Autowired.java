package com.zijun.zrun.p266ui.view;

import androidx.annotation.Keep;
import java.util.Iterator;
import org.bouncycastle.i18n.MessageBundle;
import p583qj.C17709h;
import p683vj.C19528b;
import p787zj.InterfaceC21255a;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class WebViewActivity__TheRouter__Autowired {
    public static final WebViewActivity__TheRouter__Autowired INSTANCE = new WebViewActivity__TheRouter__Autowired();
    private static final String TAG = "Created by kymjs, and KSP Version is 1.3.1.";
    private static final String THEROUTER_APT_VERSION = "1.3.1";

    private WebViewActivity__TheRouter__Autowired() {
    }

    public static final void autowiredInject(Object obj) {
        obj.getClass();
        if (obj instanceof WebViewActivity) {
            WebViewActivity webViewActivity = (WebViewActivity) obj;
            Iterator<InterfaceC21255a> it = C17709h.m86339g().iterator();
            it.getClass();
            while (it.hasNext()) {
                InterfaceC21255a next = it.next();
                next.getClass();
                InterfaceC21255a interfaceC21255a = next;
                try {
                    String str = (String) interfaceC21255a.mo97283a("kotlin.String", webViewActivity, new C19528b("kotlin.String", MessageBundle.TITLE_ENTRY, 0, "", "com.zijun.zrun.ui.view.WebViewActivity", MessageBundle.TITLE_ENTRY, false, "No desc."));
                    if (str != null) {
                        webViewActivity.m69702M(str);
                    }
                } catch (Exception e10) {
                    if (C17709h.m86344l()) {
                        e10.printStackTrace();
                    }
                }
                try {
                    String str2 = (String) interfaceC21255a.mo97283a("kotlin.String", webViewActivity, new C19528b("kotlin.String", "url", 0, "", "com.zijun.zrun.ui.view.WebViewActivity", "url", false, "No desc."));
                    if (str2 != null) {
                        webViewActivity.m69703N(str2);
                    }
                } catch (Exception e11) {
                    if (C17709h.m86344l()) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    public static final String getTAG() {
        return TAG;
    }

    public static /* synthetic */ void getTAG$annotations() {
    }

    public static final String getTHEROUTER_APT_VERSION() {
        return THEROUTER_APT_VERSION;
    }

    public static /* synthetic */ void getTHEROUTER_APT_VERSION$annotations() {
    }
}
