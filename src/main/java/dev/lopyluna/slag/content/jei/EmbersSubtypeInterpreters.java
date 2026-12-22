package dev.lopyluna.slag.content.jei;

import dev.lopyluna.slag.register.AllDataComponents;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;

@SuppressWarnings("all")
public class EmbersSubtypeInterpreters {
    public static final DynamicPartSubtype PART_INSTANCE = new DynamicPartSubtype();
    public static final MoldSubtype MOLD_INSTANCE = new MoldSubtype();

    public static class DynamicPartSubtype extends SimpleInterpreterAdapter<ItemStack> {
        private DynamicPartSubtype() {
            super((stack, ctx) -> {
                var materialId = stack.get(AllDataComponents.MATERIAL_TYPE);
                var partId = stack.get(AllDataComponents.PART_TYPE);
                var builtId = stack.get(AllDataComponents.BUILT);

                if (materialId == null || partId == null) return "";

                var sb = new StringBuilder();
                sb.append("material:").append(materialId).append(';');
                sb.append("part:").append(partId).append(';');
                if (builtId != null) sb.append("built:").append(builtId).append(';');

                return sb.toString();
            });
        }
    }

    public static class MoldSubtype extends SimpleInterpreterAdapter<ItemStack> {
        private MoldSubtype() {
            super((stack, ctx) -> {
                var cast = stack.get(AllDataComponents.CAST_TYPE);
                return cast == null ? "" : "cast:" + cast.location() + ';';
            });
        }
    }

    @ParametersAreNonnullByDefault
    private static class SimpleInterpreterAdapter<T> implements ISubtypeInterpreter<T> {
        private final IInterpreter<T> interpreter;
        public SimpleInterpreterAdapter(IInterpreter<T> interpreter) { this.interpreter = interpreter; }
        @Override
        public Object getSubtypeData(T stack, UidContext ctx) {
            var result = interpreter.apply(stack, ctx);
            if (result.isEmpty()) return null;
            return result;
        }
        @Override public @Nonnull String getLegacyStringSubtypeInfo(T stack, UidContext ctx) { return interpreter.apply(stack, ctx); }
    }
    public interface IInterpreter<T> {
        String apply(T ingredient, UidContext context);
    }
}
