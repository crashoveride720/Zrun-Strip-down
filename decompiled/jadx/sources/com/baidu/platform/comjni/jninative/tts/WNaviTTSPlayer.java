package com.baidu.platform.comjni.jninative.tts;

import com.baidu.platform.comapi.wnplatform.tts.InterfaceC7873a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class WNaviTTSPlayer {
    private static boolean bStopVoiceOutput = false;
    private static List<InterfaceC7873a> mTtsPlayerListListener;
    private static InterfaceC7873a mTtsPlayerListener;

    public static void addOutTTSPlayerListener(InterfaceC7873a interfaceC7873a) {
        if (interfaceC7873a != null) {
            if (mTtsPlayerListListener == null) {
                mTtsPlayerListListener = new ArrayList();
            }
            if (mTtsPlayerListListener.contains(interfaceC7873a)) {
                return;
            }
            mTtsPlayerListListener.add(interfaceC7873a);
        }
    }

    public static int getTTSState() {
        List<InterfaceC7873a> list;
        List<InterfaceC7873a> list2 = mTtsPlayerListListener;
        if (list2 != null && list2.size() > 0 && (list = mTtsPlayerListListener) != null && list.size() > 0) {
            for (int i10 = 0; i10 < mTtsPlayerListListener.size(); i10++) {
                if (mTtsPlayerListListener.get(i10) != null) {
                    mTtsPlayerListListener.get(i10).getTTSState();
                }
            }
        }
        InterfaceC7873a interfaceC7873a = mTtsPlayerListener;
        if (interfaceC7873a == null) {
            return 0;
        }
        return interfaceC7873a.getTTSState();
    }

    public static void pauseVoiceTTSOutput() {
        bStopVoiceOutput = true;
    }

    public static int playTTSText(String str, int i10, int i11, int i12) {
        List<InterfaceC7873a> list;
        List<InterfaceC7873a> list2 = mTtsPlayerListListener;
        if (list2 != null && list2.size() > 0 && !bStopVoiceOutput && (list = mTtsPlayerListListener) != null && list.size() > 0) {
            for (int i13 = 0; i13 < mTtsPlayerListListener.size(); i13++) {
                if (mTtsPlayerListListener.get(i13) != null) {
                    mTtsPlayerListListener.get(i13).playTTSText(str, i10, i11);
                }
            }
        }
        InterfaceC7873a interfaceC7873a = mTtsPlayerListener;
        if (interfaceC7873a == null || bStopVoiceOutput) {
            return 0;
        }
        return interfaceC7873a.playTTSText(str, i10, i11);
    }

    public static void removeOutTTSPlayerListener(InterfaceC7873a interfaceC7873a) {
        List<InterfaceC7873a> list = mTtsPlayerListListener;
        if (list == null || list.size() <= 0) {
            return;
        }
        mTtsPlayerListListener.remove(interfaceC7873a);
    }

    public static void resumeVoiceTTSOutput() {
        bStopVoiceOutput = false;
    }

    public static void setTTSPlayerListener(InterfaceC7873a interfaceC7873a) {
        mTtsPlayerListener = interfaceC7873a;
    }
}
