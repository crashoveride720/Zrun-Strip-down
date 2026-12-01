package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.R$layout;
import androidx.appcompat.app.DialogInterfaceC0508c;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.f */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnKeyListenerC0537f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC0540i.a {

    /* JADX INFO: renamed from: a */
    public C0536e f2120a;

    /* JADX INFO: renamed from: b */
    public DialogInterfaceC0508c f2121b;

    /* JADX INFO: renamed from: c */
    public C0534c f2122c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0540i.a f2123d;

    public DialogInterfaceOnKeyListenerC0537f(C0536e c0536e) {
        this.f2120a = c0536e;
    }

    /* JADX INFO: renamed from: a */
    public void m2202a() {
        DialogInterfaceC0508c dialogInterfaceC0508c = this.f2121b;
        if (dialogInterfaceC0508c != null) {
            dialogInterfaceC0508c.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
    /* JADX INFO: renamed from: b */
    public void mo1896b(C0536e c0536e, boolean z10) {
        if (z10 || c0536e == this.f2120a) {
            m2202a();
        }
        InterfaceC0540i.a aVar = this.f2123d;
        if (aVar != null) {
            aVar.mo1896b(c0536e, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i.a
    /* JADX INFO: renamed from: c */
    public boolean mo1897c(C0536e c0536e) {
        InterfaceC0540i.a aVar = this.f2123d;
        if (aVar != null) {
            return aVar.mo1897c(c0536e);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void m2203d(IBinder iBinder) {
        C0536e c0536e = this.f2120a;
        DialogInterfaceC0508c.a aVar = new DialogInterfaceC0508c.a(c0536e.m2198w());
        C0534c c0534c = new C0534c(aVar.getContext(), R$layout.abc_list_menu_item_layout);
        this.f2122c = c0534c;
        c0534c.mo2094e(this);
        this.f2120a.m2170b(this.f2122c);
        aVar.m1949a(this.f2122c.m2131a(), this);
        View viewM2143A = c0536e.m2143A();
        if (viewM2143A != null) {
            aVar.m1950b(viewM2143A);
        } else {
            aVar.m1951c(c0536e.m2200y()).setTitle(c0536e.m2201z());
        }
        aVar.m1954f(this);
        DialogInterfaceC0508c dialogInterfaceC0508cCreate = aVar.create();
        this.f2121b = dialogInterfaceC0508cCreate;
        dialogInterfaceC0508cCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f2121b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f2121b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f2120a.m2156O((C0538g) this.f2122c.m2131a().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f2122c.mo2091b(this.f2120a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f2121b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f2121b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f2120a.m2176e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f2120a.performShortcut(i10, keyEvent, 0);
    }
}
