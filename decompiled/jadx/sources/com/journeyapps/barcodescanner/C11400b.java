package com.journeyapps.barcodescanner;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.zxing.client.android.R$string;
import com.hjq.permissions.Permission;
import com.journeyapps.barcodescanner.C11400b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p287di.C13095c;
import p287di.InterfaceC13093a;
import p382i1.C14437c;
import p402j1.C14715a;
import p580qg.C17685t;
import p580qg.EnumC17684s;
import vg.C19506e;
import vg.C19509h;

/* JADX INFO: renamed from: com.journeyapps.barcodescanner.b */
/* JADX INFO: loaded from: classes4.dex */
public class C11400b {

    /* JADX INFO: renamed from: o */
    public static final String f65866o = "b";

    /* JADX INFO: renamed from: p */
    public static int f65867p = 250;

    /* JADX INFO: renamed from: a */
    public Activity f65868a;

    /* JADX INFO: renamed from: b */
    public DecoratedBarcodeView f65869b;

    /* JADX INFO: renamed from: h */
    public C19509h f65875h;

    /* JADX INFO: renamed from: i */
    public C19506e f65876i;

    /* JADX INFO: renamed from: j */
    public Handler f65877j;

    /* JADX INFO: renamed from: m */
    public final C11399a.f f65880m;

    /* JADX INFO: renamed from: n */
    public boolean f65881n;

    /* JADX INFO: renamed from: c */
    public int f65870c = -1;

    /* JADX INFO: renamed from: d */
    public boolean f65871d = false;

    /* JADX INFO: renamed from: e */
    public boolean f65872e = true;

    /* JADX INFO: renamed from: f */
    public String f65873f = "";

    /* JADX INFO: renamed from: g */
    public boolean f65874g = false;

    /* JADX INFO: renamed from: k */
    public boolean f65878k = false;

    /* JADX INFO: renamed from: l */
    public InterfaceC13093a f65879l = new a();

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.b$a */
    public class a implements InterfaceC13093a {
        public a() {
        }

        @Override // p287di.InterfaceC13093a
        /* JADX INFO: renamed from: a */
        public void mo63202a(List<C17685t> list) {
        }

