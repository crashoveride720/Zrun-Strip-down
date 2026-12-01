package com.baidu.navisdk.util.drivertool;

import android.content.Intent;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.framework.C4665a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7314a {

    /* JADX INFO: renamed from: c */
    private static C7314a f34883c = new C7314a();

    /* JADX INFO: renamed from: a */
    public List<String> f34884a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public String f34885b = null;

    private C7314a() {
    }

    /* JADX INFO: renamed from: c */
    public static C7314a m38401c() {
        return f34883c;
    }

    /* JADX INFO: renamed from: a */
    public String m38402a() {
        StringBuffer stringBuffer = new StringBuffer("LP_");
        stringBuffer.append(UUID.randomUUID().toString());
        return C7317d.m38477d() + File.separator + stringBuffer.toString() + ".lpdex";
    }

    /* JADX INFO: renamed from: b */
    public void m38404b() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction("android.intent.action.PICK");
        if (C4665a.m20958c().m20961b() != null) {
            C4665a.m20958c().m20961b().startActivityForResult(Intent.createChooser(intent, "Select Picture"), BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38403a(int i10) throws Throwable {
        Iterator<String> it = this.f34884a.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            this.f34885b = it.next();
            C7315b.m38433n().m38446b(i10);
            if (i11 == 0) {
                C7315b.m38433n().m38454h().f34980f = "";
            }
            i11++;
        }
    }
}
