package com.baidu.navisdk.util.listener;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.baidu.navisdk.util.common.LogUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class BNVolumeChangeObserver {

    /* JADX INFO: renamed from: a */
    private Context f35062a;

    /* JADX INFO: renamed from: b */
    private BNVolumeBroadcastReceiver f35063b;

    public static class BNVolumeBroadcastReceiver extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private WeakReference<InterfaceC7348a> f35064a;

        public BNVolumeBroadcastReceiver(InterfaceC7348a interfaceC7348a) {
            this.f35064a = new WeakReference<>(interfaceC7348a);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            InterfaceC7348a interfaceC7348a;
            if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 && (interfaceC7348a = this.f35064a.get()) != null) {
                int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", -1);
                int intExtra2 = intent.getIntExtra("android.media.EXTRA_PREV_VOLUME_STREAM_VALUE", -1);
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("BNVolumeChangeObserver", "onReceive VOLUME_CHANGED_ACTION currVolume: " + intExtra + ",preVolume: " + intExtra2);
                }
                if (intExtra == -1 || intExtra2 == -1) {
                    return;
                }
                interfaceC7348a.mo37534a(intExtra, intExtra2);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.BNVolumeChangeObserver$a */
    public interface InterfaceC7348a {
        /* JADX INFO: renamed from: a */
        void mo37534a(int i10, int i11);
    }

    /* JADX INFO: renamed from: a */
    public void m38594a(Context context, InterfaceC7348a interfaceC7348a) {
        if (interfaceC7348a == null || context == null) {
            return;
        }
        this.f35062a = context;
        this.f35063b = new BNVolumeBroadcastReceiver(interfaceC7348a);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        int i10 = Build.VERSION.SDK_INT;
        Context context2 = this.f35062a;
        if (i10 >= 33) {
            context2.registerReceiver(this.f35063b, intentFilter, 4);
        } else {
            context2.registerReceiver(this.f35063b, intentFilter);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38593a() {
        Context context;
        BNVolumeBroadcastReceiver bNVolumeBroadcastReceiver = this.f35063b;
        if (bNVolumeBroadcastReceiver == null || (context = this.f35062a) == null) {
            return;
        }
        context.unregisterReceiver(bNVolumeBroadcastReceiver);
        this.f35063b = null;
        this.f35062a = null;
    }
}
