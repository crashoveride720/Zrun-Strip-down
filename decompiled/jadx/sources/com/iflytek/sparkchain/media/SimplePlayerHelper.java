package com.iflytek.sparkchain.media;

import android.content.Context;
import com.iflytek.sparkchain.media.player.C10790a;
import com.iflytek.sparkchain.media.player.InterfaceC10792c;
import com.iflytek.sparkchain.media.player.SimplePlayer;
import com.iflytek.sparkchain.media.speech.SpeechError;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class SimplePlayerHelper implements MediaPlayerHelper, SimplePlayerWriter {
    private SimplePlayer simplePlayer = null;

    public static class Holder {
        private static final SimplePlayerHelper instance = new SimplePlayerHelper();

        private Holder() {
        }
    }

    private C10790a getAudioParam() {
        C10790a c10790a = new C10790a();
        c10790a.f64175a = 16000;
        c10790a.f64176b = 2;
        c10790a.f64177c = 2;
        return c10790a;
    }

    public static SimplePlayerHelper getInst() {
        return Holder.instance;
    }

    private byte[] getPCMData(String str) {
        File file = new File(str);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[(int) file.length()];
            try {
                fileInputStream.read(bArr);
                return bArr;
            } catch (IOException e10) {
                e10.printStackTrace();
                return null;
            }
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void init(Context context, InterfaceC10792c interfaceC10792c) {
        SimplePlayer simplePlayer = this.simplePlayer;
        if (simplePlayer != null) {
            simplePlayer.stop();
            this.simplePlayer = null;
        }
        this.simplePlayer = new SimplePlayer(interfaceC10792c);
        this.simplePlayer.setAudioParam(getAudioParam());
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public boolean isPlaying() {
        return false;
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void pause() {
        SimplePlayer simplePlayer = this.simplePlayer;
        if (simplePlayer != null) {
            simplePlayer.pause();
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void play() {
        SimplePlayer simplePlayer = this.simplePlayer;
        if (simplePlayer != null) {
            simplePlayer.play();
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void release() {
        SimplePlayer simplePlayer = this.simplePlayer;
        if (simplePlayer != null) {
            simplePlayer.release();
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void resume() {
        SimplePlayer simplePlayer = this.simplePlayer;
        if (simplePlayer != null) {
            simplePlayer.resume();
        }
    }

    @Override // com.iflytek.sparkchain.media.MediaPlayerHelper
    public void stop() {
        SimplePlayer simplePlayer = this.simplePlayer;
        if (simplePlayer != null) {
            simplePlayer.stop();
        }
    }

    @Override // com.iflytek.sparkchain.media.SimplePlayerWriter
    public boolean write(byte[] bArr) {
        this.simplePlayer.setDataSource(bArr);
        this.simplePlayer.prepare();
        return true;
    }

    @Override // com.iflytek.sparkchain.media.SimplePlayerWriter
    public boolean write(String str) {
        return write(getPCMData(str));
    }

    @Deprecated
    public void init(String str, SimplePlayer.PlayerListener playerListener) {
        init(getPCMData(str), playerListener);
    }

    @Deprecated
    public void init(byte[] bArr, final SimplePlayer.PlayerListener playerListener) {
        init((Context) null, new InterfaceC10792c() { // from class: com.iflytek.sparkchain.media.SimplePlayerHelper.1
            @Override // com.iflytek.sparkchain.media.player.InterfaceC10792c
            public void onError(SpeechError speechError) {
                playerListener.onError(speechError.getErrorCode());
            }

            public void onFinish() {
                playerListener.onCompleted();
            }

            @Override // com.iflytek.sparkchain.media.player.InterfaceC10792c
            public void onPause() {
                playerListener.onPause();
            }

            @Override // com.iflytek.sparkchain.media.player.InterfaceC10792c
            public void onPercent(int i10, int i11, int i12) {
            }

            @Override // com.iflytek.sparkchain.media.player.InterfaceC10792c
            public void onResume() {
            }

            public void onStart() {
                playerListener.onStart();
            }

            @Override // com.iflytek.sparkchain.media.player.InterfaceC10792c
            public void onStop() {
                playerListener.onStop();
            }
        });
        write(bArr);
    }
}
