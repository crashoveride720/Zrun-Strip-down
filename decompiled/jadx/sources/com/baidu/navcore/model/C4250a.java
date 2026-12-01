package com.baidu.navcore.model;

import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.LogUtil;
import com.hjq.permissions.Permission;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.navcore.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4250a {

    /* JADX INFO: renamed from: b */
    private static C4250a f20978b;

    /* JADX INFO: renamed from: a */
    private String f20979a = null;

    private C4250a() {
        new RoutePlanNode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m18742a(int i10) {
        if (C6784b.m34169g0().m34220c() == null) {
            return false;
        }
        if (i10 == 3003) {
            C7289s0.m38274b().m38277a(i10, new String[]{Permission.RECORD_AUDIO}, (C7289s0.b) null);
            return true;
        }
        if (i10 != 3004) {
            return true;
        }
        C7289s0.m38274b().m38277a(i10, new String[]{Permission.CAMERA}, (C7289s0.b) null);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static C4250a m18744b() {
        if (f20978b == null) {
            f20978b = new C4250a();
        }
        return f20978b;
    }

    /* JADX INFO: renamed from: com.baidu.navcore.model.a$a */
    public class a implements C7289s0.d {
        public a() {
        }

        @Override // com.baidu.navisdk.util.common.C7289s0.d
        /* JADX INFO: renamed from: a */
        public void mo18747a(int i10) {
            C4250a.this.m18742a(i10);
        }

        @Override // com.baidu.navisdk.util.common.C7289s0.d
        /* JADX INFO: renamed from: a */
        public void mo18748a(int i10, String[] strArr) {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m18746a(String str, String str2) {
        try {
            this.f20979a = str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f20979a);
            sb2.append(File.separator);
            sb2.append(str2);
            return true;
        } catch (Exception e10) {
            if (!LogUtil.LOGGABLE) {
                return false;
            }
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18745a() {
        if (C7289s0.m38274b().m38275a() == null) {
            C7289s0.m38274b().m38279a(new a());
        }
    }
}
