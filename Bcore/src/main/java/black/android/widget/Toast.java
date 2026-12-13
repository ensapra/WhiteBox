package black.android.widget;

import android.os.IInterface;

import com.ensapra.whitebox.reflection.annotation.BClassName;
import com.ensapra.whitebox.reflection.annotation.BStaticField;

@BClassName("android.widget.Toast")
public interface Toast {
    @BStaticField
    IInterface sService();
}
