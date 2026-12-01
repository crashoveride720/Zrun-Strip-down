package com.iflytek.sparkchain.core;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public interface EmbeddingOutput {
    int getErrCode();

    String getErrMsg();

    String getRaw();

    ArrayList<Float> getResultArray();

    String getSid();
}
