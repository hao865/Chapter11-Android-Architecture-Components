package com.example.chapter11androidarchitecturecomponents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.lifecycle.compose.collectAsStateWithLifecycle

import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
// Khai báo màu sắc giao diện
private val Green = Color(0xFF24583C)
private val LightGreen = Color(0xFFDFEDE1)
private val Background = Color(0xFFF5F7F2)
private val Red = Color(0xFFB54444)


// Hàm kết nối ViewModel với giao diện
@Composable
fun NoteApp(viewModel: NoteViewModel) {

    // STATEFLOW: Theo dõi danh sách ghi chú
    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    // LIVEDATA: Theo dõi tổng số ghi chú
    val totalNotes by viewModel.totalNotes
        .observeAsState(0)

    // SAVEDSTATEHANDLE: Theo dõi nội dung đang nhập
    val inputText by viewModel.inputText
        .collectAsStateWithLifecycle()

    // Truyền dữ liệu và sự kiện đến giao diện
    NoteScreen(
        uiState = uiState,
        totalNotes = totalNotes,
        inputText = inputText,
        onInputChange = viewModel::updateInput,
        onAdd = viewModel::addNote,
        onDelete = viewModel::deleteNote
    )
}


// Hàm thiết kế giao diện Shopping Notes
@Composable
fun NoteScreen(
    uiState: NoteUiState,
    totalNotes: Int,
    inputText: String,
    onInputChange: (String) -> Unit,
    onAdd: () -> Unit,
    onDelete: (Note) -> Unit
) {

    // Bố cục chính của ứng dụng
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .safeDrawingPadding()
            .imePadding()
    ) {

        // Phần tiêu đề
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Green)
                .padding(20.dp)
        ) {

            Text(
                text = "Shopping Notes",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = "Quản lý ghi chú mua sắm",
                fontSize = 15.sp,
                color = LightGreen
            )
        }


        // LazyColumn giúp nội dung có thể cuộn
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            // Ô nhập nội dung ghi chú
            item {

                OutlinedTextField(
                    value = inputText,
                    onValueChange = onInputChange,
                    label = {
                        Text("Nhập ghi chú")
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
            }


            // Nút thêm ghi chú
            item {

                Button(
                    onClick = onAdd,
                    enabled = inputText.isNotBlank(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Green
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {

                    Text("Thêm ghi chú")
                }
            }


            // Hiển thị tổng số ghi chú từ LiveData
            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = LightGreen
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "Tổng số ghi chú",
                            color = Green
                        )

                        Text(
                            text = "$totalNotes",
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            color = Green
                        )
                    }
                }
            }


            // Tiêu đề danh sách
            item {

                Text(
                    text = "Danh sách mua sắm",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Green
                )
            }


            // Kiểm tra danh sách rỗng
            if (uiState.notes.isEmpty()) {

                item {

                    Text(
                        text = "Chưa có ghi chú nào",
                        color = Color.Gray
                    )
                }
            }


            // Hiển thị danh sách ghi chú từ StateFlow
            items(
                items = uiState.notes,
                key = { it.id }
            ) { note ->

                NoteItem(
                    note = note,
                    onDelete = onDelete
                )
            }
        }
    }
}


// Hàm hiển thị từng ghi chú trong danh sách
@Composable
fun NoteItem(
    note: Note,
    onDelete: (Note) -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(12.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Hiển thị nội dung ghi chú
            Text(
                text = note.content,
                fontSize = 17.sp,
                color = Green,
                modifier = Modifier.weight(1f)
            )

            // Nút xóa ghi chú
            TextButton(
                onClick = {
                    onDelete(note)
                }
            ) {
                // Vẽ biểu tượng thùng rác nét mảnh
                Canvas(modifier = Modifier.size(24.dp)) {

                    val w = size.width
                    val h = size.height
                    val stroke = 1.5.dp.toPx()

                    // Vẽ thân thùng rác
                    drawRect(
                        color = Color.Black,
                        topLeft = Offset(w * 0.25f, h * 0.3f),
                        size = Size(w * 0.5f, h * 0.6f),
                        style = Stroke(stroke)
                    )

                    // Vẽ nắp thùng rác
                    drawLine(
                        Color.Black,
                        Offset(w * 0.15f, h * 0.3f),
                        Offset(w * 0.85f, h * 0.3f),
                        stroke
                    )

                    // Vẽ tay cầm
                    drawRect(
                        color = Color.Black,
                        topLeft = Offset(w * 0.4f, h * 0.15f),
                        size = Size(w * 0.2f, h * 0.15f),
                        style = Stroke(stroke)
                    )

                    // Vẽ hai đường bên trong
                    for (x in listOf(0.42f, 0.58f)) {
                        drawLine(
                            Color.Black,
                            Offset(w * x, h * 0.45f),
                            Offset(w * x, h * 0.75f),
                            stroke
                        )
                    }
                }

            }
        }
    }
}