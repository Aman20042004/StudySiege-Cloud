package com.example.studysiege.ui.Analytics.AnalyticScreenComponents

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studysiege.navigation.model.FocusConsistencyData

@Composable
fun FocusConsistencyCard(
modifier: Modifier = Modifier,
data: FocusConsistencyData

) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),

        shape = RoundedCornerShape(12.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF0B0F1A)
        ),

        border = BorderStroke(
            1.dp,
            Color(0xFF8A5CFF)
        )

    ) {

     /*   Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp)

        ) {

            Text(

                text = "🔥 Focus Consistency",

                color = Color(0xFFB57CFF),

                fontSize = 16.sp,

                fontWeight = FontWeight.Bold

            )

            Spacer(Modifier.height(18.dp))

            Text(

                text = data.currentStreak.toString(),

                color = Color(0xFFB57CFF),

                fontSize = 72.sp,

                fontWeight = FontWeight.ExtraBold,

                modifier = Modifier.align(Alignment.CenterHorizontally)

            )

            Text(

                text = "Current Streak",

                color = Color.White,

                fontSize = 20.sp,

                fontWeight = FontWeight.Bold,

                modifier = Modifier.align(Alignment.CenterHorizontally)

            )

            Spacer(Modifier.height(4.dp))

            Text(

                text = "\"${data.currentStreak} Green Days\"",

                color = Color(0xFF00FF88),

                fontSize = 16.sp,

                modifier = Modifier.align(Alignment.CenterHorizontally)

            )

            Spacer(Modifier.height(22.dp))

            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement = Arrangement.spacedBy(12.dp)

            ) {


            }

            Spacer(Modifier.height(20.dp))

            Divider(
                color = Color.White.copy(alpha = 0.08f)
            )

            Spacer(Modifier.height(16.dp))

            FocusRow(
                color = Color(0xFF00FF88),
                title = "Excellent Focus",
                value = "${data.greenDays} Days"
            )

            Spacer(Modifier.height(10.dp))

            FocusRow(
                color = Color(0xFFFFC107),
                title = "Average Focus",
                value = "${data.yellowDays} Days"
            )

            Spacer(Modifier.height(10.dp))

            FocusRow(
                color = Color(0xFFFF5252),
                title = "Wasted Days",
                value = "${data.redDays} Days"
            )

            Spacer(Modifier.weight(1f))

            Text(

                text = "\"Consistency defeats intensity.\"",

                color = Color.Gray,

                fontSize = 13.sp,

                modifier = Modifier.align(Alignment.CenterHorizontally)

            )
        }*/


        Row(modifier=Modifier.fillMaxSize()){

            Column(modifier=Modifier.weight(.8f)){

                Text(

                    text = "🔥 Focus Consistency",

                    color = Color(0xFFB57CFF),

                    fontSize = 16.sp,

                    fontWeight = FontWeight.Bold,

                    modifier= Modifier.fillMaxWidth(),
                    textAlign= TextAlign.Center

                )

                Spacer(Modifier.height(18.dp))

                Text(

                    text = data.currentStreak.toString(),

                    color = Color(0xFFB57CFF),

                    fontSize = 72.sp,

                    fontWeight = FontWeight.ExtraBold,

                    modifier = Modifier.align(Alignment.CenterHorizontally)

                )

                Text(

                    text = "Current Streak",

                    color = Color.White,

                    fontSize = 20.sp,

                    fontWeight = FontWeight.Bold,

                    modifier = Modifier.align(Alignment.CenterHorizontally)

                )

                Spacer(Modifier.height(4.dp))

                Text(

                    text = "\"${data.currentStreak} Green Days\"",

                    color = Color(0xFF00FF88),

                    fontSize = 16.sp,

                    modifier = Modifier.align(Alignment.CenterHorizontally)

                )

            }
                 Spacer(modifier=Modifier.width(12.dp))
            Column(modifier= Modifier.weight(1.2f)){

                Row(modifier=Modifier.fillMaxWidth()){

                        SmallStatChip(
                            modifier = Modifier.weight(1f).height(52.dp),
                            emoji = "🕒",
                            title = "History",
                            value = "Coming.."
                        )
                      Spacer(modifier=Modifier.width(5.dp))
                        SmallStatChip(
                            modifier = Modifier.weight(1f).height(52.dp),
                            emoji = "👑",
                            title = "Best Streak",
                            value = "${data.bestStreak} Days"
                        )
                    }
                 Spacer(modifier=Modifier.height(10.dp))
                Row(modifier=Modifier.fillMaxWidth()){

                    Column(modifier=Modifier.fillMaxWidth()) {
                        FocusRow(
                            color = Color(0xFF00FF88),
                            title = "Excellent Focus",
                            value = "${data.greenDays} Days"
                        )

                        Spacer(Modifier.height(10.dp))

                        FocusRow(
                            color = Color(0xFFFFC107),
                            title = "Average Focus",
                            value = "${data.yellowDays} Days"
                        )

                        Spacer(Modifier.height(10.dp))

                        FocusRow(
                            color = Color(0xFFFF5252),
                            title = "Wasted Days",
                            value = "${data.redDays} Days"
                        )

                        Spacer(Modifier.height(15.dp))

                        Text(

                            text = "\"Consistency defeats intensity.\"",

                            color = Color.Gray,

                            fontSize = 13.sp,

                            modifier = Modifier.align(Alignment.CenterHorizontally)

                        )
                    }
                }

            }

        }
    }
}


