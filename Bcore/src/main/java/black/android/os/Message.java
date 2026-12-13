package black.android.os;


import com.ensapra.whitebox.reflection.annotation.BClassName;
import com.ensapra.whitebox.reflection.annotation.BStaticMethod;

@BClassName("android.os.Message")
public interface Message {
    @BStaticMethod
    void updateCheckRecycle(int int0);
}
