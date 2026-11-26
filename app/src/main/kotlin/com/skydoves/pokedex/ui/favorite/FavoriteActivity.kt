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

import android.os.Bundle
import androidx.activity.viewModels
import androidx.annotation.VisibleForTesting
import com.skydoves.bindables.BindingActivity
import com.skydoves.pokedex.R
import com.skydoves.pokedex.databinding.ActivityFavoriteBinding
import com.skydoves.pokedex.ui.main.PokemonAdapter
import dagger.hilt.android.AndroidEntryPoint

/**
 * Shows every Pokemon the user has marked as favorite. The list is a live [kotlinx.coroutines.flow.Flow]
 * straight from Room, so favoriting/un-favoriting anywhere in the app is reflected here immediately.
 */
@AndroidEntryPoint
class FavoriteActivity : BindingActivity<ActivityFavoriteBinding>(R.layout.activity_favorite) {

  @get:VisibleForTesting
  internal val viewModel: FavoriteViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    binding {
      adapter = PokemonAdapter(onFavoriteClick = viewModel::toggleFavorite)
      vm = viewModel
    }
  }
}
