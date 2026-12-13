package black.android.app.servertransaction;

import java.util.List;

import com.ensapra.whitebox.reflection.annotation.BClassName;
import com.ensapra.whitebox.reflection.annotation.BField;

@BClassName("android.app.servertransaction.ActivityResultItem")
public interface ActivityResultItem {
    @BField
    List mResultInfoList();
}
