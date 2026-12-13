package black.com.android.internal.content;

import android.content.Intent;

import com.ensapra.whitebox.reflection.annotation.BClassName;
import com.ensapra.whitebox.reflection.annotation.BConstructor;

@BClassName("com.android.internal.content.ReferrerIntent")
public interface ReferrerIntent {
    @BConstructor
    Intent _new(Intent Intent0, String String1);
}
