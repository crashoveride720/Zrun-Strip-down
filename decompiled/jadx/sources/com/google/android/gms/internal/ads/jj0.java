package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.gms.ads.impl.R$string;
import java.util.Map;
import p657ud.C19070s;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class jj0 extends mj0 {

    /* JADX INFO: renamed from: c */
    public final Map f50842c;

    /* JADX INFO: renamed from: d */
    public final Context f50843d;

    public jj0(sv0 sv0Var, Map map) {
        super(sv0Var, "storePicture");
        this.f50842c = map;
        this.f50843d = sv0Var.mo50473I0();
    }

    /* JADX INFO: renamed from: h */
    public final void m51370h() {
        Context context = this.f50843d;
        if (context == null) {
            m52843b("Activity context is not available");
            return;
        }
        C19070s.m92441g();
        if (!new h30(context).m50151a()) {
            m52843b("Feature is not supported by the device.");
            return;
        }
        String str = (String) this.f50842c.get("iurl");
        if (TextUtils.isEmpty(str)) {
            m52843b("Image url cannot be empty.");
            return;
        }
        if (!URLUtil.isValidUrl(str)) {
            m52843b("Invalid image url: ".concat(String.valueOf(str)));
            return;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        C19070s.m92441g();
        if (TextUtils.isEmpty(lastPathSegment) || !lastPathSegment.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)")) {
            m52843b("Image type not recognized: ".concat(String.valueOf(lastPathSegment)));
            return;
        }
        Resources resourcesM57510k = C19070s.m92446l().m57510k();
        C19070s.m92441g();
        AlertDialog.Builder builderM98836n = C21148d2.m98836n(context);
        builderM98836n.setTitle(resourcesM57510k != null ? resourcesM57510k.getString(R$string.f42159s1) : "Save image");
        builderM98836n.setMessage(resourcesM57510k != null ? resourcesM57510k.getString(R$string.f42160s2) : "Allow Ad to store image in Picture gallery?");
        builderM98836n.setPositiveButton(resourcesM57510k != null ? resourcesM57510k.getString(R$string.f42161s3) : "Accept", new hj0(this, str, lastPathSegment));
        builderM98836n.setNegativeButton(resourcesM57510k != null ? resourcesM57510k.getString(R$string.f42162s4) : "Decline", new ij0(this));
        builderM98836n.create().show();
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Context m51371i() {
        return this.f50843d;
    }
}
