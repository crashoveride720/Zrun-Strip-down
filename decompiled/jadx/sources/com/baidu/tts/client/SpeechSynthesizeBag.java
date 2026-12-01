package com.baidu.tts.client;

import com.baidu.tts.EnumC8131x2;
import com.baidu.tts.tools.ResourceTools;

/* JADX INFO: loaded from: classes3.dex */
public class SpeechSynthesizeBag {

    /* JADX INFO: renamed from: a */
    public String f38575a;

    /* JADX INFO: renamed from: b */
    public String f38576b;

    public String getText() {
        return this.f38575a;
    }

    public String getUtteranceId() {
        return this.f38576b;
    }

    public int setText(String str) {
        EnumC8131x2 enumC8131x2IsTextValid = ResourceTools.isTextValid(str);
        if (enumC8131x2IsTextValid != null) {
            return enumC8131x2IsTextValid.f39418b;
        }
        this.f38575a = str;
        return 0;
    }

    public void setUtteranceId(String str) {
        this.f38576b = str;
    }
}
