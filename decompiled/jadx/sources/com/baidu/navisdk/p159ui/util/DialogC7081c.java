package com.baidu.navisdk.p159ui.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.baidu.navisdk.carlife.common.DialogC4521a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.p055ar.constants.HttpConstants;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.util.c */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC7081c extends DialogC4521a {

    /* JADX INFO: renamed from: a */
    private TextView f34548a;

    /* JADX INFO: renamed from: b */
    private Context f34549b;

    /* JADX INFO: renamed from: c */
    private Handler f34550c;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.util.c$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    LogUtil.m37974e(C7083e.f34552a, "showToastMessage STOP_MSG");
                    DialogC7081c.this.dismiss();
                    return;
                }
                if (i10 != 2) {
                    return;
                }
                LogUtil.m37974e(C7083e.f34552a, "showToastMessage START_MSG");
                String str = (String) message.obj;
                int i11 = message.arg2;
                DialogC7081c.this.f34548a.setText(str);
                if (!(DialogC7081c.this.f34549b instanceof Activity) || ((Activity) DialogC7081c.this.f34549b).isFinishing()) {
                    return;
                }
                DialogC7081c.this.show();
                if (DialogC7081c.this.f34550c != null) {
                    DialogC7081c.this.f34550c.sendEmptyMessageDelayed(1, i11);
                }
            } catch (Exception unused) {
            }
        }
    }

    public DialogC7081c(Context context, int i10, String str, int i11) {
        super(context, i10);
        this.f34548a = null;
        this.f34550c = new a("TD");
        this.f34549b = context;
        context.getResources().newTheme().applyStyle(C4662R.style.TiptoolDialog, true);
        requestWindowFeature(1);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setBackgroundDrawableResource(R.color.transparent);
        if (i11 != 1) {
            setContentView(LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_tiptool_dialog_strong, (ViewGroup) null));
            this.f34548a = (TextView) findViewById(C4662R.id.toast_tx);
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE);
            int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
            attributes.width = -2;
            attributes.height = -2;
            attributes.y = (-dimensionPixelSize) / 2;
            window.setAttributes(attributes);
            window.setGravity(17);
            setCarLifeDialogGravity(17);
            return;
        }
        setContentView(LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_tiptool_dialog, (ViewGroup) null));
        this.f34548a = (TextView) findViewById(C4662R.id.toast_tx);
        int length = str.length();
        LogUtil.m37974e(C7083e.f34552a, "dialog length is " + length);
        attributes.width = m37809a(length, str);
        attributes.height = ScreenUtil.getInstance().dip2px(44);
        attributes.y = ScreenUtil.getInstance().dip2px(64);
        window.setAttributes(attributes);
        window.setGravity(80);
        setCarLifeDialogGravity(80);
    }

    /* JADX INFO: renamed from: a */
    private int m37810a(String str) {
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if ((cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    private void m37813b() {
        Handler handler = this.f34550c;
        if (handler != null) {
            handler.removeMessages(1);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m37809a(int i10, String str) {
        int iM37810a = m37810a(str);
        return ScreenUtil.getInstance().dip2px((((i10 - 1) - iM37810a) * 14) + 38 + (iM37810a * 8));
    }

    /* JADX INFO: renamed from: a */
    public void m37815a() {
        Handler handler = this.f34550c;
        if (handler != null) {
            handler.removeMessages(1);
            this.f34550c.removeMessages(2);
        }
        this.f34550c = null;
    }

    /* JADX INFO: renamed from: a */
    public void m37816a(String str, int i10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m37813b();
        Message messageObtainMessage = this.f34550c.obtainMessage();
        messageObtainMessage.what = 2;
        messageObtainMessage.arg2 = i10;
        messageObtainMessage.obj = str;
        this.f34550c.sendMessage(messageObtainMessage);
    }
}
