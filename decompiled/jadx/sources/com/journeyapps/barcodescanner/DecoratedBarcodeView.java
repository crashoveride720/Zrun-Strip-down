package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.zxing.client.android.R$id;
import com.google.zxing.client.android.R$layout;
import com.google.zxing.client.android.R$styleable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p287di.C13095c;
import p287di.C13106n;
import p287di.InterfaceC13093a;
import p287di.InterfaceC13103k;
import p308ei.C13378i;
import p490n6.C16412h0;
import p580qg.C17676k;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import vg.C19507f;
import vg.C19508g;

/* JADX INFO: loaded from: classes4.dex */
public class DecoratedBarcodeView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public BarcodeView f65814a;

    /* JADX INFO: renamed from: b */
    public ViewfinderView f65815b;

    /* JADX INFO: renamed from: c */
    public TextView f65816c;

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.DecoratedBarcodeView$a */
    public interface InterfaceC11396a {
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.DecoratedBarcodeView$b */
    public class C11397b implements InterfaceC13093a {

        /* JADX INFO: renamed from: a */
        public InterfaceC13093a f65817a;

        public C11397b(InterfaceC13093a interfaceC13093a) {
            this.f65817a = interfaceC13093a;
        }

        @Override // p287di.InterfaceC13093a
        /* JADX INFO: renamed from: a */
        public void mo63202a(List<C17685t> list) {
            Iterator<C17685t> it = list.iterator();
            while (it.hasNext()) {
                DecoratedBarcodeView.this.f65815b.m63204a(it.next());
            }
            this.f65817a.mo63202a(list);
        }

        @Override // p287di.InterfaceC13093a
        /* JADX INFO: renamed from: b */
        public void mo63203b(C13095c c13095c) {
            this.f65817a.mo63203b(c13095c);
        }
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m63195c(attributeSet);
    }

    /* JADX INFO: renamed from: b */
    public void m63194b(InterfaceC13093a interfaceC13093a) {
        this.f65814a.m63184I(new C11397b(interfaceC13093a));
    }

    /* JADX INFO: renamed from: c */
    public final void m63195c(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.zxing_view);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.zxing_view_zxing_scanner_layout, R$layout.zxing_barcode_scanner);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(R$id.zxing_barcode_surface);
        this.f65814a = barcodeView;
        if (barcodeView == null) {
            C16412h0.m82600a("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
            return;
        }
        barcodeView.m63231q(attributeSet);
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(R$id.zxing_viewfinder_view);
        this.f65815b = viewfinderView;
        if (viewfinderView == null) {
            C16412h0.m82600a("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        } else {
            viewfinderView.setCameraPreview(this.f65814a);
            this.f65816c = (TextView) findViewById(R$id.zxing_status_view);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m63196d(Intent intent) {
        int intExtra;
        Set<EnumC17666a> setM93694a = C19507f.m93694a(intent);
        Map<EnumC17670e, ?> mapM93696a = C19508g.m93696a(intent);
        C13378i c13378i = new C13378i();
        if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
            c13378i.m71886i(intExtra);
        }
        if (intent.hasExtra("TORCH_ENABLED") && intent.getBooleanExtra("TORCH_ENABLED", false)) {
            m63201i();
        }
        String stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
        if (stringExtra != null) {
            setStatusText(stringExtra);
        }
        int intExtra2 = intent.getIntExtra("SCAN_TYPE", 0);
        String stringExtra2 = intent.getStringExtra("CHARACTER_SET");
        new C17676k().m86250e(mapM93696a);
        this.f65814a.setCameraSettings(c13378i);
        this.f65814a.setDecoderFactory(new C13106n(setM93694a, mapM93696a, stringExtra2, intExtra2));
    }

    /* JADX INFO: renamed from: e */
    public void m63197e() {
        this.f65814a.mo63189u();
    }

    /* JADX INFO: renamed from: f */
    public void m63198f() {
        this.f65814a.m63235v();
    }

    /* JADX INFO: renamed from: g */
    public void m63199g() {
        this.f65814a.m63237y();
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) findViewById(R$id.zxing_barcode_surface);
    }

    public C13378i getCameraSettings() {
        return this.f65814a.getCameraSettings();
    }

    public InterfaceC13103k getDecoderFactory() {
        return this.f65814a.getDecoderFactory();
    }

    public TextView getStatusView() {
        return this.f65816c;
    }

    public ViewfinderView getViewFinder() {
        return this.f65815b;
    }

    /* JADX INFO: renamed from: h */
    public void m63200h() {
        this.f65814a.setTorch(false);
    }

    /* JADX INFO: renamed from: i */
    public void m63201i() {
        this.f65814a.setTorch(true);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 24) {
            m63201i();
            return true;
        }
        if (i10 == 25) {
            m63200h();
            return true;
        }
        if (i10 == 27 || i10 == 80) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    public void setCameraSettings(C13378i c13378i) {
        this.f65814a.setCameraSettings(c13378i);
    }

    public void setDecoderFactory(InterfaceC13103k interfaceC13103k) {
        this.f65814a.setDecoderFactory(interfaceC13103k);
    }

    public void setStatusText(String str) {
        TextView textView = this.f65816c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTorchListener(InterfaceC11396a interfaceC11396a) {
    }
}
