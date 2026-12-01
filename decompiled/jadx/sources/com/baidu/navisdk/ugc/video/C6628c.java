package com.baidu.navisdk.ugc.video;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.module.page.C5201a;
import com.baidu.navisdk.ugc.listener.InterfaceC6527c;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.util.common.C7265g0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.C7294v;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.video.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6628c implements InterfaceC6626a {

    /* JADX INFO: renamed from: h */
    private static boolean f31326h = true;

    /* JADX INFO: renamed from: i */
    private static final String f31327i = C7285q0.m38240j().m38245b() + "/ugcVideo";

    /* JADX INFO: renamed from: a */
    public String f31328a;

    /* JADX INFO: renamed from: b */
    public String f31329b;

    /* JADX INFO: renamed from: c */
    public int f31330c;

    /* JADX INFO: renamed from: d */
    private Bitmap f31331d;

    /* JADX INFO: renamed from: e */
    private a f31332e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6527c f31333f;

    /* JADX INFO: renamed from: g */
    private boolean f31334g;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.video.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo32102a(Bitmap bitmap);

        /* JADX INFO: renamed from: e */
        void mo32109e();

        /* JADX INFO: renamed from: f */
        void mo32111f();
    }

    public C6628c(boolean z10) {
        this.f31334g = z10;
    }

    /* JADX INFO: renamed from: b */
    private void m33313b() {
        Bitmap bitmap = this.f31331d;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                this.f31331d.recycle();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        if (!TextUtils.isEmpty(this.f31329b)) {
            try {
                C7294v.m38312a(this.f31329b);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        if (TextUtils.isEmpty(this.f31328a)) {
            return;
        }
        try {
            C7294v.m38312a(this.f31328a);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m33314c() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_RecordVideo", "focusAudio isComeFromNavigating: " + this.f31334g);
        }
        if (this.f31334g) {
            TTSPlayerControl.stopVoiceTTSOutput();
            TTSPlayerControl.pauseVoiceTTSOutput();
        }
        C6615f.f31298a.m33268b(C4665a.m20958c().m20959a());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m33315d() {
        return f31326h;
    }

    /* JADX INFO: renamed from: e */
    private void m33316e() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_RecordVideo", "releaseAudio isComeFromNavigating: " + this.f31334g);
        }
        if (this.f31334g) {
            TTSPlayerControl.resumeVoiceTTSOutput();
        }
        C6615f.f31298a.m33267a(C4665a.m20958c().m20959a());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00af  */
    @Override // com.baidu.navisdk.ugc.video.InterfaceC6626a
    /* JADX INFO: renamed from: a */
    public void mo33299a(int i10, Intent intent) {
        a aVar;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_RecordVideo", "onVideoRecordActivityResult :" + i10 + ", data:" + intent);
        }
        m33316e();
        boolean z10 = true;
        if (i10 == 0) {
            this.f31328a = intent.getStringExtra("path");
            intent.getIntExtra(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, 0);
            this.f31330c = intent.getIntExtra("time", 0);
            Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(this.f31328a, 1);
            this.f31331d = bitmapCreateVideoThumbnail;
            if (bitmapCreateVideoThumbnail != null) {
                try {
                    String str = f31327i;
                    boolean zM38091a = C7265g0.m38091a(bitmapCreateVideoThumbnail, str, "preview.jpg");
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("UgcModule_RecordVideo", "onVideoRecordActivityResult:" + zM38091a);
                    }
                    if (!zM38091a || this.f31332e == null) {
                        z10 = false;
                    } else {
                        this.f31329b = str + "/preview.jpg";
                        try {
                            this.f31332e.mo32102a(this.f31331d);
                        } catch (IOException e10) {
                            e = e10;
                            e.printStackTrace();
                            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
                            if (enumC7268i2.m38117c()) {
                                enumC7268i2.m38116c("UgcModule_RecordVideo", "onVideoRecordActivityResult IOException:" + e.toString());
                            }
                        }
                    }
                } catch (IOException e11) {
                    e = e11;
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!z10) {
                m33313b();
            }
        } else if (i10 == 1 && (aVar = this.f31332e) != null) {
            aVar.mo32109e();
        }
        EnumC7268i enumC7268i3 = EnumC7268i.UGC;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("UgcModule_RecordVideo", "onVideoRecordActivityResult: " + i10);
        }
        InterfaceC6527c interfaceC6527c = this.f31333f;
        if (interfaceC6527c != null) {
            interfaceC6527c.mo32105a(false);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m33322b(int i10, Intent intent) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_RecordVideo", "playVideoActivityResult resultCode:" + i10);
        }
        m33316e();
        if (i10 == 1000) {
            m33313b();
            a aVar = this.f31332e;
            if (aVar != null) {
                aVar.mo32111f();
            }
        }
        InterfaceC6527c interfaceC6527c = this.f31333f;
        if (interfaceC6527c != null) {
            interfaceC6527c.mo32105a(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33320a(a aVar) {
        this.f31332e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m33319a(InterfaceC6527c interfaceC6527c) {
        this.f31333f = interfaceC6527c;
    }

    @Override // com.baidu.navisdk.ugc.video.InterfaceC6626a
    /* JADX INFO: renamed from: a */
    public void mo33300a(Activity activity, int i10) {
        if (activity == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("UgcModule_RecordVideo", "start recordVideo activity is null");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38123e()) {
            enumC7268i2.m38128g("UgcModule_RecordVideo", "startRecordVideo requestCode:" + i10);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("requestCode", i10);
        if (C5201a.m24611b().m24614a(8, bundle, activity)) {
            m33314c();
            InterfaceC6527c interfaceC6527c = this.f31333f;
            if (interfaceC6527c != null) {
                interfaceC6527c.mo32105a(true);
            }
            if (this.f31334g) {
                AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
                InterfaceC4724i interfaceC4724iMo21247B = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21247B() : null;
                if (interfaceC4724iMo21247B != null) {
                    interfaceC4724iMo21247B.mo21296f(false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m33321a(int i10) {
        return i10 == 4106;
    }

    /* JADX INFO: renamed from: a */
    public void m33318a(Activity activity) {
        if (activity != null && !TextUtils.isEmpty(this.f31328a)) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("UgcModule_RecordVideo", "playLocalVideo videoPath:" + this.f31328a);
            }
            Bundle bundle = new Bundle();
            bundle.putString("path", this.f31328a);
            bundle.putBoolean("isPreview", true);
            bundle.putBoolean("enableDelete", true);
            bundle.putInt("requestCode", 4106);
            if (C5201a.m24611b().m24614a(9, bundle, activity)) {
                m33314c();
                InterfaceC6527c interfaceC6527c = this.f31333f;
                if (interfaceC6527c != null) {
                    interfaceC6527c.mo32105a(true);
                    return;
                }
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.UGC;
        if (enumC7268i2.m38117c()) {
            enumC7268i2.m38116c("UgcModule_RecordVideo", "start playLocalVideo activity is null or video path is null");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33317a() {
        m33316e();
        this.f31332e = null;
        this.f31333f = null;
    }
}
