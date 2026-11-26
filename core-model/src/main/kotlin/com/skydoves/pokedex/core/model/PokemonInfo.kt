/*
 * Designed and developed by 2022 skydoves (Jaewoong Eum)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.skydoves.pokedex.core.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import kotlin.math.round
import kotlin.random.Random

@JsonClass(generateAdapter = true)
data class PokemonInfo(
  @field:Json(name = "id")
  val id: Int,
  @field:Json(name = "name") val name: String,
  @field:Json(name = "height") val height: Int,
  @field:Json(name = "weight") val weight: Int,
  @field:Json(name = "base_experience") val experience: Int,
  @field:Json(name = "types") val types: List<TypeResponse>,
  val hp: Int = Random.nextInt(MAX_HP),
  val attack: Int = Random.nextInt(MAX_ATTACK),
  val defense: Int = Random.nextInt(MAX_DEFENSE),
  val speed: Int = Random.nextInt(MAX_SPEED),
  val exp: Int = Random.nextInt(MAX_EXP),
) {

  fun getIdString(): String = String.format("#%03d", id)
  fun getWeightString(): String = String.format("%.1f KG", weight.toFloat() / 10)
  fun getHeightString(): String = String.format("%.1f M", height.toFloat() / 10)
  fun getHpString(): String = " $hp/$MAX_HP"
  fun getAttackString(): String = " $attack/$MAX_ATTACK"
  fun getDefenseString(): String = " $defense/$MAX_DEFENSE"
  fun getSpeedString(): String = " $speed/$MAX_SPEED"
  fun getExpString(): String = " $exp/$MAX_EXP"

  // ---------------------------------------------------------------------
  // Motor de Cálculo de Afinidade Dinâmica (MCA) - Trabalho Prático III
  // ---------------------------------------------------------------------

  /** Categoria primária do Pokémon (slot 1), usada para M_tipo e como base de F_cat. */
  private fun getPrimaryType(): String? =
    types.firstOrNull { it.slot == 1 }?.type?.name ?: types.firstOrNull()?.type?.name

  /** Categoria secundária do Pokémon (slot 2), se existir (Pokémon bitípico). */
  private fun getSecondaryType(): String? = types.firstOrNull { it.slot == 2 }?.type?.name

  /** Valor de Categoria (V_cat) estático, mapeado por categoria oficial da PokéAPI. */
  private fun categoryValue(type: String): Int = when (type.lowercase()) {
    "dragon", "ghost", "steel" -> 10
    "fire", "water", "electric", "ice", "fairy" -> 8
    "grass", "poison", "ground", "flying", "psychic", "dark" -> 6
    "normal", "fighting", "bug", "rock" -> 4
    else -> 0
  }

  /** Fator de Escala de Categorias (F_cat): V_cat único (mono) ou soma de ambos (bitípico). */
  private fun getFCat(): Int {
    val primary = getPrimaryType() ?: return 0
    val vPrimario = categoryValue(primary)
    val secundaria = getSecondaryType()
    return if (secundaria != null) vPrimario + categoryValue(secundaria) else vPrimario
  }

  /** Multiplicador de Tipo (M_tipo), baseado apenas na categoria primária. */
  private fun getMTipo(): Double = when (getPrimaryType()?.lowercase()) {
    "fire", "water", "electric" -> 1.35
    "grass", "bug", "poison" -> 0.75
    else -> 1.00
  }

  /**
   * Índice de Afinidade Dinâmica (IAD):
   * IAD = ( ((HP × F_cat) + (Attack × Speed)) / ((Defense + 1) × (Height + 1)) + Weight ) × M_tipo
   * Arredondado a exatamente duas casas decimais.
   */
  fun getMcaIndex(): Double {
    val fCat = getFCat()
    val mTipo = getMTipo()
    val numerador = (hp * fCat) + (attack * speed)
    val denominador = (defense + 1) * (height + 1)
    val resultado = (numerador.toDouble() / denominador + weight) * mTipo
    return round(resultado * 100) / 100.0
  }

  fun getMcaIndexString(): String = String.format("%.2f", getMcaIndex())

  @JsonClass(generateAdapter = true)
  data class TypeResponse(
    @field:Json(name = "slot") val slot: Int,
    @field:Json(name = "type") val type: Type,
  )

  @JsonClass(generateAdapter = true)
  data class Type(
    @field:Json(name = "name") val name: String,
  )

  companion object {
    const val MAX_HP = 300
    const val MAX_ATTACK = 300
    const val MAX_DEFENSE = 300
    const val MAX_SPEED = 300
    const val MAX_EXP = 1000
  }
}
