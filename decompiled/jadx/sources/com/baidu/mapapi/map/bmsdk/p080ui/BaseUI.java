package com.baidu.mapapi.map.bmsdk.p080ui;

import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseUI {

    /* JADX INFO: renamed from: a */
    private BmBaseUI f19173a;

    /* JADX INFO: renamed from: b */
    private String f19174b;
    protected onBaseUIListener listener;

    public interface onBaseUIListener {
        void onBaseUIRemove(BaseUI baseUI);

        void onBaseUIUpdate(BaseUI baseUI);
    }

    public BmBaseUI getBmBaseUI() {
        return this.f19173a;
    }

    public String getClickAction() {
        return this.f19174b;
    }

    public void remove() {
        onBaseUIListener onbaseuilistener = this.listener;
        if (onbaseuilistener != null) {
            onbaseuilistener.onBaseUIRemove(this);
        }
    }

    public void setClickAction(String str) {
        this.f19174b = str;
    }

    public void setListener(onBaseUIListener onbaseuilistener) {
        this.listener = onbaseuilistener;
    }
}
