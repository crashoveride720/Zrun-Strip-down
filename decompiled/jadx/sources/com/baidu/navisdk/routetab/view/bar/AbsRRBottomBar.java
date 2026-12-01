package com.baidu.navisdk.routetab.view.bar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbsRRBottomBar extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    protected InterfaceC6417b f29577a;

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.bar.AbsRRBottomBar$a */
    public enum EnumC6416a {
        TO_LIGHT_NAV(0),
        TO_PRO_NAV(1),
        REAL_DEPART_TIME(2),
        DEPART_RIGHT_NOW(3),
        ADD_TO_ASSISTANT(4),
        TO_COMMUTE(5),
        TO_EDOG_CHALLENGE(6),
        TO_PLATE_INPUT(7);


        /* JADX INFO: renamed from: a */
        int f29587a;

        EnumC6416a(int i10) {
            this.f29587a = i10;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "ClickType{typeVal=" + this.f29587a + '}';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.bar.AbsRRBottomBar$b */
    public interface InterfaceC6417b {
        /* JADX INFO: renamed from: a */
        void m31264a(EnumC6416a enumC6416a);
    }

    public AbsRRBottomBar(Context context) {
        super(context);
    }

    public void setBtnClickListener(InterfaceC6417b interfaceC6417b) {
        this.f29577a = interfaceC6417b;
    }

    public AbsRRBottomBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbsRRBottomBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
