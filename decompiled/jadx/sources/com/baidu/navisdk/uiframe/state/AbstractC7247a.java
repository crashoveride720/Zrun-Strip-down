package com.baidu.navisdk.uiframe.state;

import android.animation.Animator;
import android.os.Message;
import com.baidu.navisdk.framework.statemachine.C4777b;
import com.baidu.navisdk.framework.statemachine.C4778c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.uiframe.state.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7247a extends C4778c {

    /* JADX INFO: renamed from: a */
    protected final UiStateFrame f34666a;

    /* JADX INFO: renamed from: b */
    protected final AbstractC7248b f34667b;

    /* JADX INFO: renamed from: c */
    private boolean f34668c = false;

    public AbstractC7247a(UiStateFrame uiStateFrame) {
        this.f34666a = uiStateFrame;
        this.f34667b = (AbstractC7248b) uiStateFrame.mo26138d();
    }

    @Override // com.baidu.navisdk.framework.statemachine.C4778c
    /* JADX INFO: renamed from: a */
    public List<Animator> mo21421a(C4778c c4778c, C4778c c4778c2, long j10, C4777b c4777b) {
        if (!this.f34668c) {
            this.f34666a.m37908a(mo21420a());
            this.f34668c = true;
        }
        List<Animator> listM37928a = this.f34666a.m37928a(c4778c, c4778c2, this, j10, c4777b);
        List<Animator> listM37958c = m37958c(c4778c, c4778c2, j10, c4777b);
        if (listM37928a == null && listM37958c == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (listM37928a != null) {
            arrayList.addAll(listM37928a);
        }
        if (listM37958c != null) {
            arrayList.addAll(listM37958c);
        }
        return arrayList;
    }

    @Override // com.baidu.navisdk.framework.statemachine.C4778c
    /* JADX INFO: renamed from: b */
    public List<Animator> mo21425b(C4778c c4778c, C4778c c4778c2, long j10, C4777b c4777b) {
        List<Animator> listM37932b = this.f34666a.m37932b(c4778c, c4778c2, this, j10, c4777b);
        List<Animator> listM37959d = m37959d(c4778c, c4778c2, j10, c4777b);
        if (listM37932b == null && listM37959d == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (listM37932b != null) {
            arrayList.addAll(listM37932b);
        }
        if (listM37959d != null) {
            arrayList.addAll(listM37959d);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public List<Animator> m37958c(C4778c c4778c, C4778c c4778c2, long j10, C4777b c4777b) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo28881d();

    /* JADX INFO: renamed from: d */
    public List<Animator> m37959d(C4778c c4778c, C4778c c4778c2, long j10, C4777b c4777b) {
        return null;
    }

    public String toString() {
        return mo21420a();
    }

    /* JADX INFO: renamed from: c */
    public void mo28879c(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
    }

    /* JADX INFO: renamed from: d */
    public void mo28880d(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
    }

    @Override // com.baidu.navisdk.framework.statemachine.C4778c
    /* JADX INFO: renamed from: b */
    public void mo21428b(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
        super.mo21428b(c4778c, c4778c2, c4777b);
        mo28880d(c4778c, c4778c2, c4777b);
        this.f34666a.m37934b(c4778c, c4778c2, this, c4777b);
    }

    @Override // com.baidu.navisdk.framework.statemachine.C4778c
    /* JADX INFO: renamed from: a */
    public void mo21423a(C4778c c4778c, C4778c c4778c2, C4777b c4777b) {
        super.mo21423a(c4778c, c4778c2, c4777b);
        if (!this.f34668c) {
            this.f34666a.m37908a(mo21420a());
            this.f34668c = true;
        }
        mo28879c(c4778c, c4778c2, c4777b);
        this.f34666a.m37931a(c4778c, c4778c2, this, c4777b);
    }

    @Override // com.baidu.navisdk.framework.statemachine.C4778c
    /* JADX INFO: renamed from: a */
    public boolean mo21424a(Message message) {
        return super.mo21424a(message);
    }

    @Override // com.baidu.navisdk.framework.statemachine.C4778c, com.baidu.navisdk.framework.statemachine.InterfaceC4776a
    /* JADX INFO: renamed from: a */
    public final String mo21420a() {
        return mo28881d();
    }
}
