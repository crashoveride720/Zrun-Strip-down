package dj;

import android.content.Context;
import android.media.SoundPool;
import com.luck.picture.lib.R$raw;

/* JADX INFO: renamed from: dj.p */
/* JADX INFO: loaded from: classes2.dex */
public class C13130p {

    /* JADX INFO: renamed from: c */
    public static C13130p f73823c;

    /* JADX INFO: renamed from: a */
    public SoundPool f73824a;

    /* JADX INFO: renamed from: b */
    public int f73825b;

    /* JADX INFO: renamed from: a */
    public static C13130p m70582a() {
        if (f73823c == null) {
            synchronized (C13130p.class) {
                try {
                    if (f73823c == null) {
                        f73823c = new C13130p();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f73823c;
    }

    /* JADX INFO: renamed from: b */
    public void m70583b(Context context) {
        m70584c(context);
    }

    /* JADX INFO: renamed from: c */
    public final void m70584c(Context context) {
        if (this.f73824a == null) {
            SoundPool soundPool = new SoundPool(1, 4, 0);
            this.f73824a = soundPool;
            this.f73825b = soundPool.load(context.getApplicationContext(), R$raw.picture_music, 1);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m70585d() {
        SoundPool soundPool = this.f73824a;
        if (soundPool != null) {
            soundPool.play(this.f73825b, 0.1f, 0.5f, 0, 1, 1.0f);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m70586e() {
        try {
            SoundPool soundPool = this.f73824a;
            if (soundPool != null) {
                soundPool.release();
                this.f73824a = null;
            }
            f73823c = null;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
