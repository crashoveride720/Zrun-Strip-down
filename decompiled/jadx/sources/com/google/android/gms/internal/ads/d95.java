package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.d95;
import com.google.android.gms.internal.ads.l95;
import java.io.IOException;
import p278d8.C13026c;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public class d95<MessageT extends l95<MessageT, BuilderT>, BuilderT extends d95<MessageT, BuilderT>> extends j75<MessageT, BuilderT> {

    /* JADX INFO: renamed from: a */
    public final MessageT f45780a;

    /* JADX INFO: renamed from: b */
    public MessageT f45781b;

    public d95(MessageT messaget) {
        this.f45780a = messaget;
        if (messaget.m52210p()) {
            C16412h0.m82600a("Default instance must be immutable.");
            throw null;
        }
        this.f45781b = (MessageT) m48128p();
    }

    /* JADX INFO: renamed from: q */
    public static <MessageT extends l95<?, ?>> void m48124q(MessageT messaget, MessageT messaget2) {
        ab5.m46159a().m46160b(messaget.getClass()).mo50306f(messaget, messaget2);
    }

    @Override // com.google.android.gms.internal.ads.sa5
    /* JADX INFO: renamed from: b */
    public final boolean mo48126b() {
        return l95.m52181b0(this.f45781b, false);
    }

    @Override // com.google.android.gms.internal.ads.j75
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ j75 mo48127k(byte[] bArr, int i10, int i11, t85 t85Var) throws ca5 {
        m48135x(bArr, i10, i11, t85Var);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final MessageT m48128p() {
        return (MessageT) this.f45780a.m52198L();
    }

    /* JADX INFO: renamed from: r */
    public final void m48129r() {
        if (this.f45781b.m52210p()) {
            return;
        }
        m48130s();
    }

    /* JADX INFO: renamed from: s */
    public void m48130s() {
        MessageT messaget = (MessageT) m48128p();
        m48124q(messaget, this.f45781b);
        this.f45781b = messaget;
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public BuilderT clone() {
        BuilderT buildert = (BuilderT) m48136y().mo52157a();
        buildert.f45781b = (MessageT) mo48125W();
        return buildert;
    }

    @Override // com.google.android.gms.internal.ads.qa5
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public MessageT mo48125W() {
        boolean zM52210p = this.f45781b.m52210p();
        MessageT messaget = this.f45781b;
        if (!zM52210p) {
            return messaget;
        }
        messaget.m52200N();
        return this.f45781b;
    }

    /* JADX INFO: renamed from: v */
    public final MessageT m48133v() {
        MessageT messaget = (MessageT) mo48125W();
        if (messaget.mo48126b()) {
            return messaget;
        }
        throw j75.m51125l(messaget);
    }

    /* JADX INFO: renamed from: w */
    public BuilderT m48134w(MessageT messaget) {
        if (messaget != null && !m48136y().getClass().isInstance(messaget)) {
            C16412h0.m82600a("mergeFrom(MessageLite) can only merge messages of the same type.");
            return null;
        }
        if (m48136y().equals(messaget)) {
            return this;
        }
        m48129r();
        m48124q(this.f45781b, messaget);
        return this;
    }

    /* JADX INFO: renamed from: x */
    public BuilderT m48135x(byte[] bArr, int i10, int i11, t85 t85Var) throws ca5 {
        m48129r();
        try {
            ab5.m46159a().m46160b(this.f45781b.getClass()).mo50302b(this.f45781b, bArr, i10, i10 + i11, new p75(t85Var));
            return this;
        } catch (ca5 e10) {
            throw e10;
        } catch (IOException e11) {
            C13026c.m70180a("Reading from byte array should not throw IOException.", e11);
            return null;
        } catch (IndexOutOfBoundsException unused) {
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    public MessageT m48136y() {
        return this.f45780a;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ l95 m48137z() {
        return this.f45780a;
    }
}
