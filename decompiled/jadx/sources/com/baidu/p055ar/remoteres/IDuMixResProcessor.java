package com.baidu.p055ar.remoteres;

import com.baidu.p055ar.DuMixController;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public interface IDuMixResProcessor {
    String getBusinessTag();

    boolean isLoaded();

    boolean isReady(File file, File file2);

    boolean load(DuMixController duMixController, File file, File file2);

    void setUseLocalLib();
}
