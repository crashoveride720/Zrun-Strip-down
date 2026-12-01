package com.baidu.platform.comapi.bmsdk.p173ui;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BmGroupUI extends BmBaseUI {

    /* JADX INFO: renamed from: g */
    private ArrayList<BmBaseUI> f36673g;

    private BmGroupUI() {
        super(32, 0L);
        this.f36673g = new ArrayList<>();
    }

    private static native boolean nativeAddView(long j10, long j11, int i10);

    private static native boolean nativeRemoveAllViews(long j10);

    /* JADX INFO: renamed from: a */
    public boolean m40593a(BmBaseUI bmBaseUI, int i10) {
        if (bmBaseUI == null) {
            return false;
        }
        if (i10 < 0 || i10 >= this.f36673g.size()) {
            this.f36673g.add(bmBaseUI);
        } else {
            this.f36673g.add(i10, bmBaseUI);
        }
        return nativeAddView(getNativeInstance(), bmBaseUI.getNativeInstance(), i10);
    }

    public BmGroupUI(int i10, long j10) {
        super(i10, j10);
        this.f36673g = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    public boolean m40592a(BmBaseUI bmBaseUI) {
        return m40593a(bmBaseUI, -1);
    }

    @Override // com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI
    /* JADX INFO: renamed from: a */
    public BmBaseUI mo40576a(long j10) {
        if (this.nativeInstance == j10) {
            return this;
        }
        Iterator<BmBaseUI> it = this.f36673g.iterator();
        while (it.hasNext()) {
            BmBaseUI bmBaseUIMo40576a = it.next().mo40576a(j10);
            if (bmBaseUIMo40576a != null) {
                return bmBaseUIMo40576a;
            }
        }
        return null;
    }
}
