package realism.my.entity;

import net.minecraft.resources.Identifier;
import realism.my.RealismGarden;

/** Daftar 100 skin (50 cewek + 50 cowok). Nama file = textures/entity/skin/<id>.png */
public final class SkinNpcSkins {
	public static final String[] IDS = {
        "cowok_01_adit",
        "cowok_02_bima",
        "cowok_03_candra",
        "cowok_04_damar",
        "cowok_05_eko",
        "cowok_06_fajar",
        "cowok_07_galih",
        "cowok_08_hadi",
        "cowok_09_indra",
        "cowok_10_joko",
        "cowok_11_krisna",
        "cowok_12_lukman",
        "cowok_13_mario",
        "cowok_14_nanda",
        "cowok_15_oscar",
        "cowok_16_putra",
        "cowok_17_raka",
        "cowok_18_surya",
        "cowok_19_tegar",
        "cowok_20_umar",
        "cowok_21_vino",
        "cowok_22_wawan",
        "cowok_23_yoga",
        "cowok_24_zaki",
        "cowok_25_arga",
        "cowok_26_bagas",
        "cowok_27_cakra",
        "cowok_28_elang",
        "cowok_29_farel",
        "cowok_30_gilang",
        "cowok_31_haris",
        "cowok_32_ivan",
        "cowok_33_jati",
        "cowok_34_kevin",
        "cowok_35_leo",
        "cowok_36_mahesa",
        "cowok_37_naufal",
        "cowok_38_okta",
        "cowok_39_panji",
        "cowok_40_rafli",
        "cowok_41_satria",
        "cowok_42_tito",
        "cowok_43_ucok",
        "cowok_44_vikram",
        "cowok_45_wisnu",
        "cowok_46_xavier",
        "cowok_47_yusuf",
        "cowok_48_arya",
        "cowok_49_rizky",
        "cowok_50_bayu",
	};

	private SkinNpcSkins() {}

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
		return Identifier.fromNamespaceAndPath(RealismGarden.MOD_ID, "textures/entity/skin/" + IDS[clamp(variant)] + ".png");
	}
}
