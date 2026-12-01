package com.baidu.navisdk.p159ui.widget.debug;

/* JADX INFO: loaded from: classes3.dex */
public class DebugModeMessageSerBean implements Cloneable {
    public boolean flag = false;
    public String key;
    public int type;
    public String value;

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public DebugModeMessageSerBean m99657clone() {
        try {
            return (DebugModeMessageSerBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
