package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.google.android.material.sidesheet.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C10441a extends AbstractC10444d {

    /* JADX INFO: renamed from: a */
    public final SideSheetBehavior<? extends View> f63430a;

    public C10441a(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f63430a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: a */
    public int mo60966a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: b */
    public float mo60967b(int i10) {
        float fMo60970e = mo60970e();
        return (i10 - fMo60970e) / (mo60969d() - fMo60970e);
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: c */
    public int mo60968c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: d */
    public int mo60969d() {
        return Math.max(0, this.f63430a.m60948m0() + this.f63430a.m60946k0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: e */
    public int mo60970e() {
        return (-this.f63430a.m60939d0()) - this.f63430a.m60946k0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: f */
    public int mo60971f() {
        return this.f63430a.m60946k0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: g */
    public int mo60972g() {
        return -this.f63430a.m60939d0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: h */
    public <V extends View> int mo60973h(V v10) {
        return v10.getRight() + this.f63430a.m60946k0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: i */
    public int mo60974i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: j */
    public int mo60975j() {
        return 1;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: k */
    public boolean mo60976k(float f10) {
        return f10 > LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: l */
    public boolean mo60977l(View view) {
        return view.getRight() < (mo60969d() - mo60970e()) / 2;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: m */
    public boolean mo60978m(float f10, float f11) {
        return C10445e.m60984a(f10, f11) && Math.abs(f10) > ((float) this.f63430a.m60950o0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: n */
    public boolean mo60979n(View view, float f10) {
        return Math.abs(((float) view.getLeft()) + (f10 * this.f63430a.m60944i0())) > this.f63430a.m60945j0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: o */
    public void mo60980o(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.leftMargin = i10;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: p */
    public void mo60981p(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        if (i10 <= this.f63430a.m60949n0()) {
            marginLayoutParams.leftMargin = i11;
        }
    }
}
