package realism.my.entity;

import net.minecraft.resources.Identifier;
import realism.my.RealismGarden;

/**
 * Daftar 100 skin (50 cewek + 50 cowok). Nama file =
 * textures/entity/skin/<id>.png
 */
public final class SkinNpcSkinsEris {
        public static final String[] IDS = {
                        "eris"
        };

        private SkinNpcSkinsEris() {
        }

        public static int count() {
                return IDS.length;
        }

        private static int clamp(int variant) {
                return Math.floorMod(variant, IDS.length);
        }

        /** Skin cewek memakai lengan slim (3px), cowok lengan biasa (4px). */
        public static boolean isSlim(int variant) {
                return IDS[clamp(variant)].startsWith("cewek");
        }

        public static Identifier texture(int variant) {
                return Identifier.fromNamespaceAndPath(RealismGarden.MOD_ID,
                                "textures/entity/skin/" + IDS[clamp(variant)] + ".png");
        }
}
