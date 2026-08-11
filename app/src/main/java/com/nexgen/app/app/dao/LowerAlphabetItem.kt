package com.nexgen.app.app.models

import com.Kids.ABC.Training.Alphabet.app.R

data class LowerAlphabetItem(
    val letter: String,
    val word: String,
    val imageRes: Int,
    val soundRes: Int
) {
    companion object {
        val items = listOf(
            LowerAlphabetItem("a", "apple", R.drawable.apple, R.raw.a_apple),
            LowerAlphabetItem("b", "balloon", R.drawable.balloon, R.raw.b_balloon),
            LowerAlphabetItem("c", "car", R.drawable.car, R.raw.c_car),
            LowerAlphabetItem("d", "dog", R.drawable.drum, R.raw.d_drum),
            LowerAlphabetItem("e", "egg", R.drawable.egg, R.raw.e_egg),
            LowerAlphabetItem("f", "flower", R.drawable.flower, R.raw.f_flower),
            LowerAlphabetItem("g", "glass", R.drawable.glass, R.raw.g_glass),
            LowerAlphabetItem("h", "hammer", R.drawable.hammer, R.raw.h_hammer),
            LowerAlphabetItem("i", "iron", R.drawable.iron, R.raw.i_iron),
            LowerAlphabetItem("j", "jug", R.drawable.jugg, R.raw.j_jug),
            LowerAlphabetItem("k", "kangaroo", R.drawable.kangaroo, R.raw.k_kangaroo),
            LowerAlphabetItem("l", "lamp", R.drawable.lamp, R.raw.l_lamp),
            LowerAlphabetItem("m", "motor", R.drawable.motor, R.raw.m_motor),
            LowerAlphabetItem("n", "nail", R.drawable.nail, R.raw.n_nail),
            LowerAlphabetItem("o", "octopus", R.drawable.octopus, R.raw.o_octopus),
            LowerAlphabetItem("p", "parrot", R.drawable.parrot, R.raw.p_parrot),
            LowerAlphabetItem("q", "quail", R.drawable.quail, R.raw.q_quail),
            LowerAlphabetItem("r", "rabbit", R.drawable.rabbit, R.raw.r_rabbit),
            LowerAlphabetItem("s", "snow-man", R.drawable.snowmen, R.raw.s_snowmen),
            LowerAlphabetItem("t", "tree", R.drawable.tree, R.raw.t_tree),
            LowerAlphabetItem("u", "unicorn", R.drawable.unicorn, R.raw.u_unicorn),
            LowerAlphabetItem("v", "van", R.drawable.van, R.raw.v_van),
            LowerAlphabetItem("w", "watch", R.drawable.watch, R.raw.w_watch),
            LowerAlphabetItem("x", "xerox", R.drawable.xerox, R.raw.x_xerox),
            LowerAlphabetItem("y", "yacht", R.drawable.yacht, R.raw.y_yacht),
            LowerAlphabetItem("z", "zoo", R.drawable.zoo, R.raw.z_zoo)
        )


        fun getByLetter(letter: String): LowerAlphabetItem? {
            return items.find { it.letter.equals(letter, ignoreCase = true) }
        }
    }
}
