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

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ImageButton
import androidx.activity.viewModels
import androidx.annotation.VisibleForTesting
import androidx.appcompat.widget.AppCompatEditText
import com.skydoves.bindables.BindingActivity
import com.skydoves.pokedex.R
import com.skydoves.pokedex.databinding.ActivityMainBinding
import com.skydoves.pokedex.ui.favorite.FavoriteActivity
import com.skydoves.transformationlayout.onTransformationStartContainer
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BindingActivity<ActivityMainBinding>(R.layout.activity_main) {

  @get:VisibleForTesting
  internal val viewModel: MainViewModel by viewModels()

  override fun onCreate(savedInstanceState: Bundle?) {
    onTransformationStartContainer()
    super.onCreate(savedInstanceState)
    binding {
      adapter = PokemonAdapter(onFavoriteClick = viewModel::toggleFavorite)
      vm = viewModel
    }

    // toolbar_home.xml is a plain (non-databinding) include, so its children are looked up
    // through the root view rather than via generated sub-binding fields.
    binding.root.findViewById<AppCompatEditText>(R.id.searchEditText).addTextChangedListener(
      object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) =
          Unit

        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
          viewModel.updateSearchQuery(s?.toString().orEmpty())
        }

        override fun afterTextChanged(s: Editable?) = Unit
      },
    )

    binding.root.findViewById<ImageButton>(R.id.favoritesButton).setOnClickListener {
      startActivity(Intent(this, FavoriteActivity::class.java))
    }
  }
}
