package com.project.zovalspaces.feature.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.draw.rotate
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.project.zovalspaces.R
import com.project.zovalspaces.ui.theme.DarkSlate
import com.project.zovalspaces.ui.theme.InkNavy
import com.project.zovalspaces.ui.theme.WarmParchment
import com.project.zovalspaces.ui.theme.ZovalSpacesTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(InkNavy, DarkSlate),
                ),
            ),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Spaces",
                style = MaterialTheme.typography.headlineLarge,
                color = WarmParchment,
                modifier = Modifier.fillMaxWidth().padding(35.dp)
            )
        }
        Image(painter = painterResource(R.drawable.corner_img),
            modifier = Modifier
                .size(96.dp)
                .alpha(1f)
                .align(Alignment.TopStart)
                .padding(6.dp)
                .rotate(90f),
            contentDescription = null
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    ZovalSpacesTheme {
        HomeScreen()
    }
}
