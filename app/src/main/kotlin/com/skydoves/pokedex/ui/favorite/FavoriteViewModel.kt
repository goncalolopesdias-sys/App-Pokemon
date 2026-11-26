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

package com.skydoves.pokedex.ui.favorite

import androidx.annotation.MainThread
import androidx.databinding.Bindable
import androidx.lifecycle.viewModelScope
import com.skydoves.bindables.BindingViewModel
import com.skydoves.bindables.asBindingProperty
import com.skydoves.bindables.bindingProperty
import com.skydoves.pokedex.core.model.Pokemon
import com.skydoves.pokedex.core.repository.MainRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

/**
 * Exposes the list of favorite Pokemon, reactively updated straight from Room through
 * [MainRepository.fetchFavoritePokemonList] (backed by Kotlin Coroutines/Flow), so removing a
 * favorite here or on the main list is instantly reflected in both screens.
 */
@HiltViewModel
class FavoriteViewModel @Inject constructor(
  private val mainRepository: MainRepository,
) : BindingViewModel() {

  @get:Bindable
  var isLoading: Boolean by bindingProperty(false)
    private set

  @get:Bindable
  val favoritePokemonList: List<Pokemon> by mainRepository.fetchFavoritePokemonList()
    .asBindingProperty(viewModelScope, emptyList())

  init {
    Timber.d("init FavoriteViewModel")
  }

  @MainThread
  fun toggleFavorite(pokemon: Pokemon) {
    viewModelScope.launch {
      mainRepository.toggleFavorite(pokemon)
    }
  }
}
