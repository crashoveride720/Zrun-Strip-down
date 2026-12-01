package com.baidu.navisdk.pronavi.p154ui.carlife.controller;

import android.R;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.carlife.controller.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6122b {

    /* JADX INFO: renamed from: a */
    protected final List<WeakReference<View>> f28609a = new ArrayList();

    /* JADX INFO: renamed from: b */
    protected int f28610b = -1;

    /* JADX INFO: renamed from: c */
    protected boolean f28611c = false;

    /* JADX INFO: renamed from: d */
    private int f28612d = 0;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.carlife.controller.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f28613a;

        public a(C6122b c6122b, View view) {
            this.f28613a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            Drawable background = this.f28613a.getBackground();
            if (background == null) {
                View view = this.f28613a;
                view.setBackground(view.getContext().getResources().getDrawable(C4662R.drawable.carlife_bg_item_selector));
            } else if (!(background instanceof StateListDrawable)) {
                StateListDrawable stateListDrawable = new StateListDrawable();
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{background, this.f28613a.getContext().getResources().getDrawable(C4662R.drawable.carlife_bg_foucs)});
                stateListDrawable.addState(new int[]{R.attr.state_focused}, layerDrawable);
                stateListDrawable.addState(new int[]{R.attr.state_selected}, layerDrawable);
                stateListDrawable.addState(new int[0], background);
                this.f28613a.setBackground(stateListDrawable);
            }
            this.f28613a.setFocusable(true);
            if (this.f28613a.requestFocus()) {
                return;
            }
            this.f28613a.setSelected(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.carlife.controller.b$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f28614a;

        public b(C6122b c6122b, View view) {
            this.f28614a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f28614a.setFocusable(false);
            this.f28614a.setSelected(false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.carlife.controller.b$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f28615a;

        public c(C6122b c6122b, View view) {
            this.f28615a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f28615a.performClick();
        }
    }

    /* JADX INFO: renamed from: i */
    private View m29856i() {
        if (m29859a(this.f28610b)) {
            return this.f28609a.get(this.f28610b).get();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m29857a() {
        Iterator<WeakReference<View>> it = m29863d().iterator();
        while (it.hasNext()) {
            View view = it.next().get();
            if (view != null) {
                view.post(new b(this, view));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m29860b(WeakReference<View> weakReference) {
        int size = this.f28609a.size();
        int i10 = 0;
        while (true) {
            List<WeakReference<View>> list = this.f28609a;
            if (i10 >= size) {
                list.add(weakReference);
                return -1;
            }
            if (list.get(i10).get() == weakReference.get()) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m29862c() {
        if (!m29859a(this.f28610b + 1)) {
            return false;
        }
        m29857a();
        this.f28610b++;
        this.f28610b = Math.min(this.f28609a.size(), this.f28610b);
        m29866g();
        return true;
    }

    /* JADX INFO: renamed from: d */
    public List<WeakReference<View>> m29863d() {
        return this.f28609a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m29864e() {
        return this.f28611c;
    }

    /* JADX INFO: renamed from: f */
    public void m29865f() {
        if (!m29859a(this.f28610b)) {
            this.f28610b = this.f28612d;
            this.f28611c = true;
        }
        if (this.f28609a.size() > 0) {
            m29866g();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m29866g() {
        View viewM29856i = m29856i();
        if (viewM29856i == null) {
            return;
        }
        m29855a(viewM29856i);
    }

    /* JADX INFO: renamed from: h */
    public boolean m29867h() {
        if (!m29859a(this.f28610b - 1)) {
            this.f28610b = -1;
            return false;
        }
        m29857a();
        int i10 = this.f28610b - 1;
        this.f28610b = i10;
        this.f28610b = Math.max(i10, -1);
        m29866g();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m29861b() {
        View viewM29856i = m29856i();
        if (viewM29856i == null) {
            return true;
        }
        viewM29856i.post(new c(this, viewM29856i));
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m29855a(View view) {
        this.f28611c = false;
        view.post(new a(this, view));
    }

    /* JADX INFO: renamed from: a */
    public boolean m29859a(int i10) {
        return i10 >= 0 && i10 < m29863d().size();
    }

    /* JADX INFO: renamed from: a */
    public void m29858a(WeakReference<View> weakReference) {
        int iM29860b = m29860b(weakReference);
        if (iM29860b < 0) {
            int size = this.f28609a.size() - 1;
            this.f28610b = size;
            this.f28612d = size;
        } else {
            this.f28610b = iM29860b;
            this.f28612d = iM29860b;
        }
    }
}
