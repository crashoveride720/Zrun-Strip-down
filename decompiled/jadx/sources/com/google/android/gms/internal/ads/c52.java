package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import p641te.C18881c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class c52 {

    /* JADX INFO: renamed from: a */
    public final Context f45111a;

    /* JADX INFO: renamed from: b */
    public final ApplicationInfo f45112b;

    /* JADX INFO: renamed from: e */
    public String f45115e = "";

    /* JADX INFO: renamed from: c */
    public final int f45113c = ((Integer) C19327a0.m93451c().m58502d(b40.f43633Qa)).intValue();

    /* JADX INFO: renamed from: d */
    public final int f45114d = ((Integer) C19327a0.m93451c().m58502d(b40.f43650Ra)).intValue();

    public c52(Context context) {
        this.f45111a = context;
        this.f45112b = context.getApplicationInfo();
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m47634a() throws JSONException {
        String strM98817c0;
        String strEncodeToString;
        JSONObject jSONObject = new JSONObject();
        try {
            Context context = this.f45111a;
            String str = this.f45112b.packageName;
            tm3 tm3Var = C21148d2.f102776l;
            jSONObject.put("name", C18881c.m91789a(context).m91785d(str));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONObject.put("packageName", this.f45112b.packageName);
        C19070s.m92441g();
        Drawable drawable = null;
        try {
            strM98817c0 = C21148d2.m98817c0(this.f45111a);
        } catch (RemoteException unused2) {
            strM98817c0 = null;
        }
        jSONObject.put("adMobAppId", strM98817c0);
        if (this.f45115e.isEmpty()) {
            try {
                drawable = C18881c.m91789a(this.f45111a).m91786e(this.f45112b.packageName).f94414b;
            } catch (PackageManager.NameNotFoundException unused3) {
            }
            if (drawable == null) {
                strEncodeToString = "";
            } else {
                int i10 = this.f45113c;
                int i11 = this.f45114d;
                drawable.setBounds(0, 0, i10, i11);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                drawable.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            this.f45115e = strEncodeToString;
        }
        if (!this.f45115e.isEmpty()) {
            jSONObject.put("icon", this.f45115e);
            jSONObject.put("iconWidthPx", this.f45113c);
            jSONObject.put("iconHeightPx", this.f45114d);
        }
        return jSONObject;
    }
}
