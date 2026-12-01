package com.baidu.navisdk.util.task;

import android.os.Looper;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.navisdk.util.task.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7413a implements AbstractC7414b.a {

    /* JADX INFO: renamed from: a */
    private ArrayList<AbstractC7414b<String, String>> f35567a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private ArrayList<AbstractC7414b<String, String>> f35568b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private int f35569c = 0;

    /* JADX INFO: renamed from: d */
    private b f35570d;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.task.a$a */
    public class a extends AbstractC7421f<String, String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C7413a.this.f35570d.m39102a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.task.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void m39102a();
    }

    private C7413a() {
    }

    /* JADX INFO: renamed from: c */
    public static C7413a m39097c() {
        return new C7413a();
    }

    @Override // com.baidu.navisdk.util.task.AbstractC7414b.a
    /* JADX INFO: renamed from: a */
    public void mo39099a(AbstractC7414b<?, ?> abstractC7414b) {
        if (this.f35567a.contains(abstractC7414b)) {
            this.f35567a.remove(abstractC7414b);
        }
        if (this.f35568b.contains(abstractC7414b)) {
            this.f35568b.remove(abstractC7414b);
        }
        if (this.f35567a.isEmpty() && this.f35568b.isEmpty()) {
            this.f35569c = 3;
            if (this.f35570d == null) {
                return;
            }
            if (Looper.getMainLooper() == Looper.myLooper()) {
                this.f35570d.m39102a();
            } else {
                C7418c.m39119a().mo18732a((AbstractC7421f) new a("onComplete-".concat(C7413a.class.getSimpleName()), null), new C7420e(99, 0));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m39101b() {
        int i10 = this.f35569c;
        if (i10 == 3) {
            C3552j.m15396a("current taskExecutor has end, need renew instance");
            return;
        }
        if (i10 == 4) {
            LogUtil.m37974e("TaskExecutor", "start return state_cancle");
            return;
        }
        this.f35569c = 2;
        Iterator it = new ArrayList(this.f35568b).iterator();
        while (it.hasNext()) {
            C7418c.m39119a().mo39126c((AbstractC7414b) it.next(), new C7420e(2, 0));
        }
        Iterator it2 = new ArrayList(this.f35567a).iterator();
        while (it2.hasNext()) {
            C7418c.m39119a().mo18732a((AbstractC7421f) it2.next(), new C7420e(2, 0));
        }
    }

    /* JADX INFO: renamed from: b */
    public C7413a m39100b(AbstractC7414b<String, String> abstractC7414b) {
        if (this.f35569c != 3) {
            this.f35569c = 1;
            int i10 = abstractC7414b.f35572a;
            if (i10 == 0) {
                abstractC7414b.m39103a(this);
                this.f35567a.add(abstractC7414b);
                return this;
            }
            if (i10 != 1) {
                return this;
            }
            abstractC7414b.m39103a(this);
            this.f35568b.add(abstractC7414b);
            return this;
        }
        C3552j.m15396a("current taskExecutor has end, need renew instance");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m39098a() {
        this.f35569c = 4;
        if (!this.f35568b.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f35568b);
            this.f35568b.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C7418c.m39119a().mo18733a((AbstractCallableC7422g) it.next(), false);
            }
        }
        if (this.f35567a.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.f35567a);
        this.f35567a.clear();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) it2.next(), false);
        }
    }
}
