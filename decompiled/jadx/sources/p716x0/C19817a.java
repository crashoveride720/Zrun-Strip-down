package p716x0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: renamed from: x0.a */
/* JADX INFO: loaded from: classes.dex */
public class C19817a implements InterfaceC19819c {
    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: a */
    public void mo94463a(InterfaceC19818b interfaceC19818b, ColorStateList colorStateList) {
        m94478p(interfaceC19818b).m94484f(colorStateList);
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: b */
    public float mo94464b(InterfaceC19818b interfaceC19818b) {
        return mo94469g(interfaceC19818b) * 2.0f;
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: c */
    public void mo94465c(InterfaceC19818b interfaceC19818b) {
        mo94466d(interfaceC19818b, mo94471i(interfaceC19818b));
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: d */
    public void mo94466d(InterfaceC19818b interfaceC19818b, float f10) {
        m94478p(interfaceC19818b).m94485g(f10, interfaceC19818b.mo3263c(), interfaceC19818b.mo3265e());
        mo94477o(interfaceC19818b);
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: e */
    public ColorStateList mo94467e(InterfaceC19818b interfaceC19818b) {
        return m94478p(interfaceC19818b).m94480b();
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: f */
    public float mo94468f(InterfaceC19818b interfaceC19818b) {
        return interfaceC19818b.mo3266f().getElevation();
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: g */
    public float mo94469g(InterfaceC19818b interfaceC19818b) {
        return m94478p(interfaceC19818b).m94482d();
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: h */
    public void mo94470h(InterfaceC19818b interfaceC19818b, float f10) {
        interfaceC19818b.mo3266f().setElevation(f10);
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: i */
    public float mo94471i(InterfaceC19818b interfaceC19818b) {
        return m94478p(interfaceC19818b).m94481c();
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: j */
    public float mo94472j(InterfaceC19818b interfaceC19818b) {
        return mo94469g(interfaceC19818b) * 2.0f;
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: k */
    public void mo94473k(InterfaceC19818b interfaceC19818b, float f10) {
        m94478p(interfaceC19818b).m94486h(f10);
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: l */
    public void mo94474l() {
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: m */
    public void mo94475m(InterfaceC19818b interfaceC19818b, Context context, ColorStateList colorStateList, float f10, float f11, float f12) {
        interfaceC19818b.mo3262b(new C19820d(colorStateList, f10));
        View viewMo3266f = interfaceC19818b.mo3266f();
        viewMo3266f.setClipToOutline(true);
        viewMo3266f.setElevation(f11);
        mo94466d(interfaceC19818b, f12);
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: n */
    public void mo94476n(InterfaceC19818b interfaceC19818b) {
        mo94466d(interfaceC19818b, mo94471i(interfaceC19818b));
    }

    @Override // p716x0.InterfaceC19819c
    /* JADX INFO: renamed from: o */
    public void mo94477o(InterfaceC19818b interfaceC19818b) {
        if (!interfaceC19818b.mo3263c()) {
            interfaceC19818b.mo3261a(0, 0, 0, 0);
            return;
        }
        float fMo94471i = mo94471i(interfaceC19818b);
        float fMo94469g = mo94469g(interfaceC19818b);
        int iCeil = (int) Math.ceil(C19821e.m94488a(fMo94471i, fMo94469g, interfaceC19818b.mo3265e()));
        int iCeil2 = (int) Math.ceil(C19821e.m94489b(fMo94471i, fMo94469g, interfaceC19818b.mo3265e()));
        interfaceC19818b.mo3261a(iCeil, iCeil2, iCeil, iCeil2);
    }

    /* JADX INFO: renamed from: p */
    public final C19820d m94478p(InterfaceC19818b interfaceC19818b) {
        return (C19820d) interfaceC19818b.mo3264d();
    }
}
