package com.baidu.navisdk.pronavi.p154ui.base.bucket;

import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.InterfaceC6000a;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.base.bucket.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5979a implements InterfaceC6000a {

    /* JADX INFO: renamed from: a */
    private final C5978b f28209a;

    public AbstractC5979a(C5978b c5978b) {
        c5978b.getClass();
        this.f28209a = c5978b;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.config.InterfaceC6000a
    /* JADX INFO: renamed from: a */
    public ArrayList<C6002c> mo29118a() {
        ArrayList<C6002c> arrayList = new ArrayList<>();
        mo28819d(arrayList);
        if (this.f28209a.m26182G()) {
            mo28820e(arrayList);
            return arrayList;
        }
        mo28821f(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo28816a(ArrayList<C6002c> arrayList);

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.config.InterfaceC6000a
    /* JADX INFO: renamed from: b */
    public ArrayList<C6002c> mo29119b() {
        ArrayList<C6002c> arrayList = new ArrayList<>();
        mo28816a(arrayList);
        if (this.f28209a.m26182G()) {
            mo28817b(arrayList);
            return arrayList;
        }
        mo28818c(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo28817b(ArrayList<C6002c> arrayList);

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.config.InterfaceC6000a
    /* JADX INFO: renamed from: c */
    public ArrayList<C6002c> mo29120c() {
        ArrayList<C6002c> arrayList = new ArrayList<>();
        mo28716g(arrayList);
        if (this.f28209a.m26182G()) {
            mo28822h(arrayList);
            return arrayList;
        }
        mo28823i(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo28818c(ArrayList<C6002c> arrayList);

    /* JADX INFO: renamed from: d */
    public abstract void mo28819d(ArrayList<C6002c> arrayList);

    /* JADX INFO: renamed from: e */
    public abstract void mo28820e(ArrayList<C6002c> arrayList);

    /* JADX INFO: renamed from: f */
    public abstract void mo28821f(ArrayList<C6002c> arrayList);

    /* JADX INFO: renamed from: g */
    public abstract void mo28716g(ArrayList<C6002c> arrayList);

    /* JADX INFO: renamed from: h */
    public abstract void mo28822h(ArrayList<C6002c> arrayList);

    /* JADX INFO: renamed from: i */
    public abstract void mo28823i(ArrayList<C6002c> arrayList);
}
