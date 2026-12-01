package com.baidu.navisdk.ugc.utils;

import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.p167db.model.C7305a;
import com.baidu.navisdk.util.p167db.object.C7309c;
import com.baidu.p055ar.camera.CameraManager;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C6617h {

    /* JADX INFO: renamed from: a */
    public static final C6617h f31302a = new C6617h();

    private C6617h() {
    }

    /* JADX INFO: renamed from: a */
    public final long m33272a(C6616g c6616g) {
        c6616g.getClass();
        Integer num = C5044f.m23195c().f24112X.f24394c.get(c6616g.m33271c() + '_' + c6616g.m33270b());
        return TimeUnit.HOURS.toMillis(num != null ? num.intValue() : CameraManager.DEFAULTHEIGHT);
    }

    /* JADX INFO: renamed from: b */
    public final void m33273b(C6616g c6616g) {
        c6616g.getClass();
        C7305a c7305a = C7305a.f34860a;
        String strM38054e = C7261e0.m38054e();
        strM38054e.getClass();
        C7309c c7309cM38358a = c7305a.m38358a(strM38054e, c6616g.m33271c(), c6616g.m33270b(), c6616g.m33269a());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c7309cM38358a == null) {
            String strM38054e2 = C7261e0.m38054e();
            strM38054e2.getClass();
            c7305a.m38359a(new C7309c(strM38054e2, c6616g.m33271c(), c6616g.m33270b(), c6616g.m33269a(), jCurrentTimeMillis));
        } else {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcInquiryEventRecorder", "[record] update event, lastInquiryTimeMs = " + c7309cM38358a.m38380e());
            }
            c7305a.m38360b(C7309c.m38374a(c7309cM38358a, null, null, null, null, jCurrentTimeMillis, 15, null));
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m33274c(C6616g c6616g) {
        c6616g.getClass();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcInquiryEventRecorder", "[shouldInquiryEvent] event = " + c6616g);
        }
        C7305a c7305a = C7305a.f34860a;
        String strM38054e = C7261e0.m38054e();
        strM38054e.getClass();
        C7309c c7309cM38358a = c7305a.m38358a(strM38054e, c6616g.m33271c(), c6616g.m33270b(), c6616g.m33269a());
        if (c7309cM38358a != null) {
            return System.currentTimeMillis() - c7309cM38358a.m38380e() > m33272a(c6616g);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcInquiryEventRecorder", "[shouldInquiryEvent] event does not exist");
        }
        return true;
    }
}
