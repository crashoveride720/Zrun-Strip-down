package p314eo;

import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;

/* JADX INFO: renamed from: eo.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13433d extends AbstractC13430a {
    private final InterfaceC2018i _context;
    private transient InterfaceC2014e<Object> intercepted;

    public AbstractC13433d(InterfaceC2014e<Object> interfaceC2014e) {
        this(interfaceC2014e, interfaceC2014e != null ? interfaceC2014e.getContext() : null);
    }

    @Override // bo.InterfaceC2014e
    public InterfaceC2018i getContext() {
        InterfaceC2018i interfaceC2018i = this._context;
        interfaceC2018i.getClass();
        return interfaceC2018i;
    }

    public final InterfaceC2014e<Object> intercepted() {
        InterfaceC2014e<Object> interfaceC2014eMo8614J0 = this.intercepted;
        if (interfaceC2014eMo8614J0 == null) {
            InterfaceC2015f interfaceC2015f = (InterfaceC2015f) getContext().mo6504j(InterfaceC2015f.f9275h1);
            if (interfaceC2015f == null || (interfaceC2014eMo8614J0 = interfaceC2015f.mo8614J0(this)) == null) {
                interfaceC2014eMo8614J0 = this;
            }
            this.intercepted = interfaceC2014eMo8614J0;
        }
        return interfaceC2014eMo8614J0;
    }

    @Override // p314eo.AbstractC13430a
    public void releaseIntercepted() {
        InterfaceC2014e<?> interfaceC2014e = this.intercepted;
        if (interfaceC2014e != null && interfaceC2014e != this) {
            InterfaceC2018i.b bVarMo6504j = getContext().mo6504j(InterfaceC2015f.f9275h1);
            bVarMo6504j.getClass();
            ((InterfaceC2015f) bVarMo6504j).mo8613E0(interfaceC2014e);
        }
        this.intercepted = C13432c.f75343a;
    }

    public AbstractC13433d(InterfaceC2014e<Object> interfaceC2014e, InterfaceC2018i interfaceC2018i) {
        super(interfaceC2014e);
        this._context = interfaceC2018i;
    }
}
