
/*
 * Copyright 2021 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * Personalizado por Ariana Elizabeth Villota Jácome.
 * Escuela Politécnica Nacional - 2026.
 */

package com.google.ar.core.examples.kotlin.helloar

import android.graphics.Color
import android.opengl.GLSurfaceView
import android.view.View
import android.widget.ImageButton
import android.widget.PopupMenu
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import com.google.ar.core.Config
import com.google.ar.core.examples.java.common.helpers.SnackbarHelper
import com.google.ar.core.examples.java.common.helpers.TapHelper

class HelloArView(val activity: HelloArActivity) :
  DefaultLifecycleObserver {

  private val oliveColor = Color.parseColor("#485D3E")
  private val secondaryColor = Color.parseColor("#728065")

  val root = View.inflate(
    activity,
    R.layout.activity_main,
    null
  )

  val surfaceView =
    root.findViewById<GLSurfaceView>(R.id.surfaceview)

  val settingsButton =
    root.findViewById<ImageButton>(R.id.settings_button).apply {

      contentDescription = "Configuración de Explora AR"

      setOnClickListener { view ->

        PopupMenu(activity, view).apply {

          inflate(R.menu.settings_menu)

          menu.findItem(R.id.depth_settings)?.title =
            "Configuración de profundidad"

          menu.findItem(R.id.instant_placement_settings)?.title =
            "Colocación instantánea"

          setOnMenuItemClickListener { item ->

            when (item.itemId) {

              R.id.depth_settings -> {
                launchDepthSettingsMenuDialog()
                true
              }

              R.id.instant_placement_settings -> {
                launchInstantPlacementSettingsMenuDialog()
                true
              }

              else -> false
            }
          }

          show()
        }
      }
    }

  val session
    get() = activity.arCoreSessionHelper.session

  val snackbarHelper = SnackbarHelper()

  val tapHelper = TapHelper(activity).also {
    surfaceView.setOnTouchListener(it)
  }

  override fun onResume(owner: LifecycleOwner) {
    surfaceView.onResume()
  }

  override fun onPause(owner: LifecycleOwner) {
    surfaceView.onPause()
  }

  // Personalización de los botones de los diálogos.

  private fun showStyledDialog(
    builder: AlertDialog.Builder
  ) {

    val dialog = builder.create()

    dialog.setOnShowListener {

      dialog.getButton(AlertDialog.BUTTON_POSITIVE)
        ?.setTextColor(oliveColor)

      dialog.getButton(AlertDialog.BUTTON_NEGATIVE)
        ?.setTextColor(secondaryColor)

      dialog.getButton(AlertDialog.BUTTON_NEUTRAL)
        ?.setTextColor(secondaryColor)
    }

    dialog.show()
  }

  // Mensaje cuando ARCore no tiene una sesión disponible.

  private fun showSessionUnavailable() {

    showStyledDialog(
      AlertDialog.Builder(activity)
        .setTitle("Realidad aumentada no disponible")
        .setMessage(
          "No se ha iniciado una sesión de realidad aumentada. " +
                  "Comprueba la compatibilidad del dispositivo " +
                  "y los permisos de la cámara."
        )
        .setPositiveButton("Entendido", null)
    )
  }

  // Configuración de profundidad y oclusión.

  fun showOcclusionDialogIfNeeded() {

    val session = session ?: return

    val isDepthSupported =
      session.isDepthModeSupported(
        Config.DepthMode.AUTOMATIC
      )

    if (
      !activity.depthSettings.shouldShowDepthEnableDialog() ||
      !isDepthSupported
    ) {
      return
    }

    showStyledDialog(
      AlertDialog.Builder(activity)

        .setTitle(R.string.options_title_with_depth)

        .setMessage(R.string.depth_use_explanation)

        .setPositiveButton(
          R.string.button_text_enable_depth
        ) { _, _ ->

          activity.depthSettings
            .setUseDepthForOcclusion(true)
        }

        .setNegativeButton(
          R.string.button_text_disable_depth
        ) { _, _ ->

          activity.depthSettings
            .setUseDepthForOcclusion(false)
        }
    )
  }

  // Configuración de colocación instantánea.

  private fun launchInstantPlacementSettingsMenuDialog() {

    if (session == null) {
      showSessionUnavailable()
      return
    }

    val strings = activity.resources.getStringArray(
      R.array.instant_placement_options_array
    )

    val checked = booleanArrayOf(
      activity.instantPlacementSettings
        .isInstantPlacementEnabled
    )

    showStyledDialog(
      AlertDialog.Builder(activity)

        .setTitle(
          R.string.options_title_instant_placement
        )

        .setMultiChoiceItems(
          strings,
          checked
        ) { _, which, isChecked ->

          checked[which] = isChecked
        }

        .setPositiveButton(
          R.string.done
        ) { _, _ ->

          val session =
            session ?: return@setPositiveButton

          activity.instantPlacementSettings
            .isInstantPlacementEnabled = checked[0]

          activity.configureSession(session)
        }

        .setNegativeButton("Cancelar", null)
    )
  }

  // Configuración de profundidad del dispositivo.

  private fun launchDepthSettingsMenuDialog() {

    val session = session

    if (session == null) {
      showSessionUnavailable()
      return
    }

    val checkboxes = booleanArrayOf(

      activity.depthSettings
        .useDepthForOcclusion(),

      activity.depthSettings
        .depthColorVisualizationEnabled()
    )

    if (
      session.isDepthModeSupported(
        Config.DepthMode.AUTOMATIC
      )
    ) {

      val stringArray =
        activity.resources.getStringArray(
          R.array.depth_options_array
        )

      showStyledDialog(
        AlertDialog.Builder(activity)

          .setTitle(
            R.string.options_title_with_depth
          )

          .setMultiChoiceItems(
            stringArray,
            checkboxes
          ) { _, which, isChecked ->

            checkboxes[which] = isChecked
          }

          .setPositiveButton(
            R.string.done
          ) { _, _ ->

            activity.depthSettings
              .setUseDepthForOcclusion(
                checkboxes[0]
              )

            activity.depthSettings
              .setDepthColorVisualizationEnabled(
                checkboxes[1]
              )
          }

          .setNegativeButton("Cancelar", null)
      )

    } else {

      showStyledDialog(
        AlertDialog.Builder(activity)

          .setTitle(
            R.string.options_title_without_depth
          )

          .setMessage(
            "Puedes utilizar las funciones básicas " +
                    "de realidad aumentada si tu dispositivo " +
                    "es compatible con ARCore, aunque los " +
                    "efectos de profundidad no estén disponibles."
          )

          .setPositiveButton("Entendido", null)
      )
    }
  }
}
