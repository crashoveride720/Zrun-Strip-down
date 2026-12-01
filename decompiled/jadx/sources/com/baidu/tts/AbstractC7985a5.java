package com.baidu.tts;

import java.io.Serializable;

/* JADX INFO: renamed from: com.baidu.tts.a5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7985a5 implements Cloneable, Serializable {
    /* JADX INFO: renamed from: a */
    public Object m42844a() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
