package com.baidu.navisdk.framework.interfaces.impl;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.baidu.navisdk.debug.C4658d;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.ugc.InterfaceC6476e;
import com.baidu.navisdk.ugc.InterfaceC6512f;
import com.baidu.navisdk.util.drawable.C7313a;
import com.baidu.navisdk.util.logic.C7365g;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.impl.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4701h implements InterfaceC6476e, InterfaceC6512f {

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.impl.h$a */
    public class a implements C4658d.g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6512f.a f22345a;

        public a(C4701h c4701h, InterfaceC6512f.a aVar) {
            this.f22345a = aVar;
        }

        @Override // com.baidu.navisdk.debug.C4658d.g
        /* JADX INFO: renamed from: a */
        public void mo20933a(String str, Bitmap bitmap) {
            this.f22345a.mo32352a(str, bitmap);
        }
    }

    @Override // com.baidu.navisdk.ugc.InterfaceC6512f
    /* JADX INFO: renamed from: a */
    public void mo21218a(ArrayList<View> arrayList, int i10, InterfaceC6512f.a aVar) {
        C4658d.m20926g().m20932a(arrayList, i10, new a(this, aVar));
    }

    @Override // com.baidu.navisdk.ugc.InterfaceC6476e
    /* JADX INFO: renamed from: b */
    public C4906l mo21219b() {
        return C7365g.m38703j().m38709d();
    }

    @Override // com.baidu.navisdk.ugc.InterfaceC6476e
    /* JADX INFO: renamed from: a */
    public C4906l mo21216a() {
        return C7365g.m38703j().m38704a();
    }

    @Override // com.baidu.navisdk.ugc.InterfaceC6512f
    /* JADX INFO: renamed from: a */
    public void mo21217a(String str, ImageView imageView, boolean z10) {
        C7313a.m38400a(str, imageView, true);
    }
}
