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

package com.skydoves.pokedex.binding

import android.widget.ImageView
import androidx.databinding.BindingAdapter
import com.skydoves.pokedex.R

object PokemonBinding {

  @JvmStatic
  @BindingAdapter("favoriteIcon")
  fun bindFavoriteIcon(view: ImageView, isFavorite: Boolean) {
    view.setImageResource(
      if (isFavorite) R.drawable.ic_star_filled else R.drawable.ic_star_outline,
    )
  }
}
