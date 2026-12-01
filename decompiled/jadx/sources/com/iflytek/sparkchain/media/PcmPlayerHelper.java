package com.iflytek.sparkchain.media;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.iflytek.sparkchain.core.media.player.PcmPlayer;
import com.iflytek.sparkchain.media.player.C10791b;
import com.iflytek.sparkchain.media.player.InterfaceC10792c;
import com.iflytek.sparkchain.media.record.C10796a;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class PcmPlayerHelper implements MediaPlayerHelper, PcmPlayerWriter {
    private Context mContext;
    private C10791b mPlayer = null;
    private C10796a mBuffer = null;
    private AtomicBoolean isInit = new AtomicBoolean(false);
    private AtomicInteger totalPercent = new AtomicInteger(100);

    public static class Holder {
        private static PcmPlayerHelper instance = new PcmPlayerHelper();

        private Holder() {
        }
    }

    private void doInitPlayer(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        if (this.mPlayer == null) {
            this.mPlayer = new C10791b(applicationContext, 3, true, false, false);
        }
        this.isInit.set(true);
    }

    public static PcmPlayerHelper getInst() {
        return Holder.instance;
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void init(Context context, InterfaceC10792c interfaceC10792c) {
        doInitPlayer(context);
        this.mPlayer.setListener(interfaceC10792c);
    }

    @Deprecated
    public void initPlayer(Context context) {
        doInitPlayer(context);
    }

    public boolean isInit() {
        return this.isInit.get();
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public boolean isPlaying() {
        C10791b c10791b = this.mPlayer;
        return c10791b != null && c10791b.getState() == 2;
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void pause() {
        C10791b c10791b = this.mPlayer;
        if (c10791b != null) {
            c10791b.pause();
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void play() {
        C10791b c10791b = this.mPlayer;
        if (c10791b == null) {
            return;
        }
        if (c10791b.getState() == 2 || this.mPlayer.getState() == 3) {
            this.mPlayer.stop();
            SystemClock.sleep(200L);
        }
        try {
            this.mPlayer.play(this.mBuffer);
        } catch (IllegalThreadStateException e10) {
            Log.w("AEE", "play:" + e10.toString());
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void release() {
        this.mContext = null;
        C10791b c10791b = this.mPlayer;
        if (c10791b != null) {
            c10791b.stop();
            this.mPlayer.release();
        }
        this.mPlayer = null;
        this.mBuffer = null;
        this.isInit.set(false);
    }

    public void resetBuffer(int i10) {
        if (this.mPlayer == null) {
            return;
        }
        C10796a c10796a = this.mBuffer;
        if (c10796a == null) {
            this.mBuffer = new C10796a(this.mContext, 16000, i10 <= 0 ? 1 : i10, null, 100);
        } else {
            c10796a.reset(this.mContext, 16000, i10 <= 0 ? 1 : i10, null, 100);
            this.mBuffer.deleteFile();
        }
    }

    public void resetPercent(int i10) {
        if (this.isInit.get()) {
            this.totalPercent.set(i10);
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void resume() {
        C10791b c10791b = this.mPlayer;
        if (c10791b != null) {
            c10791b.resume();
        }
    }

    public void setLocalDataSize(int i10) {
        resetBuffer(1);
        this.mBuffer.setMaxFileSize(i10);
    }

    @Deprecated
    public synchronized int startPlay(PcmPlayer.PcmPlayerListener pcmPlayerListener) {
        C10791b c10791b = this.mPlayer;
        if (c10791b == null) {
            return -1;
        }
        c10791b.setListener(pcmPlayerListener);
        play();
        return 0;
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void stop() {
        C10791b c10791b = this.mPlayer;
        if (c10791b != null) {
            c10791b.stop();
        }
        resetBuffer(0);
    }

    @Override // com.iflytek.sparkchain.media.PcmPlayerWriter
    public boolean write(byte[] bArr, int i10, int i11) {
        if (this.mBuffer == null) {
            return false;
        }
        ArrayList<byte[]> arrayList = new ArrayList<>();
        arrayList.add(bArr);
        return this.mBuffer.writeStream(arrayList, this.totalPercent.get(), i10, i11);
    }

    public boolean write(ArrayList<byte[]> arrayList, int i10, int i11) {
        C10796a c10796a = this.mBuffer;
        if (c10796a == null) {
            return false;
        }
        return c10796a.writeStream(arrayList, this.totalPercent.get(), i10, i11);
    }
}
