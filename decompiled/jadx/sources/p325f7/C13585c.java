package p325f7;

import p029b7.C1524e;
import p029b7.C1540u;
import p029b7.InterfaceC1531l;
import p508o6.C16666h;

/* JADX INFO: renamed from: f7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13585c implements InterfaceC13586d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13587e f76096a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1531l f76097b;

    /* JADX INFO: renamed from: f7.c$a */
    public static final class a implements InterfaceC13586d.a {
        @Override // p325f7.InterfaceC13586d.a
        /* JADX INFO: renamed from: a */
        public InterfaceC13586d mo72697a(InterfaceC13587e interfaceC13587e, InterfaceC1531l interfaceC1531l) {
            return new C13585c(interfaceC13587e, interfaceC1531l);
        }
    }

    public C13585c(InterfaceC13587e interfaceC13587e, InterfaceC1531l interfaceC1531l) {
        this.f76096a = interfaceC13587e;
        this.f76097b = interfaceC1531l;
    }

    @Override // p325f7.InterfaceC13586d
    /* JADX INFO: renamed from: a */
    public void mo72696a() {
        InterfaceC1531l interfaceC1531l = this.f76097b;
        if (interfaceC1531l instanceof C1540u) {
            this.f76096a.mo70165a(((C1540u) interfaceC1531l).getImage());
        } else if (interfaceC1531l instanceof C1524e) {
            this.f76096a.mo70167d(((C1524e) interfaceC1531l).getImage());
        } else {
            C16666h.m83504a();
        }
    }
}
