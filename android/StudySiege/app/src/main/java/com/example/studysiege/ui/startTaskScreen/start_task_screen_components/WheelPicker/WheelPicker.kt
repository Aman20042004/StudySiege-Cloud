package com.example.studysiege.ui.startTaskScreen.start_task_screen_components.WheelPicker

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun WheelPicker(

    value: Int,

    range: IntRange,

    onValueChange: (Int) -> Unit

) {

    val itemCount = Int.MAX_VALUE

    val middle = itemCount / 2

    val startIndex =
        middle - (middle % range.count()) + value

    val state = rememberLazyListState(
        initialFirstVisibleItemIndex = startIndex
    )

    LaunchedEffect(state) {

        snapshotFlow {

            state.firstVisibleItemIndex

        }.collect { index ->

            val newValue =
                range.first +
                        (index % range.count())

            if (newValue != value) {

                onValueChange(newValue)
            }
        }
    }

    Box(

        modifier = Modifier
            .height(180.dp)
            .width(80.dp)

    ) {

        LazyColumn(

            state = state,

            horizontalAlignment =
                Alignment.CenterHorizontally

        ) {

            items(itemCount) { index ->

                val item =
                    range.first +
                            (index % range.count())

                val selected =
                    item == value

                Text(

                    text =
                        item
                            .toString()
                            .padStart(2, '0'),

                    color =
                        if (selected)
                            Color(0xFF00FF88)   // Neon Green
                        else
                            Color.Gray,

                    fontSize =
                        if (selected)
                            30.sp
                        else
                            18.sp,

                    fontWeight =
                        if (selected)
                            FontWeight.ExtraBold
                        else
                            FontWeight.Normal,

                    modifier =
                        Modifier
                            .padding(vertical = 10.dp)
                )
            }
        }

        Divider(

            modifier =
                Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth(),

            color =
                Color(0xFF8A5CFF),

            thickness = 1.dp
        )
    }
}