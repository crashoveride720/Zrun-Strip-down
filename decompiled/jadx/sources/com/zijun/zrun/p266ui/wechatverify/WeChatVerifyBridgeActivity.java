package com.zijun.zrun.p266ui.wechatverify;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.artillery.wechat.WeChatHelper;
import kotlin.jvm.internal.C15509j;
import p467lq.C15836a;

/* JADX INFO: loaded from: classes5.dex */
public final class WeChatVerifyBridgeActivity extends Activity {

    /* JADX INFO: renamed from: d */
    public static final C12876a f73056d = new C12876a(null);

    /* JADX INFO: renamed from: b */
    public int f73058b;

    /* JADX INFO: renamed from: a */
    public final Handler f73057a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public final Runnable f73059c = new RunnableC12877b();

    /* JADX INFO: renamed from: com.zijun.zrun.ui.wechatverify.WeChatVerifyBridgeActivity$b */
    public static final class RunnableC12877b implements Runnable {
        public RunnableC12877b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zShowPendingSliderVerification;
            try {
                zShowPendingSliderVerification = WeChatHelper.Companion.get().showPendingSliderVerification(WeChatVerifyBridgeActivity.this);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("WeChatVerifyBridge").mo80955c(e10, "showPendingSliderVerification failed", new Object[0]);
                zShowPendingSliderVerification = false;
            }
            if (zShowPendingSliderVerification) {
                C15836a.f84054a.m80962q("WeChatVerifyBridge").mo80953a("pending shown after %d polls", Integer.valueOf(WeChatVerifyBridgeActivity.this.f73058b + 1));
                WeChatVerifyBridgeActivity.this.finish();
                return;
            }
            WeChatVerifyBridgeActivity.this.f73058b++;
            if (WeChatVerifyBridgeActivity.this.f73058b < 20) {
                WeChatVerifyBridgeActivity.this.f73057a.postDelayed(this, 500L);
            } else {
                C15836a.f84054a.m80962q("WeChatVerifyBridge").mo80959n("pending not ready, give up after %d ms", 10000L);
                WeChatVerifyBridgeActivity.this.finish();
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        } else {
            getWindow().addFlags(2621440);
        }
        C15836a.f84054a.m80962q("WeChatVerifyBridge").mo80953a("bridge launched, start polling pending challenge", new Object[0]);
        this.f73057a.post(this.f73059c);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.f73057a.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.wechatverify.WeChatVerifyBridgeActivity$a */
    public static final class C12876a {
        public /* synthetic */ C12876a(C15509j c15509j) {
            this();
        }

        public C12876a() {
        }
    }
}