        @Override // p287di.InterfaceC13093a
        /* JADX INFO: renamed from: b */
        public void mo63203b(final C13095c c13095c) {
            C11400b.this.f65869b.m63197e();
            C11400b.this.f65876i.m93692d();
            C11400b.this.f65877j.post(new Runnable() { // from class: di.i
                @Override // java.lang.Runnable
                public final void run() {
                    C11400b.this.m63267y(c13095c);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.b$b */
    public class b implements C11399a.f {
        public b() {
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: a */
        public void mo63206a() {
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: b */
        public void mo63207b() {
            if (C11400b.this.f65878k) {
                Log.d(C11400b.f65866o, "Camera closed; finishing activity");
                C11400b.this.m63257n();
            }
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: c */
        public void mo63208c(Exception exc) {
            C11400b c11400b = C11400b.this;
            c11400b.m63256m(c11400b.f65868a.getString(R$string.zxing_msg_camera_framework_bug));
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: d */
        public void mo63209d() {
        }

        @Override // com.journeyapps.barcodescanner.C11399a.f
        /* JADX INFO: renamed from: e */
        public void mo63210e() {
        }
    }

    public C11400b(Activity activity, DecoratedBarcodeView decoratedBarcodeView) {
        b bVar = new b();
        this.f65880m = bVar;
        this.f65881n = false;
        this.f65868a = activity;
        this.f65869b = decoratedBarcodeView;
        decoratedBarcodeView.getBarcodeView().m63223i(bVar);
        this.f65877j = new Handler();
        this.f65875h = new C19509h(activity, new Runnable() { // from class: di.e
            @Override // java.lang.Runnable
            public final void run() {
                C11400b.m63243c(this.f73769a);
            }
        });
        this.f65876i = new C19506e(activity);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m63243c(C11400b c11400b) {
        c11400b.getClass();
        Log.d(f65866o, "Finishing due to inactivity");
        c11400b.m63257n();
    }

    /* JADX INFO: renamed from: x */
    public static Intent m63251x(C13095c c13095c, String str) {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.addFlags(524288);
        intent.putExtra("SCAN_RESULT", c13095c.toString());
        intent.putExtra("SCAN_RESULT_FORMAT", c13095c.m70435a().toString());
        byte[] bArrM70437c = c13095c.m70437c();
        if (bArrM70437c != null && bArrM70437c.length > 0) {
            intent.putExtra("SCAN_RESULT_BYTES", bArrM70437c);
        }
        Map<EnumC17684s, Object> mapM70438d = c13095c.m70438d();
        if (mapM70438d != null) {
            EnumC17684s enumC17684s = EnumC17684s.UPC_EAN_EXTENSION;
            if (mapM70438d.containsKey(enumC17684s)) {
                intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", mapM70438d.get(enumC17684s).toString());
            }
            Number number = (Number) mapM70438d.get(EnumC17684s.ORIENTATION);
            if (number != null) {
                intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
            }
            String str2 = (String) mapM70438d.get(EnumC17684s.ERROR_CORRECTION_LEVEL);
            if (str2 != null) {
                intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str2);
            }
            Iterable iterable = (Iterable) mapM70438d.get(EnumC17684s.BYTE_SEGMENTS);
            if (iterable != null) {
                Iterator it = iterable.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    intent.putExtra("SCAN_RESULT_BYTE_SEGMENTS_" + i10, (byte[]) it.next());
                    i10++;
                }
            }
        }
        if (str != null) {
            intent.putExtra("SCAN_RESULT_IMAGE_PATH", str);
        }
        return intent;
    }

    /* JADX INFO: renamed from: A */
    public final void m63252A() {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("MISSING_CAMERA_PERMISSION", true);
        this.f65868a.setResult(0, intent);
    }

    /* JADX INFO: renamed from: B */
    public void m63253B(boolean z10, String str) {
        this.f65872e = z10;
        if (str == null) {
            str = "";
        }
        this.f65873f = str;
    }

    /* JADX INFO: renamed from: k */
    public void m63254k() {
        if (this.f65869b.getBarcodeView().m63233s()) {
            m63257n();
        } else {
            this.f65878k = true;
        }
        this.f65869b.m63197e();
        this.f65875h.m93700d();
    }

    /* JADX INFO: renamed from: l */
    public void m63255l() {
        this.f65869b.m63194b(this.f65879l);
    }

    /* JADX INFO: renamed from: m */
    public void m63256m(String str) {
        if (this.f65868a.isFinishing() || this.f65874g || this.f65878k) {
            return;
        }
        if (str.isEmpty()) {
            str = this.f65868a.getString(R$string.zxing_msg_camera_framework_bug);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f65868a);
        builder.setTitle(this.f65868a.getString(R$string.zxing_app_name));
        builder.setMessage(str);
        builder.setPositiveButton(R$string.zxing_button_ok, new DialogInterface.OnClickListener() { // from class: di.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f73771a.m63257n();
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: di.h
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f73772a.m63257n();
            }
        });
        builder.show();
    }

    /* JADX INFO: renamed from: n */
    public final void m63257n() {
        this.f65868a.finish();
    }

    /* JADX INFO: renamed from: o */
    public final String m63258o(C13095c c13095c) {
        if (!this.f65871d) {
            return null;
        }
        Bitmap bitmapM70436b = c13095c.m70436b();
        try {
            File fileCreateTempFile = File.createTempFile("barcodeimage", ".jpg", this.f65868a.getCacheDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            bitmapM70436b.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            return fileCreateTempFile.getAbsolutePath();
        } catch (IOException e10) {
            Log.w(f65866o, "Unable to create temporary file and store bitmap! " + e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m63259p(Intent intent, Bundle bundle) {
        this.f65868a.getWindow().addFlags(128);
        if (bundle != null) {
            this.f65870c = bundle.getInt("SAVED_ORIENTATION_LOCK", -1);
        }
        if (intent != null) {
            if (intent.getBooleanExtra("SCAN_ORIENTATION_LOCKED", true)) {
                m63260q();
            }
            if ("com.google.zxing.client.android.SCAN".equals(intent.getAction())) {
                this.f65869b.m63196d(intent);
            }
            if (!intent.getBooleanExtra("BEEP_ENABLED", true)) {
                this.f65876i.m93693e(false);
            }
            if (intent.hasExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG")) {
                m63253B(intent.getBooleanExtra("SHOW_MISSING_CAMERA_PERMISSION_DIALOG", true), intent.getStringExtra("MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE"));
            }
            if (intent.hasExtra("TIMEOUT")) {
                this.f65877j.postDelayed(new Runnable() { // from class: di.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f73770a.m63268z();
                    }
                }, intent.getLongExtra("TIMEOUT", 0L));
            }
            if (intent.getBooleanExtra("BARCODE_IMAGE_ENABLED", false)) {
                this.f65871d = true;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m63260q() {
        if (this.f65870c == -1) {
            int rotation = this.f65868a.getWindowManager().getDefaultDisplay().getRotation();
            int i10 = this.f65868a.getResources().getConfiguration().orientation;
            int i11 = 0;
            if (i10 == 2) {
                if (rotation != 0 && rotation != 1) {
                    i11 = 8;
                }
            } else if (i10 == 1) {
                i11 = (rotation == 0 || rotation == 3) ? 1 : 9;
            }
            this.f65870c = i11;
        }
        this.f65868a.setRequestedOrientation(this.f65870c);
    }

    /* JADX INFO: renamed from: r */
    public void m63261r() {
        this.f65874g = true;
        this.f65875h.m93700d();
        this.f65877j.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: s */
    public void m63262s() {
        this.f65875h.m93700d();
        this.f65869b.m63198f();
    }

    /* JADX INFO: renamed from: t */
    public void m63263t(int i10, String[] strArr, int[] iArr) {
        if (i10 == f65867p) {
            if (iArr.length > 0 && iArr[0] == 0) {
                this.f65869b.m63199g();
                return;
            }
            m63252A();
            if (this.f65872e) {
                m63256m(this.f65873f);
            } else {
                m63254k();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public void m63264u() {
        m63266w();
        this.f65875h.m93704h();
    }

    /* JADX INFO: renamed from: v */
    public void m63265v(Bundle bundle) {
        bundle.putInt("SAVED_ORIENTATION_LOCK", this.f65870c);
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: w */
    public final void m63266w() {
        if (C14715a.m76420a(this.f65868a, Permission.CAMERA) == 0) {
            this.f65869b.m63199g();
        } else {
            if (this.f65881n) {
                return;
            }
            C14437c.m75378q(this.f65868a, new String[]{Permission.CAMERA}, f65867p);
            this.f65881n = true;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m63267y(C13095c c13095c) {
        this.f65868a.setResult(-1, m63251x(c13095c, m63258o(c13095c)));
        m63254k();
    }

    /* JADX INFO: renamed from: z */
    public void m63268z() {
        Intent intent = new Intent("com.google.zxing.client.android.SCAN");
        intent.putExtra("TIMEOUT", true);
        this.f65868a.setResult(0, intent);
        m63254k();
    }
}
