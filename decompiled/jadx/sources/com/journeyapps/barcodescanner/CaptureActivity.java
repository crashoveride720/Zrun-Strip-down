package com.journeyapps.barcodescanner;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import com.google.zxing.client.android.R$id;
import com.google.zxing.client.android.R$layout;

/* JADX INFO: loaded from: classes4.dex */
public class CaptureActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public C11400b f65812a;

    /* JADX INFO: renamed from: b */
    public DecoratedBarcodeView f65813b;

    /* JADX INFO: renamed from: a */
    public DecoratedBarcodeView m63192a() {
        setContentView(R$layout.zxing_capture);
        return (DecoratedBarcodeView) findViewById(R$id.zxing_barcode_scanner);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f65813b = m63192a();
        C11400b c11400b = new C11400b(this, this.f65813b);
        this.f65812a = c11400b;
        c11400b.m63259p(getIntent(), bundle);
        this.f65812a.m63255l();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f65812a.m63261r();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        return this.f65813b.onKeyDown(i10, keyEvent) || super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f65812a.m63262s();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.f65812a.m63263t(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f65812a.m63264u();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f65812a.m63265v(bundle);
    }
}
