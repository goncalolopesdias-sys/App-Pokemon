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

package com.skydoves.pokedex.core.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.skydoves.pokedex.core.database.entity.PokemonEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PokemonDao {

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertPokemonList(pokemonList: List<PokemonEntity>)

  @Query("SELECT * FROM PokemonEntity WHERE page = :page_")
  suspend fun getPokemonList(page_: Int): List<PokemonEntity>

  @Query("SELECT * FROM PokemonEntity WHERE page <= :page_")
  suspend fun getAllPokemonList(page_: Int): List<PokemonEntity>

  /**
   * Toggles (or explicitly sets) the favorite flag for a single Pokemon.
   * Runs asynchronously through Kotlin Coroutines, off the main thread.
   */
  @Query("UPDATE PokemonEntity SET isFavorite = :isFavorite WHERE name = :name_")
  suspend fun updateFavorite(name_: String, isFavorite: Boolean)

  /**
   * Observes the list of favorite Pokemons reactively. Any insert/update on the table
   * that affects favorites will automatically re-emit a new list through this Flow.
   */
  @Query("SELECT * FROM PokemonEntity WHERE isFavorite = 1 ORDER BY name ASC")
  fun getFavoritePokemonListFlow(): Flow<List<PokemonEntity>>
}
