package com.baidu.platform.comapi.wnplatform.p223p;

import android.media.MediaPlayer;
import android.text.TextUtils;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.tts.C7875c;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.l */
/* JADX INFO: loaded from: classes3.dex */
public class C7861l {

    /* JADX INFO: renamed from: a */
    private static C7861l f38275a;

    /* JADX INFO: renamed from: b */
    private MediaPlayer f38276b = null;

    /* JADX INFO: renamed from: c */
    private boolean f38277c = false;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.l$a */
    public class a implements MediaPlayer.OnCompletionListener {
        public a() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            C7875c.m42409a().m42410a(false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.l$b */
    public class b implements MediaPlayer.OnCompletionListener {
        public b() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            C7861l.this.f38277c = false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.l$c */
    public class c implements MediaPlayer.OnCompletionListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            C7861l.this.f38277c = false;
        }
    }

    private C7861l() {
    }

    /* JADX INFO: renamed from: d */
    private void m42355d() {
        MediaPlayer mediaPlayer = this.f38276b;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.f38276b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m42356a(String str) {
        C7799a.m42017b("WN player play-->" + str);
        if (!TextUtils.isEmpty(str)) {
            m42355d();
            m42354c();
            try {
                C7875c.m42409a().m42410a(true);
                if (C7699b.m41013m().m41092e() != null) {
                    this.f38276b.setDataSource(str);
                    this.f38276b.prepare();
                    this.f38276b.start();
                    this.f38276b.setOnCompletionListener(new a());
                    return true;
                }
            } catch (Exception unused) {
                C7875c.m42409a().m42410a(false);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m42357b(String str) {
        C7799a.m42019c("yang12", "WN player playEnd-->" + str);
        m42355d();
        m42354c();
        try {
            this.f38277c = true;
            if (C7699b.m41013m().m41092e() != null) {
                this.f38276b.setDataSource(str);
                this.f38276b.prepare();
                this.f38276b.start();
                this.f38276b.setOnCompletionListener(new c());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m42359c(String str) {
        C7799a.m42019c("yang12", "WN player playStart-->" + str);
        m42355d();
        m42354c();
        try {
            this.f38277c = true;
            if (C7699b.m41013m().m41092e() != null) {
                this.f38276b.setDataSource(str);
                this.f38276b.prepare();
                this.f38276b.start();
                this.f38276b.setOnCompletionListener(new b());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m42354c() {
        if (this.f38276b == null) {
            this.f38276b = new MediaPlayer();
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m42358b() {
        return this.f38277c;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C7861l m42352a() {
        try {
            if (f38275a == null) {
                f38275a = new C7861l();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38275a;
    }
}
