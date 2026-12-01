package com.baidu.navisdk.p159ui.widget.debug;

import android.annotation.SuppressLint;
import android.content.ClipboardManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNUserKeyLogDialog;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.drivertool.C7315b;
import com.baidu.navisdk.util.testtts.C7415a;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;

/* JADX INFO: loaded from: classes3.dex */
public class BNDebugUtils {
    public static final String SEARCH_FACTORY_MODE_SECRET = "智能语音导航";
    private static final String SEARCH_FACTORY_MODE_TTS = "最好用的tts";
    private static final String SEARCH_FACTORY_MODE_USER_KEY_LOG = "最好用的百度地图";
    private static final String TAG = "BNDebugUtils";
    public static int sHdCarLogoOffsetY;

    @SuppressLint({"NewApi"})
    public static boolean checkFactoryMode(String str) {
        LogUtil.m37974e(TAG, "checkFactoryMode key = " + str);
        if (str != null && SEARCH_FACTORY_MODE_SECRET.equals(str.trim())) {
            ((ClipboardManager) C4665a.m20958c().m20959a().getSystemService("clipboard")).setText("CUID:" + C7261e0.m38054e());
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "CUID已经复制到粘贴板，进入导航设置中查看工程模式！");
            final String strIsRouteGuideCloud = JNIGuidanceControl.getInstance().isRouteGuideCloud();
            String str2 = null;
            if (!C7283p0.m38228d(strIsRouteGuideCloud)) {
                C7418c.m39119a().mo39124a(new AbstractC7421f<String, String>("CheckFactoryMode-BNDebugUtils", str2) { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugUtils.1
                    @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
                    public String execute() {
                        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), strIsRouteGuideCloud);
                        return null;
                    }
                }, new C7420e(99, 0), 3000L);
            }
            C7418c.m39119a().mo18732a((AbstractC7421f) new AbstractC7421f<String, String>("CheckFactoryMode2-BNDebugUtils", str2) { // from class: com.baidu.navisdk.ui.widget.debug.BNDebugUtils.2
                @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
                public String execute() {
                    BNDebugModelDialog bNDebugModelDialog = new BNDebugModelDialog(C4665a.m20958c().m20961b());
                    C7315b.m38433n().m38442a(bNDebugModelDialog);
                    bNDebugModelDialog.show();
                    return null;
                }
            }, new C7420e(99, 0));
            return true;
        }
        if (str != null && SEARCH_FACTORY_MODE_TTS.equals(str.trim())) {
            C7415a.m39110d().m39115a();
            C7415a.m39110d().m39116b();
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), "开始进入TTS测试模式");
            return true;
        }
        if (str == null || !SEARCH_FACTORY_MODE_USER_KEY_LOG.equals(str.trim())) {
            return false;
        }
        if (C4665a.m20958c().m20961b() != null) {
            new BNUserKeyLogDialog(C4665a.m20958c().m20961b()).show();
        }
        return true;
    }
}
