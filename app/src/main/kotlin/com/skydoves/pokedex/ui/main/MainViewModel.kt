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

package com.skydoves.pokedex.ui.main

import androidx.annotation.MainThread
import androidx.databinding.Bindable
import androidx.lifecycle.viewModelScope
import com.skydoves.bindables.BindingViewModel
import com.skydoves.bindables.asBindingProperty
import com.skydoves.bindables.bindingProperty
import com.skydoves.pokedex.core.model.Pokemon
import com.skydoves.pokedex.core.repository.MainRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
  private val mainRepository: MainRepository,
) : BindingViewModel() {

  @get:Bindable
  var isLoading: Boolean by bindingProperty(false)
    private set

  @get:Bindable
  var toastMessage: String? by bindingProperty(null)
    private set

  /** Holds whatever the user has currently typed into the search bar. */
  @get:Bindable
  var searchQuery: String by bindingProperty("")
    private set

  private val pokemonFetchingIndex: MutableStateFlow<Int> = MutableStateFlow(0)

  /** Bumped after a favorite toggle so the currently loaded page is re-read from Room. */
  private val refreshTrigger: MutableStateFlow<Int> = MutableStateFlow(0)

  private val pokemonListFlow = combine(
    pokemonFetchingIndex,
    refreshTrigger,
  ) { page, _ -> page }.flatMapLatest { page ->
    mainRepository.fetchPokemonList(
      page = page,
      onStart = { isLoading = true },
      onComplete = { isLoading = false },
      onError = { toastMessage = it },
    )
  }

  private val searchQueryFlow: MutableStateFlow<String> = MutableStateFlow("")

  /**
   * The list actually rendered on screen: the fetched/paginated [pokemonList] filtered in
   * real time against [searchQueryFlow] using Kotlin's high-order collection function
   * [Iterable.filter], as requested for the search feature.
   */
  private val filteredPokemonListFlow = combine(
    pokemonListFlow,
    searchQueryFlow,
  ) { pokemons, query ->
    if (query.isBlank()) {
      pokemons
    } else {
      pokemons.filter { pokemon -> pokemon.name.contains(query, ignoreCase = true) }
    }
  }

  @get:Bindable
  val pokemonList: List<Pokemon> by filteredPokemonListFlow.asBindingProperty(
    viewModelScope,
    emptyList(),
  )

  init {
    Timber.d("init MainViewModel")
  }

  @MainThread
  fun fetchNextPokemonList() {
    if (!isLoading) {
      pokemonFetchingIndex.value++
    }
  }

  /** Updates the current search term; [pokemonList] re-filters automatically. */
  @MainThread
  fun updateSearchQuery(query: String) {
    searchQuery = query
    searchQueryFlow.value = query
  }

  /** Toggles the favorite state of [pokemon], persisting the change through Room. */
  @MainThread
  fun toggleFavorite(pokemon: Pokemon) {
    viewModelScope.launch {
      mainRepository.toggleFavorite(pokemon)
      refreshTrigger.value++
    }
  }
}
