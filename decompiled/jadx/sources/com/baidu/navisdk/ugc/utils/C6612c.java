package com.baidu.navisdk.ugc.utils;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.p169vi.C7439b;
import com.baidu.navisdk.util.common.C7265g0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.platform.comapi.UIMsg;
import com.umeng.commonsdk.statistics.UMErrorCode;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6612c {

    /* JADX INFO: renamed from: a */
    private c f31293a = null;

    /* JADX INFO: renamed from: b */
    private Handler f31294b = null;

    /* JADX INFO: renamed from: c */
    private AbstractHandlerC7427b f31295c = new b("UgcScreenShot");

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.c$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_ScreenShot", "ugc ScreenShot timeout 1.5s");
            }
            C6612c.this.m33247a((String) null);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.c$b */
    public class b extends AbstractHandlerC7427b {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.comapi.base.AbstractHandlerC4544d
        public void careAbout() {
            observe(4616);
        }

        @Override // com.baidu.navisdk.util.worker.loop.AbstractHandlerC7427b
        public void onMessage(Message message) throws Throwable {
            if (message.what == 4616) {
                if (C6612c.this.f31294b != null) {
                    C6612c.this.f31294b.removeMessages(16);
                }
                String strM38090a = null;
                try {
                    Bundle bundle = new Bundle();
                    BNMapController.getInstance().getScreenShotImage(bundle);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bundle.getIntArray("pbtImageData"), bundle.getInt("unImageWidth"), bundle.getInt("unImageHeight"), Bitmap.Config.ARGB_8888);
                    if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled()) {
                        Bitmap bitmapM38085a = C7265g0.m38085a(bitmapCreateBitmap, UIMsg.MSG_MAP_PANO_DATA, 800);
                        if (bitmapM38085a != null && !bitmapM38085a.isRecycled()) {
                            strM38090a = C7265g0.m38090a(bitmapM38085a);
                            C6612c.this.m33244a(bitmapM38085a);
                        }
                        C6612c.this.m33244a(bitmapCreateBitmap);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    EnumC7268i enumC7268i = EnumC7268i.UGC;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("UgcModule_ScreenShot", "ugc ScreenShot exception:" + e10);
                    }
                }
                EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("UgcModule_ScreenShot", "jni return screenshot filePath: " + strM38090a);
                }
                C6612c.this.m33247a(strM38090a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.c$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo33025a(String str);
    }

    /* JADX INFO: renamed from: a */
    public void m33250a(int i10, c cVar, long j10) {
        int widthPixels;
        int heightPixels;
        C7439b.m39156a(this.f31295c);
        this.f31293a = cVar;
        ScreenUtil screenUtil = ScreenUtil.getInstance();
        if (i10 == 1) {
            widthPixels = screenUtil.getWidthPixels();
            heightPixels = screenUtil.getHeightPixels() - ScreenUtil.getInstance().dip2px(UMErrorCode.E_UM_BE_NOT_MAINPROCESS);
        } else {
            widthPixels = (screenUtil.getWidthPixels() * 2) / 3;
            heightPixels = screenUtil.getHeightPixels();
        }
        if (!BNMapController.getInstance().setScreenShotParam(4, widthPixels, heightPixels, 0L, 0L, 0)) {
            m33247a((String) null);
            return;
        }
        a aVar = new a("UgcScreenShot");
        this.f31294b = aVar;
        aVar.sendEmptyMessageDelayed(16, j10);
    }

    /* JADX INFO: renamed from: a */
    public void m33249a(int i10, c cVar) {
        m33250a(i10, cVar, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33244a(Bitmap bitmap) {
        if (!C4823k.f22765a || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33247a(String str) {
        AbstractHandlerC7427b abstractHandlerC7427b = this.f31295c;
        if (abstractHandlerC7427b != null) {
            C7439b.m39159b(abstractHandlerC7427b);
            this.f31295c.removeCallbacksAndMessages(null);
            this.f31295c = null;
        }
        c cVar = this.f31293a;
        if (cVar != null) {
            cVar.mo33025a(str);
        }
        this.f31293a = null;
        Handler handler = this.f31294b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f31294b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33248a() {
        this.f31293a = null;
        m33247a((String) null);
    }
}
