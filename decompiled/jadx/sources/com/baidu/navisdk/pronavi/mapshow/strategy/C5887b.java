package com.baidu.navisdk.pronavi.mapshow.strategy;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Bundle;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.mapshow.strategy.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5887b extends AbstractC5886a {

    /* JADX INFO: renamed from: c */
    private int f28029c;

    /* JADX INFO: renamed from: d */
    private int f28030d;

    static {
        new a(null);
    }

    public C5887b(int i10, int i11) {
        super(i10, i11);
        this.f28029c = Integer.MIN_VALUE;
        this.f28030d = Integer.MIN_VALUE;
    }

    @Override // com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5884a
    /* JADX INFO: renamed from: a */
    public Rect mo28624a(int i10, Activity activity, Bundle bundle, C5978b c5978b) {
        int iM28627b;
        int iM28628c;
        int i11;
        activity.getClass();
        bundle.getClass();
        int i12 = 0;
        if (i10 == 2) {
            if (this.f28029c == Integer.MIN_VALUE) {
                this.f28029c = C7050b.m37576a(false);
            }
            iM28628c = m28627b();
            iM28627b = m28628c();
            i12 = iM28628c - this.f28029c;
            i11 = 0;
        } else {
            if (this.f28030d == Integer.MIN_VALUE) {
                this.f28030d = C7050b.m37576a(true);
            }
            iM28627b = m28627b();
            iM28628c = m28628c();
            i11 = iM28627b - this.f28030d;
        }
        return new Rect(i12, i11, iM28628c, iM28627b);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.mapshow.strategy.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    @Override // com.baidu.navisdk.pronavi.mapshow.p148i.InterfaceC5884a
    /* JADX INFO: renamed from: a */
    public String mo28625a() {
        return "RGARNaviMapShowStrategy";
    }
}
