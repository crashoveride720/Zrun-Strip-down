package com.artillery.ctc.interfaces;

import androidx.annotation.Keep;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface TTSListener {
    void CloudTTSError(String str, int i10);

    void CloudTTSSuccess(byte[] bArr);

    void CloudTranslateSuccess(JSONObject jSONObject);
}
