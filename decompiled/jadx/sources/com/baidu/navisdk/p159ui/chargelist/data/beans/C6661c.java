package com.baidu.navisdk.p159ui.chargelist.data.beans;

import com.baidu.navisdk.model.datastruct.AbstractC4903i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.data.beans.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C6661c extends AbstractC4903i {

    /* JADX INFO: renamed from: h */
    private final int f31491h;

    /* JADX INFO: renamed from: i */
    private final int f31492i;

    /* JADX INFO: renamed from: j */
    private final int f31493j;

    /* JADX INFO: renamed from: k */
    private boolean f31494k;

    public C6661c(int i10, int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append('_');
        sb2.append(i12);
        super(sb2.toString(), i10, 4, 3, i11, -1);
        this.f31491h = i10;
        this.f31492i = i11;
        this.f31493j = i12;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: a */
    public int mo22360a() {
        return this.f31492i;
    }

    /* JADX INFO: renamed from: b */
    public final void m33551b(boolean z10) {
        this.f31494k = z10;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    /* JADX INFO: renamed from: c */
    public int mo22363c() {
        return this.f31491h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6661c)) {
            return false;
        }
        C6661c c6661c = (C6661c) obj;
        return mo22363c() == c6661c.mo22363c() && this.f31493j == c6661c.f31493j && this.f31494k == c6661c.f31494k;
    }

    /* JADX INFO: renamed from: h */
    public final String m33552h() {
        if (this.f31494k) {
            return "收起";
        }
        return this.f31493j + "个备选充电站";
    }

    public int hashCode() {
        return (((mo22363c() * 31) + this.f31493j) * 31) + Boolean.hashCode(this.f31494k);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m33553i() {
        return this.f31494k;
    }

    @Override // com.baidu.navisdk.model.datastruct.AbstractC4903i
    public String toString() {
        return "MoreWrapper(" + super.toString() + ", groupIndex=" + mo22363c() + ", backgroundType=" + mo22360a() + ", backupCsCount=" + this.f31493j + ", isExpanded=" + this.f31494k + ')';
    }
}
