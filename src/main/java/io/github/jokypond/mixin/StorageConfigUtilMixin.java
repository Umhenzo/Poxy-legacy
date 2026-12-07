package io.github.jokypond.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.lang.reflect.Field;

@Mixin(targets = "me.cortex.voxy.common.StorageConfigUtil")
public abstract class StorageConfigUtilMixin {
    @Inject(method = "createDefaultSerializer", at = @At("TAIL"))
    private static void poxy$selectLmdb(CallbackInfoReturnable<?> cir) {
        try {
            Object serializer = cir.getReturnValue();
            Field storageField = findField(serializer.getClass(), "storage");
            Object compression = storageField.get(serializer);

            Class<?> lmdbConfig = Class.forName(
                    "me.cortex.voxy.common.config.storage.lmdb.LMDBStorageBackend$Config"
            );
            Object lmdb = lmdbConfig.getDeclaredConstructor().newInstance();

            Field delegateField = findField(compression.getClass(), "delegate");
            delegateField.set(compression, lmdb);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(
                    "Poxy Legacy could not select Voxy's LMDB backend. Check that the installed Voxy build includes LMDBStorageBackend.",
                    e
            );
        }
    }

    private static Field findField(Class<?> type, String name) throws NoSuchFieldException {
        Class<?> current = type;
        while (current != null) {
            try {
                Field field = current.getDeclaredField(name);
                field.setAccessible(true);
                return field;
            } catch (NoSuchFieldException ignored) {
                current = current.getSuperclass();
            }
        }
        throw new NoSuchFieldException(name);
    }
}
