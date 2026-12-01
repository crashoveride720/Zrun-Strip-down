package com.baidu.navisdk.module.navifeedback.ugcfee.p130ui;

import android.content.Context;
import android.util.AttributeSet;
import com.baidu.mapframework.braavos.CallbackContext;
import com.baidu.navisdk.p159ui.widget.BNBraavosView;
import com.baidu.navisdk.util.common.EnumC7268i;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class BNavUgcFeeWebView extends BNBraavosView {

    /* JADX INFO: renamed from: a */
    private InterfaceC5117a f24658a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.navifeedback.ugcfee.ui.BNavUgcFeeWebView$a */
    public interface InterfaceC5117a {
        /* JADX INFO: renamed from: a */
        void m23634a();

        /* JADX INFO: renamed from: a */
        void m23635a(CallbackContext callbackContext);

        /* JADX INFO: renamed from: a */
        void m23636a(String str, String str2);
    }

    public BNavUgcFeeWebView(Context context) {
        this(context, null);
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBraavosView
    public void dispatchMessage(String str, JSONArray jSONArray, CallbackContext callbackContext) {
        String strOptString;
        String string = "";
        if (this.f24658a == null) {
            return;
        }
        if ("getUgcFeeContent".equals(str)) {
            this.f24658a.m23635a(callbackContext);
            return;
        }
        if (!"updateRealFee".equals(str)) {
            if ("pageClose".equals(str)) {
                this.f24658a.m23634a();
                return;
            }
            return;
        }
        try {
            strOptString = jSONArray.getJSONObject(0).optString("realFee", "");
            try {
                string = jSONArray.getJSONObject(0).optJSONArray("list").toString();
            } catch (Exception unused) {
                EnumC7268i enumC7268i = EnumC7268i.TRAJECTORY;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38128g("BNavUgcFeeWebView", "update fee error!");
                }
            }
        } catch (Exception unused2) {
            strOptString = "";
        }
        this.f24658a.m23636a(strOptString, string);
    }

    public void setActionCallback(InterfaceC5117a interfaceC5117a) {
        this.f24658a = interfaceC5117a;
    }

    public BNavUgcFeeWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNavUgcFeeWebView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public BNavUgcFeeWebView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}
