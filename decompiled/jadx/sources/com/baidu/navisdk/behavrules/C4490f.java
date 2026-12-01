package com.baidu.navisdk.behavrules;

import android.os.Environment;
import com.baidu.navisdk.behavrules.scene.InterfaceC4502d;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4490f {

    /* JADX INFO: renamed from: a */
    private File f21606a;

    public C4490f() {
        File file = new File(m19814a() + "/sceneguide");
        this.f21606a = file;
        if (file.exists()) {
            return;
        }
        this.f21606a.mkdirs();
    }

    /* JADX INFO: renamed from: a */
    private String m19814a() {
        if (Environment.getExternalStorageState().equalsIgnoreCase("mounted")) {
            return Environment.getExternalStorageDirectory().toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC4502d m19815a(String str, C4462a c4462a) {
        return new C4465b().m19766a(str, c4462a);
    }
}
