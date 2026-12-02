package realism.my.entity;

import net.minecraft.resources.Identifier;
import realism.my.RealismGarden;

/**
 * Daftar 100 skin (50 cewek + 50 cowok). Nama file =
 * textures/entity/skin/<id>.png
 */
public final class SkinNpcSkins0 {
        public static final String[] IDS = {
                        "cewek_01_aisyah",
                        "cewek_02_bunga",
                        "cewek_03_citra",
                        "cewek_04_dewi",
                        "cewek_05_eka",
                        "cewek_06_fitri",
                        "cewek_07_gita",
                        "cewek_08_hana",
                        "cewek_09_indah",
                        "cewek_10_juwita",
                        "cewek_11_kirana",
                        "cewek_12_laras",
                        "cewek_13_maya",
                        "cewek_14_nadia",
                        "cewek_15_olivia",
                        "cewek_16_putri",
                        "cewek_17_qori",
                        "cewek_18_rina",
                        "cewek_19_sari",
                        "cewek_20_tari",
                        "cewek_21_ulfa",
                        "cewek_22_vina",
                        "cewek_23_wulan",
                        "cewek_24_xena",
                        "cewek_25_yuni",
                        "cewek_26_zahra",
                        "cewek_27_alya",
                        "cewek_28_bella",
                        "cewek_29_cantika",
                        "cewek_30_diana",
                        "cewek_31_elsa",
                        "cewek_32_farah",
                        "cewek_33_gladys",
                        "cewek_34_hera",
                        "cewek_35_ines",
                        "cewek_36_jasmine",
                        "cewek_37_kayla",
                        "cewek_38_luna",
                        "cewek_39_mira",
                        "cewek_40_nova",
                        "cewek_41_ocha",
                        "cewek_42_prisca",
                        "cewek_43_queenza",
                        "cewek_44_rara",
                        "cewek_45_salsa",
                        "cewek_46_tiara",
                        "cewek_47_una",
                        "cewek_48_vera",
                        "cewek_49_winda",
                        "cewek_50_yasmin",
        };

        private SkinNpcSkins0() {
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
