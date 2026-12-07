package io.github.jokypond;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.io.File;
import java.util.List;
import java.util.Set;

public final class PoxyMixinPlugin implements IMixinConfigPlugin {
    public static boolean isAndroid() {
        return new File("/system/lib64/libandroid.so").exists()
                || new File("/system/lib/libandroid.so").exists();
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return isAndroid();
    }

    @Override public void onLoad(String mixinPackage) {}
    @Override public String getRefMapperConfig() { return null; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
