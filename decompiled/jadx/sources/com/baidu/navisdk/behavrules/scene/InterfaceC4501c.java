package com.baidu.navisdk.behavrules.scene;

import com.baidu.navisdk.behavrules.C4462a;
import com.baidu.navisdk.behavrules.action.C4463a;
import com.baidu.navisdk.behavrules.life.InterfaceC4498a;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.scene.c */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4501c extends InterfaceC4498a {

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.scene.c$a */
    public enum a {
        TIME_DIFF(1),
        ENTER_PAGE(2),
        BY_SCENESET(3),
        BY_ERROR(4);


        /* JADX INFO: renamed from: a */
        public int f21639a;

        a(int i10) {
            this.f21639a = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m19848a() {
            return this.f21639a;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo19824a(int i10);

    /* JADX INFO: renamed from: a */
    void mo19826a(a aVar);

    /* JADX INFO: renamed from: b */
    C4462a mo19828b();

    /* JADX INFO: renamed from: b */
    void mo19829b(a aVar);

    /* JADX INFO: renamed from: d */
    void mo19830d();

    /* JADX INFO: renamed from: f */
    String mo19832f();

    /* JADX INFO: renamed from: g */
    String mo19833g();

    /* JADX INFO: renamed from: h */
    String mo19834h();

    /* JADX INFO: renamed from: i */
    C4463a mo19835i();

    /* JADX INFO: renamed from: j */
    int mo19836j();

    /* JADX INFO: renamed from: k */
    boolean mo19837k();

    /* JADX INFO: renamed from: m */
    String mo19839m();

    void run();
}
