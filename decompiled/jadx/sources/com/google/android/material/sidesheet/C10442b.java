package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.google.android.material.sidesheet.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C10442b extends AbstractC10444d {

    /* JADX INFO: renamed from: a */
    public final SideSheetBehavior<? extends View> f63431a;

    public C10442b(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f63431a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: a */
    public int mo60966a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: b */
    public float mo60967b(int i10) {
        float fMo60970e = mo60970e();
        return (fMo60970e - i10) / (fMo60970e - mo60969d());
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: c */
    public int mo60968c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: d */
    public int mo60969d() {
        return Math.max(0, (mo60970e() - this.f63431a.m60939d0()) - this.f63431a.m60946k0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: e */
    public int mo60970e() {
        return this.f63431a.m60949n0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: f */
    public int mo60971f() {
        return this.f63431a.m60949n0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: g */
    public int mo60972g() {
        return mo60969d();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: h */
    public <V extends View> int mo60973h(V v10) {
        return v10.getLeft() - this.f63431a.m60946k0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: i */
    public int mo60974i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: j */
    public int mo60975j() {
        return 0;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: k */
    public boolean mo60976k(float f10) {
        return f10 < LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: l */
    public boolean mo60977l(View view) {
        return view.getLeft() > (mo60970e() + mo60969d()) / 2;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: m */
    public boolean mo60978m(float f10, float f11) {
        return C10445e.m60984a(f10, f11) && Math.abs(f10) > ((float) this.f63431a.m60950o0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: n */
    public boolean mo60979n(View view, float f10) {
        return Math.abs(((float) view.getRight()) + (f10 * this.f63431a.m60944i0())) > this.f63431a.m60945j0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: o */
    public void mo60980o(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.rightMargin = i10;
    }

    @Override // com.google.android.material.sidesheet.AbstractC10444d
    /* JADX INFO: renamed from: p */
    public void mo60981p(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int iM60949n0 = this.f63431a.m60949n0();
        if (i10 <= iM60949n0) {
            marginLayoutParams.rightMargin = iM60949n0 - i10;
        }
    }
}
