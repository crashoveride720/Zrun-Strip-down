package com.iflytek.sparkchain.media.player;

import android.media.AudioTrack;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class SimplePlayer {
    private static final int MIN_SLEEP = 5;
    public static final int STATE_MSG_ID = 16;
    private static final String TAG = "AudioPlayer";
    private InterfaceC10792c listener;
    private C10790a mAudioParam;
    private AudioTrack mAudioTrack;
    private byte[] mData;
    private PlayAudioThread mPlayAudioThread;
    private PlayerListener oldListener;
    private boolean mBReady = false;
    private Object mSyncObj = this;
    private boolean mThreadExitFlag = false;
    private int mPrimePlaySize = 0;
    private int mPlayOffset = 0;
    private int mPlayState = 0;

    public class PlayAudioThread extends Thread {
        private PlayAudioThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                try {
                    SimplePlayer.this.oldListener.onStart();
                    synchronized (SimplePlayer.this.mSyncObj) {
                        try {
                            if (SimplePlayer.this.mPlayState != 0 && SimplePlayer.this.mPlayState != 3) {
                                SimplePlayer.this.mPlayState = 2;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    while (true) {
                        boolean z10 = SimplePlayer.this.mThreadExitFlag;
                        SimplePlayer simplePlayer = SimplePlayer.this;
                        if (z10) {
                            simplePlayer.oldListener.onStop();
                            break;
                        }
                        int i10 = simplePlayer.mPlayState;
                        SimplePlayer simplePlayer2 = SimplePlayer.this;
                        if (i10 == 3) {
                            simplePlayer2.oldListener.onPause();
                            SimplePlayer.this.mAudioTrack.pause();
                        } else if (simplePlayer2.mPlayState == 2) {
                            SimplePlayer.this.mAudioTrack.play();
                        }
                        SimplePlayer.this.mAudioTrack.write(SimplePlayer.this.mData, SimplePlayer.this.mPlayOffset, SimplePlayer.this.mPrimePlaySize);
                        SimplePlayer simplePlayer3 = SimplePlayer.this;
                        SimplePlayer.access$712(simplePlayer3, simplePlayer3.mPrimePlaySize);
                        if (SimplePlayer.this.mPlayOffset >= SimplePlayer.this.mData.length) {
                            SimplePlayer.this.onPlayComplete();
                            break;
                        }
                    }
                    synchronized (SimplePlayer.this.mSyncObj) {
                        SimplePlayer.this.mPlayState = 1;
                    }
                    if (SimplePlayer.this.mAudioTrack == null) {
                        return;
                    }
                } catch (Throwable th3) {
                    synchronized (SimplePlayer.this.mSyncObj) {
                        SimplePlayer.this.mPlayState = 1;
                        if (SimplePlayer.this.mAudioTrack != null) {
                            SimplePlayer.this.mAudioTrack.release();
                            SimplePlayer.this.mAudioTrack = null;
                        }
                        throw th3;
                    }
                }
            } catch (Exception e10) {
                Log.e(SimplePlayer.TAG, "play media failed:" + e10);
                synchronized (SimplePlayer.this.mSyncObj) {
                    SimplePlayer.this.mPlayState = 1;
                    if (SimplePlayer.this.mAudioTrack == null) {
                        return;
                    }
                }
            }
            SimplePlayer.this.mAudioTrack.release();
            SimplePlayer.this.mAudioTrack = null;
        }
    }

    @Deprecated
    public interface PlayerListener {
        void onCompleted();

        void onError(int i10);

        void onPause();

        void onStart();

        void onStop();
    }

    public SimplePlayer(InterfaceC10792c interfaceC10792c, C10790a c10790a) {
        setListener(interfaceC10792c);
        setAudioParam(c10790a);
    }

    public static /* synthetic */ int access$712(SimplePlayer simplePlayer, int i10) {
        int i11 = simplePlayer.mPlayOffset + i10;
        simplePlayer.mPlayOffset = i11;
        return i11;
    }

    private void createAudioTrack() throws Exception {
        C10790a c10790a = this.mAudioParam;
        int minBufferSize = AudioTrack.getMinBufferSize(c10790a.f64175a, c10790a.f64176b, c10790a.f64177c);
        this.mPrimePlaySize = minBufferSize * 2;
        C10790a c10790a2 = this.mAudioParam;
        this.mAudioTrack = new AudioTrack(3, c10790a2.f64175a, c10790a2.f64176b, c10790a2.f64177c, minBufferSize, 1);
    }

    private void releaseAudioTrack() {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            audioTrack.stop();
            this.mAudioTrack.release();
            this.mAudioTrack = null;
        }
    }

    private boolean setPlayState(int i10) {
        synchronized (this.mSyncObj) {
            this.mPlayState = i10;
        }
        return true;
    }

    private void startThread() {
        if (this.mPlayAudioThread == null) {
            this.mThreadExitFlag = false;
            PlayAudioThread playAudioThread = new PlayAudioThread();
            this.mPlayAudioThread = playAudioThread;
            playAudioThread.start();
        }
    }

    private void stopThread() {
        if (this.mPlayAudioThread != null) {
            this.mThreadExitFlag = true;
            this.mPlayAudioThread = null;
        }
    }

    public void onPlayComplete() {
        this.mPlayAudioThread = null;
        if (this.mPlayState != 3) {
            setPlayState(1);
            PlayerListener playerListener = this.oldListener;
            if (playerListener != null) {
                playerListener.onCompleted();
            }
        }
    }

    public boolean pause() {
        if (!this.mBReady) {
            return false;
        }
        if (this.mPlayState != 2) {
            return true;
        }
        setPlayState(3);
        stopThread();
        return true;
    }

    public boolean play() {
        if (!this.mBReady) {
            return false;
        }
        int i10 = this.mPlayState;
        if (i10 != 1) {
            if (i10 == 3) {
            }
            return true;
        }
        this.mPlayOffset = 0;
        setPlayState(2);
        startThread();
        return true;
    }

    public boolean prepare() {
        if (this.mData != null && this.mAudioParam != null) {
            if (this.mBReady) {
                return true;
            }
            try {
                createAudioTrack();
                this.mBReady = true;
                setPlayState(1);
                return true;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return false;
    }

    public boolean release() {
        stop();
        releaseAudioTrack();
        this.mBReady = false;
        setPlayState(0);
        return true;
    }

    public boolean resume() {
        return true;
    }

    public void setAudioParam(C10790a c10790a) {
        this.mAudioParam = c10790a;
    }

    public void setDataSource(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        this.mData = bArr;
    }

    public void setListener(PlayerListener playerListener) {
        this.oldListener = playerListener;
    }

    public boolean stop() {
        if (!this.mBReady) {
            return false;
        }
        setPlayState(1);
        stopThread();
        return true;
    }

    public void setListener(InterfaceC10792c interfaceC10792c) {
        this.listener = interfaceC10792c;
    }

    @Deprecated
    public SimplePlayer(PlayerListener playerListener, C10790a c10790a) {
        this.oldListener = playerListener;
        setAudioParam(c10790a);
    }

    public SimplePlayer(InterfaceC10792c interfaceC10792c) {
        setListener(interfaceC10792c);
    }

    @Deprecated
    public SimplePlayer(PlayerListener playerListener) {
        this.oldListener = playerListener;
    }
}
