package com.baidu.mapapi.tts;

import com.baidu.platform.comapi.wnplatform.tts.BaseTTSPlayer;
import com.baidu.platform.comapi.wnplatform.tts.InterfaceC7873a;

/* JADX INFO: loaded from: classes2.dex */
public class WNTTSManager {

    /* JADX INFO: renamed from: a */
    private static WNTTSManager f19702a;

    public interface IOnTTSPlayStateChangedListener {
        void onPlayEnd(String str);

        void onPlayError(int i10, String str);

        void onPlayStart();
    }

    public interface IWNOuterTTSPlayerCallback extends InterfaceC7873a {
        @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7873a
        int getTTSState();

        @Override // com.baidu.platform.comapi.wnplatform.tts.InterfaceC7873a
        int playTTSText(String str, int i10, int i11);
    }

    public static WNTTSManager getInstance() {
        if (f19702a == null) {
            f19702a = new WNTTSManager();
        }
        return f19702a;
    }

    public void initTTS(WNTTsInitConfig wNTTsInitConfig) {
        if (wNTTsInitConfig == null) {
            return;
        }
        BaseTTSPlayer.m42406a(wNTTsInitConfig, (IWNOuterTTSPlayerCallback) null);
    }

    public void removeOutTTSPlayerListener(IWNOuterTTSPlayerCallback iWNOuterTTSPlayerCallback) {
        BaseTTSPlayer.m42405a(iWNOuterTTSPlayerCallback);
    }

    public void setOnTTSStateChangedListener(IOnTTSPlayStateChangedListener iOnTTSPlayStateChangedListener) {
        if (iOnTTSPlayStateChangedListener == null) {
            return;
        }
        BaseTTSPlayer.m42404a(iOnTTSPlayStateChangedListener);
    }

    public void initTTS(IWNOuterTTSPlayerCallback iWNOuterTTSPlayerCallback) {
        BaseTTSPlayer.m42406a((WNTTsInitConfig) null, iWNOuterTTSPlayerCallback);
    }
}
