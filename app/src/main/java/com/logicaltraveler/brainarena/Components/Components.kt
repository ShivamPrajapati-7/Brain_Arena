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



@Composable
fun SubmitAnswerButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String = "SUBMIT ANSWER",
    enabled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    // Subtle press-down depth effect
    val shadowElevation by animateDpAsState(if (isPressed) 2.dp else 6.dp, label = "shadow")
    val verticalOffset by animateDpAsState(if (isPressed) 2.dp else 0.dp, label = "offset")

    val pillShape = RoundedCornerShape(50)

    // Color palette matched from the image


    Box(
        modifier = modifier
            .offset(y = verticalOffset)
            .shadow(
                elevation = shadowElevation,
                shape = pillShape,
                ambientColor = Color.Black.copy(alpha = 0.45f),
                spotColor = Color.Black.copy(alpha = 0.45f)
            )
            .clip(pillShape)
            // Outer dark green border
            .background(outerBorderColor)
            .padding(2.5.dp)
            .clip(pillShape)
            // Bottom 3D lip
            .background(bottomLipColor)
            .padding(bottom = if (isPressed) 1.dp else 4.dp)
            .clip(pillShape)
            // Main glossy gradient body
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(topGreen, midGreen, bottomGreen)
                )
            )
            // Subtle inner bright rim
            .border(
                width = 1.dp,
                color = innerRimColor.copy(alpha = 0.65f),
                shape = pillShape
            )
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null, // Custom press feedback used instead of ripple
                onClick = onClick
            )
            .height(54.dp),
        contentAlignment = Alignment.Center
    ) {
        // Top-left glossy highlight curve
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp, vertical = 5.dp)
        ) {
            // Soft top gloss band
            drawRoundRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.32f),
                        Color.White.copy(alpha = 0.0f)
                    ),
                    startY = 0f,
                    endY = size.height * 0.45f
                ),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(size.height / 2f)
            )

            // Small curved specular dot on the left shoulder
            drawArc(
                color = Color.White.copy(alpha = 0.55f),
                startAngle = 195f,
                sweepAngle = 45f,
                useCenter = false,
                topLeft = Offset(2.dp.toPx(), 1.dp.toPx()),
                size = androidx.compose.ui.geometry.Size(26.dp.toPx(), 20.dp.toPx()),
                style = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        // Content: Text + White Checkmark Badge
        Row(
            modifier = Modifier.padding(start = 26.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = text,
                style = TextStyle(
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.5.sp,
                    shadow = Shadow(
                        color = outerBorderColor.copy(alpha = 0.85f),
                        offset = Offset(0f, 2.5f),
                        blurRadius = 3f
                    )
                )
            )

            // White circular checkmark badge
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .shadow(2.dp, CircleShape)
                    .clip(CircleShape)
                    .background(Color.White)
                    .border(2.dp, outerBorderColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(16.dp)) {
                    val path = Path().apply {
                        moveTo(size.width * 0.12f, size.height * 0.55f)
                        lineTo(size.width * 0.38f, size.height * 0.80f)
                        lineTo(size.width * 0.88f, size.height * 0.22f)
                    }
                    drawPath(
                        path = path,
                        color = Color(0xFF288220),
                        style = Stroke(
                            width = 3.dp.toPx(),
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round
                        )
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFD9F0FA)
@Composable
private fun SubmitAnswerButtonPreview() {
    Box(modifier = Modifier.padding(24.dp)) {
        SubmitAnswerButton(onClick = {})
    }
}
