package com.baidu.navisdk.adapter;

import com.baidu.navcore.tts.BaseTTSPlayer;
import com.baidu.navisdk.adapter.struct.BNTTsInitConfig;
import com.baidu.navisdk.comapi.tts.C4621c;
import com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener;

/* JADX INFO: loaded from: classes2.dex */
public interface IBNTTSManager {

    public static abstract class IBNOuterTTSPlayerCallback implements IBNTTSPlayerListener {
        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public int cancelAudio() {
            return 0;
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public int getCurrentVolume() {
            return 0;
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public boolean hasInitialized() {
            return BaseTTSPlayer.m18755j().m18763b() == 2;
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public void initTTSPlayer() {
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public void pauseTTS() {
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public void phoneCalling() {
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public void phoneHangUp() {
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public int playAudio(String str, IBNTTSPlayerListener.InterfaceC4611a interfaceC4611a) {
            return 0;
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public int playTTSText(int i10, String str, String str2, int i11, String str3, String str4, boolean z10) {
            if (BaseTTSPlayer.m18755j().m18766e()) {
                str = str.replaceAll("[(（]\\w+[））]", "");
            }
            return playTTSText(str, str2, i11, str3);
        }

        public abstract int playTTSText(String str, String str2, int i10, String str3);

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public int playXDTTSText(int i10, String str, String str2, int i11, String str3, String str4) {
            return 0;
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public void releaseTTSPlayer() {
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public void resumeTTS() {
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public void setEnableTimeOut(boolean z10) {
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public void setTTSVolume(int i10) {
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public void stopTTS() {
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public int playXDTTSText(C4621c c4621c) {
            return 0;
        }

        @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
        public int playTTSText(C4621c c4621c) {
            String strM20717d = c4621c.m20717d();
            String strM20714c = c4621c.m20714c();
            boolean zM20709a = c4621c.m20709a();
            return playTTSText(strM20717d, strM20714c, zM20709a ? 1 : 0, c4621c.m20719e());
        }
    }

    public interface IOnTTSPlayStateChangedListener {
        void onPlayEnd(String str);

        void onPlayError(int i10, String str);

        void onPlayStart();
    }

    void initTTS(IBNOuterTTSPlayerCallback iBNOuterTTSPlayerCallback);

    void initTTS(BNTTsInitConfig bNTTsInitConfig);

    void setOnTTSStateChangedListener(IOnTTSPlayStateChangedListener iOnTTSPlayStateChangedListener);

    void setRemovePolyphonicPinyin(boolean z10);
}
