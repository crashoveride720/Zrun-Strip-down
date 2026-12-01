package com.iflytek.sparkchain.core.media.player;

import android.content.Context;
import com.iflytek.sparkchain.core.media.speech.SpeechError;
import com.iflytek.sparkchain.media.player.C10791b;
import com.iflytek.sparkchain.media.record.C10796a;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class PcmPlayer extends C10791b {

    public interface PcmPlayerListener {
        void onError(SpeechError speechError);

        void onPaused();

        void onPercent(int i10, int i11, int i12);

        void onResume();

        void onStoped();
    }

    public PcmPlayer(Context context) {
        super(context);
    }

    public boolean play(C10796a c10796a, PcmPlayerListener pcmPlayerListener) {
        setListener(pcmPlayerListener);
        return play(c10796a);
    }

    public boolean rePlay(C10796a c10796a, PcmPlayerListener pcmPlayerListener) {
        super.setState(0);
        return play(c10796a, pcmPlayerListener);
    }

    public PcmPlayer(Context context, int i10, boolean z10, boolean z11, boolean z12) {
        super(context, i10, z10, z11, z12);
    }
}
