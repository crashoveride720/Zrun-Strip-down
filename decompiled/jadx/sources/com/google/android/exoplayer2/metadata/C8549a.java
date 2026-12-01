package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p437kc.C15289c;
import p437kc.InterfaceC15287a;
import p437kc.InterfaceC15288b;
import p437kc.InterfaceC15290d;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.AbstractC18775f;
import p640tb.C18822o1;
import p640tb.C18827p1;
import p640tb.InterfaceC18754a3;

/* JADX INFO: renamed from: com.google.android.exoplayer2.metadata.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8549a extends AbstractC18775f implements Handler.Callback {

    /* JADX INFO: renamed from: n */
    public final InterfaceC15288b f41865n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC15290d f41866o;

    /* JADX INFO: renamed from: p */
    public final Handler f41867p;

    /* JADX INFO: renamed from: q */
    public final C15289c f41868q;

    /* JADX INFO: renamed from: r */
    public InterfaceC15287a f41869r;

    /* JADX INFO: renamed from: s */
    public boolean f41870s;

    /* JADX INFO: renamed from: t */
    public boolean f41871t;

    /* JADX INFO: renamed from: u */
    public long f41872u;

    /* JADX INFO: renamed from: v */
    public long f41873v;

    /* JADX INFO: renamed from: w */
    public Metadata f41874w;

    public C8549a(InterfaceC15290d interfaceC15290d, Looper looper, InterfaceC15288b interfaceC15288b) {
        super(5);
        this.f41866o = (InterfaceC15290d) C15678a.m80393e(interfaceC15290d);
        this.f41867p = looper == null ? null : C15703m0.m80654t(looper, this);
        this.f41865n = (InterfaceC15288b) C15678a.m80393e(interfaceC15288b);
        this.f41868q = new C15289c();
        this.f41873v = -9223372036854775807L;
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: N */
    public void mo45227N() {
        this.f41874w = null;
        this.f41873v = -9223372036854775807L;
        this.f41869r = null;
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: P */
    public void mo45228P(long j10, boolean z10) {
        this.f41874w = null;
        this.f41873v = -9223372036854775807L;
        this.f41870s = false;
        this.f41871t = false;
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: T */
    public void mo45229T(C18822o1[] c18822o1Arr, long j10, long j11) {
        this.f41869r = this.f41865n.mo79135c(c18822o1Arr[0]);
    }

    /* JADX INFO: renamed from: X */
    public final void m45230X(Metadata metadata, List<Metadata.Entry> list) {
        for (int i10 = 0; i10 < metadata.length(); i10++) {
            C18822o1 wrappedMetadataFormat = metadata.get(i10).getWrappedMetadataFormat();
            if (wrappedMetadataFormat == null || !this.f41865n.mo79134b(wrappedMetadataFormat)) {
                list.add(metadata.get(i10));
            } else {
                InterfaceC15287a interfaceC15287aMo79135c = this.f41865n.mo79135c(wrappedMetadataFormat);
                byte[] bArr = (byte[]) C15678a.m80393e(metadata.get(i10).getWrappedMetadataBytes());
                this.f41868q.mo76911f();
                this.f41868q.m94190s(bArr.length);
                ((ByteBuffer) C15703m0.m80634j(this.f41868q.f98371c)).put(bArr);
                this.f41868q.m94191t();
                Metadata metadataMo79133a = interfaceC15287aMo79135c.mo79133a(this.f41868q);
                if (metadataMo79133a != null) {
                    m45230X(metadataMo79133a, list);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m45231Y(Metadata metadata) {
        Handler handler = this.f41867p;
        if (handler != null) {
            handler.obtainMessage(0, metadata).sendToTarget();
        } else {
            m45232Z(metadata);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m45232Z(Metadata metadata) {
        this.f41866o.onMetadata(metadata);
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: a */
    public boolean mo45233a() {
        return this.f41871t;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m45234a0(long j10) {
        boolean z10;
        Metadata metadata = this.f41874w;
        if (metadata == null || this.f41873v > j10) {
            z10 = false;
        } else {
            m45231Y(metadata);
            this.f41874w = null;
            this.f41873v = -9223372036854775807L;
            z10 = true;
        }
        if (this.f41870s && this.f41874w == null) {
            this.f41871t = true;
        }
        return z10;
    }

    @Override // p640tb.InterfaceC18754a3
    /* JADX INFO: renamed from: b */
    public int mo45235b(C18822o1 c18822o1) {
        if (this.f41865n.mo79134b(c18822o1)) {
            return InterfaceC18754a3.m90928o(c18822o1.f95601E == 0 ? 4 : 2);
        }
        return InterfaceC18754a3.m90928o(0);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m45236b0() {
        if (this.f41870s || this.f41874w != null) {
            return;
        }
        this.f41868q.mo76911f();
        C18827p1 c18827p1M91082I = m91082I();
        int iM91087U = m91087U(c18827p1M91082I, this.f41868q, 0);
        if (iM91087U != -4) {
            if (iM91087U == -5) {
                this.f41872u = ((C18822o1) C15678a.m80393e(c18827p1M91082I.f95686b)).f95618p;
                return;
            }
            return;
        }
        if (this.f41868q.m94174n()) {
            this.f41870s = true;
            return;
        }
        C15289c c15289c = this.f41868q;
        c15289c.f82687i = this.f41872u;
        c15289c.m94191t();
        Metadata metadataMo79133a = ((InterfaceC15287a) C15703m0.m80634j(this.f41869r)).mo79133a(this.f41868q);
        if (metadataMo79133a != null) {
            ArrayList arrayList = new ArrayList(metadataMo79133a.length());
            m45230X(metadataMo79133a, arrayList);
            if (arrayList.isEmpty()) {
                return;
            }
            this.f41874w = new Metadata(arrayList);
            this.f41873v = this.f41868q.f98373e;
        }
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: c */
    public boolean mo45237c() {
        return true;
    }

    @Override // p640tb.InterfaceC18872z2, p640tb.InterfaceC18754a3
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: h */
    public void mo45238h(long j10, long j11) {
        boolean zM45234a0 = true;
        while (zM45234a0) {
            m45236b0();
            zM45234a0 = m45234a0(j10);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m45232Z((Metadata) message.obj);
            return true;
        }
        C11759a0.m64510a();
        return false;
    }

    public C8549a(InterfaceC15290d interfaceC15290d, Looper looper) {
        this(interfaceC15290d, looper, InterfaceC15288b.f82686a);
    }
}
