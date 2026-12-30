package com.logicaltraveler.brainarena.Components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.node.ModifierNodeElement
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.logicaltraveler.brainarena.ui.theme.DarkBlur
import com.logicaltraveler.brainarena.ui.theme.DarkGreen
import com.logicaltraveler.brainarena.ui.theme.bottomGreen
import com.logicaltraveler.brainarena.ui.theme.bottomLipColor
import com.logicaltraveler.brainarena.ui.theme.innerRimColor
import com.logicaltraveler.brainarena.ui.theme.midGreen
import com.logicaltraveler.brainarena.ui.theme.outerBorderColor
import com.logicaltraveler.brainarena.ui.theme.topGreen


@Composable
fun InputField(modifier: Modifier= Modifier,
               valueState: MutableState<String>,
               enabled:Boolean,
               placeholder:String,
               keyboardType: KeyboardType)
{
    val isPassword = keyboardType == KeyboardType.Password

    OutlinedTextField(
        value = valueState.value,
        onValueChange = {valueState.value=it},
        Modifier.fillMaxWidth(),
        enabled = enabled,
        placeholder = {Text(placeholder)},
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType=keyboardType),
        shape = RoundedCornerShape(10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color(DarkGreen.toArgb()),
            unfocusedBorderColor = Color.Green,
            errorBorderColor = Color.Red),
        visualTransformation = if(isPassword){
            PasswordVisualTransformation()
        }else{
            VisualTransformation.None
        }
        )
}


@Composable
fun CredBtns(modifier: Modifier= Modifier,
             onclick: () -> Unit,
             Color: Color,
             text:String,
             isLoading: Boolean=false)
{
    Button(
        onClick = onclick,
        modifier = modifier,
        enabled = !isLoading,
        contentPadding = PaddingValues(10.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(Color(Color.toArgb()))
    ) {
       if(isLoading)
       {
           CircularProgressIndicator(Modifier.size(20.dp),
               color = DarkGreen,
               strokeWidth = 2.dp)
       }
        else{
           Text(text,
               fontSize = 18.sp)       }
    }
}

@Composable
fun TextDivider(
    text: String
)
{
    Row(Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(
            Modifier.weight(1f),

            thickness = 1.dp,
            color = Color.Gray
        )
        Text(
            text = text,
            Modifier.padding(horizontal = 10.dp),
            color = Color.Gray,
            fontWeight = FontWeight.Medium,

        )
        HorizontalDivider(
            Modifier.weight(1f),
            thickness = 1.dp,
            color = Color.Gray
        )
    }
}
