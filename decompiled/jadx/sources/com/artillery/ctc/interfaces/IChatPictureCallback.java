package com.artillery.ctc.interfaces;

import androidx.annotation.Keep;
import java.util.List;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes.dex */
@Keep
public interface IChatPictureCallback extends IChatFailCallback {
    void onSuccess(List<C20232n<String, String>> list);
}
