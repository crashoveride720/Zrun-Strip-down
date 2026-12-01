package com.baidu.navisdk.ugc.video;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.page.C5201a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.ugc.listener.InterfaceC6527c;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.io.File;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.video.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6627b {

    /* JADX INFO: renamed from: a */
    private final LinkedList<String> f31320a = new LinkedList<>();

    /* JADX INFO: renamed from: b */
    private Context f31321b;

    /* JADX INFO: renamed from: c */
    private String f31322c;

    /* JADX INFO: renamed from: d */
    private int f31323d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6527c f31324e;

    /* JADX INFO: renamed from: f */
    private boolean f31325f;

    public C6627b(Context context, boolean z10) {
        this.f31323d = 5;
        this.f31325f = z10;
        this.f31321b = context;
        this.f31323d = m33306c();
        int iM38131a = C7269i0.m38129a(context).m38131a("ugc_video_size", 0);
        for (int i10 = 0; i10 < iM38131a; i10++) {
            String strM38134a = C7269i0.m38129a(context).m38134a("ugc_video_url" + i10, "");
            if (!TextUtils.isEmpty(strM38134a)) {
                this.f31320a.addFirst(strM38134a);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m33304b(int i10) {
        if (i10 == 1001) {
            if (this.f31320a.size() > this.f31323d) {
                String last = this.f31320a.getLast();
                if (!TextUtils.isEmpty(last)) {
                    try {
                        File file = new File(C4666b.m21035c(last, "ugcvideo"));
                        if (file.exists()) {
                            file.delete();
                            this.f31320a.removeLast();
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
            }
            this.f31320a.addFirst(this.f31322c);
        }
        if (this.f31324e != null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_PlayVideo", "processOnlineVideoResult: " + i10);
            }
            this.f31324e.mo32105a(false);
        }
    }

    /* JADX INFO: renamed from: c */
    private int m33306c() {
        return 5;
    }

    /* JADX INFO: renamed from: d */
    private void m33307d() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_PlayVideo", "releaseAudio isComeFromNavigating: " + this.f31325f);
        }
        if (this.f31325f) {
            TTSPlayerControl.resumeVoiceTTSOutput();
        }
        C6615f.f31298a.m33267a(C4665a.m20958c().m20959a());
    }

    /* JADX INFO: renamed from: a */
    public void m33310a(Activity activity, String str) {
        if (TextUtils.isEmpty(str) || activity == null) {
            TipTool.onCreateToastDialog(this.f31321b, "当前视频无法播放");
            return;
        }
        String strM21035c = C4666b.m21035c(str, "ugcvideo");
        if (TextUtils.isEmpty(strM21035c)) {
            m33301a(activity);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_PlayVideo", "playVideo url:" + str);
        }
        File file = new File(strM21035c);
        this.f31322c = str;
        if (!file.exists() && !this.f31320a.contains(str)) {
            m33301a(activity);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("path", strM21035c);
        bundle.putString("cacheDir", "ugcvideo");
        bundle.putInt("requestCode", 4106);
        if (C5201a.m24611b().m24614a(9, bundle, activity)) {
            m33303b();
            InterfaceC6527c interfaceC6527c = this.f31324e;
            if (interfaceC6527c != null) {
                interfaceC6527c.mo32105a(true);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m33305b(Activity activity) {
        if (activity == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_PlayVideo", "playOnlineVideoByUrl lastPlayedURl:" + this.f31322c);
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", this.f31322c);
        bundle.putString("cacheDir", "ugcvideo");
        bundle.putInt("requestCode", 4107);
        if (C5201a.m24611b().m24614a(9, bundle, activity)) {
            m33303b();
            InterfaceC6527c interfaceC6527c = this.f31324e;
            if (interfaceC6527c != null) {
                interfaceC6527c.mo32105a(true);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m33303b() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_PlayVideo", "focusAudio isComeFromNavigating: " + this.f31325f);
        }
        if (this.f31325f) {
            TTSPlayerControl.stopVoiceTTSOutput();
            TTSPlayerControl.pauseVoiceTTSOutput();
        }
        C6615f.f31298a.m33268b(C4665a.m20958c().m20959a());
    }

    /* JADX INFO: renamed from: a */
    public boolean m33312a(int i10) {
        return i10 == 4107 || i10 == 4106;
    }

    /* JADX INFO: renamed from: a */
    private void m33301a(Activity activity) {
        if (!C7257c0.m38017d(this.f31321b)) {
            if (this.f31324e != null) {
                EnumC7268i enumC7268i = EnumC7268i.UGC;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("UgcModule_PlayVideo", "playOnlineVideo isNetworkAvailable");
                }
                this.f31324e.mo32105a(false);
            }
            TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail_badwet));
            return;
        }
        m33305b(activity);
    }

    /* JADX INFO: renamed from: a */
    public void m33308a() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule_PlayVideo", "onDestroy");
        }
        m33307d();
        SharedPreferences.Editor editorEdit = C7269i0.m38129a(this.f31321b).m38133a().edit();
        int size = this.f31320a.size();
        editorEdit.putInt("ugc_video_size", size);
        for (int i10 = 0; i10 < size; i10++) {
            editorEdit.putString("ugc_video_url" + i10, this.f31320a.get(i10));
        }
        editorEdit.apply();
        this.f31324e = null;
        this.f31321b = null;
    }

    /* JADX INFO: renamed from: a */
    private void m33302a(Activity activity, int i10) {
        if (i10 == 1002) {
            m33301a(activity);
            return;
        }
        if (this.f31324e != null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_PlayVideo", "processLocalVideoResult: " + i10);
            }
            this.f31324e.mo32105a(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33309a(Activity activity, int i10, int i11, Intent intent) {
        m33307d();
        if (i10 == 4106) {
            m33302a(activity, i11);
        } else {
            if (i10 != 4107) {
                return;
            }
            m33304b(i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33311a(InterfaceC6527c interfaceC6527c) {
        this.f31324e = interfaceC6527c;
    }
}
