package com.zijun.zrun.core.services;

import android.content.Intent;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import java.util.Set;
import no.InterfaceC16572q;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import p467lq.C15836a;
import p549p2.C17381a;
import p739xn.C20221e0;
import p765yn.C20799o0;

/* JADX INFO: loaded from: classes5.dex */
public final class NotificationReceiver extends NotificationListenerService {

    /* JADX INFO: renamed from: a */
    public final String f69700a = "NotificationReceiver";

    /* JADX INFO: renamed from: b */
    public final Set<String> f69701b = C20799o0.m97711f("com.sdu.didi.psnger", "com.tencent.mobileqq", "com.tencent.mm", "com.whatsapp", "com.facebook.orca", "com.twitter.android", "com.linkedin.android", "com.instagram.android", "com.facebook.katana", "com.skype.raider", "com.taobao.taobao", "com.eg.android.AlipayGphone", "jp.naver.line.android", "com.kakao.talk", "com.snapchat.android", "com.google.android.gm", "com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.lite", "com.ss.android.ugc.live", "com.xingin.xhs", "com.sina.weibo", "com.smile.gifmaker", "com.kuaishou.nebula", "com.ifeng.finance", "com.sankuai.meituan", "com.ximalaya.ting.android", "com.ximalaya.ting.lite", "com.zing.zalo", "com.alibaba.android.rimet");

    /* JADX INFO: renamed from: c */
    public InterfaceC16572q<? super String, ? super String, ? super String, C20221e0> f69702c;

    @Override // android.service.notification.NotificationListenerService
    public void onListenerConnected() {
    }

    @Override // android.service.notification.NotificationListenerService
    public void onListenerDisconnected() {
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification statusBarNotification) {
        InterfaceC16572q<? super String, ? super String, ? super String, C20221e0> interfaceC16572q;
        statusBarNotification.getClass();
        super.onNotificationPosted(statusBarNotification);
        try {
            if (this.f69701b.contains(statusBarNotification.getPackageName())) {
                Bundle bundle = statusBarNotification.getNotification().extras;
                String packageName = statusBarNotification.getPackageName();
                CharSequence charSequence = bundle.getCharSequence("android.title");
                String string = charSequence != null ? charSequence.toString() : null;
                CharSequence charSequence2 = bundle.getCharSequence("android.text");
                String string2 = charSequence2 != null ? charSequence2.toString() : null;
                if (string != null && string2 != null && (interfaceC16572q = this.f69702c) != null) {
                    packageName.getClass();
                    interfaceC16572q.invoke(packageName, string, string2);
                }
                C15836a.f84054a.m80962q(this.f69700a).mo80956h("消息监听 -》 onNotificationPosted: " + packageName + ", " + string + ", " + string2, new Object[0]);
                Intent intent = new Intent("ACTION_NOTIFICATION_EVENT");
                intent.putExtra("packageName", packageName);
                intent.putExtra(MessageBundle.TITLE_ENTRY, string);
                intent.putExtra(TextBundle.TEXT_ENTRY, string2);
                C17381a.m84982b(this).m84985d(intent);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        statusBarNotification.getClass();
    }
}
