package com.journeyapps.barcodescanner;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import com.google.zxing.client.android.R$id;
import java.util.HashMap;
import java.util.List;
import p287di.C13095c;
import p287di.C13102j;
import p287di.C13104l;
import p287di.C13105m;
import p287di.C13106n;
import p287di.C13114v;
import p287di.InterfaceC13093a;
import p287di.InterfaceC13103k;
import p580qg.C17685t;
import p580qg.EnumC17670e;

/* JADX INFO: loaded from: classes4.dex */
public class BarcodeView extends C11399a {

    /* JADX INFO: renamed from: B */
    public EnumC11395b f65801B;

    /* JADX INFO: renamed from: C */
    public InterfaceC13093a f65802C;

    /* JADX INFO: renamed from: D */
    public C13105m f65803D;

    /* JADX INFO: renamed from: E */
    public InterfaceC13103k f65804E;

    /* JADX INFO: renamed from: F */
    public Handler f65805F;

    /* JADX INFO: renamed from: G */
    public final Handler.Callback f65806G;

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.BarcodeView$a */
    public class C11394a implements Handler.Callback {
        public C11394a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == R$id.zxing_decode_succeeded) {
                C13095c c13095c = (C13095c) message.obj;
                if (c13095c != null && BarcodeView.this.f65802C != null && BarcodeView.this.f65801B != EnumC11395b.NONE) {
                    BarcodeView.this.f65802C.mo63203b(c13095c);
                    if (BarcodeView.this.f65801B == EnumC11395b.SINGLE) {
                        BarcodeView.this.m63188M();
                    }
                }
                return true;
            }
            if (i10 == R$id.zxing_decode_failed) {
                return true;
            }
            if (i10 != R$id.zxing_possible_result_points) {
                return false;
            }
            List<C17685t> list = (List) message.obj;
            if (BarcodeView.this.f65802C != null && BarcodeView.this.f65801B != EnumC11395b.NONE) {
                BarcodeView.this.f65802C.mo63202a(list);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.BarcodeView$b */
    public enum EnumC11395b {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f65801B = EnumC11395b.NONE;
        this.f65802C = null;
        this.f65806G = new C11394a();
        m63185J();
    }

    /* JADX INFO: renamed from: G */
    public final C13102j m63182G() {
        if (this.f65804E == null) {
            this.f65804E = m63183H();
        }
        C13104l c13104l = new C13104l();
        HashMap map = new HashMap();
        map.put(EnumC17670e.NEED_RESULT_POINT_CALLBACK, c13104l);
        C13102j c13102jMo70444a = this.f65804E.mo70444a(map);
        c13104l.m70445b(c13102jMo70444a);
        return c13102jMo70444a;
    }

    /* JADX INFO: renamed from: H */
    public InterfaceC13103k m63183H() {
        return new C13106n();
    }

    /* JADX INFO: renamed from: I */
    public void m63184I(InterfaceC13093a interfaceC13093a) {
        this.f65801B = EnumC11395b.SINGLE;
        this.f65802C = interfaceC13093a;
        m63186K();
    }

    /* JADX INFO: renamed from: J */
    public final void m63185J() {
        this.f65804E = new C13106n();
        this.f65805F = new Handler(this.f65806G);
    }

    /* JADX INFO: renamed from: K */
    public final void m63186K() {
        m63187L();
        if (this.f65801B == EnumC11395b.NONE || !m63234t()) {
            return;
        }
        C13105m c13105m = new C13105m(getCameraInstance(), m63182G(), this.f65805F);
        this.f65803D = c13105m;
        c13105m.m70454i(getPreviewFramingRect());
        this.f65803D.m70456k();
    }

    /* JADX INFO: renamed from: L */
    public final void m63187L() {
        C13105m c13105m = this.f65803D;
        if (c13105m != null) {
            c13105m.m70457l();
            this.f65803D = null;
        }
    }

    /* JADX INFO: renamed from: M */
    public void m63188M() {
        this.f65801B = EnumC11395b.NONE;
        this.f65802C = null;
        m63187L();
    }

    public InterfaceC13103k getDecoderFactory() {
        return this.f65804E;
    }

    public void setDecoderFactory(InterfaceC13103k interfaceC13103k) {
        C13114v.m70484a();
        this.f65804E = interfaceC13103k;
        C13105m c13105m = this.f65803D;
        if (c13105m != null) {
            c13105m.m70455j(m63182G());
        }
    }

    @Override // com.journeyapps.barcodescanner.C11399a
    /* JADX INFO: renamed from: u */
    public void mo63189u() {
        m63187L();
        super.mo63189u();
    }

    @Override // com.journeyapps.barcodescanner.C11399a
    /* JADX INFO: renamed from: x */
    public void mo63190x() {
        super.mo63190x();
        m63186K();
    }
}
